package androidx.media3.exoplayer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.DefaultAllocator;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class MetadataRetrieverInternal implements AutoCloseable {
    private final Clock clock;
    private final MediaItem mediaItem;
    private final MediaSource.Factory mediaSourceFactory;
    private SettableFuture<InternalResult> preparationFuture;
    private boolean released;
    private RetrievalTask retrievalTask;
    private final Object lock = new Object();
    private final List<ListenableFuture<?>> allFutures = new ArrayList();

    public MetadataRetrieverInternal(MediaItem mediaItem, MediaSource.Factory factory, Clock clock) {
        this.mediaItem = mediaItem;
        this.mediaSourceFactory = factory;
        this.clock = clock;
    }

    public ListenableFuture<TrackGroupArray> retrieveTrackGroups() {
        synchronized (this.lock) {
            if (this.released) {
                return Futures.immediateFailedFuture(new IllegalStateException("Retriever is released."));
            }
            startPreparation();
            final SettableFuture create = SettableFuture.create();
            this.allFutures.add(create);
            Futures.addCallback((ListenableFuture) Preconditions.checkNotNull(this.preparationFuture), new FutureCallback<InternalResult>() {
                @Override
                public void onSuccess(InternalResult internalResult) {
                    create.set(internalResult.trackGroups);
                }

                @Override
                public void onFailure(Throwable th) {
                    create.setException(th);
                }
            }, MoreExecutors.directExecutor());
            return create;
        }
    }

    public ListenableFuture<Timeline> retrieveTimeline() {
        synchronized (this.lock) {
            if (this.released) {
                return Futures.immediateFailedFuture(new IllegalStateException("Retriever is released."));
            }
            startPreparation();
            final SettableFuture create = SettableFuture.create();
            this.allFutures.add(create);
            Futures.addCallback((ListenableFuture) Preconditions.checkNotNull(this.preparationFuture), new FutureCallback<InternalResult>() {
                @Override
                public void onSuccess(InternalResult internalResult) {
                    create.set(internalResult.timeline);
                }

                @Override
                public void onFailure(Throwable th) {
                    create.setException(th);
                }
            }, MoreExecutors.directExecutor());
            return create;
        }
    }

    public ListenableFuture<Long> retrieveDurationUs() {
        synchronized (this.lock) {
            if (this.released) {
                return Futures.immediateFailedFuture(new IllegalStateException("Retriever is released."));
            }
            ListenableFuture<Timeline> retrieveTimeline = retrieveTimeline();
            final SettableFuture create = SettableFuture.create();
            this.allFutures.add(create);
            Futures.addCallback(retrieveTimeline, new FutureCallback<Timeline>() {
                @Override
                public void onSuccess(Timeline timeline) {
                    boolean isEmpty = timeline.isEmpty();
                    SettableFuture settableFuture = create;
                    if (isEmpty) {
                        settableFuture.set(Long.valueOf((long) C.TIME_UNSET));
                    } else {
                        settableFuture.set(Long.valueOf(timeline.getWindow(0, new Timeline.Window()).getDurationUs()));
                    }
                }

                @Override
                public void onFailure(Throwable th) {
                    create.setException(th);
                }
            }, MoreExecutors.directExecutor());
            return create;
        }
    }

    @Override
    public void close() {
        synchronized (this.lock) {
            if (this.released) {
                return;
            }
            this.released = true;
            Futures.whenAllComplete(this.allFutures).run(new Runnable() {
                @Override
                public final void run() {
                    MetadataRetrieverInternal.this.m8871xe88b021d();
                }
            }, MoreExecutors.directExecutor());
        }
    }

    void m8871xe88b021d() {
        synchronized (this.lock) {
            RetrievalTask retrievalTask = this.retrievalTask;
            if (retrievalTask != null) {
                retrievalTask.release();
            }
        }
    }

    private void startPreparation() {
        if (this.preparationFuture == null) {
            this.preparationFuture = SettableFuture.create();
            RetrievalTask retrievalTask = new RetrievalTask(this.mediaSourceFactory, this.mediaItem, this.clock, new RetrievalTask.OnPreparedListener() {
                @Override
                public final void onPrepared(TrackGroupArray trackGroupArray, Timeline timeline) {
                    MetadataRetrieverInternal.this.m8872x26d3b195(trackGroupArray, timeline);
                }
            }, new RetrievalTask.OnFailureListener() {
                @Override
                public final void onFailure(Exception exc) {
                    MetadataRetrieverInternal.this.m8873xb40e6316(exc);
                }
            });
            this.retrievalTask = retrievalTask;
            retrievalTask.queueRetrieval();
        }
    }

    void m8872x26d3b195(TrackGroupArray trackGroupArray, Timeline timeline) {
        synchronized (this.lock) {
            ((SettableFuture) Preconditions.checkNotNull(this.preparationFuture)).set(new InternalResult(trackGroupArray, timeline));
        }
    }

    void m8873xb40e6316(Exception exc) {
        synchronized (this.lock) {
            ((SettableFuture) Preconditions.checkNotNull(this.preparationFuture)).setException(exc);
        }
    }

    private static final class InternalResult {
        public final Timeline timeline;
        public final TrackGroupArray trackGroups;

        public InternalResult(TrackGroupArray trackGroupArray, Timeline timeline) {
            this.trackGroups = trackGroupArray;
            this.timeline = timeline;
        }
    }

    public static final class RetrievalTask {
        private static final int MESSAGE_CHECK_FOR_FAILURE = 2;
        private static final int MESSAGE_CONTINUE_LOADING = 3;
        private static final int MESSAGE_PREPARE_SOURCE = 1;
        private static final int MESSAGE_RELEASE = 4;
        private static final SharedWorkerThread SHARED_WORKER_THREAD = new SharedWorkerThread();
        private final MediaItem mediaItem;
        private final MediaSource.Factory mediaSourceFactory;
        private final HandlerWrapper mediaSourceHandler;
        private final OnFailureListener onFailureListener;
        private final OnPreparedListener onPreparedListener;
        private boolean sentReleaseMessage;

        public interface OnFailureListener {
            void onFailure(Exception exc);
        }

        public interface OnPreparedListener {
            void onPrepared(TrackGroupArray trackGroupArray, Timeline timeline);
        }

        public RetrievalTask(MediaSource.Factory factory, MediaItem mediaItem, Clock clock, OnPreparedListener onPreparedListener, OnFailureListener onFailureListener) {
            this.mediaSourceFactory = factory;
            this.mediaItem = mediaItem;
            this.onPreparedListener = onPreparedListener;
            this.onFailureListener = onFailureListener;
            this.mediaSourceHandler = clock.createHandler(SHARED_WORKER_THREAD.addWorker(), new MediaSourceHandlerCallback());
        }

        public void queueRetrieval() {
            SHARED_WORKER_THREAD.startRetrieval(this);
        }

        public void start() {
            this.mediaSourceHandler.obtainMessage(1, this.mediaItem).sendToTarget();
        }

        public synchronized void release() {
            if (!this.sentReleaseMessage) {
                this.sentReleaseMessage = true;
                this.mediaSourceHandler.obtainMessage(4).sendToTarget();
            }
        }

        private final class MediaSourceHandlerCallback implements Handler.Callback {
            private static final int ERROR_POLL_INTERVAL_MS = 100;
            private MediaPeriod mediaPeriod;
            private MediaSource mediaSource;
            private final MediaSourceCaller mediaSourceCaller = new MediaSourceCaller();
            private boolean released;
            private Timeline timeline;

            public MediaSourceHandlerCallback() {
            }

            @Override
            public boolean handleMessage(Message message) {
                if (this.released) {
                    return true;
                }
                try {
                    int i = message.what;
                    if (i == 1) {
                        MediaSource createMediaSource = RetrievalTask.this.mediaSourceFactory.createMediaSource((MediaItem) message.obj);
                        this.mediaSource = createMediaSource;
                        createMediaSource.prepareSource(this.mediaSourceCaller, null, PlayerId.UNSET);
                        RetrievalTask.this.mediaSourceHandler.sendEmptyMessage(2);
                        return true;
                    } else if (i == 2) {
                        try {
                            MediaPeriod mediaPeriod = this.mediaPeriod;
                            if (mediaPeriod == null) {
                                ((MediaSource) Preconditions.checkNotNull(this.mediaSource)).maybeThrowSourceInfoRefreshError();
                            } else {
                                mediaPeriod.maybeThrowPrepareError();
                            }
                            RetrievalTask.this.mediaSourceHandler.sendEmptyMessageDelayed(2, 100);
                        } catch (IOException e) {
                            RetrievalTask.this.onFailureListener.onFailure(e);
                            RetrievalTask.this.release();
                        }
                        return true;
                    } else if (i == 3) {
                        ((MediaPeriod) Preconditions.checkNotNull(this.mediaPeriod)).continueLoading(new LoadingInfo.Builder().setPlaybackPositionUs(0L).build());
                        return true;
                    } else if (i != 4) {
                        return false;
                    } else {
                        if (this.mediaPeriod != null) {
                            ((MediaSource) Preconditions.checkNotNull(this.mediaSource)).releasePeriod(this.mediaPeriod);
                        }
                        MediaSource mediaSource = this.mediaSource;
                        if (mediaSource != null) {
                            mediaSource.releaseSource(this.mediaSourceCaller);
                        }
                        RetrievalTask.this.mediaSourceHandler.removeCallbacksAndMessages(null);
                        RetrievalTask.SHARED_WORKER_THREAD.removeWorker();
                        this.released = true;
                        return true;
                    }
                } catch (RuntimeException e2) {
                    RetrievalTask.this.onFailureListener.onFailure(e2);
                    RetrievalTask.this.release();
                    return true;
                }
            }

            private final class MediaSourceCaller implements MediaSource.MediaSourceCaller {
                private boolean mediaPeriodCreated;
                private final MediaPeriodCallback mediaPeriodCallback = new MediaPeriodCallback();
                private final Allocator allocator = new DefaultAllocator(true, 65536);

                public MediaSourceCaller() {
                }

                @Override
                public void onSourceInfoRefreshed(MediaSource mediaSource, Timeline timeline) {
                    MediaSourceHandlerCallback.this.timeline = timeline;
                    if (this.mediaPeriodCreated) {
                        return;
                    }
                    this.mediaPeriodCreated = true;
                    MediaSourceHandlerCallback.this.mediaPeriod = mediaSource.createPeriod(new MediaSource.MediaPeriodId(timeline.getUidOfPeriod(0)), this.allocator, 0L);
                    MediaSourceHandlerCallback.this.mediaPeriod.prepare(this.mediaPeriodCallback, 0L);
                }

                private final class MediaPeriodCallback implements MediaPeriod.Callback {
                    private MediaPeriodCallback() {
                    }

                    @Override
                    public void onPrepared(MediaPeriod mediaPeriod) {
                        RetrievalTask.this.onPreparedListener.onPrepared(mediaPeriod.getTrackGroups(), (Timeline) Preconditions.checkNotNull(MediaSourceHandlerCallback.this.timeline));
                        RetrievalTask.this.release();
                    }

                    @Override
                    public void onContinueLoadingRequested(MediaPeriod mediaPeriod) {
                        RetrievalTask.this.mediaSourceHandler.obtainMessage(3).sendToTarget();
                    }
                }
            }
        }
    }

    public static final class SharedWorkerThread {
        public static final AtomicInteger MAX_PARALLEL_RETRIEVALS = new AtomicInteger(5);
        private HandlerThread mediaSourceThread;
        private final Deque<RetrievalTask> pendingRetrievals;
        private int referenceCount;

        private SharedWorkerThread() {
            this.pendingRetrievals = new ArrayDeque();
        }

        public synchronized Looper addWorker() {
            if (this.mediaSourceThread == null) {
                Preconditions.checkState(this.referenceCount == 0);
                HandlerThread handlerThread = new HandlerThread("ExoPlayer:MetadataRetriever");
                this.mediaSourceThread = handlerThread;
                handlerThread.start();
            }
            this.referenceCount++;
            return ((HandlerThread) Preconditions.checkNotNull(this.mediaSourceThread)).getLooper();
        }

        public synchronized void startRetrieval(RetrievalTask retrievalTask) {
            this.pendingRetrievals.addLast(retrievalTask);
            maybeStartNewRetrieval();
        }

        public synchronized void removeWorker() {
            int i = this.referenceCount - 1;
            this.referenceCount = i;
            if (i == 0) {
                ((HandlerThread) Preconditions.checkNotNull(this.mediaSourceThread)).quit();
                this.mediaSourceThread = null;
                this.pendingRetrievals.clear();
            } else {
                maybeStartNewRetrieval();
            }
        }

        private void maybeStartNewRetrieval() {
            if (!this.pendingRetrievals.isEmpty() && this.referenceCount - this.pendingRetrievals.size() < MAX_PARALLEL_RETRIEVALS.get()) {
                this.pendingRetrievals.removeFirst().start();
            }
        }
    }
}

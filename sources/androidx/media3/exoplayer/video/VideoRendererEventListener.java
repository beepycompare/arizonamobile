package androidx.media3.exoplayer.video;

import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.Format;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.CodecParameters;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import com.google.common.base.Preconditions;
public interface VideoRendererEventListener {
    default void onDroppedFrames(int i, long j) {
    }

    default void onRenderedFirstFrame(Object obj, long j) {
    }

    default void onVideoCodecError(Exception exc) {
    }

    default void onVideoCodecParametersChanged(CodecParameters codecParameters) {
    }

    default void onVideoDecoderInitialized(String str, long j, long j2) {
    }

    default void onVideoDecoderReleased(String str) {
    }

    default void onVideoDisabled(DecoderCounters decoderCounters) {
    }

    default void onVideoEnabled(DecoderCounters decoderCounters) {
    }

    default void onVideoFrameProcessingOffset(long j, int i) {
    }

    default void onVideoInputFormatChanged(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
    }

    default void onVideoSizeChanged(VideoSize videoSize) {
    }

    public static final class EventDispatcher {
        private final Handler handler;
        private final VideoRendererEventListener listener;

        public EventDispatcher(Handler handler, VideoRendererEventListener videoRendererEventListener) {
            this.handler = videoRendererEventListener != null ? (Handler) Preconditions.checkNotNull(handler) : null;
            this.listener = videoRendererEventListener;
        }

        public void enabled(final DecoderCounters decoderCounters) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m9005x7180d5d(decoderCounters);
                    }
                });
            }
        }

        void m9005x7180d5d(DecoderCounters decoderCounters) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onVideoEnabled(decoderCounters);
        }

        public void decoderInitialized(final String str, final long j, final long j2) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m9001xffa420d3(str, j, j2);
                    }
                });
            }
        }

        void m9001xffa420d3(String str, long j, long j2) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onVideoDecoderInitialized(str, j, j2);
        }

        public void inputFormatChanged(final Format format, final DecoderReuseEvaluation decoderReuseEvaluation) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m9006xd00d27ef(format, decoderReuseEvaluation);
                    }
                });
            }
        }

        void m9006xd00d27ef(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onVideoInputFormatChanged(format, decoderReuseEvaluation);
        }

        public void droppedFrames(final int i, final long j) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m9004x9a4cf695(i, j);
                    }
                });
            }
        }

        void m9004x9a4cf695(int i, long j) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onDroppedFrames(i, j);
        }

        public void reportVideoFrameProcessingOffset(final long j, final int i) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m9008xc5ffb974(j, i);
                    }
                });
            }
        }

        void m9008xc5ffb974(long j, int i) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onVideoFrameProcessingOffset(j, i);
        }

        public void videoSizeChanged(final VideoSize videoSize) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m9011xad971007(videoSize);
                    }
                });
            }
        }

        void m9011xad971007(VideoSize videoSize) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onVideoSizeChanged(videoSize);
        }

        public void renderedFirstFrame(final Object obj) {
            if (this.handler != null) {
                final long elapsedRealtime = SystemClock.elapsedRealtime();
                this.handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m9007xb1e96bac(obj, elapsedRealtime);
                    }
                });
            }
        }

        void m9007xb1e96bac(Object obj, long j) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onRenderedFirstFrame(obj, j);
        }

        public void decoderReleased(final String str) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m9002x45853f96(str);
                    }
                });
            }
        }

        void m9002x45853f96(String str) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onVideoDecoderReleased(str);
        }

        public void disabled(final DecoderCounters decoderCounters) {
            decoderCounters.ensureUpdated();
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m9003x166f1720(decoderCounters);
                    }
                });
            }
        }

        void m9003x166f1720(DecoderCounters decoderCounters) {
            decoderCounters.ensureUpdated();
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onVideoDisabled(decoderCounters);
        }

        public void videoCodecError(final Exception exc) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m9009x90ab4908(exc);
                    }
                });
            }
        }

        void m9009x90ab4908(Exception exc) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onVideoCodecError(exc);
        }

        public void videoCodecParametersChanged(final CodecParameters codecParameters) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m9010xca5b249c(codecParameters);
                    }
                });
            }
        }

        void m9010xca5b249c(CodecParameters codecParameters) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onVideoCodecParametersChanged(codecParameters);
        }
    }
}

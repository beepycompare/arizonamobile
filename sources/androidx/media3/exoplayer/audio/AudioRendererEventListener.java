package androidx.media3.exoplayer.audio;

import android.os.Handler;
import androidx.media3.common.Format;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.CodecParameters;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import com.google.common.base.Preconditions;
public interface AudioRendererEventListener {
    default void onAudioCodecError(Exception exc) {
    }

    default void onAudioCodecParametersChanged(CodecParameters codecParameters) {
    }

    default void onAudioDecoderInitialized(String str, long j, long j2) {
    }

    default void onAudioDecoderReleased(String str) {
    }

    default void onAudioDisabled(DecoderCounters decoderCounters) {
    }

    default void onAudioEnabled(DecoderCounters decoderCounters) {
    }

    default void onAudioInputFormatChanged(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
    }

    default void onAudioPositionAdvancing(long j) {
    }

    default void onAudioSessionIdChanged(int i) {
    }

    default void onAudioSinkError(Exception exc) {
    }

    default void onAudioTrackInitialized(AudioSink.AudioTrackConfig audioTrackConfig) {
    }

    default void onAudioTrackReleased(AudioSink.AudioTrackConfig audioTrackConfig) {
    }

    default void onAudioUnderrun(int i, long j, long j2) {
    }

    default void onSkipSilenceEnabledChanged(boolean z) {
    }

    public static final class EventDispatcher {
        private final Handler handler;
        private final AudioRendererEventListener listener;

        public EventDispatcher(Handler handler, AudioRendererEventListener audioRendererEventListener) {
            this.handler = audioRendererEventListener != null ? (Handler) Preconditions.checkNotNull(handler) : null;
            this.listener = audioRendererEventListener;
        }

        public void enabled(final DecoderCounters decoderCounters) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m8900x55ee20a7(decoderCounters);
                    }
                });
            }
        }

        void m8900x55ee20a7(DecoderCounters decoderCounters) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioEnabled(decoderCounters);
        }

        public void decoderInitialized(final String str, final long j, final long j2) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m8897x4e7a341d(str, j, j2);
                    }
                });
            }
        }

        void m8897x4e7a341d(String str, long j, long j2) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioDecoderInitialized(str, j, j2);
        }

        public void inputFormatChanged(final Format format, final DecoderReuseEvaluation decoderReuseEvaluation) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m8901x1ee33b39(format, decoderReuseEvaluation);
                    }
                });
            }
        }

        void m8901x1ee33b39(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioInputFormatChanged(format, decoderReuseEvaluation);
        }

        public void positionAdvancing(final long j) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m8902xa4e1944f(j);
                    }
                });
            }
        }

        void m8902xa4e1944f(long j) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioPositionAdvancing(j);
        }

        public void underrun(final int i, final long j, final long j2) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m8904x8e019017(i, j, j2);
                    }
                });
            }
        }

        void m8904x8e019017(int i, long j, long j2) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioUnderrun(i, j, j2);
        }

        public void decoderReleased(final String str) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m8898x102cf822(str);
                    }
                });
            }
        }

        void m8898x102cf822(String str) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioDecoderReleased(str);
        }

        public void disabled(final DecoderCounters decoderCounters) {
            decoderCounters.ensureUpdated();
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m8899xe116cfac(decoderCounters);
                    }
                });
            }
        }

        void m8899xe116cfac(DecoderCounters decoderCounters) {
            decoderCounters.ensureUpdated();
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioDisabled(decoderCounters);
        }

        public void skipSilenceEnabledChanged(final boolean z) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m8903x60b531cc(z);
                    }
                });
            }
        }

        void m8903x60b531cc(boolean z) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onSkipSilenceEnabledChanged(z);
        }

        public void audioSinkError(final Exception exc) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m8894xc89a3787(exc);
                    }
                });
            }
        }

        void m8894xc89a3787(Exception exc) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioSinkError(exc);
        }

        public void audioCodecError(final Exception exc) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m8891xdf751697(exc);
                    }
                });
            }
        }

        void m8891xdf751697(Exception exc) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioCodecError(exc);
        }

        public void audioTrackInitialized(final AudioSink.AudioTrackConfig audioTrackConfig) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m8895xee74b056(audioTrackConfig);
                    }
                });
            }
        }

        void m8895xee74b056(AudioSink.AudioTrackConfig audioTrackConfig) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioTrackInitialized(audioTrackConfig);
        }

        public void audioTrackReleased(final AudioSink.AudioTrackConfig audioTrackConfig) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m8896x12b02702(audioTrackConfig);
                    }
                });
            }
        }

        void m8896x12b02702(AudioSink.AudioTrackConfig audioTrackConfig) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioTrackReleased(audioTrackConfig);
        }

        public void audioSessionIdChanged(final int i) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m8893x1e3a42e(i);
                    }
                });
            }
        }

        void m8893x1e3a42e(int i) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioSessionIdChanged(i);
        }

        public void audioCodecParametersChanged(final CodecParameters codecParameters) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() {
                    @Override
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m8892xa7a89dde(codecParameters);
                    }
                });
            }
        }

        void m8892xa7a89dde(CodecParameters codecParameters) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioCodecParametersChanged(codecParameters);
        }
    }
}

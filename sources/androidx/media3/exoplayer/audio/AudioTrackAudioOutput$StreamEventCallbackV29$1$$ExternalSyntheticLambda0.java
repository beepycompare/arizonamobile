package androidx.media3.exoplayer.audio;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.audio.AudioOutput;
public final class AudioTrackAudioOutput$StreamEventCallbackV29$1$$ExternalSyntheticLambda0 implements ListenerSet.Event {
    @Override
    public final void invoke(Object obj) {
        ((AudioOutput.Listener) obj).onOffloadDataRequest();
    }
}

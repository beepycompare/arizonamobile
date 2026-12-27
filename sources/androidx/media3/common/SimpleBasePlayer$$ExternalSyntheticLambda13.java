package androidx.media3.common;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
public final class SimpleBasePlayer$$ExternalSyntheticLambda13 implements ListenerSet.Event {
    @Override
    public final void invoke(Object obj) {
        ((Player.Listener) obj).onRenderedFirstFrame();
    }
}

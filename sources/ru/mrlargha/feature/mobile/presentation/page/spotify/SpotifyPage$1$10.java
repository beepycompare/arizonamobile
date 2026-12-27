package ru.mrlargha.feature.mobile.presentation.page.spotify;

import android.os.SystemClock;
import android.widget.SeekBar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import ru.mrlargha.commonui.core.IBackendNotifier;
import ru.mrlargha.commonui.core.UIElementID;
@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\r"}, d2 = {"ru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyPage$1$10", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "onProgressChanged", "", "seekBar", "Landroid/widget/SeekBar;", "progress", "", "fromUser", "", "onStartTrackingTouch", "p0", "onStopTrackingTouch", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SpotifyPage$1$10 implements SeekBar.OnSeekBarChangeListener {
    final SpotifyPage this$0;

    @Override
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
    }

    SpotifyPage$1$10(SpotifyPage spotifyPage) {
        this.this$0 = spotifyPage;
    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {
        SpotifyTrackInfo track;
        this.this$0.isSeeking = true;
        SpotifyPage spotifyPage = this.this$0;
        SpotifyPlaybackSnapshot spotifyPlaybackSnapshot = spotifyPage.snapshot;
        spotifyPage.seekTrackId = (spotifyPlaybackSnapshot == null || (track = spotifyPlaybackSnapshot.getTrack()) == null) ? null : Integer.valueOf(track.getId());
    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {
        SpotifyTrackInfo track;
        Integer num;
        long j;
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        this.this$0.isSeeking = false;
        final SpotifyPlaybackSnapshot spotifyPlaybackSnapshot = this.this$0.snapshot;
        if (spotifyPlaybackSnapshot == null || (track = spotifyPlaybackSnapshot.getTrack()) == null) {
            return;
        }
        int id = track.getId();
        num = this.this$0.seekTrackId;
        if (num == null || id != num.intValue()) {
            SpotifyPage spotifyPage = this.this$0;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            j = this.this$0.snapshotAppliedAt;
            spotifyPage.applyPlaybackState(spotifyPlaybackSnapshot.advancedBy(elapsedRealtime - j));
        } else if (spotifyPlaybackSnapshot.getCanSeek() && track.isTimed()) {
            IBackendNotifier iBackendNotifier = this.this$0.sendFrontedMessage;
            int id2 = UIElementID.ARIZONA_MOBILE_PHONE.getId();
            byte[] bytes = String.valueOf((int) Math.floor((track.getDuration() / 100.0d) * seekBar.getProgress())).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            iBackendNotifier.clickedWrapper(id2, 0, 21, bytes);
            final SpotifyPage spotifyPage2 = this.this$0;
            seekBar.postDelayed(new Runnable() {
                @Override
                public final void run() {
                    SpotifyPage$1$10.onStopTrackingTouch$lambda$0(SpotifyPage.this, spotifyPlaybackSnapshot);
                }
            }, 1000L);
        }
    }

    static final void onStopTrackingTouch$lambda$0(SpotifyPage spotifyPage, SpotifyPlaybackSnapshot spotifyPlaybackSnapshot) {
        boolean z;
        long j;
        z = spotifyPage.isShown;
        if (z && spotifyPage.snapshot == spotifyPlaybackSnapshot) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            j = spotifyPage.snapshotAppliedAt;
            spotifyPage.applyPlaybackState(spotifyPlaybackSnapshot.advancedBy(elapsedRealtime - j));
        }
    }
}

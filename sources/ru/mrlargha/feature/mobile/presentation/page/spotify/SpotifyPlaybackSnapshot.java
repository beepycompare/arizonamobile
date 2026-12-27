package ru.mrlargha.feature.mobile.presentation.page.spotify;

import com.arizona.launcher.UpdateActivity;
import com.google.firebase.messaging.Constants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONObject;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b8\b\u0086\b\u0018\u0000 H2\u00020\u0001:\u0001HB\u0089\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u000e\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u0003J\n\u00103\u001a\u00020\u0007H\u0096\u0080\u0004J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0007HÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010;\u001a\u00020\u0007HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0007HÆ\u0003J\t\u0010>\u001a\u00020\u0011HÆ\u0003J\t\u0010?\u001a\u00020\u0011HÆ\u0003J\t\u0010@\u001a\u00020\u0011HÆ\u0003J\t\u0010A\u001a\u00020\u0011HÆ\u0003J\t\u0010B\u001a\u00020\u0011HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J«\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u0003HÆ\u0001J\u0014\u0010E\u001a\u00020\u00112\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010G\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0011\u0010\u0013\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b*\u0010(R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010(R\u0011\u0010\u0015\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b,\u0010(R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001aR\u0011\u0010.\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b.\u0010(R\u0011\u0010/\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b/\u0010(R\u0011\u00100\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b0\u0010(¨\u0006I"}, d2 = {"Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyPlaybackSnapshot;", "", "session", "", "seq", "", "source", "", "sourceId", Constants.ScionAnalytics.PARAM_LABEL, UpdateActivity.UPDATE_MODE, SpotifyTrackInfo.KIND_TRACK, "Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyTrackInfo;", "status", "position", "queue", "canPlay", "", "canPause", "canSeek", "canSkip", "canFavorite", "catalog", "<init>", "(JILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyTrackInfo;Ljava/lang/String;ILjava/lang/String;ZZZZZJ)V", "getSession", "()J", "getSeq", "()I", "getSource", "()Ljava/lang/String;", "getSourceId", "getLabel", "getMode", "getTrack", "()Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyTrackInfo;", "getStatus", "getPosition", "getQueue", "getCanPlay", "()Z", "getCanPause", "getCanSeek", "getCanSkip", "getCanFavorite", "getCatalog", "isPlaying", "isVenue", "isCarPlay", "advancedBy", "elapsedMs", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "other", "hashCode", "Companion", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SpotifyPlaybackSnapshot {
    public static final Companion Companion = new Companion(null);
    public static final String MODE_VENUE = "venue";
    public static final String SOURCE_CAR_PLAY = "carplay";
    public static final String STATUS_PLAYING = "playing";
    public static final String STATUS_STOPPED = "stopped";
    private final boolean canFavorite;
    private final boolean canPause;
    private final boolean canPlay;
    private final boolean canSeek;
    private final boolean canSkip;
    private final long catalog;
    private final String label;
    private final String mode;
    private final int position;
    private final String queue;
    private final int seq;
    private final long session;
    private final String source;
    private final int sourceId;
    private final String status;
    private final SpotifyTrackInfo track;

    public static SpotifyPlaybackSnapshot copy$default(SpotifyPlaybackSnapshot spotifyPlaybackSnapshot, long j, int i, String str, int i2, String str2, String str3, SpotifyTrackInfo spotifyTrackInfo, String str4, int i3, String str5, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, long j2, int i4, Object obj) {
        long j3;
        boolean z6;
        long j4 = (i4 & 1) != 0 ? spotifyPlaybackSnapshot.session : j;
        int i5 = (i4 & 2) != 0 ? spotifyPlaybackSnapshot.seq : i;
        String str6 = (i4 & 4) != 0 ? spotifyPlaybackSnapshot.source : str;
        int i6 = (i4 & 8) != 0 ? spotifyPlaybackSnapshot.sourceId : i2;
        String str7 = (i4 & 16) != 0 ? spotifyPlaybackSnapshot.label : str2;
        String str8 = (i4 & 32) != 0 ? spotifyPlaybackSnapshot.mode : str3;
        SpotifyTrackInfo spotifyTrackInfo2 = (i4 & 64) != 0 ? spotifyPlaybackSnapshot.track : spotifyTrackInfo;
        String str9 = (i4 & 128) != 0 ? spotifyPlaybackSnapshot.status : str4;
        int i7 = (i4 & 256) != 0 ? spotifyPlaybackSnapshot.position : i3;
        String str10 = (i4 & 512) != 0 ? spotifyPlaybackSnapshot.queue : str5;
        boolean z7 = (i4 & 1024) != 0 ? spotifyPlaybackSnapshot.canPlay : z;
        boolean z8 = (i4 & 2048) != 0 ? spotifyPlaybackSnapshot.canPause : z2;
        boolean z9 = (i4 & 4096) != 0 ? spotifyPlaybackSnapshot.canSeek : z3;
        long j5 = j4;
        boolean z10 = (i4 & 8192) != 0 ? spotifyPlaybackSnapshot.canSkip : z4;
        boolean z11 = (i4 & 16384) != 0 ? spotifyPlaybackSnapshot.canFavorite : z5;
        if ((i4 & 32768) != 0) {
            z6 = z10;
            j3 = spotifyPlaybackSnapshot.catalog;
        } else {
            j3 = j2;
            z6 = z10;
        }
        return spotifyPlaybackSnapshot.copy(j5, i5, str6, i6, str7, str8, spotifyTrackInfo2, str9, i7, str10, z7, z8, z9, z6, z11, j3);
    }

    public final long component1() {
        return this.session;
    }

    public final String component10() {
        return this.queue;
    }

    public final boolean component11() {
        return this.canPlay;
    }

    public final boolean component12() {
        return this.canPause;
    }

    public final boolean component13() {
        return this.canSeek;
    }

    public final boolean component14() {
        return this.canSkip;
    }

    public final boolean component15() {
        return this.canFavorite;
    }

    public final long component16() {
        return this.catalog;
    }

    public final int component2() {
        return this.seq;
    }

    public final String component3() {
        return this.source;
    }

    public final int component4() {
        return this.sourceId;
    }

    public final String component5() {
        return this.label;
    }

    public final String component6() {
        return this.mode;
    }

    public final SpotifyTrackInfo component7() {
        return this.track;
    }

    public final String component8() {
        return this.status;
    }

    public final int component9() {
        return this.position;
    }

    public final SpotifyPlaybackSnapshot copy(long j, int i, String source, int i2, String label, String mode, SpotifyTrackInfo spotifyTrackInfo, String status, int i3, String queue, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, long j2) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(queue, "queue");
        return new SpotifyPlaybackSnapshot(j, i, source, i2, label, mode, spotifyTrackInfo, status, i3, queue, z, z2, z3, z4, z5, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SpotifyPlaybackSnapshot) {
            SpotifyPlaybackSnapshot spotifyPlaybackSnapshot = (SpotifyPlaybackSnapshot) obj;
            return this.session == spotifyPlaybackSnapshot.session && this.seq == spotifyPlaybackSnapshot.seq && Intrinsics.areEqual(this.source, spotifyPlaybackSnapshot.source) && this.sourceId == spotifyPlaybackSnapshot.sourceId && Intrinsics.areEqual(this.label, spotifyPlaybackSnapshot.label) && Intrinsics.areEqual(this.mode, spotifyPlaybackSnapshot.mode) && Intrinsics.areEqual(this.track, spotifyPlaybackSnapshot.track) && Intrinsics.areEqual(this.status, spotifyPlaybackSnapshot.status) && this.position == spotifyPlaybackSnapshot.position && Intrinsics.areEqual(this.queue, spotifyPlaybackSnapshot.queue) && this.canPlay == spotifyPlaybackSnapshot.canPlay && this.canPause == spotifyPlaybackSnapshot.canPause && this.canSeek == spotifyPlaybackSnapshot.canSeek && this.canSkip == spotifyPlaybackSnapshot.canSkip && this.canFavorite == spotifyPlaybackSnapshot.canFavorite && this.catalog == spotifyPlaybackSnapshot.catalog;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((((((Long.hashCode(this.session) * 31) + Integer.hashCode(this.seq)) * 31) + this.source.hashCode()) * 31) + Integer.hashCode(this.sourceId)) * 31) + this.label.hashCode()) * 31) + this.mode.hashCode()) * 31;
        SpotifyTrackInfo spotifyTrackInfo = this.track;
        return ((((((((((((((((((hashCode + (spotifyTrackInfo == null ? 0 : spotifyTrackInfo.hashCode())) * 31) + this.status.hashCode()) * 31) + Integer.hashCode(this.position)) * 31) + this.queue.hashCode()) * 31) + Boolean.hashCode(this.canPlay)) * 31) + Boolean.hashCode(this.canPause)) * 31) + Boolean.hashCode(this.canSeek)) * 31) + Boolean.hashCode(this.canSkip)) * 31) + Boolean.hashCode(this.canFavorite)) * 31) + Long.hashCode(this.catalog);
    }

    public SpotifyPlaybackSnapshot(long j, int i, String source, int i2, String label, String mode, SpotifyTrackInfo spotifyTrackInfo, String status, int i3, String queue, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, long j2) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(queue, "queue");
        this.session = j;
        this.seq = i;
        this.source = source;
        this.sourceId = i2;
        this.label = label;
        this.mode = mode;
        this.track = spotifyTrackInfo;
        this.status = status;
        this.position = i3;
        this.queue = queue;
        this.canPlay = z;
        this.canPause = z2;
        this.canSeek = z3;
        this.canSkip = z4;
        this.canFavorite = z5;
        this.catalog = j2;
    }

    public final long getSession() {
        return this.session;
    }

    public final int getSeq() {
        return this.seq;
    }

    public final String getSource() {
        return this.source;
    }

    public final int getSourceId() {
        return this.sourceId;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getMode() {
        return this.mode;
    }

    public final SpotifyTrackInfo getTrack() {
        return this.track;
    }

    public final String getStatus() {
        return this.status;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getQueue() {
        return this.queue;
    }

    public final boolean getCanPlay() {
        return this.canPlay;
    }

    public final boolean getCanPause() {
        return this.canPause;
    }

    public final boolean getCanSeek() {
        return this.canSeek;
    }

    public final boolean getCanSkip() {
        return this.canSkip;
    }

    public final boolean getCanFavorite() {
        return this.canFavorite;
    }

    public final long getCatalog() {
        return this.catalog;
    }

    public final boolean isPlaying() {
        return Intrinsics.areEqual(this.status, STATUS_PLAYING);
    }

    public final boolean isVenue() {
        return Intrinsics.areEqual(this.mode, MODE_VENUE);
    }

    public final boolean isCarPlay() {
        return Intrinsics.areEqual(this.source, SOURCE_CAR_PLAY);
    }

    public final SpotifyPlaybackSnapshot advancedBy(long j) {
        SpotifyTrackInfo spotifyTrackInfo;
        SpotifyTrackInfo spotifyTrackInfo2 = this.track;
        return (!isPlaying() || (spotifyTrackInfo = this.track) == null || !spotifyTrackInfo.isTimed() || j <= 0) ? this : copy$default(this, 0L, 0, null, 0, null, null, null, null, RangesKt.coerceAtMost(this.position + ((int) (j / 1000)), spotifyTrackInfo2 != null ? spotifyTrackInfo2.getDuration() : 0), null, false, false, false, false, false, 0L, 65279, null);
    }

    public String toString() {
        long j = this.session;
        int i = this.seq;
        String str = this.source;
        int i2 = this.sourceId;
        SpotifyTrackInfo spotifyTrackInfo = this.track;
        int id = spotifyTrackInfo != null ? spotifyTrackInfo.getId() : 0;
        return "session=" + j + " seq=" + i + " source=" + str + StringUtils.PROCESS_POSTFIX_DELIMITER + i2 + " track=" + id + " " + this.status + " " + this.position;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\n \n*\u0004\u0018\u00010\u00050\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u0005H\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyPlaybackSnapshot$Companion;", "", "<init>", "()V", "STATUS_PLAYING", "", "STATUS_STOPPED", "MODE_VENUE", "SOURCE_CAR_PLAY", "text", "kotlin.jvm.PlatformType", "Lorg/json/JSONObject;", "name", "fallback", "fromJson", "Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyPlaybackSnapshot;", "json", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        static String text$default(Companion companion, JSONObject jSONObject, String str, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = "";
            }
            return companion.text(jSONObject, str, str2);
        }

        private final String text(JSONObject jSONObject, String str, String str2) {
            return jSONObject.isNull(str) ? str2 : jSONObject.optString(str, str2);
        }

        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final ru.mrlargha.feature.mobile.presentation.page.spotify.SpotifyPlaybackSnapshot fromJson(org.json.JSONObject r41) {
            /*
                Method dump skipped, instructions count: 266
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.mobile.presentation.page.spotify.SpotifyPlaybackSnapshot.Companion.fromJson(org.json.JSONObject):ru.mrlargha.feature.mobile.presentation.page.spotify.SpotifyPlaybackSnapshot");
        }
    }
}

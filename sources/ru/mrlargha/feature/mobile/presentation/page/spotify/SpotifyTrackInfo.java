package ru.mrlargha.feature.mobile.presentation.page.spotify;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014¨\u0006 "}, d2 = {"Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyTrackInfo;", "", TtmlNode.ATTR_ID, "", "title", "", "artist", TypedValues.TransitionType.S_DURATION, "kind", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getArtist", "getDuration", "getKind", "isTimed", "", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "Companion", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SpotifyTrackInfo {
    public static final Companion Companion = new Companion(null);
    public static final String KIND_TRACK = "track";
    private final String artist;
    private final int duration;
    private final int id;
    private final String kind;
    private final String title;

    public static SpotifyTrackInfo copy$default(SpotifyTrackInfo spotifyTrackInfo, int i, String str, String str2, int i2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = spotifyTrackInfo.id;
        }
        if ((i3 & 2) != 0) {
            str = spotifyTrackInfo.title;
        }
        if ((i3 & 4) != 0) {
            str2 = spotifyTrackInfo.artist;
        }
        if ((i3 & 8) != 0) {
            i2 = spotifyTrackInfo.duration;
        }
        if ((i3 & 16) != 0) {
            str3 = spotifyTrackInfo.kind;
        }
        String str4 = str3;
        String str5 = str2;
        return spotifyTrackInfo.copy(i, str, str5, i2, str4);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.artist;
    }

    public final int component4() {
        return this.duration;
    }

    public final String component5() {
        return this.kind;
    }

    public final SpotifyTrackInfo copy(int i, String title, String artist, int i2, String kind) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new SpotifyTrackInfo(i, title, artist, i2, kind);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SpotifyTrackInfo) {
            SpotifyTrackInfo spotifyTrackInfo = (SpotifyTrackInfo) obj;
            return this.id == spotifyTrackInfo.id && Intrinsics.areEqual(this.title, spotifyTrackInfo.title) && Intrinsics.areEqual(this.artist, spotifyTrackInfo.artist) && this.duration == spotifyTrackInfo.duration && Intrinsics.areEqual(this.kind, spotifyTrackInfo.kind);
        }
        return false;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + this.artist.hashCode()) * 31) + Integer.hashCode(this.duration)) * 31) + this.kind.hashCode();
    }

    public String toString() {
        int i = this.id;
        String str = this.title;
        String str2 = this.artist;
        int i2 = this.duration;
        return "SpotifyTrackInfo(id=" + i + ", title=" + str + ", artist=" + str2 + ", duration=" + i2 + ", kind=" + this.kind + ")";
    }

    public SpotifyTrackInfo(int i, String title, String artist, int i2, String kind) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.id = i;
        this.title = title;
        this.artist = artist;
        this.duration = i2;
        this.kind = kind;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getArtist() {
        return this.artist;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final String getKind() {
        return this.kind;
    }

    public final boolean isTimed() {
        return Intrinsics.areEqual(this.kind, KIND_TRACK) && this.duration > 0;
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyTrackInfo$Companion;", "", "<init>", "()V", "KIND_TRACK", "", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

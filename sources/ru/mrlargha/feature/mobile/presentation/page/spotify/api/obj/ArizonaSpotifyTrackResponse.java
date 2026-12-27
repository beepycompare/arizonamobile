package ru.mrlargha.feature.mobile.presentation.page.spotify.api.obj;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.annotations.SerializedName;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.feature.mobile.presentation.page.spotify.SpotifyTrackInfo;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u001d\u001a\u00020\u0005J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J?\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0005HÖ\u0081\u0004R-\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u0092\u0002\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0002¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR-\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e\u0092\u0002\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0015¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R/\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e\u0092\u0002\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0018¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R-\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u0092\u0002\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0007¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR/\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e\u0092\u0002\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\b¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014¨\u0006)"}, d2 = {"Lru/mrlargha/feature/mobile/presentation/page/spotify/api/obj/ArizonaSpotifyTrackResponse;", "", TtmlNode.ATTR_ID, "", "songName", "", "artistName", TypedValues.TransitionType.S_DURATION, "kind", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getId", "()I", "setId", "(I)V", "Lcom/google/gson/annotations/SerializedName;", "value", "getSongName", "()Ljava/lang/String;", "setSongName", "(Ljava/lang/String;)V", "title", "getArtistName", "setArtistName", "artist", "getDuration", "setDuration", "getKind", "setKind", "getTime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArizonaSpotifyTrackResponse {
    @SerializedName("artist")
    private String artistName;
    @SerializedName(TypedValues.TransitionType.S_DURATION)
    private int duration;
    @SerializedName(TtmlNode.ATTR_ID)
    private int id;
    @SerializedName("kind")
    private String kind;
    @SerializedName("title")
    private String songName;

    public static ArizonaSpotifyTrackResponse copy$default(ArizonaSpotifyTrackResponse arizonaSpotifyTrackResponse, int i, String str, String str2, int i2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = arizonaSpotifyTrackResponse.id;
        }
        if ((i3 & 2) != 0) {
            str = arizonaSpotifyTrackResponse.songName;
        }
        if ((i3 & 4) != 0) {
            str2 = arizonaSpotifyTrackResponse.artistName;
        }
        if ((i3 & 8) != 0) {
            i2 = arizonaSpotifyTrackResponse.duration;
        }
        if ((i3 & 16) != 0) {
            str3 = arizonaSpotifyTrackResponse.kind;
        }
        String str4 = str3;
        String str5 = str2;
        return arizonaSpotifyTrackResponse.copy(i, str, str5, i2, str4);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.songName;
    }

    public final String component3() {
        return this.artistName;
    }

    public final int component4() {
        return this.duration;
    }

    public final String component5() {
        return this.kind;
    }

    public final ArizonaSpotifyTrackResponse copy(int i, String songName, String str, int i2, String str2) {
        Intrinsics.checkNotNullParameter(songName, "songName");
        return new ArizonaSpotifyTrackResponse(i, songName, str, i2, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ArizonaSpotifyTrackResponse) {
            ArizonaSpotifyTrackResponse arizonaSpotifyTrackResponse = (ArizonaSpotifyTrackResponse) obj;
            return this.id == arizonaSpotifyTrackResponse.id && Intrinsics.areEqual(this.songName, arizonaSpotifyTrackResponse.songName) && Intrinsics.areEqual(this.artistName, arizonaSpotifyTrackResponse.artistName) && this.duration == arizonaSpotifyTrackResponse.duration && Intrinsics.areEqual(this.kind, arizonaSpotifyTrackResponse.kind);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + this.songName.hashCode()) * 31;
        String str = this.artistName;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.duration)) * 31;
        String str2 = this.kind;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        int i = this.id;
        String str = this.songName;
        String str2 = this.artistName;
        int i2 = this.duration;
        return "ArizonaSpotifyTrackResponse(id=" + i + ", songName=" + str + ", artistName=" + str2 + ", duration=" + i2 + ", kind=" + this.kind + ")";
    }

    public ArizonaSpotifyTrackResponse(int i, String songName, String str, int i2, String str2) {
        Intrinsics.checkNotNullParameter(songName, "songName");
        this.id = i;
        this.songName = songName;
        this.artistName = str;
        this.duration = i2;
        this.kind = str2;
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final String getSongName() {
        return this.songName;
    }

    public final void setSongName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.songName = str;
    }

    public final String getArtistName() {
        return this.artistName;
    }

    public final void setArtistName(String str) {
        this.artistName = str;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public ArizonaSpotifyTrackResponse(int i, String str, String str2, int i2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, i2, (i3 & 16) != 0 ? SpotifyTrackInfo.KIND_TRACK : str3);
    }

    public final String getKind() {
        return this.kind;
    }

    public final void setKind(String str) {
        this.kind = str;
    }

    public final String getTime() {
        try {
            String format = new SimpleDateFormat("mm:ss", Locale.US).format(new Date(this.duration * 1000));
            Intrinsics.checkNotNull(format);
            return format;
        } catch (Exception e) {
            return e.toString();
        }
    }
}

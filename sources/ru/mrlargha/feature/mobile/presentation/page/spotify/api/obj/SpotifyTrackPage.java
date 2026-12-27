package ru.mrlargha.feature.mobile.presentation.page.spotify.api.obj;

import com.arizona.launcher.UpdateServiceContract;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JC\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004R%\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0002¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR%\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u0092\u0002\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R%\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004\u0092\u0002\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R%\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004\u0092\u0002\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R-\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004\u0092\u0002\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lru/mrlargha/feature/mobile/presentation/page/spotify/api/obj/SpotifyTrackPage;", "", "version", "", "page", "", "lastPage", UpdateServiceContract.BundleKey.TOTAL, "items", "", "Lru/mrlargha/feature/mobile/presentation/page/spotify/api/obj/ArizonaSpotifyTrackResponse;", "<init>", "(JIIILjava/util/List;)V", "getVersion", "()J", "Lcom/google/gson/annotations/SerializedName;", "value", "getPage", "()I", "getLastPage", "getTotal", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SpotifyTrackPage {
    @SerializedName("items")
    private final List<ArizonaSpotifyTrackResponse> items;
    @SerializedName("lastPage")
    private final int lastPage;
    @SerializedName("page")
    private final int page;
    @SerializedName(UpdateServiceContract.BundleKey.TOTAL)
    private final int total;
    @SerializedName("version")
    private final long version;

    public static SpotifyTrackPage copy$default(SpotifyTrackPage spotifyTrackPage, long j, int i, int i2, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            j = spotifyTrackPage.version;
        }
        long j2 = j;
        if ((i4 & 2) != 0) {
            i = spotifyTrackPage.page;
        }
        int i5 = i;
        if ((i4 & 4) != 0) {
            i2 = spotifyTrackPage.lastPage;
        }
        int i6 = i2;
        if ((i4 & 8) != 0) {
            i3 = spotifyTrackPage.total;
        }
        int i7 = i3;
        List<ArizonaSpotifyTrackResponse> list2 = list;
        if ((i4 & 16) != 0) {
            list2 = spotifyTrackPage.items;
        }
        return spotifyTrackPage.copy(j2, i5, i6, i7, list2);
    }

    public final long component1() {
        return this.version;
    }

    public final int component2() {
        return this.page;
    }

    public final int component3() {
        return this.lastPage;
    }

    public final int component4() {
        return this.total;
    }

    public final List<ArizonaSpotifyTrackResponse> component5() {
        return this.items;
    }

    public final SpotifyTrackPage copy(long j, int i, int i2, int i3, List<ArizonaSpotifyTrackResponse> list) {
        return new SpotifyTrackPage(j, i, i2, i3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SpotifyTrackPage) {
            SpotifyTrackPage spotifyTrackPage = (SpotifyTrackPage) obj;
            return this.version == spotifyTrackPage.version && this.page == spotifyTrackPage.page && this.lastPage == spotifyTrackPage.lastPage && this.total == spotifyTrackPage.total && Intrinsics.areEqual(this.items, spotifyTrackPage.items);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((Long.hashCode(this.version) * 31) + Integer.hashCode(this.page)) * 31) + Integer.hashCode(this.lastPage)) * 31) + Integer.hashCode(this.total)) * 31;
        List<ArizonaSpotifyTrackResponse> list = this.items;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        long j = this.version;
        int i = this.page;
        int i2 = this.lastPage;
        int i3 = this.total;
        return "SpotifyTrackPage(version=" + j + ", page=" + i + ", lastPage=" + i2 + ", total=" + i3 + ", items=" + this.items + ")";
    }

    public SpotifyTrackPage(long j, int i, int i2, int i3, List<ArizonaSpotifyTrackResponse> list) {
        this.version = j;
        this.page = i;
        this.lastPage = i2;
        this.total = i3;
        this.items = list;
    }

    public final long getVersion() {
        return this.version;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getLastPage() {
        return this.lastPage;
    }

    public final int getTotal() {
        return this.total;
    }

    public final List<ArizonaSpotifyTrackResponse> getItems() {
        return this.items;
    }
}

package ru.mrlargha.feature.mobile.presentation.page.spotify.api.obj;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R%\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0002¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR-\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lru/mrlargha/feature/mobile/presentation/page/spotify/api/obj/SpotifyCatalog;", "", "version", "", "categories", "", "Lru/mrlargha/feature/mobile/presentation/page/spotify/api/obj/SpotifyCategory;", "<init>", "(JLjava/util/List;)V", "getVersion", "()J", "Lcom/google/gson/annotations/SerializedName;", "value", "getCategories", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SpotifyCatalog {
    @SerializedName("categories")
    private final List<SpotifyCategory> categories;
    @SerializedName("version")
    private final long version;

    public static SpotifyCatalog copy$default(SpotifyCatalog spotifyCatalog, long j, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            j = spotifyCatalog.version;
        }
        if ((i & 2) != 0) {
            list = spotifyCatalog.categories;
        }
        return spotifyCatalog.copy(j, list);
    }

    public final long component1() {
        return this.version;
    }

    public final List<SpotifyCategory> component2() {
        return this.categories;
    }

    public final SpotifyCatalog copy(long j, List<SpotifyCategory> list) {
        return new SpotifyCatalog(j, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SpotifyCatalog) {
            SpotifyCatalog spotifyCatalog = (SpotifyCatalog) obj;
            return this.version == spotifyCatalog.version && Intrinsics.areEqual(this.categories, spotifyCatalog.categories);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = Long.hashCode(this.version) * 31;
        List<SpotifyCategory> list = this.categories;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        long j = this.version;
        return "SpotifyCatalog(version=" + j + ", categories=" + this.categories + ")";
    }

    public SpotifyCatalog(long j, List<SpotifyCategory> list) {
        this.version = j;
        this.categories = list;
    }

    public final long getVersion() {
        return this.version;
    }

    public final List<SpotifyCategory> getCategories() {
        return this.categories;
    }
}

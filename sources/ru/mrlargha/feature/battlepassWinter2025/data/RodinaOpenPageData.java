package ru.mrlargha.feature.battlepassWinter2025.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/RodinaOpenPageData;", "", "page", "", "filter", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getPage", "()Ljava/lang/String;", "getFilter", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lru/mrlargha/feature/battlepassWinter2025/data/RodinaOpenPageData;", "equals", "", "other", "hashCode", "toString", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RodinaOpenPageData {
    private final Integer filter;
    private final String page;

    public static RodinaOpenPageData copy$default(RodinaOpenPageData rodinaOpenPageData, String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = rodinaOpenPageData.page;
        }
        if ((i & 2) != 0) {
            num = rodinaOpenPageData.filter;
        }
        return rodinaOpenPageData.copy(str, num);
    }

    public final String component1() {
        return this.page;
    }

    public final Integer component2() {
        return this.filter;
    }

    public final RodinaOpenPageData copy(String str, Integer num) {
        return new RodinaOpenPageData(str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RodinaOpenPageData) {
            RodinaOpenPageData rodinaOpenPageData = (RodinaOpenPageData) obj;
            return Intrinsics.areEqual(this.page, rodinaOpenPageData.page) && Intrinsics.areEqual(this.filter, rodinaOpenPageData.filter);
        }
        return false;
    }

    public int hashCode() {
        String str = this.page;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.filter;
        return hashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        String str = this.page;
        return "RodinaOpenPageData(page=" + str + ", filter=" + this.filter + ")";
    }

    public RodinaOpenPageData(String str, Integer num) {
        this.page = str;
        this.filter = num;
    }

    public final String getPage() {
        return this.page;
    }

    public final Integer getFilter() {
        return this.filter;
    }
}

package ru.mrlargha.feature.battlepassWinter2025.data;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0007\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0017\u0010\u0014\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0007\u0018\u00010\u0007HÆ\u0003JJ\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0007\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u001f\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0007\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/RodinaRatingRows;", "", "filter", "", TypedValues.CycleType.S_WAVE_OFFSET, "last", "rows", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "getFilter", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOffset", "getLast", "getRows", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Lru/mrlargha/feature/battlepassWinter2025/data/RodinaRatingRows;", "equals", "", "other", "hashCode", "toString", "", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RodinaRatingRows {
    private final Integer filter;
    private final Integer last;
    private final Integer offset;
    private final List<List<Object>> rows;

    public static RodinaRatingRows copy$default(RodinaRatingRows rodinaRatingRows, Integer num, Integer num2, Integer num3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = rodinaRatingRows.filter;
        }
        if ((i & 2) != 0) {
            num2 = rodinaRatingRows.offset;
        }
        if ((i & 4) != 0) {
            num3 = rodinaRatingRows.last;
        }
        if ((i & 8) != 0) {
            list = rodinaRatingRows.rows;
        }
        return rodinaRatingRows.copy(num, num2, num3, list);
    }

    public final Integer component1() {
        return this.filter;
    }

    public final Integer component2() {
        return this.offset;
    }

    public final Integer component3() {
        return this.last;
    }

    public final List<List<Object>> component4() {
        return this.rows;
    }

    public final RodinaRatingRows copy(Integer num, Integer num2, Integer num3, List<? extends List<? extends Object>> list) {
        return new RodinaRatingRows(num, num2, num3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RodinaRatingRows) {
            RodinaRatingRows rodinaRatingRows = (RodinaRatingRows) obj;
            return Intrinsics.areEqual(this.filter, rodinaRatingRows.filter) && Intrinsics.areEqual(this.offset, rodinaRatingRows.offset) && Intrinsics.areEqual(this.last, rodinaRatingRows.last) && Intrinsics.areEqual(this.rows, rodinaRatingRows.rows);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.filter;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.offset;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.last;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<List<Object>> list = this.rows;
        return hashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.filter;
        Integer num2 = this.offset;
        Integer num3 = this.last;
        return "RodinaRatingRows(filter=" + num + ", offset=" + num2 + ", last=" + num3 + ", rows=" + this.rows + ")";
    }

    public RodinaRatingRows(Integer num, Integer num2, Integer num3, List<? extends List<? extends Object>> list) {
        this.filter = num;
        this.offset = num2;
        this.last = num3;
        this.rows = list;
    }

    public final Integer getFilter() {
        return this.filter;
    }

    public final Integer getOffset() {
        return this.offset;
    }

    public final Integer getLast() {
        return this.last;
    }

    public final List<List<Object>> getRows() {
        return this.rows;
    }
}

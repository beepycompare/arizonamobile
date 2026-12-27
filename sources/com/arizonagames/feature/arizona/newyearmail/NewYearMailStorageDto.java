package com.arizonagames.feature.arizona.newyearmail;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailStorageDto;", "", "count", "", "max", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMax", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailStorageDto;", "equals", "", "other", "hashCode", "toString", "", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearMailStorageDto {
    private final Integer count;
    private final Integer max;

    public NewYearMailStorageDto() {
        this(null, null, 3, null);
    }

    public static NewYearMailStorageDto copy$default(NewYearMailStorageDto newYearMailStorageDto, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = newYearMailStorageDto.count;
        }
        if ((i & 2) != 0) {
            num2 = newYearMailStorageDto.max;
        }
        return newYearMailStorageDto.copy(num, num2);
    }

    public final Integer component1() {
        return this.count;
    }

    public final Integer component2() {
        return this.max;
    }

    public final NewYearMailStorageDto copy(Integer num, Integer num2) {
        return new NewYearMailStorageDto(num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearMailStorageDto) {
            NewYearMailStorageDto newYearMailStorageDto = (NewYearMailStorageDto) obj;
            return Intrinsics.areEqual(this.count, newYearMailStorageDto.count) && Intrinsics.areEqual(this.max, newYearMailStorageDto.max);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.count;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.max;
        return hashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.count;
        return "NewYearMailStorageDto(count=" + num + ", max=" + this.max + ")";
    }

    public NewYearMailStorageDto(Integer num, Integer num2) {
        this.count = num;
        this.max = num2;
    }

    public NewYearMailStorageDto(Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2);
    }

    public final Integer getCount() {
        return this.count;
    }

    public final Integer getMax() {
        return this.max;
    }
}

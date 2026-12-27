package com.arizonagames.feature.arizona.newyeargifts;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionaryRefDto;", "", "key", "", "version", "", "revision", "eventID", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getKey", "()Ljava/lang/String;", "getVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRevision", "getEventID", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionaryRefDto;", "equals", "", "other", "hashCode", "toString", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsDictionaryRefDto {
    private final Integer eventID;
    private final String key;
    private final Integer revision;
    private final Integer version;

    public NewYearGiftsDictionaryRefDto() {
        this(null, null, null, null, 15, null);
    }

    public static NewYearGiftsDictionaryRefDto copy$default(NewYearGiftsDictionaryRefDto newYearGiftsDictionaryRefDto, String str, Integer num, Integer num2, Integer num3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = newYearGiftsDictionaryRefDto.key;
        }
        if ((i & 2) != 0) {
            num = newYearGiftsDictionaryRefDto.version;
        }
        if ((i & 4) != 0) {
            num2 = newYearGiftsDictionaryRefDto.revision;
        }
        if ((i & 8) != 0) {
            num3 = newYearGiftsDictionaryRefDto.eventID;
        }
        return newYearGiftsDictionaryRefDto.copy(str, num, num2, num3);
    }

    public final String component1() {
        return this.key;
    }

    public final Integer component2() {
        return this.version;
    }

    public final Integer component3() {
        return this.revision;
    }

    public final Integer component4() {
        return this.eventID;
    }

    public final NewYearGiftsDictionaryRefDto copy(String str, Integer num, Integer num2, Integer num3) {
        return new NewYearGiftsDictionaryRefDto(str, num, num2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsDictionaryRefDto) {
            NewYearGiftsDictionaryRefDto newYearGiftsDictionaryRefDto = (NewYearGiftsDictionaryRefDto) obj;
            return Intrinsics.areEqual(this.key, newYearGiftsDictionaryRefDto.key) && Intrinsics.areEqual(this.version, newYearGiftsDictionaryRefDto.version) && Intrinsics.areEqual(this.revision, newYearGiftsDictionaryRefDto.revision) && Intrinsics.areEqual(this.eventID, newYearGiftsDictionaryRefDto.eventID);
        }
        return false;
    }

    public int hashCode() {
        String str = this.key;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.version;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.revision;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.eventID;
        return hashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        String str = this.key;
        Integer num = this.version;
        Integer num2 = this.revision;
        return "NewYearGiftsDictionaryRefDto(key=" + str + ", version=" + num + ", revision=" + num2 + ", eventID=" + this.eventID + ")";
    }

    public NewYearGiftsDictionaryRefDto(String str, Integer num, Integer num2, Integer num3) {
        this.key = str;
        this.version = num;
        this.revision = num2;
        this.eventID = num3;
    }

    public NewYearGiftsDictionaryRefDto(String str, Integer num, Integer num2, Integer num3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : num3);
    }

    public final String getKey() {
        return this.key;
    }

    public final Integer getVersion() {
        return this.version;
    }

    public final Integer getRevision() {
        return this.revision;
    }

    public final Integer getEventID() {
        return this.eventID;
    }
}

package com.arizonagames.feature.arizona.newyeargifts;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0003JV\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0011\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006\""}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionaryDto;", "", "version", "", "revision", "eventID", "gifts", "", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionaryGiftDto;", "rarities", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionaryRarityDto;", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)V", "getVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRevision", "getEventID", "getGifts", "()Ljava/util/List;", "getRarities", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionaryDto;", "equals", "", "other", "hashCode", "toString", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsDictionaryDto {
    private final Integer eventID;
    private final List<NewYearGiftsDictionaryGiftDto> gifts;
    private final List<NewYearGiftsDictionaryRarityDto> rarities;
    private final Integer revision;
    private final Integer version;

    public NewYearGiftsDictionaryDto() {
        this(null, null, null, null, null, 31, null);
    }

    public static NewYearGiftsDictionaryDto copy$default(NewYearGiftsDictionaryDto newYearGiftsDictionaryDto, Integer num, Integer num2, Integer num3, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = newYearGiftsDictionaryDto.version;
        }
        if ((i & 2) != 0) {
            num2 = newYearGiftsDictionaryDto.revision;
        }
        if ((i & 4) != 0) {
            num3 = newYearGiftsDictionaryDto.eventID;
        }
        List<NewYearGiftsDictionaryGiftDto> list3 = list;
        if ((i & 8) != 0) {
            list3 = newYearGiftsDictionaryDto.gifts;
        }
        List<NewYearGiftsDictionaryRarityDto> list4 = list2;
        if ((i & 16) != 0) {
            list4 = newYearGiftsDictionaryDto.rarities;
        }
        List list5 = list4;
        Integer num4 = num3;
        return newYearGiftsDictionaryDto.copy(num, num2, num4, list3, list5);
    }

    public final Integer component1() {
        return this.version;
    }

    public final Integer component2() {
        return this.revision;
    }

    public final Integer component3() {
        return this.eventID;
    }

    public final List<NewYearGiftsDictionaryGiftDto> component4() {
        return this.gifts;
    }

    public final List<NewYearGiftsDictionaryRarityDto> component5() {
        return this.rarities;
    }

    public final NewYearGiftsDictionaryDto copy(Integer num, Integer num2, Integer num3, List<NewYearGiftsDictionaryGiftDto> list, List<NewYearGiftsDictionaryRarityDto> list2) {
        return new NewYearGiftsDictionaryDto(num, num2, num3, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsDictionaryDto) {
            NewYearGiftsDictionaryDto newYearGiftsDictionaryDto = (NewYearGiftsDictionaryDto) obj;
            return Intrinsics.areEqual(this.version, newYearGiftsDictionaryDto.version) && Intrinsics.areEqual(this.revision, newYearGiftsDictionaryDto.revision) && Intrinsics.areEqual(this.eventID, newYearGiftsDictionaryDto.eventID) && Intrinsics.areEqual(this.gifts, newYearGiftsDictionaryDto.gifts) && Intrinsics.areEqual(this.rarities, newYearGiftsDictionaryDto.rarities);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.version;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.revision;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.eventID;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<NewYearGiftsDictionaryGiftDto> list = this.gifts;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<NewYearGiftsDictionaryRarityDto> list2 = this.rarities;
        return hashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.version;
        Integer num2 = this.revision;
        Integer num3 = this.eventID;
        List<NewYearGiftsDictionaryGiftDto> list = this.gifts;
        return "NewYearGiftsDictionaryDto(version=" + num + ", revision=" + num2 + ", eventID=" + num3 + ", gifts=" + list + ", rarities=" + this.rarities + ")";
    }

    public NewYearGiftsDictionaryDto(Integer num, Integer num2, Integer num3, List<NewYearGiftsDictionaryGiftDto> list, List<NewYearGiftsDictionaryRarityDto> list2) {
        this.version = num;
        this.revision = num2;
        this.eventID = num3;
        this.gifts = list;
        this.rarities = list2;
    }

    public NewYearGiftsDictionaryDto(Integer num, Integer num2, Integer num3, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : list2);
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

    public final List<NewYearGiftsDictionaryGiftDto> getGifts() {
        return this.gifts;
    }

    public final List<NewYearGiftsDictionaryRarityDto> getRarities() {
        return this.rarities;
    }
}

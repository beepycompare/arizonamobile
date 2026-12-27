package com.arizonagames.feature.arizona.newyeargifts;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsSlotDto;", "", "slot", "", "rarity", "claimed", "", "reward", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsRewardDto;", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsRewardDto;)V", "getSlot", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRarity", "getClaimed", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getReward", "()Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsRewardDto;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsRewardDto;)Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsSlotDto;", "equals", "other", "hashCode", "toString", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsSlotDto {
    private final Boolean claimed;
    private final Integer rarity;
    private final NewYearGiftsRewardDto reward;
    private final Integer slot;

    public NewYearGiftsSlotDto() {
        this(null, null, null, null, 15, null);
    }

    public static NewYearGiftsSlotDto copy$default(NewYearGiftsSlotDto newYearGiftsSlotDto, Integer num, Integer num2, Boolean bool, NewYearGiftsRewardDto newYearGiftsRewardDto, int i, Object obj) {
        if ((i & 1) != 0) {
            num = newYearGiftsSlotDto.slot;
        }
        if ((i & 2) != 0) {
            num2 = newYearGiftsSlotDto.rarity;
        }
        if ((i & 4) != 0) {
            bool = newYearGiftsSlotDto.claimed;
        }
        if ((i & 8) != 0) {
            newYearGiftsRewardDto = newYearGiftsSlotDto.reward;
        }
        return newYearGiftsSlotDto.copy(num, num2, bool, newYearGiftsRewardDto);
    }

    public final Integer component1() {
        return this.slot;
    }

    public final Integer component2() {
        return this.rarity;
    }

    public final Boolean component3() {
        return this.claimed;
    }

    public final NewYearGiftsRewardDto component4() {
        return this.reward;
    }

    public final NewYearGiftsSlotDto copy(Integer num, Integer num2, Boolean bool, NewYearGiftsRewardDto newYearGiftsRewardDto) {
        return new NewYearGiftsSlotDto(num, num2, bool, newYearGiftsRewardDto);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsSlotDto) {
            NewYearGiftsSlotDto newYearGiftsSlotDto = (NewYearGiftsSlotDto) obj;
            return Intrinsics.areEqual(this.slot, newYearGiftsSlotDto.slot) && Intrinsics.areEqual(this.rarity, newYearGiftsSlotDto.rarity) && Intrinsics.areEqual(this.claimed, newYearGiftsSlotDto.claimed) && Intrinsics.areEqual(this.reward, newYearGiftsSlotDto.reward);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.slot;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.rarity;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.claimed;
        int hashCode3 = (hashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        NewYearGiftsRewardDto newYearGiftsRewardDto = this.reward;
        return hashCode3 + (newYearGiftsRewardDto != null ? newYearGiftsRewardDto.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.slot;
        Integer num2 = this.rarity;
        Boolean bool = this.claimed;
        return "NewYearGiftsSlotDto(slot=" + num + ", rarity=" + num2 + ", claimed=" + bool + ", reward=" + this.reward + ")";
    }

    public NewYearGiftsSlotDto(Integer num, Integer num2, Boolean bool, NewYearGiftsRewardDto newYearGiftsRewardDto) {
        this.slot = num;
        this.rarity = num2;
        this.claimed = bool;
        this.reward = newYearGiftsRewardDto;
    }

    public NewYearGiftsSlotDto(Integer num, Integer num2, Boolean bool, NewYearGiftsRewardDto newYearGiftsRewardDto, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : newYearGiftsRewardDto);
    }

    public final Integer getSlot() {
        return this.slot;
    }

    public final Integer getRarity() {
        return this.rarity;
    }

    public final Boolean getClaimed() {
        return this.claimed;
    }

    public final NewYearGiftsRewardDto getReward() {
        return this.reward;
    }
}

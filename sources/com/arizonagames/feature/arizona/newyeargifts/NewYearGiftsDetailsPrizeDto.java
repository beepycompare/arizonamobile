package com.arizonagames.feature.arizona.newyeargifts;

import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0006HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDetailsPrizeDto;", "", FishingGameProtocol.CATCH_TYPE_ITEM, "", "rarity", FirebaseAnalytics.Param.QUANTITY, "", "drops", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getItem", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRarity", "getQuantity", "()Ljava/lang/String;", "getDrops", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDetailsPrizeDto;", "equals", "", "other", "hashCode", "toString", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsDetailsPrizeDto {
    private final String drops;
    private final Integer item;
    private final String quantity;
    private final Integer rarity;

    public NewYearGiftsDetailsPrizeDto() {
        this(null, null, null, null, 15, null);
    }

    public static NewYearGiftsDetailsPrizeDto copy$default(NewYearGiftsDetailsPrizeDto newYearGiftsDetailsPrizeDto, Integer num, Integer num2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = newYearGiftsDetailsPrizeDto.item;
        }
        if ((i & 2) != 0) {
            num2 = newYearGiftsDetailsPrizeDto.rarity;
        }
        if ((i & 4) != 0) {
            str = newYearGiftsDetailsPrizeDto.quantity;
        }
        if ((i & 8) != 0) {
            str2 = newYearGiftsDetailsPrizeDto.drops;
        }
        return newYearGiftsDetailsPrizeDto.copy(num, num2, str, str2);
    }

    public final Integer component1() {
        return this.item;
    }

    public final Integer component2() {
        return this.rarity;
    }

    public final String component3() {
        return this.quantity;
    }

    public final String component4() {
        return this.drops;
    }

    public final NewYearGiftsDetailsPrizeDto copy(Integer num, Integer num2, String str, String str2) {
        return new NewYearGiftsDetailsPrizeDto(num, num2, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsDetailsPrizeDto) {
            NewYearGiftsDetailsPrizeDto newYearGiftsDetailsPrizeDto = (NewYearGiftsDetailsPrizeDto) obj;
            return Intrinsics.areEqual(this.item, newYearGiftsDetailsPrizeDto.item) && Intrinsics.areEqual(this.rarity, newYearGiftsDetailsPrizeDto.rarity) && Intrinsics.areEqual(this.quantity, newYearGiftsDetailsPrizeDto.quantity) && Intrinsics.areEqual(this.drops, newYearGiftsDetailsPrizeDto.drops);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.item;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.rarity;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.quantity;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.drops;
        return hashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.item;
        Integer num2 = this.rarity;
        String str = this.quantity;
        return "NewYearGiftsDetailsPrizeDto(item=" + num + ", rarity=" + num2 + ", quantity=" + str + ", drops=" + this.drops + ")";
    }

    public NewYearGiftsDetailsPrizeDto(Integer num, Integer num2, String str, String str2) {
        this.item = num;
        this.rarity = num2;
        this.quantity = str;
        this.drops = str2;
    }

    public NewYearGiftsDetailsPrizeDto(Integer num, Integer num2, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2);
    }

    public final Integer getItem() {
        return this.item;
    }

    public final Integer getRarity() {
        return this.rarity;
    }

    public final String getQuantity() {
        return this.quantity;
    }

    public final String getDrops() {
        return this.drops;
    }
}

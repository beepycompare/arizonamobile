package ru.mrlargha.feature.battlepassWinter2025.data;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B£\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00100\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u0006\u00108\u001a\u000209J\u0006\u0010:\u001a\u000209J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u000bHÆ\u0003J\t\u0010C\u001a\u00020\u000bHÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\u0015\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00100\u0010HÆ\u0003J\u0010\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00101J\u0010\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00101J\u0010\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00101J\u0010\u0010J\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u00106JÂ\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00100\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010LJ\u0014\u0010M\u001a\u0002092\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010O\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010P\u001a\u00020QHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0018\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0018\"\u0004\b\u001f\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0018\"\u0004\b!\u0010\u001bR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001bR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0018\"\u0004\b%\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0018\"\u0004\b*\u0010\u001bR%\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b,\u0012\b\b-\u0012\u0004\b\b(\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0018R\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00100\u0010¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00102\u001a\u0004\b3\u00101R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00102\u001a\u0004\b4\u00101R)\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004\u0092\u0002\f\b,\u0012\b\b-\u0012\u0004\b\b(\u0014¢\u0006\n\n\u0002\u00107\u001a\u0004\b5\u00106¨\u0006R"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/MainBattlePassInfo;", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", FirebaseAnalytics.Param.LEVEL, "exp", "maxExp", ArizonaBattlePassContract.PAGE_PREMIUM, "passCoins", "azCoins", "timestampTaskTime", "", "timestampMissionTime", "passCoinCurseAzCoins", "completed", "availableToReceive", "", "totalLevel", "passDiscount", "premiumBought", "endSeason", "<init>", "(IIIIIIIJJIILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;)V", "getType", "()I", "getLevel", "setLevel", "(I)V", "getExp", "setExp", "getMaxExp", "setMaxExp", "getPremium", "setPremium", "getPassCoins", "setPassCoins", "getAzCoins", "setAzCoins", "getTimestampTaskTime", "()J", "getTimestampMissionTime", "getPassCoinCurseAzCoins", "setPassCoinCurseAzCoins", "getCompleted", "Lcom/google/gson/annotations/SerializedName;", "value", "getAvailableToReceive", "()Ljava/util/List;", "getTotalLevel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPassDiscount", "getPremiumBought", "getEndSeason", "()Ljava/lang/Long;", "Ljava/lang/Long;", "isPremium", "", "isNewcomer", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(IIIIIIIJJIILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;)Lru/mrlargha/feature/battlepassWinter2025/data/MainBattlePassInfo;", "equals", "other", "hashCode", "toString", "", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MainBattlePassInfo {
    private final List<List<Integer>> availableToReceive;
    private int azCoins;
    @SerializedName("completed")
    private final int completed;
    @SerializedName("endSeason")
    private final Long endSeason;
    private int exp;
    private int level;
    private int maxExp;
    private int passCoinCurseAzCoins;
    private int passCoins;
    private final Integer passDiscount;
    private int premium;
    private final Integer premiumBought;
    private final long timestampMissionTime;
    private final long timestampTaskTime;
    private final Integer totalLevel;
    private final int type;

    public static MainBattlePassInfo copy$default(MainBattlePassInfo mainBattlePassInfo, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, long j2, int i8, int i9, List list, Integer num, Integer num2, Integer num3, Long l, int i10, Object obj) {
        int i11 = (i10 & 1) != 0 ? mainBattlePassInfo.type : i;
        return mainBattlePassInfo.copy(i11, (i10 & 2) != 0 ? mainBattlePassInfo.level : i2, (i10 & 4) != 0 ? mainBattlePassInfo.exp : i3, (i10 & 8) != 0 ? mainBattlePassInfo.maxExp : i4, (i10 & 16) != 0 ? mainBattlePassInfo.premium : i5, (i10 & 32) != 0 ? mainBattlePassInfo.passCoins : i6, (i10 & 64) != 0 ? mainBattlePassInfo.azCoins : i7, (i10 & 128) != 0 ? mainBattlePassInfo.timestampTaskTime : j, (i10 & 256) != 0 ? mainBattlePassInfo.timestampMissionTime : j2, (i10 & 512) != 0 ? mainBattlePassInfo.passCoinCurseAzCoins : i8, (i10 & 1024) != 0 ? mainBattlePassInfo.completed : i9, (i10 & 2048) != 0 ? mainBattlePassInfo.availableToReceive : list, (i10 & 4096) != 0 ? mainBattlePassInfo.totalLevel : num, (i10 & 8192) != 0 ? mainBattlePassInfo.passDiscount : num2, (i10 & 16384) != 0 ? mainBattlePassInfo.premiumBought : num3, (i10 & 32768) != 0 ? mainBattlePassInfo.endSeason : l);
    }

    public final int component1() {
        return this.type;
    }

    public final int component10() {
        return this.passCoinCurseAzCoins;
    }

    public final int component11() {
        return this.completed;
    }

    public final List<List<Integer>> component12() {
        return this.availableToReceive;
    }

    public final Integer component13() {
        return this.totalLevel;
    }

    public final Integer component14() {
        return this.passDiscount;
    }

    public final Integer component15() {
        return this.premiumBought;
    }

    public final Long component16() {
        return this.endSeason;
    }

    public final int component2() {
        return this.level;
    }

    public final int component3() {
        return this.exp;
    }

    public final int component4() {
        return this.maxExp;
    }

    public final int component5() {
        return this.premium;
    }

    public final int component6() {
        return this.passCoins;
    }

    public final int component7() {
        return this.azCoins;
    }

    public final long component8() {
        return this.timestampTaskTime;
    }

    public final long component9() {
        return this.timestampMissionTime;
    }

    public final MainBattlePassInfo copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, long j2, int i8, int i9, List<? extends List<Integer>> availableToReceive, Integer num, Integer num2, Integer num3, Long l) {
        Intrinsics.checkNotNullParameter(availableToReceive, "availableToReceive");
        return new MainBattlePassInfo(i, i2, i3, i4, i5, i6, i7, j, j2, i8, i9, availableToReceive, num, num2, num3, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MainBattlePassInfo) {
            MainBattlePassInfo mainBattlePassInfo = (MainBattlePassInfo) obj;
            return this.type == mainBattlePassInfo.type && this.level == mainBattlePassInfo.level && this.exp == mainBattlePassInfo.exp && this.maxExp == mainBattlePassInfo.maxExp && this.premium == mainBattlePassInfo.premium && this.passCoins == mainBattlePassInfo.passCoins && this.azCoins == mainBattlePassInfo.azCoins && this.timestampTaskTime == mainBattlePassInfo.timestampTaskTime && this.timestampMissionTime == mainBattlePassInfo.timestampMissionTime && this.passCoinCurseAzCoins == mainBattlePassInfo.passCoinCurseAzCoins && this.completed == mainBattlePassInfo.completed && Intrinsics.areEqual(this.availableToReceive, mainBattlePassInfo.availableToReceive) && Intrinsics.areEqual(this.totalLevel, mainBattlePassInfo.totalLevel) && Intrinsics.areEqual(this.passDiscount, mainBattlePassInfo.passDiscount) && Intrinsics.areEqual(this.premiumBought, mainBattlePassInfo.premiumBought) && Intrinsics.areEqual(this.endSeason, mainBattlePassInfo.endSeason);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((((((Integer.hashCode(this.type) * 31) + Integer.hashCode(this.level)) * 31) + Integer.hashCode(this.exp)) * 31) + Integer.hashCode(this.maxExp)) * 31) + Integer.hashCode(this.premium)) * 31) + Integer.hashCode(this.passCoins)) * 31) + Integer.hashCode(this.azCoins)) * 31) + Long.hashCode(this.timestampTaskTime)) * 31) + Long.hashCode(this.timestampMissionTime)) * 31) + Integer.hashCode(this.passCoinCurseAzCoins)) * 31) + Integer.hashCode(this.completed)) * 31) + this.availableToReceive.hashCode()) * 31;
        Integer num = this.totalLevel;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.passDiscount;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.premiumBought;
        int hashCode4 = (hashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l = this.endSeason;
        return hashCode4 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        int i = this.type;
        int i2 = this.level;
        int i3 = this.exp;
        int i4 = this.maxExp;
        int i5 = this.premium;
        int i6 = this.passCoins;
        int i7 = this.azCoins;
        long j = this.timestampTaskTime;
        long j2 = this.timestampMissionTime;
        int i8 = this.passCoinCurseAzCoins;
        int i9 = this.completed;
        List<List<Integer>> list = this.availableToReceive;
        Integer num = this.totalLevel;
        Integer num2 = this.passDiscount;
        Integer num3 = this.premiumBought;
        return "MainBattlePassInfo(type=" + i + ", level=" + i2 + ", exp=" + i3 + ", maxExp=" + i4 + ", premium=" + i5 + ", passCoins=" + i6 + ", azCoins=" + i7 + ", timestampTaskTime=" + j + ", timestampMissionTime=" + j2 + ", passCoinCurseAzCoins=" + i8 + ", completed=" + i9 + ", availableToReceive=" + list + ", totalLevel=" + num + ", passDiscount=" + num2 + ", premiumBought=" + num3 + ", endSeason=" + this.endSeason + ")";
    }

    public MainBattlePassInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, long j2, int i8, int i9, List<? extends List<Integer>> availableToReceive, Integer num, Integer num2, Integer num3, Long l) {
        Intrinsics.checkNotNullParameter(availableToReceive, "availableToReceive");
        this.type = i;
        this.level = i2;
        this.exp = i3;
        this.maxExp = i4;
        this.premium = i5;
        this.passCoins = i6;
        this.azCoins = i7;
        this.timestampTaskTime = j;
        this.timestampMissionTime = j2;
        this.passCoinCurseAzCoins = i8;
        this.completed = i9;
        this.availableToReceive = availableToReceive;
        this.totalLevel = num;
        this.passDiscount = num2;
        this.premiumBought = num3;
        this.endSeason = l;
    }

    public MainBattlePassInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, long j2, int i8, int i9, List list, Integer num, Integer num2, Integer num3, Long l, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, i5, i6, i7, j, j2, i8, i9, list, (i10 & 4096) != 0 ? null : num, (i10 & 8192) != 0 ? null : num2, (i10 & 16384) != 0 ? null : num3, (i10 & 32768) != 0 ? null : l);
    }

    public final int getType() {
        return this.type;
    }

    public final int getLevel() {
        return this.level;
    }

    public final void setLevel(int i) {
        this.level = i;
    }

    public final int getExp() {
        return this.exp;
    }

    public final void setExp(int i) {
        this.exp = i;
    }

    public final int getMaxExp() {
        return this.maxExp;
    }

    public final void setMaxExp(int i) {
        this.maxExp = i;
    }

    public final int getPremium() {
        return this.premium;
    }

    public final void setPremium(int i) {
        this.premium = i;
    }

    public final int getPassCoins() {
        return this.passCoins;
    }

    public final void setPassCoins(int i) {
        this.passCoins = i;
    }

    public final int getAzCoins() {
        return this.azCoins;
    }

    public final void setAzCoins(int i) {
        this.azCoins = i;
    }

    public final long getTimestampTaskTime() {
        return this.timestampTaskTime;
    }

    public final long getTimestampMissionTime() {
        return this.timestampMissionTime;
    }

    public final int getPassCoinCurseAzCoins() {
        return this.passCoinCurseAzCoins;
    }

    public final void setPassCoinCurseAzCoins(int i) {
        this.passCoinCurseAzCoins = i;
    }

    public final int getCompleted() {
        return this.completed;
    }

    public final List<List<Integer>> getAvailableToReceive() {
        return this.availableToReceive;
    }

    public final Integer getTotalLevel() {
        return this.totalLevel;
    }

    public final Integer getPassDiscount() {
        return this.passDiscount;
    }

    public final Integer getPremiumBought() {
        return this.premiumBought;
    }

    public final Long getEndSeason() {
        return this.endSeason;
    }

    public final boolean isPremium() {
        return this.premium > 0;
    }

    public final boolean isNewcomer() {
        return this.type == 0;
    }
}

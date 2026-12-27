package ru.mrlargha.feature.battlepassWinter2025.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0080\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JS\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0014\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingEntry;", "", "place", "", "nickname", "", "server", "openedLevels", "hasPremium", "", "isOwn", "prizeStatus", "Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingPrizeStatus;", "<init>", "(ILjava/lang/String;Ljava/lang/String;IZZLru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingPrizeStatus;)V", "getPlace", "()I", "getNickname", "()Ljava/lang/String;", "getServer", "getOpenedLevels", "getHasPremium", "()Z", "getPrizeStatus", "()Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingPrizeStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BattlePassRatingEntry {
    private final boolean hasPremium;
    private final boolean isOwn;
    private final String nickname;
    private final int openedLevels;
    private final int place;
    private final BattlePassRatingPrizeStatus prizeStatus;
    private final String server;

    public static BattlePassRatingEntry copy$default(BattlePassRatingEntry battlePassRatingEntry, int i, String str, String str2, int i2, boolean z, boolean z2, BattlePassRatingPrizeStatus battlePassRatingPrizeStatus, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = battlePassRatingEntry.place;
        }
        if ((i3 & 2) != 0) {
            str = battlePassRatingEntry.nickname;
        }
        if ((i3 & 4) != 0) {
            str2 = battlePassRatingEntry.server;
        }
        if ((i3 & 8) != 0) {
            i2 = battlePassRatingEntry.openedLevels;
        }
        if ((i3 & 16) != 0) {
            z = battlePassRatingEntry.hasPremium;
        }
        if ((i3 & 32) != 0) {
            z2 = battlePassRatingEntry.isOwn;
        }
        if ((i3 & 64) != 0) {
            battlePassRatingPrizeStatus = battlePassRatingEntry.prizeStatus;
        }
        boolean z3 = z2;
        BattlePassRatingPrizeStatus battlePassRatingPrizeStatus2 = battlePassRatingPrizeStatus;
        boolean z4 = z;
        String str3 = str2;
        return battlePassRatingEntry.copy(i, str, str3, i2, z4, z3, battlePassRatingPrizeStatus2);
    }

    public final int component1() {
        return this.place;
    }

    public final String component2() {
        return this.nickname;
    }

    public final String component3() {
        return this.server;
    }

    public final int component4() {
        return this.openedLevels;
    }

    public final boolean component5() {
        return this.hasPremium;
    }

    public final boolean component6() {
        return this.isOwn;
    }

    public final BattlePassRatingPrizeStatus component7() {
        return this.prizeStatus;
    }

    public final BattlePassRatingEntry copy(int i, String nickname, String str, int i2, boolean z, boolean z2, BattlePassRatingPrizeStatus battlePassRatingPrizeStatus) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        return new BattlePassRatingEntry(i, nickname, str, i2, z, z2, battlePassRatingPrizeStatus);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BattlePassRatingEntry) {
            BattlePassRatingEntry battlePassRatingEntry = (BattlePassRatingEntry) obj;
            return this.place == battlePassRatingEntry.place && Intrinsics.areEqual(this.nickname, battlePassRatingEntry.nickname) && Intrinsics.areEqual(this.server, battlePassRatingEntry.server) && this.openedLevels == battlePassRatingEntry.openedLevels && this.hasPremium == battlePassRatingEntry.hasPremium && this.isOwn == battlePassRatingEntry.isOwn && this.prizeStatus == battlePassRatingEntry.prizeStatus;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.place) * 31) + this.nickname.hashCode()) * 31;
        String str = this.server;
        int hashCode2 = (((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.openedLevels)) * 31) + Boolean.hashCode(this.hasPremium)) * 31) + Boolean.hashCode(this.isOwn)) * 31;
        BattlePassRatingPrizeStatus battlePassRatingPrizeStatus = this.prizeStatus;
        return hashCode2 + (battlePassRatingPrizeStatus != null ? battlePassRatingPrizeStatus.hashCode() : 0);
    }

    public String toString() {
        int i = this.place;
        String str = this.nickname;
        String str2 = this.server;
        int i2 = this.openedLevels;
        boolean z = this.hasPremium;
        boolean z2 = this.isOwn;
        return "BattlePassRatingEntry(place=" + i + ", nickname=" + str + ", server=" + str2 + ", openedLevels=" + i2 + ", hasPremium=" + z + ", isOwn=" + z2 + ", prizeStatus=" + this.prizeStatus + ")";
    }

    public BattlePassRatingEntry(int i, String nickname, String str, int i2, boolean z, boolean z2, BattlePassRatingPrizeStatus battlePassRatingPrizeStatus) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        this.place = i;
        this.nickname = nickname;
        this.server = str;
        this.openedLevels = i2;
        this.hasPremium = z;
        this.isOwn = z2;
        this.prizeStatus = battlePassRatingPrizeStatus;
    }

    public BattlePassRatingEntry(int i, String str, String str2, int i2, boolean z, boolean z2, BattlePassRatingPrizeStatus battlePassRatingPrizeStatus, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, i2, z, (i3 & 32) != 0 ? false : z2, (i3 & 64) != 0 ? null : battlePassRatingPrizeStatus);
    }

    public final int getPlace() {
        return this.place;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getServer() {
        return this.server;
    }

    public final int getOpenedLevels() {
        return this.openedLevels;
    }

    public final boolean getHasPremium() {
        return this.hasPremium;
    }

    public final boolean isOwn() {
        return this.isOwn;
    }

    public final BattlePassRatingPrizeStatus getPrizeStatus() {
        return this.prizeStatus;
    }
}

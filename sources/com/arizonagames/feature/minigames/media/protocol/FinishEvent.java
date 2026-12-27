package com.arizonagames.feature.minigames.media.protocol;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0080\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003JV\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\"J\u0014\u0010#\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u000bHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/arizonagames/feature/minigames/media/protocol/FinishEvent;", "", "won", "", "playerPairs", "", "reward", "", "factionReward", "ratingReward", "winner", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;)V", "getWon", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPlayerPairs", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getReward", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFactionReward", "getRatingReward", "getWinner", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;)Lcom/arizonagames/feature/minigames/media/protocol/FinishEvent;", "equals", "other", "hashCode", "toString", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FinishEvent {
    private final Long factionReward;
    private final Integer playerPairs;
    private final Integer ratingReward;
    private final Long reward;
    private final String winner;
    private final Boolean won;

    public FinishEvent() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static FinishEvent copy$default(FinishEvent finishEvent, Boolean bool, Integer num, Long l, Long l2, Integer num2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = finishEvent.won;
        }
        if ((i & 2) != 0) {
            num = finishEvent.playerPairs;
        }
        if ((i & 4) != 0) {
            l = finishEvent.reward;
        }
        if ((i & 8) != 0) {
            l2 = finishEvent.factionReward;
        }
        if ((i & 16) != 0) {
            num2 = finishEvent.ratingReward;
        }
        if ((i & 32) != 0) {
            str = finishEvent.winner;
        }
        Integer num3 = num2;
        String str2 = str;
        return finishEvent.copy(bool, num, l, l2, num3, str2);
    }

    public final Boolean component1() {
        return this.won;
    }

    public final Integer component2() {
        return this.playerPairs;
    }

    public final Long component3() {
        return this.reward;
    }

    public final Long component4() {
        return this.factionReward;
    }

    public final Integer component5() {
        return this.ratingReward;
    }

    public final String component6() {
        return this.winner;
    }

    public final FinishEvent copy(Boolean bool, Integer num, Long l, Long l2, Integer num2, String str) {
        return new FinishEvent(bool, num, l, l2, num2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FinishEvent) {
            FinishEvent finishEvent = (FinishEvent) obj;
            return Intrinsics.areEqual(this.won, finishEvent.won) && Intrinsics.areEqual(this.playerPairs, finishEvent.playerPairs) && Intrinsics.areEqual(this.reward, finishEvent.reward) && Intrinsics.areEqual(this.factionReward, finishEvent.factionReward) && Intrinsics.areEqual(this.ratingReward, finishEvent.ratingReward) && Intrinsics.areEqual(this.winner, finishEvent.winner);
        }
        return false;
    }

    public int hashCode() {
        Boolean bool = this.won;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.playerPairs;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.reward;
        int hashCode3 = (hashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.factionReward;
        int hashCode4 = (hashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num2 = this.ratingReward;
        int hashCode5 = (hashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.winner;
        return hashCode5 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        Boolean bool = this.won;
        Integer num = this.playerPairs;
        Long l = this.reward;
        Long l2 = this.factionReward;
        Integer num2 = this.ratingReward;
        return "FinishEvent(won=" + bool + ", playerPairs=" + num + ", reward=" + l + ", factionReward=" + l2 + ", ratingReward=" + num2 + ", winner=" + this.winner + ")";
    }

    public FinishEvent(Boolean bool, Integer num, Long l, Long l2, Integer num2, String str) {
        this.won = bool;
        this.playerPairs = num;
        this.reward = l;
        this.factionReward = l2;
        this.ratingReward = num2;
        this.winner = str;
    }

    public FinishEvent(Boolean bool, Integer num, Long l, Long l2, Integer num2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : l2, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : str);
    }

    public final Boolean getWon() {
        return this.won;
    }

    public final Integer getPlayerPairs() {
        return this.playerPairs;
    }

    public final Long getReward() {
        return this.reward;
    }

    public final Long getFactionReward() {
        return this.factionReward;
    }

    public final Integer getRatingReward() {
        return this.ratingReward;
    }

    public final String getWinner() {
        return this.winner;
    }
}

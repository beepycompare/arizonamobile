package com.arizonagames.feature.minigames.cupgame;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0017\u0010 \u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t\u0018\u00010\tHÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010Jz\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010%J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0016\u0010\u0013R\u001f\u0010\b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0019\u0010\u0010R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u001a\u0010\u0010R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u001b\u0010\u0010¨\u0006,"}, d2 = {"Lcom/arizonagames/feature/minigames/cupgame/CupRoundDto;", "", "gameId", "", "round", "", "rounds", "position", "swaps", "", "showMs", "shuffleMs", "chooseMs", "<init>", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getGameId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRound", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRounds", "getPosition", "getSwaps", "()Ljava/util/List;", "getShowMs", "getShuffleMs", "getChooseMs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/arizonagames/feature/minigames/cupgame/CupRoundDto;", "equals", "", "other", "hashCode", "toString", "", "cup-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CupRoundDto {
    private final Long chooseMs;
    private final Long gameId;
    private final Integer position;
    private final Integer round;
    private final Integer rounds;
    private final Long showMs;
    private final Long shuffleMs;
    private final List<List<Integer>> swaps;

    public CupRoundDto() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static CupRoundDto copy$default(CupRoundDto cupRoundDto, Long l, Integer num, Integer num2, Integer num3, List list, Long l2, Long l3, Long l4, int i, Object obj) {
        if ((i & 1) != 0) {
            l = cupRoundDto.gameId;
        }
        if ((i & 2) != 0) {
            num = cupRoundDto.round;
        }
        if ((i & 4) != 0) {
            num2 = cupRoundDto.rounds;
        }
        if ((i & 8) != 0) {
            num3 = cupRoundDto.position;
        }
        List<List<Integer>> list2 = list;
        if ((i & 16) != 0) {
            list2 = cupRoundDto.swaps;
        }
        if ((i & 32) != 0) {
            l2 = cupRoundDto.showMs;
        }
        if ((i & 64) != 0) {
            l3 = cupRoundDto.shuffleMs;
        }
        if ((i & 128) != 0) {
            l4 = cupRoundDto.chooseMs;
        }
        Long l5 = l3;
        Long l6 = l4;
        List list3 = list2;
        Long l7 = l2;
        return cupRoundDto.copy(l, num, num2, num3, list3, l7, l5, l6);
    }

    public final Long component1() {
        return this.gameId;
    }

    public final Integer component2() {
        return this.round;
    }

    public final Integer component3() {
        return this.rounds;
    }

    public final Integer component4() {
        return this.position;
    }

    public final List<List<Integer>> component5() {
        return this.swaps;
    }

    public final Long component6() {
        return this.showMs;
    }

    public final Long component7() {
        return this.shuffleMs;
    }

    public final Long component8() {
        return this.chooseMs;
    }

    public final CupRoundDto copy(Long l, Integer num, Integer num2, Integer num3, List<? extends List<Integer>> list, Long l2, Long l3, Long l4) {
        return new CupRoundDto(l, num, num2, num3, list, l2, l3, l4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CupRoundDto) {
            CupRoundDto cupRoundDto = (CupRoundDto) obj;
            return Intrinsics.areEqual(this.gameId, cupRoundDto.gameId) && Intrinsics.areEqual(this.round, cupRoundDto.round) && Intrinsics.areEqual(this.rounds, cupRoundDto.rounds) && Intrinsics.areEqual(this.position, cupRoundDto.position) && Intrinsics.areEqual(this.swaps, cupRoundDto.swaps) && Intrinsics.areEqual(this.showMs, cupRoundDto.showMs) && Intrinsics.areEqual(this.shuffleMs, cupRoundDto.shuffleMs) && Intrinsics.areEqual(this.chooseMs, cupRoundDto.chooseMs);
        }
        return false;
    }

    public int hashCode() {
        Long l = this.gameId;
        int hashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.round;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.rounds;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.position;
        int hashCode4 = (hashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<List<Integer>> list = this.swaps;
        int hashCode5 = (hashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Long l2 = this.showMs;
        int hashCode6 = (hashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.shuffleMs;
        int hashCode7 = (hashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.chooseMs;
        return hashCode7 + (l4 != null ? l4.hashCode() : 0);
    }

    public String toString() {
        Long l = this.gameId;
        Integer num = this.round;
        Integer num2 = this.rounds;
        Integer num3 = this.position;
        List<List<Integer>> list = this.swaps;
        Long l2 = this.showMs;
        Long l3 = this.shuffleMs;
        return "CupRoundDto(gameId=" + l + ", round=" + num + ", rounds=" + num2 + ", position=" + num3 + ", swaps=" + list + ", showMs=" + l2 + ", shuffleMs=" + l3 + ", chooseMs=" + this.chooseMs + ")";
    }

    public CupRoundDto(Long l, Integer num, Integer num2, Integer num3, List<? extends List<Integer>> list, Long l2, Long l3, Long l4) {
        this.gameId = l;
        this.round = num;
        this.rounds = num2;
        this.position = num3;
        this.swaps = list;
        this.showMs = l2;
        this.shuffleMs = l3;
        this.chooseMs = l4;
    }

    public CupRoundDto(Long l, Integer num, Integer num2, Integer num3, List list, Long l2, Long l3, Long l4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : num3, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : l2, (i & 64) != 0 ? null : l3, (i & 128) != 0 ? null : l4);
    }

    public final Long getGameId() {
        return this.gameId;
    }

    public final Integer getRound() {
        return this.round;
    }

    public final Integer getRounds() {
        return this.rounds;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final List<List<Integer>> getSwaps() {
        return this.swaps;
    }

    public final Long getShowMs() {
        return this.showMs;
    }

    public final Long getShuffleMs() {
        return this.shuffleMs;
    }

    public final Long getChooseMs() {
        return this.chooseMs;
    }
}

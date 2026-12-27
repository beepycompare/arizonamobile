package com.arizonagames.feature.minigames.cupgame.model;

import com.arizonagames.feature.minigames.cupgame.CupRoundDto;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import ru.mrlargha.commonui.elements.donate.presentation.pages.DonateAuctionPage;
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u0000 02\u00020\u0001:\u00010BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J_\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\u001b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0011R\u0011\u0010\u001d\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0013¨\u00061"}, d2 = {"Lcom/arizonagames/feature/minigames/cupgame/model/CupRound;", "", "gameId", "", "round", "", "rounds", "startPosition", "swaps", "", "Lcom/arizonagames/feature/minigames/cupgame/model/CupSwap;", "showMs", "shuffleMs", "chooseMs", "<init>", "(JIIILjava/util/List;JJJ)V", "getGameId", "()J", "getRound", "()I", "getRounds", "getStartPosition", "getSwaps", "()Ljava/util/List;", "getShowMs", "getShuffleMs", "getChooseMs", "swapMs", "getSwapMs", "finalPosition", "getFinalPosition", "positionAfter", "count", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "cup-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CupRound {
    public static final Companion Companion = new Companion(null);
    public static final long DEFAULT_CHOOSE_MS = 10000;
    public static final int DEFAULT_ROUNDS = 3;
    public static final int POSITIONS = 3;
    private final long chooseMs;
    private final long gameId;
    private final int round;
    private final int rounds;
    private final long showMs;
    private final long shuffleMs;
    private final int startPosition;
    private final List<CupSwap> swaps;

    public final long component1() {
        return this.gameId;
    }

    public final int component2() {
        return this.round;
    }

    public final int component3() {
        return this.rounds;
    }

    public final int component4() {
        return this.startPosition;
    }

    public final List<CupSwap> component5() {
        return this.swaps;
    }

    public final long component6() {
        return this.showMs;
    }

    public final long component7() {
        return this.shuffleMs;
    }

    public final long component8() {
        return this.chooseMs;
    }

    public final CupRound copy(long j, int i, int i2, int i3, List<CupSwap> swaps, long j2, long j3, long j4) {
        Intrinsics.checkNotNullParameter(swaps, "swaps");
        return new CupRound(j, i, i2, i3, swaps, j2, j3, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CupRound) {
            CupRound cupRound = (CupRound) obj;
            return this.gameId == cupRound.gameId && this.round == cupRound.round && this.rounds == cupRound.rounds && this.startPosition == cupRound.startPosition && Intrinsics.areEqual(this.swaps, cupRound.swaps) && this.showMs == cupRound.showMs && this.shuffleMs == cupRound.shuffleMs && this.chooseMs == cupRound.chooseMs;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((Long.hashCode(this.gameId) * 31) + Integer.hashCode(this.round)) * 31) + Integer.hashCode(this.rounds)) * 31) + Integer.hashCode(this.startPosition)) * 31) + this.swaps.hashCode()) * 31) + Long.hashCode(this.showMs)) * 31) + Long.hashCode(this.shuffleMs)) * 31) + Long.hashCode(this.chooseMs);
    }

    public String toString() {
        long j = this.gameId;
        int i = this.round;
        int i2 = this.rounds;
        int i3 = this.startPosition;
        List<CupSwap> list = this.swaps;
        long j2 = this.showMs;
        long j3 = this.shuffleMs;
        return "CupRound(gameId=" + j + ", round=" + i + ", rounds=" + i2 + ", startPosition=" + i3 + ", swaps=" + list + ", showMs=" + j2 + ", shuffleMs=" + j3 + ", chooseMs=" + this.chooseMs + ")";
    }

    public CupRound(long j, int i, int i2, int i3, List<CupSwap> swaps, long j2, long j3, long j4) {
        Intrinsics.checkNotNullParameter(swaps, "swaps");
        this.gameId = j;
        this.round = i;
        this.rounds = i2;
        this.startPosition = i3;
        this.swaps = swaps;
        this.showMs = j2;
        this.shuffleMs = j3;
        this.chooseMs = j4;
    }

    public final long getGameId() {
        return this.gameId;
    }

    public final int getRound() {
        return this.round;
    }

    public final int getRounds() {
        return this.rounds;
    }

    public final int getStartPosition() {
        return this.startPosition;
    }

    public final List<CupSwap> getSwaps() {
        return this.swaps;
    }

    public final long getShowMs() {
        return this.showMs;
    }

    public final long getShuffleMs() {
        return this.shuffleMs;
    }

    public final long getChooseMs() {
        return this.chooseMs;
    }

    public final long getSwapMs() {
        if (this.swaps.isEmpty()) {
            return 0L;
        }
        return this.shuffleMs / this.swaps.size();
    }

    public final int getFinalPosition() {
        return positionAfter(this.swaps.size());
    }

    public final int positionAfter(int i) {
        int b;
        int i2 = this.startPosition;
        for (CupSwap cupSwap : CollectionsKt.take(this.swaps, i)) {
            if (i2 == cupSwap.getA()) {
                b = cupSwap.getB();
            } else if (i2 == cupSwap.getB()) {
                b = cupSwap.getA();
            }
            i2 = b;
        }
        return i2;
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/arizonagames/feature/minigames/cupgame/model/CupRound$Companion;", "", "<init>", "()V", "POSITIONS", "", "DEFAULT_ROUNDS", "DEFAULT_CHOOSE_MS", "", "defaultShowMs", "round", "defaultShuffleMs", "from", "Lcom/arizonagames/feature/minigames/cupgame/model/CupRound;", "dto", "Lcom/arizonagames/feature/minigames/cupgame/CupRoundDto;", "cup-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long defaultShowMs(int i) {
            return i <= 1 ? 3000L : 2000L;
        }

        public final long defaultShuffleMs(int i) {
            if (i <= 1) {
                return 3000L;
            }
            if (i == 2) {
                return DonateAuctionPage.TOAST_DURATION_MS;
            }
            return 5000L;
        }

        private Companion() {
        }

        public final CupRound from(CupRoundDto cupRoundDto) {
            int intValue;
            int intValue2;
            if (cupRoundDto == null) {
                return null;
            }
            Integer round = cupRoundDto.getRound();
            int coerceAtLeast = RangesKt.coerceAtLeast(round != null ? round.intValue() : 1, 1);
            Integer rounds = cupRoundDto.getRounds();
            int coerceIn = RangesKt.coerceIn(rounds != null ? rounds.intValue() : 3, 1, 10);
            Integer position = cupRoundDto.getPosition();
            if (position != null) {
                int intValue3 = position.intValue();
                if (intValue3 < 0 || intValue3 >= 3) {
                    position = null;
                }
                if (position != null) {
                    int intValue4 = position.intValue();
                    List<List<Integer>> swaps = cupRoundDto.getSwaps();
                    if (swaps == null) {
                        swaps = CollectionsKt.emptyList();
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = swaps.iterator();
                    while (it.hasNext()) {
                        List list = (List) it.next();
                        Integer num = (Integer) CollectionsKt.getOrNull(list, 0);
                        Integer num2 = (Integer) CollectionsKt.getOrNull(list, 1);
                        CupSwap cupSwap = (list.size() != 2 || num == null || num2 == null || Intrinsics.areEqual(num, num2) || (intValue = num.intValue()) < 0 || intValue >= 3 || (intValue2 = num2.intValue()) < 0 || intValue2 >= 3) ? null : new CupSwap(Math.min(num.intValue(), num2.intValue()), Math.max(num.intValue(), num2.intValue()));
                        if (cupSwap != null) {
                            arrayList.add(cupSwap);
                        }
                    }
                    ArrayList arrayList2 = arrayList;
                    Long gameId = cupRoundDto.getGameId();
                    long longValue = gameId != null ? gameId.longValue() : 0L;
                    int coerceAtMost = RangesKt.coerceAtMost(coerceAtLeast, coerceIn);
                    Long showMs = cupRoundDto.getShowMs();
                    long coerceIn2 = RangesKt.coerceIn(showMs != null ? showMs.longValue() : defaultShowMs(coerceAtLeast), 500L, 15000L);
                    Long shuffleMs = cupRoundDto.getShuffleMs();
                    long coerceIn3 = RangesKt.coerceIn(shuffleMs != null ? shuffleMs.longValue() : defaultShuffleMs(coerceAtLeast), 0L, 30000L);
                    Long chooseMs = cupRoundDto.getChooseMs();
                    return new CupRound(longValue, coerceAtMost, coerceIn, intValue4, arrayList2, coerceIn2, coerceIn3, RangesKt.coerceIn(chooseMs != null ? chooseMs.longValue() : 10000L, 1000L, 60000L));
                }
            }
            return null;
        }
    }
}

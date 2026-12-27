package com.arizonagames.feature.minigames.firematch;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u001a\b\u0000\u0018\u0000 62\u00020\u0001:\u0006123456B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0014J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u0014J\u001c\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u001dJ\u0010\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\rH\u0002J(\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\rH\u0002J0\u0010\"\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0002J\b\u0010&\u001a\u00020\u0014H\u0002J \u0010'\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005H\u0002J\r\u0010*\u001a\u00020\u0014H\u0000¢\u0006\u0002\b+J\u0018\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u0005H\u0002J\u000e\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u00067"}, d2 = {"Lcom/arizonagames/feature/minigames/firematch/FireMatchBoardLogic;", "", "random", "Lkotlin/random/Random;", "baseLineScore", "", "extraItemScore", "typeCount", "seed", "<init>", "(Lkotlin/random/Random;IIILjava/lang/Integer;)V", "Ljava/lang/Integer;", "seededRandom", "Lcom/arizonagames/feature/minigames/firematch/FireMatchBoardLogic$SeededRandom;", "maxCascadeSteps", "getMaxCascadeSteps", "()I", "resetSeed", "", "createPlayableBoard", "", "findMatches", "Lcom/arizonagames/feature/minigames/firematch/FireMatchBoardLogic$MatchResult;", "board", "hasLegalMove", "", "collapseAndRefill", "Lcom/arizonagames/feature/minigames/firematch/FireMatchBoardLogic$FallResult;", "removed", "", "createSeededBoard", "pickKind", "cell", "matchWeight", "countSame", "kind", "rowStep", "columnStep", "generateBoardWithoutImmediateMatches", "createsMatchAfterSwap", "first", "second", "fallbackBoard", "fallbackBoard$fire_match", FirebaseAnalytics.Param.INDEX, "row", "column", "scoreForRun", "length", "MatchResult", "MatchRun", ExifInterface.TAG_ORIENTATION, "FallResult", "SeededRandom", "Companion", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FireMatchBoardLogic {
    private static final int BASE_WEIGHT = 10;
    public static final int COLUMNS = 8;
    public static final Companion Companion = new Companion(null);
    public static final int DEFAULT_TYPE_COUNT = 4;
    private static final int EMPTY = -1;
    public static final int MAX_CASCADE_STEPS = 64;
    public static final int MAX_GENERATION_ATTEMPTS = 4000;
    private static final int MAX_SEEDED_ATTEMPTS = 200;
    public static final int MIN_MATCH = 3;
    public static final int MIN_TYPE_COUNT = 3;
    private static final int PAIR_WEIGHT = 9;
    private static final int REFILL_MATCH_WEIGHT = 6;
    public static final int ROWS = 8;
    public static final int SIZE = 64;
    private final int baseLineScore;
    private final int extraItemScore;
    private final int maxCascadeSteps;
    private final Random random;
    private final Integer seed;
    private SeededRandom seededRandom;
    private final int typeCount;

    public FireMatchBoardLogic() {
        this(null, 0, 0, 0, null, 31, null);
    }

    private final int index(int i, int i2) {
        return (i * 8) + i2;
    }

    public FireMatchBoardLogic(Random random, int i, int i2, int i3, Integer num) {
        Intrinsics.checkNotNullParameter(random, "random");
        this.random = random;
        this.baseLineScore = i;
        this.extraItemScore = i2;
        this.typeCount = i3;
        this.seed = num;
        this.seededRandom = num != null ? new SeededRandom(num.intValue()) : null;
        this.maxCascadeSteps = num != null ? Integer.MAX_VALUE : 64;
        if (i3 < 3) {
            throw new IllegalArgumentException("typeCount must be at least 3".toString());
        }
    }

    public FireMatchBoardLogic(Random.Default r1, int i, int i2, int i3, Integer num, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? Random.Default : r1, (i4 & 2) != 0 ? 10 : i, (i4 & 4) != 0 ? 2 : i2, (i4 & 8) != 0 ? 4 : i3, (i4 & 16) != 0 ? null : num);
    }

    public final int getMaxCascadeSteps() {
        return this.maxCascadeSteps;
    }

    public final void resetSeed() {
        Integer num = this.seed;
        this.seededRandom = num != null ? new SeededRandom(num.intValue()) : null;
    }

    public final int[] createPlayableBoard() {
        SeededRandom seededRandom = this.seededRandom;
        if (seededRandom != null) {
            return createSeededBoard(seededRandom);
        }
        for (int i = 0; i < 4000; i++) {
            int[] generateBoardWithoutImmediateMatches = generateBoardWithoutImmediateMatches();
            if (findMatches(generateBoardWithoutImmediateMatches).isEmpty() && hasLegalMove(generateBoardWithoutImmediateMatches)) {
                return generateBoardWithoutImmediateMatches;
            }
        }
        return fallbackBoard$fire_match();
    }

    public final MatchResult findMatches(int[] board) {
        Intrinsics.checkNotNullParameter(board, "board");
        ArrayList<MatchRun> arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            int i3 = 0;
            while (i3 < 8) {
                int i4 = board[index(i2, i3)];
                int i5 = i3 + 1;
                while (i5 < 8 && board[index(i2, i5)] == i4) {
                    i5++;
                }
                int i6 = i5 - i3;
                if (i6 >= 3) {
                    int[] iArr = new int[i6];
                    for (int i7 = 0; i7 < i6; i7++) {
                        iArr[i7] = index(i2, i3 + i7);
                    }
                    arrayList.add(new MatchRun(iArr, i4, Orientation.HORIZONTAL));
                    for (int i8 = 0; i8 < i6; i8++) {
                        linkedHashSet.add(Integer.valueOf(iArr[i8]));
                    }
                }
                i3 = i5;
            }
        }
        for (int i9 = 0; i9 < 8; i9++) {
            int i10 = 0;
            while (i10 < 8) {
                int i11 = board[index(i10, i9)];
                int i12 = i10 + 1;
                while (i12 < 8 && board[index(i12, i9)] == i11) {
                    i12++;
                }
                int i13 = i12 - i10;
                if (i13 >= 3) {
                    int[] iArr2 = new int[i13];
                    for (int i14 = 0; i14 < i13; i14++) {
                        iArr2[i14] = index(i10 + i14, i9);
                    }
                    arrayList.add(new MatchRun(iArr2, i11, Orientation.VERTICAL));
                    for (int i15 = 0; i15 < i13; i15++) {
                        linkedHashSet.add(Integer.valueOf(iArr2[i15]));
                    }
                }
                i10 = i12;
            }
        }
        ArrayList arrayList2 = arrayList;
        LinkedHashSet linkedHashSet2 = linkedHashSet;
        for (MatchRun matchRun : arrayList) {
            i += scoreForRun(matchRun.getCells().length);
        }
        return new MatchResult(arrayList2, linkedHashSet2, i);
    }

    public final boolean hasLegalMove(int[] board) {
        Intrinsics.checkNotNullParameter(board, "board");
        for (int i = 0; i < 8; i++) {
            int i2 = 0;
            while (i2 < 8) {
                int index = index(i, i2);
                i2++;
                if (i2 < 8 && createsMatchAfterSwap(board, index, index + 1)) {
                    return true;
                }
                if (i + 1 < 8 && createsMatchAfterSwap(board, index, index + 8)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final FallResult collapseAndRefill(int[] board, Set<Integer> removed) {
        int i;
        Intrinsics.checkNotNullParameter(board, "board");
        Intrinsics.checkNotNullParameter(removed, "removed");
        SeededRandom seededRandom = this.seededRandom;
        int[] iArr = new int[64];
        for (int i2 = 0; i2 < 64; i2++) {
            iArr[i2] = -1;
        }
        int[] iArr2 = new int[64];
        int i3 = 0;
        while (true) {
            i = 7;
            if (i3 >= 8) {
                break;
            }
            int i4 = 7;
            while (-1 < i) {
                int index = index(i, i3);
                if (!removed.contains(Integer.valueOf(index))) {
                    int index2 = index(i4, i3);
                    iArr[index2] = board[index];
                    iArr2[index2] = i;
                    i4--;
                }
                i--;
            }
            int i5 = i4 + 1;
            while (i4 >= 0) {
                int index3 = index(i4, i3);
                if (seededRandom == null) {
                    iArr[index3] = this.random.nextInt(this.typeCount);
                }
                iArr2[index3] = -(i5 - i4);
                i4--;
            }
            i3++;
        }
        if (seededRandom != null) {
            while (-1 < i) {
                for (int i6 = 0; i6 < 8; i6++) {
                    int index4 = index(i, i6);
                    if (iArr[index4] == -1) {
                        iArr[index4] = pickKind(iArr, index4, 6, seededRandom);
                    }
                }
                i--;
            }
        }
        return new FallResult(iArr, iArr2);
    }

    private final int[] createSeededBoard(SeededRandom seededRandom) {
        for (int i = 0; i < 200; i++) {
            int[] iArr = new int[64];
            for (int i2 = 0; i2 < 64; i2++) {
                iArr[i2] = -1;
            }
            for (int i3 = 0; i3 < 64; i3++) {
                iArr[i3] = pickKind(iArr, i3, 0, seededRandom);
            }
            if (hasLegalMove(iArr)) {
                return iArr;
            }
        }
        return fallbackBoard$fire_match();
    }

    private final int pickKind(int[] iArr, int i, int i2, SeededRandom seededRandom) {
        int i3 = this.typeCount;
        int[] iArr2 = new int[i3];
        int i4 = 0;
        while (i4 < i3) {
            FireMatchBoardLogic fireMatchBoardLogic = this;
            int[] iArr3 = iArr;
            int i5 = i;
            int max = Math.max(fireMatchBoardLogic.countSame(iArr3, i5, i4, 0, -1) + 1 + fireMatchBoardLogic.countSame(iArr3, i5, i4, 0, 1), fireMatchBoardLogic.countSame(iArr3, i5, i4, -1, 0) + 1 + fireMatchBoardLogic.countSame(iArr3, i5, i4, 1, 0));
            iArr2[i4] = max >= 3 ? i2 : max > 1 ? 9 : 10;
            i4++;
            this = fireMatchBoardLogic;
            iArr = iArr3;
            i = i5;
        }
        FireMatchBoardLogic fireMatchBoardLogic2 = this;
        int sum = ArraysKt.sum(iArr2);
        if (sum <= 0) {
            return seededRandom.next(fireMatchBoardLogic2.typeCount);
        }
        int next = seededRandom.next(sum);
        int i6 = fireMatchBoardLogic2.typeCount;
        for (int i7 = 0; i7 < i6; i7++) {
            next -= iArr2[i7];
            if (next < 0) {
                return i7;
            }
        }
        return fireMatchBoardLogic2.typeCount - 1;
    }

    private final int countSame(int[] iArr, int i, int i2, int i3, int i4) {
        int i5 = (i / 8) + i3;
        int i6 = (i % 8) + i4;
        int i7 = 0;
        while (i5 >= 0 && i5 < 8 && i6 >= 0 && i6 < 8 && iArr[index(i5, i6)] == i2) {
            i7++;
            i5 += i3;
            i6 += i4;
        }
        return i7;
    }

    private final int[] generateBoardWithoutImmediateMatches() {
        int i;
        int i2;
        int[] iArr = new int[64];
        for (int i3 = 0; i3 < 8; i3++) {
            for (int i4 = 0; i4 < 8; i4++) {
                boolean[] zArr = new boolean[this.typeCount];
                if (i4 >= 2 && (i2 = iArr[index(i3, i4 - 1)]) == iArr[index(i3, i4 - 2)]) {
                    zArr[i2] = true;
                }
                if (i3 >= 2 && (i = iArr[index(i3 - 1, i4)]) == iArr[index(i3 - 2, i4)]) {
                    zArr[i] = true;
                }
                ArrayList arrayList = new ArrayList();
                for (Integer num : RangesKt.until(0, this.typeCount)) {
                    if (!zArr[num.intValue()]) {
                        arrayList.add(num);
                    }
                }
                iArr[index(i3, i4)] = ((Number) CollectionsKt.random(arrayList, this.random)).intValue();
            }
        }
        return iArr;
    }

    private final boolean createsMatchAfterSwap(int[] iArr, int i, int i2) {
        int i3 = iArr[i];
        int i4 = iArr[i2];
        if (i3 == i4) {
            return false;
        }
        iArr[i2] = i3;
        Unit unit = Unit.INSTANCE;
        iArr[i] = i4;
        boolean z = !findMatches(iArr).getCells().isEmpty();
        int i5 = iArr[i2];
        iArr[i2] = iArr[i];
        Unit unit2 = Unit.INSTANCE;
        iArr[i] = i5;
        return z;
    }

    public final int[] fallbackBoard$fire_match() {
        int[] iArr = new int[64];
        for (int i = 0; i < 64; i++) {
            iArr[i] = ((i / 8) + ((i % 8) * 2)) % this.typeCount;
        }
        iArr[index(0, 0)] = 0;
        iArr[index(0, 1)] = 0;
        iArr[index(0, 2)] = 1;
        iArr[index(0, 3)] = 0;
        return iArr;
    }

    public final int scoreForRun(int i) {
        return this.baseLineScore + (this.extraItemScore * (i - 3));
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/arizonagames/feature/minigames/firematch/FireMatchBoardLogic$MatchResult;", "", "runs", "", "Lcom/arizonagames/feature/minigames/firematch/FireMatchBoardLogic$MatchRun;", "cells", "", "", FirebaseAnalytics.Param.SCORE, "<init>", "(Ljava/util/List;Ljava/util/Set;I)V", "getRuns", "()Ljava/util/List;", "getCells", "()Ljava/util/Set;", "getScore", "()I", "isEmpty", "", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class MatchResult {
        private final Set<Integer> cells;
        private final List<MatchRun> runs;
        private final int score;

        public static MatchResult copy$default(MatchResult matchResult, List list, Set set, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = matchResult.runs;
            }
            if ((i2 & 2) != 0) {
                set = matchResult.cells;
            }
            if ((i2 & 4) != 0) {
                i = matchResult.score;
            }
            return matchResult.copy(list, set, i);
        }

        public final List<MatchRun> component1() {
            return this.runs;
        }

        public final Set<Integer> component2() {
            return this.cells;
        }

        public final int component3() {
            return this.score;
        }

        public final MatchResult copy(List<MatchRun> runs, Set<Integer> cells, int i) {
            Intrinsics.checkNotNullParameter(runs, "runs");
            Intrinsics.checkNotNullParameter(cells, "cells");
            return new MatchResult(runs, cells, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof MatchResult) {
                MatchResult matchResult = (MatchResult) obj;
                return Intrinsics.areEqual(this.runs, matchResult.runs) && Intrinsics.areEqual(this.cells, matchResult.cells) && this.score == matchResult.score;
            }
            return false;
        }

        public int hashCode() {
            return (((this.runs.hashCode() * 31) + this.cells.hashCode()) * 31) + Integer.hashCode(this.score);
        }

        public String toString() {
            List<MatchRun> list = this.runs;
            Set<Integer> set = this.cells;
            return "MatchResult(runs=" + list + ", cells=" + set + ", score=" + this.score + ")";
        }

        public MatchResult(List<MatchRun> runs, Set<Integer> cells, int i) {
            Intrinsics.checkNotNullParameter(runs, "runs");
            Intrinsics.checkNotNullParameter(cells, "cells");
            this.runs = runs;
            this.cells = cells;
            this.score = i;
        }

        public final List<MatchRun> getRuns() {
            return this.runs;
        }

        public final Set<Integer> getCells() {
            return this.cells;
        }

        public final int getScore() {
            return this.score;
        }

        public final boolean isEmpty() {
            return this.runs.isEmpty();
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/arizonagames/feature/minigames/firematch/FireMatchBoardLogic$MatchRun;", "", "cells", "", "type", "", "orientation", "Lcom/arizonagames/feature/minigames/firematch/FireMatchBoardLogic$Orientation;", "<init>", "([IILcom/arizonagames/feature/minigames/firematch/FireMatchBoardLogic$Orientation;)V", "getCells", "()[I", "getType", "()I", "getOrientation", "()Lcom/arizonagames/feature/minigames/firematch/FireMatchBoardLogic$Orientation;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class MatchRun {
        private final int[] cells;
        private final Orientation orientation;
        private final int type;

        public static MatchRun copy$default(MatchRun matchRun, int[] iArr, int i, Orientation orientation, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                iArr = matchRun.cells;
            }
            if ((i2 & 2) != 0) {
                i = matchRun.type;
            }
            if ((i2 & 4) != 0) {
                orientation = matchRun.orientation;
            }
            return matchRun.copy(iArr, i, orientation);
        }

        public final int[] component1() {
            return this.cells;
        }

        public final int component2() {
            return this.type;
        }

        public final Orientation component3() {
            return this.orientation;
        }

        public final MatchRun copy(int[] cells, int i, Orientation orientation) {
            Intrinsics.checkNotNullParameter(cells, "cells");
            Intrinsics.checkNotNullParameter(orientation, "orientation");
            return new MatchRun(cells, i, orientation);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof MatchRun) {
                MatchRun matchRun = (MatchRun) obj;
                return Intrinsics.areEqual(this.cells, matchRun.cells) && this.type == matchRun.type && this.orientation == matchRun.orientation;
            }
            return false;
        }

        public int hashCode() {
            return (((Arrays.hashCode(this.cells) * 31) + Integer.hashCode(this.type)) * 31) + this.orientation.hashCode();
        }

        public String toString() {
            String arrays = Arrays.toString(this.cells);
            int i = this.type;
            return "MatchRun(cells=" + arrays + ", type=" + i + ", orientation=" + this.orientation + ")";
        }

        public MatchRun(int[] cells, int i, Orientation orientation) {
            Intrinsics.checkNotNullParameter(cells, "cells");
            Intrinsics.checkNotNullParameter(orientation, "orientation");
            this.cells = cells;
            this.type = i;
            this.orientation = orientation;
        }

        public final int[] getCells() {
            return this.cells;
        }

        public final int getType() {
            return this.type;
        }

        public final Orientation getOrientation() {
            return this.orientation;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/arizonagames/feature/minigames/firematch/FireMatchBoardLogic$Orientation;", "", "<init>", "(Ljava/lang/String;I)V", "HORIZONTAL", "VERTICAL", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Orientation {
        private static final EnumEntries $ENTRIES;
        private static final Orientation[] $VALUES;
        public static final Orientation HORIZONTAL = new Orientation("HORIZONTAL", 0);
        public static final Orientation VERTICAL = new Orientation("VERTICAL", 1);

        private static final Orientation[] $values() {
            return new Orientation[]{HORIZONTAL, VERTICAL};
        }

        public static EnumEntries<Orientation> getEntries() {
            return $ENTRIES;
        }

        public static Orientation valueOf(String str) {
            return (Orientation) Enum.valueOf(Orientation.class, str);
        }

        public static Orientation[] values() {
            return (Orientation[]) $VALUES.clone();
        }

        static {
            Orientation[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Orientation(String str, int i) {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/arizonagames/feature/minigames/firematch/FireMatchBoardLogic$FallResult;", "", "board", "", "startRows", "<init>", "([I[I)V", "getBoard", "()[I", "getStartRows", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class FallResult {
        private final int[] board;
        private final int[] startRows;

        public static FallResult copy$default(FallResult fallResult, int[] iArr, int[] iArr2, int i, Object obj) {
            if ((i & 1) != 0) {
                iArr = fallResult.board;
            }
            if ((i & 2) != 0) {
                iArr2 = fallResult.startRows;
            }
            return fallResult.copy(iArr, iArr2);
        }

        public final int[] component1() {
            return this.board;
        }

        public final int[] component2() {
            return this.startRows;
        }

        public final FallResult copy(int[] board, int[] startRows) {
            Intrinsics.checkNotNullParameter(board, "board");
            Intrinsics.checkNotNullParameter(startRows, "startRows");
            return new FallResult(board, startRows);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof FallResult) {
                FallResult fallResult = (FallResult) obj;
                return Intrinsics.areEqual(this.board, fallResult.board) && Intrinsics.areEqual(this.startRows, fallResult.startRows);
            }
            return false;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.board) * 31) + Arrays.hashCode(this.startRows);
        }

        public String toString() {
            String arrays = Arrays.toString(this.board);
            return "FallResult(board=" + arrays + ", startRows=" + Arrays.toString(this.startRows) + ")";
        }

        public FallResult(int[] board, int[] startRows) {
            Intrinsics.checkNotNullParameter(board, "board");
            Intrinsics.checkNotNullParameter(startRows, "startRows");
            this.board = board;
            this.startRows = startRows;
        }

        public final int[] getBoard() {
            return this.board;
        }

        public final int[] getStartRows() {
            return this.startRows;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/arizonagames/feature/minigames/firematch/FireMatchBoardLogic$SeededRandom;", "", "seed", "", "<init>", "(I)V", RemoteConfigConstants.ResponseFieldKey.STATE, "next", "bound", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class SeededRandom {
        private int state;

        public SeededRandom(int i) {
            this.state = i;
        }

        public final int next(int i) {
            int i2 = this.state;
            int i3 = i2 ^ (i2 << 13);
            int i4 = i3 ^ (i3 >>> 17);
            int i5 = i4 ^ (i4 << 5);
            this.state = i5;
            return (i5 >>> 1) % i;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/arizonagames/feature/minigames/firematch/FireMatchBoardLogic$Companion;", "", "<init>", "()V", "ROWS", "", "COLUMNS", "DEFAULT_TYPE_COUNT", "MIN_TYPE_COUNT", "SIZE", "MIN_MATCH", "MAX_GENERATION_ATTEMPTS", "MAX_CASCADE_STEPS", "EMPTY", "MAX_SEEDED_ATTEMPTS", "BASE_WEIGHT", "PAIR_WEIGHT", "REFILL_MATCH_WEIGHT", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

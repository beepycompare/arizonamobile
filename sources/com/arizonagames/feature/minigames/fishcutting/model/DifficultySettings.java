package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u0000 72\u00020\u0001:\u00017Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u008b\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0014\u00102\u001a\u00020\f2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00104\u001a\u00020\u0005HÖ\u0081\u0004J\n\u00105\u001a\u000206HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u00068"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/DifficultySettings;", "", "freshness", "", "lines", "", "obstacles", "gravity", "bileSpots", "curve", "slipDistance", "sway", "", "greenWidth", "films", "safeSpeed", "tensionGrowth", "tensionDecay", "<init>", "(DIIDIDDZDIDDD)V", "getFreshness", "()D", "getLines", "()I", "getObstacles", "getGravity", "getBileSpots", "getCurve", "getSlipDistance", "getSway", "()Z", "getGreenWidth", "getFilms", "getSafeSpeed", "getTensionGrowth", "getTensionDecay", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DifficultySettings {
    private final int bileSpots;
    private final double curve;
    private final int films;
    private final double freshness;
    private final double gravity;
    private final double greenWidth;
    private final int lines;
    private final int obstacles;
    private final double safeSpeed;
    private final double slipDistance;
    private final boolean sway;
    private final double tensionDecay;
    private final double tensionGrowth;
    public static final Companion Companion = new Companion(null);
    private static final DifficultySettings EASY = new DifficultySettings(32.0d, 1, 0, 1050.0d, 1, 12.0d, 64.0d, false, 9.0d, 2, 380.0d, 0.45d, 70.0d);
    private static final DifficultySettings MEDIUM = new DifficultySettings(27.0d, 1, 1, 1250.0d, 2, 22.0d, 52.0d, false, 6.0d, 3, 320.0d, 0.6d, 55.0d);
    private static final DifficultySettings HARD = new DifficultySettings(24.0d, 2, 2, 1450.0d, 3, 30.0d, 42.0d, true, 4.0d, 4, 270.0d, 0.8d, 45.0d);

    public static DifficultySettings copy$default(DifficultySettings difficultySettings, double d, int i, int i2, double d2, int i3, double d3, double d4, boolean z, double d5, int i4, double d6, double d7, double d8, int i5, Object obj) {
        double d9;
        double d10;
        double d11 = (i5 & 1) != 0 ? difficultySettings.freshness : d;
        int i6 = (i5 & 2) != 0 ? difficultySettings.lines : i;
        int i7 = (i5 & 4) != 0 ? difficultySettings.obstacles : i2;
        double d12 = (i5 & 8) != 0 ? difficultySettings.gravity : d2;
        int i8 = (i5 & 16) != 0 ? difficultySettings.bileSpots : i3;
        double d13 = (i5 & 32) != 0 ? difficultySettings.curve : d3;
        double d14 = (i5 & 64) != 0 ? difficultySettings.slipDistance : d4;
        boolean z2 = (i5 & 128) != 0 ? difficultySettings.sway : z;
        double d15 = (i5 & 256) != 0 ? difficultySettings.greenWidth : d5;
        double d16 = d11;
        int i9 = (i5 & 512) != 0 ? difficultySettings.films : i4;
        double d17 = (i5 & 1024) != 0 ? difficultySettings.safeSpeed : d6;
        double d18 = (i5 & 2048) != 0 ? difficultySettings.tensionGrowth : d7;
        if ((i5 & 4096) != 0) {
            d10 = d18;
            d9 = difficultySettings.tensionDecay;
        } else {
            d9 = d8;
            d10 = d18;
        }
        return difficultySettings.copy(d16, i6, i7, d12, i8, d13, d14, z2, d15, i9, d17, d10, d9);
    }

    public final double component1() {
        return this.freshness;
    }

    public final int component10() {
        return this.films;
    }

    public final double component11() {
        return this.safeSpeed;
    }

    public final double component12() {
        return this.tensionGrowth;
    }

    public final double component13() {
        return this.tensionDecay;
    }

    public final int component2() {
        return this.lines;
    }

    public final int component3() {
        return this.obstacles;
    }

    public final double component4() {
        return this.gravity;
    }

    public final int component5() {
        return this.bileSpots;
    }

    public final double component6() {
        return this.curve;
    }

    public final double component7() {
        return this.slipDistance;
    }

    public final boolean component8() {
        return this.sway;
    }

    public final double component9() {
        return this.greenWidth;
    }

    public final DifficultySettings copy(double d, int i, int i2, double d2, int i3, double d3, double d4, boolean z, double d5, int i4, double d6, double d7, double d8) {
        return new DifficultySettings(d, i, i2, d2, i3, d3, d4, z, d5, i4, d6, d7, d8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DifficultySettings) {
            DifficultySettings difficultySettings = (DifficultySettings) obj;
            return Double.compare(this.freshness, difficultySettings.freshness) == 0 && this.lines == difficultySettings.lines && this.obstacles == difficultySettings.obstacles && Double.compare(this.gravity, difficultySettings.gravity) == 0 && this.bileSpots == difficultySettings.bileSpots && Double.compare(this.curve, difficultySettings.curve) == 0 && Double.compare(this.slipDistance, difficultySettings.slipDistance) == 0 && this.sway == difficultySettings.sway && Double.compare(this.greenWidth, difficultySettings.greenWidth) == 0 && this.films == difficultySettings.films && Double.compare(this.safeSpeed, difficultySettings.safeSpeed) == 0 && Double.compare(this.tensionGrowth, difficultySettings.tensionGrowth) == 0 && Double.compare(this.tensionDecay, difficultySettings.tensionDecay) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((((((((((((Double.hashCode(this.freshness) * 31) + Integer.hashCode(this.lines)) * 31) + Integer.hashCode(this.obstacles)) * 31) + Double.hashCode(this.gravity)) * 31) + Integer.hashCode(this.bileSpots)) * 31) + Double.hashCode(this.curve)) * 31) + Double.hashCode(this.slipDistance)) * 31) + Boolean.hashCode(this.sway)) * 31) + Double.hashCode(this.greenWidth)) * 31) + Integer.hashCode(this.films)) * 31) + Double.hashCode(this.safeSpeed)) * 31) + Double.hashCode(this.tensionGrowth)) * 31) + Double.hashCode(this.tensionDecay);
    }

    public String toString() {
        double d = this.freshness;
        int i = this.lines;
        int i2 = this.obstacles;
        double d2 = this.gravity;
        int i3 = this.bileSpots;
        double d3 = this.curve;
        double d4 = this.slipDistance;
        boolean z = this.sway;
        double d5 = this.greenWidth;
        int i4 = this.films;
        double d6 = this.safeSpeed;
        double d7 = this.tensionGrowth;
        return "DifficultySettings(freshness=" + d + ", lines=" + i + ", obstacles=" + i2 + ", gravity=" + d2 + ", bileSpots=" + i3 + ", curve=" + d3 + ", slipDistance=" + d4 + ", sway=" + z + ", greenWidth=" + d5 + ", films=" + i4 + ", safeSpeed=" + d6 + ", tensionGrowth=" + d7 + ", tensionDecay=" + this.tensionDecay + ")";
    }

    public DifficultySettings(double d, int i, int i2, double d2, int i3, double d3, double d4, boolean z, double d5, int i4, double d6, double d7, double d8) {
        this.freshness = d;
        this.lines = i;
        this.obstacles = i2;
        this.gravity = d2;
        this.bileSpots = i3;
        this.curve = d3;
        this.slipDistance = d4;
        this.sway = z;
        this.greenWidth = d5;
        this.films = i4;
        this.safeSpeed = d6;
        this.tensionGrowth = d7;
        this.tensionDecay = d8;
    }

    public final double getFreshness() {
        return this.freshness;
    }

    public final int getLines() {
        return this.lines;
    }

    public final int getObstacles() {
        return this.obstacles;
    }

    public final double getGravity() {
        return this.gravity;
    }

    public final int getBileSpots() {
        return this.bileSpots;
    }

    public final double getCurve() {
        return this.curve;
    }

    public final double getSlipDistance() {
        return this.slipDistance;
    }

    public final boolean getSway() {
        return this.sway;
    }

    public final double getGreenWidth() {
        return this.greenWidth;
    }

    public final int getFilms() {
        return this.films;
    }

    public final double getSafeSpeed() {
        return this.safeSpeed;
    }

    public final double getTensionGrowth() {
        return this.tensionGrowth;
    }

    public final double getTensionDecay() {
        return this.tensionDecay;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/DifficultySettings$Companion;", "", "<init>", "()V", "EASY", "Lcom/arizonagames/feature/minigames/fishcutting/model/DifficultySettings;", "getEASY", "()Lcom/arizonagames/feature/minigames/fishcutting/model/DifficultySettings;", "MEDIUM", "getMEDIUM", "HARD", "getHARD", "of", "difficulty", "Lcom/arizonagames/feature/minigames/fishcutting/model/Difficulty;", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Difficulty.values().length];
                try {
                    iArr[Difficulty.EASY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Difficulty.MEDIUM.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Difficulty.HARD.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DifficultySettings getEASY() {
            return DifficultySettings.EASY;
        }

        public final DifficultySettings getMEDIUM() {
            return DifficultySettings.MEDIUM;
        }

        public final DifficultySettings getHARD() {
            return DifficultySettings.HARD;
        }

        public final DifficultySettings of(Difficulty difficulty) {
            Intrinsics.checkNotNullParameter(difficulty, "difficulty");
            int i = WhenMappings.$EnumSwitchMapping$0[difficulty.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return getHARD();
                }
                return getMEDIUM();
            }
            return getEASY();
        }
    }
}

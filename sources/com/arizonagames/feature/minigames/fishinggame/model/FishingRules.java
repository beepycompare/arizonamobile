package com.arizonagames.feature.minigames.fishinggame.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.arizonagames.feature.minigames.ashinspection.AshInspectionProtocol;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.feature.arizona.cases.pages.adapters.CasesSameCasesAdapter;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b7\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u0000 A2\u00020\u0001:\u0001AB\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J³\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0003HÆ\u0001J\u0014\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010=\u001a\u00020>HÖ\u0081\u0004J\n\u0010?\u001a\u00020@HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017¨\u0006B"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingRules;", "", AshInspectionProtocol.REASON_TIME, "", "distance", "pull", TypedValues.CycleType.S_WAVE_PERIOD, CasesSameCasesAdapter.TOP, CasesSameCasesAdapter.BENEFIT, "amplitude", "jerkIntervalMin", "jerkIntervalMax", "jerkDistance", "jerkTension", CasesSameCasesAdapter.NEW, "surge", "drift", "miss", "decay", "blue", "<init>", "(DDDDDDDDDDDDDDDDD)V", "getTime", "()D", "getDistance", "getPull", "getPeriod", "getGreen", "getYellow", "getAmplitude", "getJerkIntervalMin", "getJerkIntervalMax", "getJerkDistance", "getJerkTension", "getRed", "getSurge", "getDrift", "getMiss", "getDecay", "getBlue", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingRules {
    private final double amplitude;
    private final double blue;
    private final double decay;
    private final double distance;
    private final double drift;
    private final double green;
    private final double jerkDistance;
    private final double jerkIntervalMax;
    private final double jerkIntervalMin;
    private final double jerkTension;
    private final double miss;
    private final double period;
    private final double pull;
    private final double red;
    private final double surge;
    private final double time;
    private final double yellow;
    public static final Companion Companion = new Companion(null);
    private static final FishingRules EASY = new FishingRules(25.0d, 15.0d, 2.5d, 2.8d, 34.0d, 5.0d, 76.0d, 7.0d, 10.0d, 1.5d, 8.0d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 12.0d, 7.0d, 0.35d);
    private static final FishingRules MEDIUM = new FishingRules(22.0d, 25.0d, 2.5d, 2.2d, 26.0d, 4.0d, 80.0d, 5.0d, 8.0d, 2.5d, 12.0d, 0.3d, 0.35d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 15.0d, 5.0d, 0.3d);
    private static final FishingRules HARD = new FishingRules(24.0d, 40.0d, 3.0d, 1.7d, 20.0d, 3.0d, 82.0d, 4.0d, 6.0d, 3.5d, 16.0d, 0.5d, 0.5d, 14.0d, 18.0d, 4.0d, 0.25d);

    public static FishingRules copy$default(FishingRules fishingRules, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, int i, Object obj) {
        double d18;
        double d19;
        double d20;
        double d21;
        double d22;
        double d23;
        double d24;
        double d25;
        double d26;
        double d27;
        double d28;
        double d29;
        double d30;
        double d31;
        double d32;
        double d33;
        FishingRules fishingRules2;
        double d34 = (i & 1) != 0 ? fishingRules.time : d;
        double d35 = (i & 2) != 0 ? fishingRules.distance : d2;
        double d36 = (i & 4) != 0 ? fishingRules.pull : d3;
        double d37 = (i & 8) != 0 ? fishingRules.period : d4;
        double d38 = (i & 16) != 0 ? fishingRules.green : d5;
        double d39 = (i & 32) != 0 ? fishingRules.yellow : d6;
        double d40 = (i & 64) != 0 ? fishingRules.amplitude : d7;
        double d41 = d34;
        double d42 = (i & 128) != 0 ? fishingRules.jerkIntervalMin : d8;
        double d43 = (i & 256) != 0 ? fishingRules.jerkIntervalMax : d9;
        double d44 = (i & 512) != 0 ? fishingRules.jerkDistance : d10;
        double d45 = (i & 1024) != 0 ? fishingRules.jerkTension : d11;
        double d46 = (i & 2048) != 0 ? fishingRules.red : d12;
        double d47 = (i & 4096) != 0 ? fishingRules.surge : d13;
        double d48 = (i & 8192) != 0 ? fishingRules.drift : d14;
        double d49 = (i & 16384) != 0 ? fishingRules.miss : d15;
        double d50 = (i & 32768) != 0 ? fishingRules.decay : d16;
        if ((i & 65536) != 0) {
            d19 = d50;
            d18 = fishingRules.blue;
            d21 = d44;
            d22 = d45;
            d23 = d46;
            d24 = d47;
            d25 = d48;
            d26 = d49;
            d28 = d36;
            d29 = d37;
            d30 = d38;
            d31 = d39;
            d32 = d40;
            d33 = d42;
            d20 = d43;
            fishingRules2 = fishingRules;
            d27 = d35;
        } else {
            d18 = d17;
            d19 = d50;
            d20 = d43;
            d21 = d44;
            d22 = d45;
            d23 = d46;
            d24 = d47;
            d25 = d48;
            d26 = d49;
            d27 = d35;
            d28 = d36;
            d29 = d37;
            d30 = d38;
            d31 = d39;
            d32 = d40;
            d33 = d42;
            fishingRules2 = fishingRules;
        }
        return fishingRules2.copy(d41, d27, d28, d29, d30, d31, d32, d33, d20, d21, d22, d23, d24, d25, d26, d19, d18);
    }

    public final double component1() {
        return this.time;
    }

    public final double component10() {
        return this.jerkDistance;
    }

    public final double component11() {
        return this.jerkTension;
    }

    public final double component12() {
        return this.red;
    }

    public final double component13() {
        return this.surge;
    }

    public final double component14() {
        return this.drift;
    }

    public final double component15() {
        return this.miss;
    }

    public final double component16() {
        return this.decay;
    }

    public final double component17() {
        return this.blue;
    }

    public final double component2() {
        return this.distance;
    }

    public final double component3() {
        return this.pull;
    }

    public final double component4() {
        return this.period;
    }

    public final double component5() {
        return this.green;
    }

    public final double component6() {
        return this.yellow;
    }

    public final double component7() {
        return this.amplitude;
    }

    public final double component8() {
        return this.jerkIntervalMin;
    }

    public final double component9() {
        return this.jerkIntervalMax;
    }

    public final FishingRules copy(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17) {
        return new FishingRules(d, d2, d3, d4, d5, d6, d7, d8, d9, d10, d11, d12, d13, d14, d15, d16, d17);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FishingRules) {
            FishingRules fishingRules = (FishingRules) obj;
            return Double.compare(this.time, fishingRules.time) == 0 && Double.compare(this.distance, fishingRules.distance) == 0 && Double.compare(this.pull, fishingRules.pull) == 0 && Double.compare(this.period, fishingRules.period) == 0 && Double.compare(this.green, fishingRules.green) == 0 && Double.compare(this.yellow, fishingRules.yellow) == 0 && Double.compare(this.amplitude, fishingRules.amplitude) == 0 && Double.compare(this.jerkIntervalMin, fishingRules.jerkIntervalMin) == 0 && Double.compare(this.jerkIntervalMax, fishingRules.jerkIntervalMax) == 0 && Double.compare(this.jerkDistance, fishingRules.jerkDistance) == 0 && Double.compare(this.jerkTension, fishingRules.jerkTension) == 0 && Double.compare(this.red, fishingRules.red) == 0 && Double.compare(this.surge, fishingRules.surge) == 0 && Double.compare(this.drift, fishingRules.drift) == 0 && Double.compare(this.miss, fishingRules.miss) == 0 && Double.compare(this.decay, fishingRules.decay) == 0 && Double.compare(this.blue, fishingRules.blue) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((Double.hashCode(this.time) * 31) + Double.hashCode(this.distance)) * 31) + Double.hashCode(this.pull)) * 31) + Double.hashCode(this.period)) * 31) + Double.hashCode(this.green)) * 31) + Double.hashCode(this.yellow)) * 31) + Double.hashCode(this.amplitude)) * 31) + Double.hashCode(this.jerkIntervalMin)) * 31) + Double.hashCode(this.jerkIntervalMax)) * 31) + Double.hashCode(this.jerkDistance)) * 31) + Double.hashCode(this.jerkTension)) * 31) + Double.hashCode(this.red)) * 31) + Double.hashCode(this.surge)) * 31) + Double.hashCode(this.drift)) * 31) + Double.hashCode(this.miss)) * 31) + Double.hashCode(this.decay)) * 31) + Double.hashCode(this.blue);
    }

    public String toString() {
        double d = this.time;
        double d2 = this.distance;
        double d3 = this.pull;
        double d4 = this.period;
        double d5 = this.green;
        double d6 = this.yellow;
        double d7 = this.amplitude;
        double d8 = this.jerkIntervalMin;
        double d9 = this.jerkIntervalMax;
        double d10 = this.jerkDistance;
        double d11 = this.jerkTension;
        double d12 = this.red;
        double d13 = this.surge;
        double d14 = this.drift;
        double d15 = this.miss;
        double d16 = this.decay;
        return "FishingRules(time=" + d + ", distance=" + d2 + ", pull=" + d3 + ", period=" + d4 + ", green=" + d5 + ", yellow=" + d6 + ", amplitude=" + d7 + ", jerkIntervalMin=" + d8 + ", jerkIntervalMax=" + d9 + ", jerkDistance=" + d10 + ", jerkTension=" + d11 + ", red=" + d12 + ", surge=" + d13 + ", drift=" + d14 + ", miss=" + d15 + ", decay=" + d16 + ", blue=" + this.blue + ")";
    }

    public FishingRules(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17) {
        this.time = d;
        this.distance = d2;
        this.pull = d3;
        this.period = d4;
        this.green = d5;
        this.yellow = d6;
        this.amplitude = d7;
        this.jerkIntervalMin = d8;
        this.jerkIntervalMax = d9;
        this.jerkDistance = d10;
        this.jerkTension = d11;
        this.red = d12;
        this.surge = d13;
        this.drift = d14;
        this.miss = d15;
        this.decay = d16;
        this.blue = d17;
    }

    public final double getTime() {
        return this.time;
    }

    public final double getDistance() {
        return this.distance;
    }

    public final double getPull() {
        return this.pull;
    }

    public final double getPeriod() {
        return this.period;
    }

    public final double getGreen() {
        return this.green;
    }

    public final double getYellow() {
        return this.yellow;
    }

    public final double getAmplitude() {
        return this.amplitude;
    }

    public final double getJerkIntervalMin() {
        return this.jerkIntervalMin;
    }

    public final double getJerkIntervalMax() {
        return this.jerkIntervalMax;
    }

    public final double getJerkDistance() {
        return this.jerkDistance;
    }

    public final double getJerkTension() {
        return this.jerkTension;
    }

    public final double getRed() {
        return this.red;
    }

    public final double getSurge() {
        return this.surge;
    }

    public final double getDrift() {
        return this.drift;
    }

    public final double getMiss() {
        return this.miss;
    }

    public final double getDecay() {
        return this.decay;
    }

    public final double getBlue() {
        return this.blue;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingRules$Companion;", "", "<init>", "()V", "EASY", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingRules;", "getEASY", "()Lcom/arizonagames/feature/minigames/fishinggame/model/FishingRules;", "MEDIUM", "getMEDIUM", "HARD", "getHARD", "of", "difficulty", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingDifficulty;", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[FishingDifficulty.values().length];
                try {
                    iArr[FishingDifficulty.EASY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FishingDifficulty.MEDIUM.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[FishingDifficulty.HARD.ordinal()] = 3;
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

        public final FishingRules getEASY() {
            return FishingRules.EASY;
        }

        public final FishingRules getMEDIUM() {
            return FishingRules.MEDIUM;
        }

        public final FishingRules getHARD() {
            return FishingRules.HARD;
        }

        public final FishingRules of(FishingDifficulty difficulty) {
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

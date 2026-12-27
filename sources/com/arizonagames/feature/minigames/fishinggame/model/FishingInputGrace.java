package com.arizonagames.feature.minigames.fishinggame.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingInputGrace;", "", "late", "", "early", "core", "<init>", "(DDD)V", "getLate", "()D", "getEarly", "getCore", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingInputGrace {
    private final double core;
    private final double early;
    private final double late;
    public static final Companion Companion = new Companion(null);
    private static final FishingInputGrace MOBILE = new FishingInputGrace(0.13d, 0.05d, 0.07d);
    private static final FishingInputGrace DESKTOP = new FishingInputGrace(0.085d, 0.035d, 0.05d);

    public static FishingInputGrace copy$default(FishingInputGrace fishingInputGrace, double d, double d2, double d3, int i, Object obj) {
        if ((i & 1) != 0) {
            d = fishingInputGrace.late;
        }
        double d4 = d;
        if ((i & 2) != 0) {
            d2 = fishingInputGrace.early;
        }
        double d5 = d2;
        if ((i & 4) != 0) {
            d3 = fishingInputGrace.core;
        }
        return fishingInputGrace.copy(d4, d5, d3);
    }

    public final double component1() {
        return this.late;
    }

    public final double component2() {
        return this.early;
    }

    public final double component3() {
        return this.core;
    }

    public final FishingInputGrace copy(double d, double d2, double d3) {
        return new FishingInputGrace(d, d2, d3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FishingInputGrace) {
            FishingInputGrace fishingInputGrace = (FishingInputGrace) obj;
            return Double.compare(this.late, fishingInputGrace.late) == 0 && Double.compare(this.early, fishingInputGrace.early) == 0 && Double.compare(this.core, fishingInputGrace.core) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (((Double.hashCode(this.late) * 31) + Double.hashCode(this.early)) * 31) + Double.hashCode(this.core);
    }

    public String toString() {
        double d = this.late;
        double d2 = this.early;
        return "FishingInputGrace(late=" + d + ", early=" + d2 + ", core=" + this.core + ")";
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingInputGrace$Companion;", "", "<init>", "()V", "MOBILE", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingInputGrace;", "getMOBILE", "()Lcom/arizonagames/feature/minigames/fishinggame/model/FishingInputGrace;", "DESKTOP", "getDESKTOP", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FishingInputGrace getMOBILE() {
            return FishingInputGrace.MOBILE;
        }

        public final FishingInputGrace getDESKTOP() {
            return FishingInputGrace.DESKTOP;
        }
    }

    public FishingInputGrace(double d, double d2, double d3) {
        this.late = d;
        this.early = d2;
        this.core = d3;
    }

    public final double getCore() {
        return this.core;
    }

    public final double getEarly() {
        return this.early;
    }

    public final double getLate() {
        return this.late;
    }
}

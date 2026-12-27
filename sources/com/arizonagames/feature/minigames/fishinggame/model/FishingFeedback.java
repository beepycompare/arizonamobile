package com.arizonagames.feature.minigames.fishinggame.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback;", "", "color", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingColor;", "<init>", "(Lcom/arizonagames/feature/minigames/fishinggame/model/FishingColor;)V", "getColor", "()Lcom/arizonagames/feature/minigames/fishinggame/model/FishingColor;", "Miss", "Reel", "RedHit", "Friction", "Jerk", "Skipped", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback$Friction;", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback$Jerk;", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback$Miss;", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback$RedHit;", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback$Reel;", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback$Skipped;", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class FishingFeedback {
    private final FishingColor color;

    public FishingFeedback(FishingColor fishingColor, DefaultConstructorMarker defaultConstructorMarker) {
        this(fishingColor);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback$Miss;", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback;", "<init>", "()V", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Miss extends FishingFeedback {
        public static final Miss INSTANCE = new Miss();

        private Miss() {
            super(FishingColor.RED, null);
        }
    }

    private FishingFeedback(FishingColor fishingColor) {
        this.color = fishingColor;
    }

    public final FishingColor getColor() {
        return this.color;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback$Reel;", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback;", "meters", "", "perfect", "", "<init>", "(DZ)V", "getMeters", "()D", "getPerfect", "()Z", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Reel extends FishingFeedback {
        private final double meters;
        private final boolean perfect;

        public final double getMeters() {
            return this.meters;
        }

        public final boolean getPerfect() {
            return this.perfect;
        }

        public Reel(double d, boolean z) {
            super(z ? FishingColor.YELLOW : FishingColor.GREEN, null);
            this.meters = d;
            this.perfect = z;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback$RedHit;", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback;", "percent", "", "<init>", "(I)V", "getPercent", "()I", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class RedHit extends FishingFeedback {
        private final int percent;

        public RedHit(int i) {
            super(FishingColor.RED, null);
            this.percent = i;
        }

        public final int getPercent() {
            return this.percent;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback$Friction;", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback;", "percent", "", "<init>", "(I)V", "getPercent", "()I", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Friction extends FishingFeedback {
        private final int percent;

        public Friction(int i) {
            super(FishingColor.BLUE, null);
            this.percent = i;
        }

        public final int getPercent() {
            return this.percent;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback$Jerk;", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback;", "meters", "", "<init>", "(D)V", "getMeters", "()D", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Jerk extends FishingFeedback {
        private final double meters;

        public Jerk(double d) {
            super(FishingColor.RED, null);
            this.meters = d;
        }

        public final double getMeters() {
            return this.meters;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback$Skipped;", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback;", "<init>", "()V", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Skipped extends FishingFeedback {
        public static final Skipped INSTANCE = new Skipped();

        private Skipped() {
            super(FishingColor.MUTED, null);
        }
    }
}

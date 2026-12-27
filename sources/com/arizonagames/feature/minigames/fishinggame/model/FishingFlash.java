package com.arizonagames.feature.minigames.fishinggame.model;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFlash;", "", TtmlNode.CENTER, "", "color", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingColor;", "started", "<init>", "(DLcom/arizonagames/feature/minigames/fishinggame/model/FishingColor;D)V", "getCenter", "()D", "getColor", "()Lcom/arizonagames/feature/minigames/fishinggame/model/FishingColor;", "getStarted", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingFlash {
    private final double center;
    private final FishingColor color;
    private final double started;

    public FishingFlash(double d, FishingColor color, double d2) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.center = d;
        this.color = color;
        this.started = d2;
    }

    public final double getCenter() {
        return this.center;
    }

    public final FishingColor getColor() {
        return this.color;
    }

    public final double getStarted() {
        return this.started;
    }
}

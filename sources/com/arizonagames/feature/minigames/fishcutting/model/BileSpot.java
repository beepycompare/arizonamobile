package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/BileSpot;", "", "x", "", "y", "radius", "hit", "", "<init>", "(DDDZ)V", "getX", "()D", "getY", "getRadius", "getHit", "()Z", "setHit", "(Z)V", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BileSpot {
    private boolean hit;
    private final double radius;
    private final double x;
    private final double y;

    public BileSpot(double d, double d2, double d3, boolean z) {
        this.x = d;
        this.y = d2;
        this.radius = d3;
        this.hit = z;
    }

    public BileSpot(double d, double d2, double d3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, d3, (i & 8) != 0 ? false : z);
    }

    public final boolean getHit() {
        return this.hit;
    }

    public final double getRadius() {
        return this.radius;
    }

    public final double getX() {
        return this.x;
    }

    public final double getY() {
        return this.y;
    }

    public final void setHit(boolean z) {
        this.hit = z;
    }
}

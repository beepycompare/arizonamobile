package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/RoeJar;", "", "x", "", "y", "radius", "<init>", "(DDD)V", "getX", "()D", "getY", "getRadius", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RoeJar {
    private final double radius;
    private final double x;
    private final double y;

    public static RoeJar copy$default(RoeJar roeJar, double d, double d2, double d3, int i, Object obj) {
        if ((i & 1) != 0) {
            d = roeJar.x;
        }
        double d4 = d;
        if ((i & 2) != 0) {
            d2 = roeJar.y;
        }
        double d5 = d2;
        if ((i & 4) != 0) {
            d3 = roeJar.radius;
        }
        return roeJar.copy(d4, d5, d3);
    }

    public final double component1() {
        return this.x;
    }

    public final double component2() {
        return this.y;
    }

    public final double component3() {
        return this.radius;
    }

    public final RoeJar copy(double d, double d2, double d3) {
        return new RoeJar(d, d2, d3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RoeJar) {
            RoeJar roeJar = (RoeJar) obj;
            return Double.compare(this.x, roeJar.x) == 0 && Double.compare(this.y, roeJar.y) == 0 && Double.compare(this.radius, roeJar.radius) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (((Double.hashCode(this.x) * 31) + Double.hashCode(this.y)) * 31) + Double.hashCode(this.radius);
    }

    public String toString() {
        double d = this.x;
        double d2 = this.y;
        return "RoeJar(x=" + d + ", y=" + d2 + ", radius=" + this.radius + ")";
    }

    public RoeJar(double d, double d2, double d3) {
        this.x = d;
        this.y = d2;
        this.radius = d3;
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
}

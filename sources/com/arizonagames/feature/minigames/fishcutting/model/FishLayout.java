package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/FishLayout;", "", "length", "", "clipWidth", "clipLeft", "<init>", "(DDD)V", "getLength", "()D", "getClipWidth", "getClipLeft", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishLayout {
    private final double clipLeft;
    private final double clipWidth;
    private final double length;

    public static FishLayout copy$default(FishLayout fishLayout, double d, double d2, double d3, int i, Object obj) {
        if ((i & 1) != 0) {
            d = fishLayout.length;
        }
        double d4 = d;
        if ((i & 2) != 0) {
            d2 = fishLayout.clipWidth;
        }
        double d5 = d2;
        if ((i & 4) != 0) {
            d3 = fishLayout.clipLeft;
        }
        return fishLayout.copy(d4, d5, d3);
    }

    public final double component1() {
        return this.length;
    }

    public final double component2() {
        return this.clipWidth;
    }

    public final double component3() {
        return this.clipLeft;
    }

    public final FishLayout copy(double d, double d2, double d3) {
        return new FishLayout(d, d2, d3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FishLayout) {
            FishLayout fishLayout = (FishLayout) obj;
            return Double.compare(this.length, fishLayout.length) == 0 && Double.compare(this.clipWidth, fishLayout.clipWidth) == 0 && Double.compare(this.clipLeft, fishLayout.clipLeft) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (((Double.hashCode(this.length) * 31) + Double.hashCode(this.clipWidth)) * 31) + Double.hashCode(this.clipLeft);
    }

    public String toString() {
        double d = this.length;
        double d2 = this.clipWidth;
        return "FishLayout(length=" + d + ", clipWidth=" + d2 + ", clipLeft=" + this.clipLeft + ")";
    }

    public FishLayout(double d, double d2, double d3) {
        this.length = d;
        this.clipWidth = d2;
        this.clipLeft = d3;
    }

    public final double getClipLeft() {
        return this.clipLeft;
    }

    public final double getClipWidth() {
        return this.clipWidth;
    }

    public final double getLength() {
        return this.length;
    }
}

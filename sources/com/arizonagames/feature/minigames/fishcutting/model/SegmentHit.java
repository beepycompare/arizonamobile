package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/SegmentHit;", "", "x", "", "y", "linePosition", "<init>", "(DDD)V", "getX", "()D", "getY", "getLinePosition", "point", "Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "getPoint", "()Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SegmentHit {
    private final double linePosition;
    private final double x;
    private final double y;

    public static SegmentHit copy$default(SegmentHit segmentHit, double d, double d2, double d3, int i, Object obj) {
        if ((i & 1) != 0) {
            d = segmentHit.x;
        }
        double d4 = d;
        if ((i & 2) != 0) {
            d2 = segmentHit.y;
        }
        double d5 = d2;
        if ((i & 4) != 0) {
            d3 = segmentHit.linePosition;
        }
        return segmentHit.copy(d4, d5, d3);
    }

    public final double component1() {
        return this.x;
    }

    public final double component2() {
        return this.y;
    }

    public final double component3() {
        return this.linePosition;
    }

    public final SegmentHit copy(double d, double d2, double d3) {
        return new SegmentHit(d, d2, d3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SegmentHit) {
            SegmentHit segmentHit = (SegmentHit) obj;
            return Double.compare(this.x, segmentHit.x) == 0 && Double.compare(this.y, segmentHit.y) == 0 && Double.compare(this.linePosition, segmentHit.linePosition) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (((Double.hashCode(this.x) * 31) + Double.hashCode(this.y)) * 31) + Double.hashCode(this.linePosition);
    }

    public String toString() {
        double d = this.x;
        double d2 = this.y;
        return "SegmentHit(x=" + d + ", y=" + d2 + ", linePosition=" + this.linePosition + ")";
    }

    public SegmentHit(double d, double d2, double d3) {
        this.x = d;
        this.y = d2;
        this.linePosition = d3;
    }

    public final double getLinePosition() {
        return this.linePosition;
    }

    public final double getX() {
        return this.x;
    }

    public final double getY() {
        return this.y;
    }

    public final BoardPoint getPoint() {
        return new BoardPoint(this.x, this.y);
    }
}

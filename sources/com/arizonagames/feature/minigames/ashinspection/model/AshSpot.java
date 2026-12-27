package com.arizonagames.feature.minigames.ashinspection.model;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/model/AshSpot;", "", "x", "", "y", "size", "<init>", "(FFF)V", "getX", "()F", "getY", "getSize", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AshSpot {
    private final float size;
    private final float x;
    private final float y;

    public static AshSpot copy$default(AshSpot ashSpot, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            f = ashSpot.x;
        }
        if ((i & 2) != 0) {
            f2 = ashSpot.y;
        }
        if ((i & 4) != 0) {
            f3 = ashSpot.size;
        }
        return ashSpot.copy(f, f2, f3);
    }

    public final float component1() {
        return this.x;
    }

    public final float component2() {
        return this.y;
    }

    public final float component3() {
        return this.size;
    }

    public final AshSpot copy(float f, float f2, float f3) {
        return new AshSpot(f, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AshSpot) {
            AshSpot ashSpot = (AshSpot) obj;
            return Float.compare(this.x, ashSpot.x) == 0 && Float.compare(this.y, ashSpot.y) == 0 && Float.compare(this.size, ashSpot.size) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (((Float.hashCode(this.x) * 31) + Float.hashCode(this.y)) * 31) + Float.hashCode(this.size);
    }

    public String toString() {
        float f = this.x;
        float f2 = this.y;
        return "AshSpot(x=" + f + ", y=" + f2 + ", size=" + this.size + ")";
    }

    public AshSpot(float f, float f2, float f3) {
        this.x = f;
        this.y = f2;
        this.size = f3;
    }

    public final float getSize() {
        return this.size;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }
}

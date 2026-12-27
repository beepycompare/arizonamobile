package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/FishProfile;", "", "middle", "", "halfHeight", "<init>", "(DD)V", "getMiddle", "()D", "getHalfHeight", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishProfile {
    private final double halfHeight;
    private final double middle;

    public static FishProfile copy$default(FishProfile fishProfile, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = fishProfile.middle;
        }
        if ((i & 2) != 0) {
            d2 = fishProfile.halfHeight;
        }
        return fishProfile.copy(d, d2);
    }

    public final double component1() {
        return this.middle;
    }

    public final double component2() {
        return this.halfHeight;
    }

    public final FishProfile copy(double d, double d2) {
        return new FishProfile(d, d2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FishProfile) {
            FishProfile fishProfile = (FishProfile) obj;
            return Double.compare(this.middle, fishProfile.middle) == 0 && Double.compare(this.halfHeight, fishProfile.halfHeight) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (Double.hashCode(this.middle) * 31) + Double.hashCode(this.halfHeight);
    }

    public String toString() {
        double d = this.middle;
        return "FishProfile(middle=" + d + ", halfHeight=" + this.halfHeight + ")";
    }

    public FishProfile(double d, double d2) {
        this.middle = d;
        this.halfHeight = d2;
    }

    public final double getHalfHeight() {
        return this.halfHeight;
    }

    public final double getMiddle() {
        return this.middle;
    }
}

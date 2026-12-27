package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/FishMeta;", "", "ar", "", "axis", "mid", "", "half", "crop", "", "<init>", "(DD[D[D[I)V", "getAr", "()D", "getAxis", "getMid", "()[D", "getHalf", "getCrop", "()[I", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishMeta {
    private final double ar;
    private final double axis;
    private final int[] crop;
    private final double[] half;
    private final double[] mid;

    public FishMeta(double d, double d2, double[] mid, double[] half, int[] crop) {
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(half, "half");
        Intrinsics.checkNotNullParameter(crop, "crop");
        this.ar = d;
        this.axis = d2;
        this.mid = mid;
        this.half = half;
        this.crop = crop;
    }

    public final double getAr() {
        return this.ar;
    }

    public final double getAxis() {
        return this.axis;
    }

    public final double[] getMid() {
        return this.mid;
    }

    public final double[] getHalf() {
        return this.half;
    }

    public final int[] getCrop() {
        return this.crop;
    }
}

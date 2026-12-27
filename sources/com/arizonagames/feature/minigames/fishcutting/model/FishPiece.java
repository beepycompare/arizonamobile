package com.arizonagames.feature.minigames.fishcutting.model;

import androidx.constraintlayout.motion.widget.Key;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/FishPiece;", "Lcom/arizonagames/feature/minigames/fishcutting/model/FlyingBody;", "x", "", "y", "length", "velocityX", "velocityY", Key.ROTATION, "rotationSpeed", "x0", "x1", "<init>", "(DDDDDDDDD)V", "getLength", "()D", "getX0", "getX1", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishPiece extends FlyingBody {
    private final double length;
    private final double x0;
    private final double x1;

    public FishPiece(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        super(d, d2, d4, d5, d6, d7);
        this.length = d3;
        this.x0 = d8;
        this.x1 = d9;
    }

    public final double getLength() {
        return this.length;
    }

    public final double getX0() {
        return this.x0;
    }

    public final double getX1() {
        return this.x1;
    }
}

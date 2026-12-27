package com.arizonagames.feature.minigames.fishcutting.model;

import androidx.constraintlayout.motion.widget.Key;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/Obstacle;", "Lcom/arizonagames/feature/minigames/fishcutting/model/FlyingBody;", "x", "", "y", "velocityX", "velocityY", Key.ROTATION, "rotationSpeed", "radius", "type", "Lcom/arizonagames/feature/minigames/fishcutting/model/ObstacleType;", "hit", "", "<init>", "(DDDDDDDLcom/arizonagames/feature/minigames/fishcutting/model/ObstacleType;Z)V", "getRadius", "()D", "getType", "()Lcom/arizonagames/feature/minigames/fishcutting/model/ObstacleType;", "getHit", "()Z", "setHit", "(Z)V", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class Obstacle extends FlyingBody {
    private boolean hit;
    private final double radius;
    private final ObstacleType type;

    public Obstacle(double d, double d2, double d3, double d4, double d5, double d6, double d7, ObstacleType type, boolean z) {
        super(d, d2, d3, d4, d5, d6);
        Intrinsics.checkNotNullParameter(type, "type");
        this.radius = d7;
        this.type = type;
        this.hit = z;
    }

    public Obstacle(double d, double d2, double d3, double d4, double d5, double d6, double d7, ObstacleType obstacleType, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, d3, d4, d5, d6, d7, obstacleType, (i & 256) != 0 ? false : z);
    }

    public final double getRadius() {
        return this.radius;
    }

    public final ObstacleType getType() {
        return this.type;
    }

    public final boolean getHit() {
        return this.hit;
    }

    public final void setHit(boolean z) {
        this.hit = z;
    }
}

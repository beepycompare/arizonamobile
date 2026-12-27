package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0013\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/RoeEgg;", "", "x", "", "y", "velocityX", "velocityY", "life", "<init>", "(DDDDD)V", "getX", "()D", "setX", "(D)V", "getY", "setY", "getVelocityX", "setVelocityX", "getVelocityY", "setVelocityY", "getLife", "setLife", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RoeEgg {
    private double life;
    private double velocityX;
    private double velocityY;
    private double x;
    private double y;

    public RoeEgg(double d, double d2, double d3, double d4, double d5) {
        this.x = d;
        this.y = d2;
        this.velocityX = d3;
        this.velocityY = d4;
        this.life = d5;
    }

    public final double getLife() {
        return this.life;
    }

    public final double getVelocityX() {
        return this.velocityX;
    }

    public final double getVelocityY() {
        return this.velocityY;
    }

    public final double getX() {
        return this.x;
    }

    public final double getY() {
        return this.y;
    }

    public final void setLife(double d) {
        this.life = d;
    }

    public final void setVelocityX(double d) {
        this.velocityX = d;
    }

    public final void setVelocityY(double d) {
        this.velocityY = d;
    }

    public final void setX(double d) {
        this.x = d;
    }

    public final void setY(double d) {
        this.y = d;
    }
}

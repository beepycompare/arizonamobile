package com.arizonagames.feature.minigames.fishcutting.model;

import androidx.constraintlayout.motion.widget.Key;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/FlyingBody;", "Lcom/arizonagames/feature/minigames/fishcutting/model/Placed;", "x", "", "y", "velocityX", "velocityY", Key.ROTATION, "rotationSpeed", "<init>", "(DDDDDD)V", "getX", "()D", "setX", "(D)V", "getY", "setY", "getVelocityX", "setVelocityX", "getVelocityY", "setVelocityY", "getRotation", "setRotation", "getRotationSpeed", "setRotationSpeed", "step", "", "gravity", "delta", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public class FlyingBody implements Placed {
    private double rotation;
    private double rotationSpeed;
    private double velocityX;
    private double velocityY;
    private double x;
    private double y;

    public FlyingBody(double d, double d2, double d3, double d4, double d5, double d6) {
        this.x = d;
        this.y = d2;
        this.velocityX = d3;
        this.velocityY = d4;
        this.rotation = d5;
        this.rotationSpeed = d6;
    }

    @Override
    public final double getX() {
        return this.x;
    }

    public final void setX(double d) {
        this.x = d;
    }

    @Override
    public final double getY() {
        return this.y;
    }

    public final void setY(double d) {
        this.y = d;
    }

    public final double getVelocityX() {
        return this.velocityX;
    }

    public final void setVelocityX(double d) {
        this.velocityX = d;
    }

    public final double getVelocityY() {
        return this.velocityY;
    }

    public final void setVelocityY(double d) {
        this.velocityY = d;
    }

    @Override
    public final double getRotation() {
        return this.rotation;
    }

    public final void setRotation(double d) {
        this.rotation = d;
    }

    public final double getRotationSpeed() {
        return this.rotationSpeed;
    }

    public final void setRotationSpeed(double d) {
        this.rotationSpeed = d;
    }

    public final void step(double d, double d2) {
        double d3 = this.velocityY + (d * d2);
        this.velocityY = d3;
        this.x += this.velocityX * d2;
        this.y += d3 * d2;
        this.rotation += this.rotationSpeed * d2;
    }
}

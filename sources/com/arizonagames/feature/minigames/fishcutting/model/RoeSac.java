package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\fR\u001a\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000eR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\f\"\u0004\b,\u0010\u000eR\u001a\u0010-\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\f\"\u0004\b/\u0010\u000eR\u001a\u00100\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\f\"\u0004\b2\u0010\u000eR\u001a\u00103\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\f\"\u0004\b5\u0010\u000eR\u001a\u00106\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\f\"\u0004\b8\u0010\u000eR\u001a\u00109\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\f\"\u0004\b;\u0010\u000e¨\u0006<"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/RoeSac;", "", "x", "", "y", "homeX", "homeY", "radiusX", "radiusY", "<init>", "(DDDDDD)V", "getX", "()D", "setX", "(D)V", "getY", "setY", "getHomeX", "getHomeY", "getRadiusX", "getRadiusY", "targetX", "getTargetX", "setTargetX", "targetY", "getTargetY", "setTargetY", "tension", "getTension", "setTension", "grabbed", "", "getGrabbed", "()Z", "setGrabbed", "(Z)V", "torn", "", "getTorn", "()I", "setTorn", "(I)V", "angle", "getAngle", "setAngle", "squish", "getSquish", "setSquish", "wobble", "getWobble", "setWobble", "wobbleSpeed", "getWobbleSpeed", "setWobbleSpeed", "offsetX", "getOffsetX", "setOffsetX", "offsetY", "getOffsetY", "setOffsetY", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RoeSac {
    private double angle;
    private boolean grabbed;
    private final double homeX;
    private final double homeY;
    private double offsetX;
    private double offsetY;
    private final double radiusX;
    private final double radiusY;
    private double squish;
    private double targetX;
    private double targetY;
    private double tension;
    private int torn;
    private double wobble;
    private double wobbleSpeed;
    private double x;
    private double y;

    public RoeSac(double d, double d2, double d3, double d4, double d5, double d6) {
        this.x = d;
        this.y = d2;
        this.homeX = d3;
        this.homeY = d4;
        this.radiusX = d5;
        this.radiusY = d6;
        this.targetX = d;
        this.targetY = d2;
    }

    public final double getX() {
        return this.x;
    }

    public final void setX(double d) {
        this.x = d;
    }

    public final double getY() {
        return this.y;
    }

    public final void setY(double d) {
        this.y = d;
    }

    public final double getHomeX() {
        return this.homeX;
    }

    public final double getHomeY() {
        return this.homeY;
    }

    public final double getRadiusX() {
        return this.radiusX;
    }

    public final double getRadiusY() {
        return this.radiusY;
    }

    public final double getTargetX() {
        return this.targetX;
    }

    public final void setTargetX(double d) {
        this.targetX = d;
    }

    public final double getTargetY() {
        return this.targetY;
    }

    public final void setTargetY(double d) {
        this.targetY = d;
    }

    public final double getTension() {
        return this.tension;
    }

    public final void setTension(double d) {
        this.tension = d;
    }

    public final boolean getGrabbed() {
        return this.grabbed;
    }

    public final void setGrabbed(boolean z) {
        this.grabbed = z;
    }

    public final int getTorn() {
        return this.torn;
    }

    public final void setTorn(int i) {
        this.torn = i;
    }

    public final double getAngle() {
        return this.angle;
    }

    public final void setAngle(double d) {
        this.angle = d;
    }

    public final double getSquish() {
        return this.squish;
    }

    public final void setSquish(double d) {
        this.squish = d;
    }

    public final double getWobble() {
        return this.wobble;
    }

    public final void setWobble(double d) {
        this.wobble = d;
    }

    public final double getWobbleSpeed() {
        return this.wobbleSpeed;
    }

    public final void setWobbleSpeed(double d) {
        this.wobbleSpeed = d;
    }

    public final double getOffsetX() {
        return this.offsetX;
    }

    public final void setOffsetX(double d) {
        this.offsetX = d;
    }

    public final double getOffsetY() {
        return this.offsetY;
    }

    public final void setOffsetY(double d) {
        this.offsetY = d;
    }
}

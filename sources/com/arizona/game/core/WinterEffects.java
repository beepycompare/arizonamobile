package com.arizona.game.core;
public final class WinterEffects {
    public static native boolean isColdBreathEnabled();

    public static native boolean isFootstepSoundsRedirected();

    public static native boolean isSnowDriftsEnabled();

    public static native boolean isSnowSurfaceDustEnabled();

    public static native boolean isSnowSurfaceEffectsEnabled();

    public static native boolean isVehicleSkidSoundsRedirected();

    public static native void redirectFootstepSounds(boolean z);

    public static native void redirectVehicleSkidSounds(boolean z);

    public static native void setColdBreath(boolean z);

    public static native void setSnowDrifts(boolean z);

    public static native void setSnowSurfaceDust(boolean z);

    public static native void setSnowSurfaceEffects(boolean z);

    private WinterEffects() {
    }
}

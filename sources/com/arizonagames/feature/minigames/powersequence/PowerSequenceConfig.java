package com.arizonagames.feature.minigames.powersequence;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.minigames.MinigameAppearance;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceConfig;", "", "appearance", "Lru/mrlargha/commonui/minigames/MinigameAppearance;", "assets", "Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceAssets;", "<init>", "(Lru/mrlargha/commonui/minigames/MinigameAppearance;Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceAssets;)V", "getAppearance", "()Lru/mrlargha/commonui/minigames/MinigameAppearance;", "getAssets", "()Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceAssets;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "power-sequence"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PowerSequenceConfig {
    private final MinigameAppearance appearance;
    private final PowerSequenceAssets assets;

    public PowerSequenceConfig() {
        this(null, null, 3, null);
    }

    public static PowerSequenceConfig copy$default(PowerSequenceConfig powerSequenceConfig, MinigameAppearance minigameAppearance, PowerSequenceAssets powerSequenceAssets, int i, Object obj) {
        if ((i & 1) != 0) {
            minigameAppearance = powerSequenceConfig.appearance;
        }
        if ((i & 2) != 0) {
            powerSequenceAssets = powerSequenceConfig.assets;
        }
        return powerSequenceConfig.copy(minigameAppearance, powerSequenceAssets);
    }

    public final MinigameAppearance component1() {
        return this.appearance;
    }

    public final PowerSequenceAssets component2() {
        return this.assets;
    }

    public final PowerSequenceConfig copy(MinigameAppearance appearance, PowerSequenceAssets assets) {
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        Intrinsics.checkNotNullParameter(assets, "assets");
        return new PowerSequenceConfig(appearance, assets);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PowerSequenceConfig) {
            PowerSequenceConfig powerSequenceConfig = (PowerSequenceConfig) obj;
            return Intrinsics.areEqual(this.appearance, powerSequenceConfig.appearance) && Intrinsics.areEqual(this.assets, powerSequenceConfig.assets);
        }
        return false;
    }

    public int hashCode() {
        return (this.appearance.hashCode() * 31) + this.assets.hashCode();
    }

    public String toString() {
        MinigameAppearance minigameAppearance = this.appearance;
        return "PowerSequenceConfig(appearance=" + minigameAppearance + ", assets=" + this.assets + ")";
    }

    public PowerSequenceConfig(MinigameAppearance appearance, PowerSequenceAssets assets) {
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        Intrinsics.checkNotNullParameter(assets, "assets");
        this.appearance = appearance;
        this.assets = assets;
    }

    public PowerSequenceConfig(MinigameAppearance minigameAppearance, PowerSequenceAssets powerSequenceAssets, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? PowerSequenceConfigKt.defaultPowerSequenceAppearance : minigameAppearance, (i & 2) != 0 ? PowerSequenceConfigKt.defaultPowerSequenceAssets : powerSequenceAssets);
    }

    public final MinigameAppearance getAppearance() {
        return this.appearance;
    }

    public final PowerSequenceAssets getAssets() {
        return this.assets;
    }
}

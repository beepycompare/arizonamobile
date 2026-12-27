package com.arizonagames.feature.minigames.powersequence;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.minigames.MinigameAppearance;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003J=\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceConfig;", "", "appearance", "Lru/mrlargha/commonui/minigames/MinigameAppearance;", "assets", "Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceAssets;", "rounds", "", "crystals", "Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceCrystals;", "stageStyle", "Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceStageStyle;", "<init>", "(Lru/mrlargha/commonui/minigames/MinigameAppearance;Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceAssets;ILcom/arizonagames/feature/minigames/powersequence/PowerSequenceCrystals;Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceStageStyle;)V", "getAppearance", "()Lru/mrlargha/commonui/minigames/MinigameAppearance;", "getAssets", "()Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceAssets;", "getRounds", "()I", "getCrystals", "()Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceCrystals;", "getStageStyle", "()Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceStageStyle;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "power-sequence"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PowerSequenceConfig {
    public static final Companion Companion = new Companion(null);
    public static final int DEFAULT_ROUNDS = 8;
    public static final int VISUAL_TYPE_DEFAULT = 0;
    public static final int VISUAL_TYPE_GRID = 1;
    public static final int VISUAL_TYPE_SUBSTATION = 2;
    private final MinigameAppearance appearance;
    private final PowerSequenceAssets assets;
    private final PowerSequenceCrystals crystals;
    private final int rounds;
    private final PowerSequenceStageStyle stageStyle;

    public PowerSequenceConfig() {
        this(null, null, 0, null, null, 31, null);
    }

    public static PowerSequenceConfig copy$default(PowerSequenceConfig powerSequenceConfig, MinigameAppearance minigameAppearance, PowerSequenceAssets powerSequenceAssets, int i, PowerSequenceCrystals powerSequenceCrystals, PowerSequenceStageStyle powerSequenceStageStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            minigameAppearance = powerSequenceConfig.appearance;
        }
        if ((i2 & 2) != 0) {
            powerSequenceAssets = powerSequenceConfig.assets;
        }
        if ((i2 & 4) != 0) {
            i = powerSequenceConfig.rounds;
        }
        if ((i2 & 8) != 0) {
            powerSequenceCrystals = powerSequenceConfig.crystals;
        }
        if ((i2 & 16) != 0) {
            powerSequenceStageStyle = powerSequenceConfig.stageStyle;
        }
        PowerSequenceStageStyle powerSequenceStageStyle2 = powerSequenceStageStyle;
        int i3 = i;
        return powerSequenceConfig.copy(minigameAppearance, powerSequenceAssets, i3, powerSequenceCrystals, powerSequenceStageStyle2);
    }

    public final MinigameAppearance component1() {
        return this.appearance;
    }

    public final PowerSequenceAssets component2() {
        return this.assets;
    }

    public final int component3() {
        return this.rounds;
    }

    public final PowerSequenceCrystals component4() {
        return this.crystals;
    }

    public final PowerSequenceStageStyle component5() {
        return this.stageStyle;
    }

    public final PowerSequenceConfig copy(MinigameAppearance appearance, PowerSequenceAssets assets, int i, PowerSequenceCrystals powerSequenceCrystals, PowerSequenceStageStyle stageStyle) {
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(stageStyle, "stageStyle");
        return new PowerSequenceConfig(appearance, assets, i, powerSequenceCrystals, stageStyle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PowerSequenceConfig) {
            PowerSequenceConfig powerSequenceConfig = (PowerSequenceConfig) obj;
            return Intrinsics.areEqual(this.appearance, powerSequenceConfig.appearance) && Intrinsics.areEqual(this.assets, powerSequenceConfig.assets) && this.rounds == powerSequenceConfig.rounds && Intrinsics.areEqual(this.crystals, powerSequenceConfig.crystals) && Intrinsics.areEqual(this.stageStyle, powerSequenceConfig.stageStyle);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((this.appearance.hashCode() * 31) + this.assets.hashCode()) * 31) + Integer.hashCode(this.rounds)) * 31;
        PowerSequenceCrystals powerSequenceCrystals = this.crystals;
        return ((hashCode + (powerSequenceCrystals == null ? 0 : powerSequenceCrystals.hashCode())) * 31) + this.stageStyle.hashCode();
    }

    public String toString() {
        MinigameAppearance minigameAppearance = this.appearance;
        PowerSequenceAssets powerSequenceAssets = this.assets;
        int i = this.rounds;
        PowerSequenceCrystals powerSequenceCrystals = this.crystals;
        return "PowerSequenceConfig(appearance=" + minigameAppearance + ", assets=" + powerSequenceAssets + ", rounds=" + i + ", crystals=" + powerSequenceCrystals + ", stageStyle=" + this.stageStyle + ")";
    }

    public PowerSequenceConfig(MinigameAppearance appearance, PowerSequenceAssets assets, int i, PowerSequenceCrystals powerSequenceCrystals, PowerSequenceStageStyle stageStyle) {
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(stageStyle, "stageStyle");
        this.appearance = appearance;
        this.assets = assets;
        this.rounds = i;
        this.crystals = powerSequenceCrystals;
        this.stageStyle = stageStyle;
    }

    public PowerSequenceConfig(MinigameAppearance minigameAppearance, PowerSequenceAssets powerSequenceAssets, int i, PowerSequenceCrystals powerSequenceCrystals, PowerSequenceStageStyle powerSequenceStageStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? PowerSequenceConfigKt.defaultPowerSequenceAppearance : minigameAppearance, (i2 & 2) != 0 ? PowerSequenceConfigKt.defaultPowerSequenceAssets : powerSequenceAssets, (i2 & 4) != 0 ? 8 : i, (i2 & 8) != 0 ? null : powerSequenceCrystals, (i2 & 16) != 0 ? new PowerSequenceStageStyle(0.0f, 0.0f, 0.0f, 0.0f, null, 0, 63, null) : powerSequenceStageStyle);
    }

    public final MinigameAppearance getAppearance() {
        return this.appearance;
    }

    public final PowerSequenceAssets getAssets() {
        return this.assets;
    }

    public final int getRounds() {
        return this.rounds;
    }

    public final PowerSequenceCrystals getCrystals() {
        return this.crystals;
    }

    public final PowerSequenceStageStyle getStageStyle() {
        return this.stageStyle;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceConfig$Companion;", "", "<init>", "()V", "DEFAULT_ROUNDS", "", "VISUAL_TYPE_DEFAULT", "VISUAL_TYPE_GRID", "VISUAL_TYPE_SUBSTATION", "forVisualType", "Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceConfig;", "type", "crystalConfig", "rounds", "power-sequence"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PowerSequenceConfig forVisualType(int i) {
            if (i != 1) {
                if (i == 2) {
                    return crystalConfig(4);
                }
                return new PowerSequenceConfig(null, null, 0, null, null, 31, null);
            }
            return crystalConfig(6);
        }

        private final PowerSequenceConfig crystalConfig(int i) {
            MinigameAppearance minigameAppearance;
            PowerSequenceAssets powerSequenceAssets;
            PowerSequenceCrystals powerSequenceCrystals;
            PowerSequenceStageStyle powerSequenceStageStyle;
            minigameAppearance = PowerSequenceConfigKt.crystalAppearance;
            powerSequenceAssets = PowerSequenceConfigKt.crystalAssets;
            powerSequenceCrystals = PowerSequenceConfigKt.crystals;
            powerSequenceStageStyle = PowerSequenceConfigKt.crystalStageStyle;
            return new PowerSequenceConfig(minigameAppearance, powerSequenceAssets, i, powerSequenceCrystals, powerSequenceStageStyle);
        }
    }
}

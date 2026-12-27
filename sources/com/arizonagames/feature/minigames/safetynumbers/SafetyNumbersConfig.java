package com.arizonagames.feature.minigames.safetynumbers;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.minigames.MinigameAppearance;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/arizonagames/feature/minigames/safetynumbers/SafetyNumbersConfig;", "", "appearance", "Lru/mrlargha/commonui/minigames/MinigameAppearance;", "assets", "Lcom/arizonagames/feature/minigames/safetynumbers/SafetyNumbersAssets;", "<init>", "(Lru/mrlargha/commonui/minigames/MinigameAppearance;Lcom/arizonagames/feature/minigames/safetynumbers/SafetyNumbersAssets;)V", "getAppearance", "()Lru/mrlargha/commonui/minigames/MinigameAppearance;", "getAssets", "()Lcom/arizonagames/feature/minigames/safetynumbers/SafetyNumbersAssets;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "safety-numbers"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SafetyNumbersConfig {
    public static final Companion Companion = new Companion(null);
    public static final int VISUAL_TYPE_DEFAULT = 0;
    public static final int VISUAL_TYPE_WORKSHOP = 1;
    private final MinigameAppearance appearance;
    private final SafetyNumbersAssets assets;

    public SafetyNumbersConfig() {
        this(null, null, 3, null);
    }

    public static SafetyNumbersConfig copy$default(SafetyNumbersConfig safetyNumbersConfig, MinigameAppearance minigameAppearance, SafetyNumbersAssets safetyNumbersAssets, int i, Object obj) {
        if ((i & 1) != 0) {
            minigameAppearance = safetyNumbersConfig.appearance;
        }
        if ((i & 2) != 0) {
            safetyNumbersAssets = safetyNumbersConfig.assets;
        }
        return safetyNumbersConfig.copy(minigameAppearance, safetyNumbersAssets);
    }

    public final MinigameAppearance component1() {
        return this.appearance;
    }

    public final SafetyNumbersAssets component2() {
        return this.assets;
    }

    public final SafetyNumbersConfig copy(MinigameAppearance appearance, SafetyNumbersAssets assets) {
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        Intrinsics.checkNotNullParameter(assets, "assets");
        return new SafetyNumbersConfig(appearance, assets);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SafetyNumbersConfig) {
            SafetyNumbersConfig safetyNumbersConfig = (SafetyNumbersConfig) obj;
            return Intrinsics.areEqual(this.appearance, safetyNumbersConfig.appearance) && Intrinsics.areEqual(this.assets, safetyNumbersConfig.assets);
        }
        return false;
    }

    public int hashCode() {
        return (this.appearance.hashCode() * 31) + this.assets.hashCode();
    }

    public String toString() {
        MinigameAppearance minigameAppearance = this.appearance;
        return "SafetyNumbersConfig(appearance=" + minigameAppearance + ", assets=" + this.assets + ")";
    }

    public SafetyNumbersConfig(MinigameAppearance appearance, SafetyNumbersAssets assets) {
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        Intrinsics.checkNotNullParameter(assets, "assets");
        this.appearance = appearance;
        this.assets = assets;
    }

    public SafetyNumbersConfig(MinigameAppearance minigameAppearance, SafetyNumbersAssets safetyNumbersAssets, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SafetyNumbersConfigKt.defaultSafetyNumbersAppearance : minigameAppearance, (i & 2) != 0 ? SafetyNumbersConfigKt.defaultSafetyNumbersAssets : safetyNumbersAssets);
    }

    public final MinigameAppearance getAppearance() {
        return this.appearance;
    }

    public final SafetyNumbersAssets getAssets() {
        return this.assets;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/arizonagames/feature/minigames/safetynumbers/SafetyNumbersConfig$Companion;", "", "<init>", "()V", "VISUAL_TYPE_DEFAULT", "", "VISUAL_TYPE_WORKSHOP", "forVisualType", "Lcom/arizonagames/feature/minigames/safetynumbers/SafetyNumbersConfig;", "type", "safety-numbers"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SafetyNumbersConfig forVisualType(int i) {
            MinigameAppearance minigameAppearance;
            SafetyNumbersAssets safetyNumbersAssets;
            if (i == 1) {
                minigameAppearance = SafetyNumbersConfigKt.workshopSafetyNumbersAppearance;
                safetyNumbersAssets = SafetyNumbersConfigKt.defaultSafetyNumbersAssets;
                return new SafetyNumbersConfig(minigameAppearance, SafetyNumbersAssets.copy$default(safetyNumbersAssets, 0, 0, 0, 0, 0, 0, true, Integer.valueOf(R.drawable.safety_numbers_v1_board), 63, null));
            }
            return new SafetyNumbersConfig(null, null, 3, null);
        }
    }
}

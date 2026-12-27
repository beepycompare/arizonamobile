package com.arizonagames.feature.minigames.conesorting;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.minigames.MinigameAppearance;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/minigames/conesorting/ConeSortingConfig;", "", "appearance", "Lru/mrlargha/commonui/minigames/MinigameAppearance;", "assets", "Lcom/arizonagames/feature/minigames/conesorting/ConeSortingAssets;", "<init>", "(Lru/mrlargha/commonui/minigames/MinigameAppearance;Lcom/arizonagames/feature/minigames/conesorting/ConeSortingAssets;)V", "getAppearance", "()Lru/mrlargha/commonui/minigames/MinigameAppearance;", "getAssets", "()Lcom/arizonagames/feature/minigames/conesorting/ConeSortingAssets;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cone-sorting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ConeSortingConfig {
    private final MinigameAppearance appearance;
    private final ConeSortingAssets assets;

    public ConeSortingConfig() {
        this(null, null, 3, null);
    }

    public static ConeSortingConfig copy$default(ConeSortingConfig coneSortingConfig, MinigameAppearance minigameAppearance, ConeSortingAssets coneSortingAssets, int i, Object obj) {
        if ((i & 1) != 0) {
            minigameAppearance = coneSortingConfig.appearance;
        }
        if ((i & 2) != 0) {
            coneSortingAssets = coneSortingConfig.assets;
        }
        return coneSortingConfig.copy(minigameAppearance, coneSortingAssets);
    }

    public final MinigameAppearance component1() {
        return this.appearance;
    }

    public final ConeSortingAssets component2() {
        return this.assets;
    }

    public final ConeSortingConfig copy(MinigameAppearance appearance, ConeSortingAssets assets) {
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        Intrinsics.checkNotNullParameter(assets, "assets");
        return new ConeSortingConfig(appearance, assets);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConeSortingConfig) {
            ConeSortingConfig coneSortingConfig = (ConeSortingConfig) obj;
            return Intrinsics.areEqual(this.appearance, coneSortingConfig.appearance) && Intrinsics.areEqual(this.assets, coneSortingConfig.assets);
        }
        return false;
    }

    public int hashCode() {
        return (this.appearance.hashCode() * 31) + this.assets.hashCode();
    }

    public String toString() {
        MinigameAppearance minigameAppearance = this.appearance;
        return "ConeSortingConfig(appearance=" + minigameAppearance + ", assets=" + this.assets + ")";
    }

    public ConeSortingConfig(MinigameAppearance appearance, ConeSortingAssets assets) {
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        Intrinsics.checkNotNullParameter(assets, "assets");
        this.appearance = appearance;
        this.assets = assets;
    }

    public ConeSortingConfig(MinigameAppearance minigameAppearance, ConeSortingAssets coneSortingAssets, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ConeSortingConfigKt.defaultConeSortingAppearance : minigameAppearance, (i & 2) != 0 ? ConeSortingConfigKt.defaultConeSortingAssets : coneSortingAssets);
    }

    public final MinigameAppearance getAppearance() {
        return this.appearance;
    }

    public final ConeSortingAssets getAssets() {
        return this.assets;
    }
}

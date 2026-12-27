package com.arizonagames.feature.minigames.conesorting;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.minigames.MinigameAppearance;
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/arizonagames/feature/minigames/conesorting/ConeSortingConfig;", "", "appearance", "Lru/mrlargha/commonui/minigames/MinigameAppearance;", "assets", "Lcom/arizonagames/feature/minigames/conesorting/ConeSortingAssets;", "texts", "Lcom/arizonagames/feature/minigames/conesorting/ConeSortingTexts;", "<init>", "(Lru/mrlargha/commonui/minigames/MinigameAppearance;Lcom/arizonagames/feature/minigames/conesorting/ConeSortingAssets;Lcom/arizonagames/feature/minigames/conesorting/ConeSortingTexts;)V", "getAppearance", "()Lru/mrlargha/commonui/minigames/MinigameAppearance;", "getAssets", "()Lcom/arizonagames/feature/minigames/conesorting/ConeSortingAssets;", "getTexts", "()Lcom/arizonagames/feature/minigames/conesorting/ConeSortingTexts;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "cone-sorting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ConeSortingConfig {
    public static final Companion Companion = new Companion(null);
    public static final int VISUAL_TYPE_DEFAULT = 0;
    public static final int VISUAL_TYPE_FUSES = 2;
    public static final int VISUAL_TYPE_GEARS = 1;
    private final MinigameAppearance appearance;
    private final ConeSortingAssets assets;
    private final ConeSortingTexts texts;

    public ConeSortingConfig() {
        this(null, null, null, 7, null);
    }

    public static ConeSortingConfig copy$default(ConeSortingConfig coneSortingConfig, MinigameAppearance minigameAppearance, ConeSortingAssets coneSortingAssets, ConeSortingTexts coneSortingTexts, int i, Object obj) {
        if ((i & 1) != 0) {
            minigameAppearance = coneSortingConfig.appearance;
        }
        if ((i & 2) != 0) {
            coneSortingAssets = coneSortingConfig.assets;
        }
        if ((i & 4) != 0) {
            coneSortingTexts = coneSortingConfig.texts;
        }
        return coneSortingConfig.copy(minigameAppearance, coneSortingAssets, coneSortingTexts);
    }

    public final MinigameAppearance component1() {
        return this.appearance;
    }

    public final ConeSortingAssets component2() {
        return this.assets;
    }

    public final ConeSortingTexts component3() {
        return this.texts;
    }

    public final ConeSortingConfig copy(MinigameAppearance appearance, ConeSortingAssets assets, ConeSortingTexts texts) {
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(texts, "texts");
        return new ConeSortingConfig(appearance, assets, texts);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConeSortingConfig) {
            ConeSortingConfig coneSortingConfig = (ConeSortingConfig) obj;
            return Intrinsics.areEqual(this.appearance, coneSortingConfig.appearance) && Intrinsics.areEqual(this.assets, coneSortingConfig.assets) && Intrinsics.areEqual(this.texts, coneSortingConfig.texts);
        }
        return false;
    }

    public int hashCode() {
        return (((this.appearance.hashCode() * 31) + this.assets.hashCode()) * 31) + this.texts.hashCode();
    }

    public String toString() {
        MinigameAppearance minigameAppearance = this.appearance;
        ConeSortingAssets coneSortingAssets = this.assets;
        return "ConeSortingConfig(appearance=" + minigameAppearance + ", assets=" + coneSortingAssets + ", texts=" + this.texts + ")";
    }

    public ConeSortingConfig(MinigameAppearance appearance, ConeSortingAssets assets, ConeSortingTexts texts) {
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(texts, "texts");
        this.appearance = appearance;
        this.assets = assets;
        this.texts = texts;
    }

    public ConeSortingConfig(MinigameAppearance minigameAppearance, ConeSortingAssets coneSortingAssets, ConeSortingTexts coneSortingTexts, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ConeSortingConfigKt.defaultConeSortingAppearance : minigameAppearance, (i & 2) != 0 ? ConeSortingConfigKt.defaultConeSortingAssets : coneSortingAssets, (i & 4) != 0 ? ConeSortingConfigKt.defaultConeSortingTexts : coneSortingTexts);
    }

    public final MinigameAppearance getAppearance() {
        return this.appearance;
    }

    public final ConeSortingAssets getAssets() {
        return this.assets;
    }

    public final ConeSortingTexts getTexts() {
        return this.texts;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/arizonagames/feature/minigames/conesorting/ConeSortingConfig$Companion;", "", "<init>", "()V", "VISUAL_TYPE_DEFAULT", "", "VISUAL_TYPE_GEARS", "VISUAL_TYPE_FUSES", "forVisualType", "Lcom/arizonagames/feature/minigames/conesorting/ConeSortingConfig;", "type", "cone-sorting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ConeSortingConfig forVisualType(int i) {
            ConeSortingConfig coneSortingConfig;
            ConeSortingConfig coneSortingConfig2;
            if (i == 1) {
                coneSortingConfig = ConeSortingConfigKt.gearsConfig;
                return coneSortingConfig;
            } else if (i == 2) {
                coneSortingConfig2 = ConeSortingConfigKt.fusesConfig;
                return coneSortingConfig2;
            } else {
                return new ConeSortingConfig(null, null, null, 7, null);
            }
        }
    }
}

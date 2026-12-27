package com.arizonagames.feature.minigames.firematch;

import android.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.minigames.MinigameAppearance;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006 "}, d2 = {"Lcom/arizonagames/feature/minigames/firematch/FireMatchConfig;", "", "appearance", "Lru/mrlargha/commonui/minigames/MinigameAppearance;", "assets", "Lcom/arizonagames/feature/minigames/firematch/FireMatchAssets;", "targetScore", "", "baseLineScore", "extraItemScore", "<init>", "(Lru/mrlargha/commonui/minigames/MinigameAppearance;Lcom/arizonagames/feature/minigames/firematch/FireMatchAssets;III)V", "getAppearance", "()Lru/mrlargha/commonui/minigames/MinigameAppearance;", "getAssets", "()Lcom/arizonagames/feature/minigames/firematch/FireMatchAssets;", "getTargetScore", "()I", "getBaseLineScore", "getExtraItemScore", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FireMatchConfig {
    private final MinigameAppearance appearance;
    private final FireMatchAssets assets;
    private final int baseLineScore;
    private final int extraItemScore;
    private final int targetScore;

    public FireMatchConfig() {
        this(null, null, 0, 0, 0, 31, null);
    }

    public static FireMatchConfig copy$default(FireMatchConfig fireMatchConfig, MinigameAppearance minigameAppearance, FireMatchAssets fireMatchAssets, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            minigameAppearance = fireMatchConfig.appearance;
        }
        if ((i4 & 2) != 0) {
            fireMatchAssets = fireMatchConfig.assets;
        }
        if ((i4 & 4) != 0) {
            i = fireMatchConfig.targetScore;
        }
        if ((i4 & 8) != 0) {
            i2 = fireMatchConfig.baseLineScore;
        }
        if ((i4 & 16) != 0) {
            i3 = fireMatchConfig.extraItemScore;
        }
        int i5 = i3;
        int i6 = i;
        return fireMatchConfig.copy(minigameAppearance, fireMatchAssets, i6, i2, i5);
    }

    public final MinigameAppearance component1() {
        return this.appearance;
    }

    public final FireMatchAssets component2() {
        return this.assets;
    }

    public final int component3() {
        return this.targetScore;
    }

    public final int component4() {
        return this.baseLineScore;
    }

    public final int component5() {
        return this.extraItemScore;
    }

    public final FireMatchConfig copy(MinigameAppearance appearance, FireMatchAssets assets, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        Intrinsics.checkNotNullParameter(assets, "assets");
        return new FireMatchConfig(appearance, assets, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FireMatchConfig) {
            FireMatchConfig fireMatchConfig = (FireMatchConfig) obj;
            return Intrinsics.areEqual(this.appearance, fireMatchConfig.appearance) && Intrinsics.areEqual(this.assets, fireMatchConfig.assets) && this.targetScore == fireMatchConfig.targetScore && this.baseLineScore == fireMatchConfig.baseLineScore && this.extraItemScore == fireMatchConfig.extraItemScore;
        }
        return false;
    }

    public int hashCode() {
        return (((((((this.appearance.hashCode() * 31) + this.assets.hashCode()) * 31) + Integer.hashCode(this.targetScore)) * 31) + Integer.hashCode(this.baseLineScore)) * 31) + Integer.hashCode(this.extraItemScore);
    }

    public String toString() {
        MinigameAppearance minigameAppearance = this.appearance;
        FireMatchAssets fireMatchAssets = this.assets;
        int i = this.targetScore;
        int i2 = this.baseLineScore;
        return "FireMatchConfig(appearance=" + minigameAppearance + ", assets=" + fireMatchAssets + ", targetScore=" + i + ", baseLineScore=" + i2 + ", extraItemScore=" + this.extraItemScore + ")";
    }

    public FireMatchConfig(MinigameAppearance appearance, FireMatchAssets assets, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        Intrinsics.checkNotNullParameter(assets, "assets");
        this.appearance = appearance;
        this.assets = assets;
        this.targetScore = i;
        this.baseLineScore = i2;
        this.extraItemScore = i3;
    }

    public FireMatchConfig(MinigameAppearance minigameAppearance, FireMatchAssets fireMatchAssets, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? new MinigameAppearance(R.string.fire_match_title, R.string.fire_match_instruction, R.drawable.fire_match_background, Color.rgb(178, 255, 96)) : minigameAppearance, (i4 & 2) != 0 ? new FireMatchAssets(0, 0, 0, 0, 15, null) : fireMatchAssets, (i4 & 4) != 0 ? 1000 : i, (i4 & 8) != 0 ? 10 : i2, (i4 & 16) != 0 ? 2 : i3);
    }

    public final MinigameAppearance getAppearance() {
        return this.appearance;
    }

    public final FireMatchAssets getAssets() {
        return this.assets;
    }

    public final int getTargetScore() {
        return this.targetScore;
    }

    public final int getBaseLineScore() {
        return this.baseLineScore;
    }

    public final int getExtraItemScore() {
        return this.extraItemScore;
    }
}

package com.arizonagames.feature.minigames.firematch;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\f\b\u0003\u0010\u0002\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0003\u0010\u0005\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0003\u0010\u0006\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0003\u0010\u0007\u001a\u00020\u0003:\u0002\b\u0004¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003JA\u0010\u0013\u001a\u00020\u00002\f\b\u0003\u0010\u0002\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0005\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0006\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0007\u001a\u00020\u0003:\u0002\b\u0004HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001b\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001b\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/arizonagames/feature/minigames/firematch/FireMatchAssets;", "", "fireTileRes", "", "Landroidx/annotation/DrawableRes;", "bombTileRes", "helmetTileRes", "extinguisherTileRes", "<init>", "(IIII)V", "getFireTileRes", "()I", "getBombTileRes", "getHelmetTileRes", "getExtinguisherTileRes", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FireMatchAssets {
    private final int bombTileRes;
    private final int extinguisherTileRes;
    private final int fireTileRes;
    private final int helmetTileRes;

    public FireMatchAssets() {
        this(0, 0, 0, 0, 15, null);
    }

    public static FireMatchAssets copy$default(FireMatchAssets fireMatchAssets, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = fireMatchAssets.fireTileRes;
        }
        if ((i5 & 2) != 0) {
            i2 = fireMatchAssets.bombTileRes;
        }
        if ((i5 & 4) != 0) {
            i3 = fireMatchAssets.helmetTileRes;
        }
        if ((i5 & 8) != 0) {
            i4 = fireMatchAssets.extinguisherTileRes;
        }
        return fireMatchAssets.copy(i, i2, i3, i4);
    }

    public final int component1() {
        return this.fireTileRes;
    }

    public final int component2() {
        return this.bombTileRes;
    }

    public final int component3() {
        return this.helmetTileRes;
    }

    public final int component4() {
        return this.extinguisherTileRes;
    }

    public final FireMatchAssets copy(int i, int i2, int i3, int i4) {
        return new FireMatchAssets(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FireMatchAssets) {
            FireMatchAssets fireMatchAssets = (FireMatchAssets) obj;
            return this.fireTileRes == fireMatchAssets.fireTileRes && this.bombTileRes == fireMatchAssets.bombTileRes && this.helmetTileRes == fireMatchAssets.helmetTileRes && this.extinguisherTileRes == fireMatchAssets.extinguisherTileRes;
        }
        return false;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.fireTileRes) * 31) + Integer.hashCode(this.bombTileRes)) * 31) + Integer.hashCode(this.helmetTileRes)) * 31) + Integer.hashCode(this.extinguisherTileRes);
    }

    public String toString() {
        int i = this.fireTileRes;
        int i2 = this.bombTileRes;
        int i3 = this.helmetTileRes;
        return "FireMatchAssets(fireTileRes=" + i + ", bombTileRes=" + i2 + ", helmetTileRes=" + i3 + ", extinguisherTileRes=" + this.extinguisherTileRes + ")";
    }

    public FireMatchAssets(int i, int i2, int i3, int i4) {
        this.fireTileRes = i;
        this.bombTileRes = i2;
        this.helmetTileRes = i3;
        this.extinguisherTileRes = i4;
    }

    public FireMatchAssets(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? R.drawable.fire_match_fire : i, (i5 & 2) != 0 ? R.drawable.fire_match_bomb : i2, (i5 & 4) != 0 ? R.drawable.fire_match_helmet : i3, (i5 & 8) != 0 ? R.drawable.fire_match_extinguisher : i4);
    }

    public final int getFireTileRes() {
        return this.fireTileRes;
    }

    public final int getBombTileRes() {
        return this.bombTileRes;
    }

    public final int getHelmetTileRes() {
        return this.helmetTileRes;
    }

    public final int getExtinguisherTileRes() {
        return this.extinguisherTileRes;
    }
}

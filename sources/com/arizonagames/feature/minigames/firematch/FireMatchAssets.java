package com.arizonagames.feature.minigames.firematch;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\b\u0003\u0010\u0005\u001a\u00020\u0004:\u0002\b\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0004HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\b\u0003\u0010\u0005\u001a\u00020\u0004:\u0002\b\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0004HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/minigames/firematch/FireMatchAssets;", "", "tileRes", "", "", "scoreIconRes", "Landroidx/annotation/DrawableRes;", "<init>", "(Ljava/util/List;I)V", "getTileRes", "()Ljava/util/List;", "getScoreIconRes", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FireMatchAssets {
    private final int scoreIconRes;
    private final List<Integer> tileRes;

    public FireMatchAssets() {
        this(null, 0, 3, null);
    }

    public static FireMatchAssets copy$default(FireMatchAssets fireMatchAssets, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = fireMatchAssets.tileRes;
        }
        if ((i2 & 2) != 0) {
            i = fireMatchAssets.scoreIconRes;
        }
        return fireMatchAssets.copy(list, i);
    }

    public final List<Integer> component1() {
        return this.tileRes;
    }

    public final int component2() {
        return this.scoreIconRes;
    }

    public final FireMatchAssets copy(List<Integer> tileRes, int i) {
        Intrinsics.checkNotNullParameter(tileRes, "tileRes");
        return new FireMatchAssets(tileRes, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FireMatchAssets) {
            FireMatchAssets fireMatchAssets = (FireMatchAssets) obj;
            return Intrinsics.areEqual(this.tileRes, fireMatchAssets.tileRes) && this.scoreIconRes == fireMatchAssets.scoreIconRes;
        }
        return false;
    }

    public int hashCode() {
        return (this.tileRes.hashCode() * 31) + Integer.hashCode(this.scoreIconRes);
    }

    public String toString() {
        List<Integer> list = this.tileRes;
        return "FireMatchAssets(tileRes=" + list + ", scoreIconRes=" + this.scoreIconRes + ")";
    }

    public FireMatchAssets(List<Integer> tileRes, int i) {
        Intrinsics.checkNotNullParameter(tileRes, "tileRes");
        this.tileRes = tileRes;
        this.scoreIconRes = i;
        if (tileRes.size() < 3) {
            throw new IllegalArgumentException("Match-three needs at least 3 tile kinds".toString());
        }
    }

    public final List<Integer> getTileRes() {
        return this.tileRes;
    }

    public FireMatchAssets(List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.fire_match_fire), Integer.valueOf(R.drawable.fire_match_bomb), Integer.valueOf(R.drawable.fire_match_helmet), Integer.valueOf(R.drawable.fire_match_extinguisher)}) : list, (i2 & 2) != 0 ? R.drawable.fire_match_score_icon : i);
    }

    public final int getScoreIconRes() {
        return this.scoreIconRes;
    }
}

package com.arizonagames.feature.minigames.powersequence;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\f\b\u0001\u0010\u0002\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0005\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0006\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0007\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\f\b\u0001\u0010\n\u001a\u00020\u0003:\u0002\b\u000b\u0012\f\b\u0001\u0010\f\u001a\u00020\u0003:\u0002\b\u000b\u0012\f\b\u0001\u0010\r\u001a\u00020\u0003:\u0002\b\u000b\u0012\f\b\u0001\u0010\u000e\u001a\u00020\u0003:\u0002\b\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0089\u0001\u0010%\u001a\u00020\u00002\f\b\u0003\u0010\u0002\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0005\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0006\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0007\u001a\u00020\u0003:\u0002\b\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\f\b\u0003\u0010\n\u001a\u00020\u0003:\u0002\b\u000b2\f\b\u0003\u0010\f\u001a\u00020\u0003:\u0002\b\u000b2\f\b\u0003\u0010\r\u001a\u00020\u0003:\u0002\b\u000b2\f\b\u0003\u0010\u000e\u001a\u00020\u0003:\u0002\b\u000bHÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001b\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u001b\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u001b\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u001b\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u001b\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012¨\u0006,"}, d2 = {"Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceCrystals;", "", "triangleRes", "", "Landroidx/annotation/DrawableRes;", "squareRes", "circleRes", "diamondRes", "outlineColors", "", "triangleNameRes", "Landroidx/annotation/StringRes;", "squareNameRes", "circleNameRes", "diamondNameRes", "<init>", "(IIIILjava/util/List;IIII)V", "getTriangleRes", "()I", "getSquareRes", "getCircleRes", "getDiamondRes", "getOutlineColors", "()Ljava/util/List;", "getTriangleNameRes", "getSquareNameRes", "getCircleNameRes", "getDiamondNameRes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "power-sequence"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PowerSequenceCrystals {
    private final int circleNameRes;
    private final int circleRes;
    private final int diamondNameRes;
    private final int diamondRes;
    private final List<Integer> outlineColors;
    private final int squareNameRes;
    private final int squareRes;
    private final int triangleNameRes;
    private final int triangleRes;

    public static PowerSequenceCrystals copy$default(PowerSequenceCrystals powerSequenceCrystals, int i, int i2, int i3, int i4, List list, int i5, int i6, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i = powerSequenceCrystals.triangleRes;
        }
        if ((i9 & 2) != 0) {
            i2 = powerSequenceCrystals.squareRes;
        }
        if ((i9 & 4) != 0) {
            i3 = powerSequenceCrystals.circleRes;
        }
        if ((i9 & 8) != 0) {
            i4 = powerSequenceCrystals.diamondRes;
        }
        List<Integer> list2 = list;
        if ((i9 & 16) != 0) {
            list2 = powerSequenceCrystals.outlineColors;
        }
        if ((i9 & 32) != 0) {
            i5 = powerSequenceCrystals.triangleNameRes;
        }
        if ((i9 & 64) != 0) {
            i6 = powerSequenceCrystals.squareNameRes;
        }
        if ((i9 & 128) != 0) {
            i7 = powerSequenceCrystals.circleNameRes;
        }
        if ((i9 & 256) != 0) {
            i8 = powerSequenceCrystals.diamondNameRes;
        }
        int i10 = i7;
        int i11 = i8;
        int i12 = i5;
        int i13 = i6;
        List list3 = list2;
        int i14 = i3;
        return powerSequenceCrystals.copy(i, i2, i14, i4, list3, i12, i13, i10, i11);
    }

    public final int component1() {
        return this.triangleRes;
    }

    public final int component2() {
        return this.squareRes;
    }

    public final int component3() {
        return this.circleRes;
    }

    public final int component4() {
        return this.diamondRes;
    }

    public final List<Integer> component5() {
        return this.outlineColors;
    }

    public final int component6() {
        return this.triangleNameRes;
    }

    public final int component7() {
        return this.squareNameRes;
    }

    public final int component8() {
        return this.circleNameRes;
    }

    public final int component9() {
        return this.diamondNameRes;
    }

    public final PowerSequenceCrystals copy(int i, int i2, int i3, int i4, List<Integer> outlineColors, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNullParameter(outlineColors, "outlineColors");
        return new PowerSequenceCrystals(i, i2, i3, i4, outlineColors, i5, i6, i7, i8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PowerSequenceCrystals) {
            PowerSequenceCrystals powerSequenceCrystals = (PowerSequenceCrystals) obj;
            return this.triangleRes == powerSequenceCrystals.triangleRes && this.squareRes == powerSequenceCrystals.squareRes && this.circleRes == powerSequenceCrystals.circleRes && this.diamondRes == powerSequenceCrystals.diamondRes && Intrinsics.areEqual(this.outlineColors, powerSequenceCrystals.outlineColors) && this.triangleNameRes == powerSequenceCrystals.triangleNameRes && this.squareNameRes == powerSequenceCrystals.squareNameRes && this.circleNameRes == powerSequenceCrystals.circleNameRes && this.diamondNameRes == powerSequenceCrystals.diamondNameRes;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((((Integer.hashCode(this.triangleRes) * 31) + Integer.hashCode(this.squareRes)) * 31) + Integer.hashCode(this.circleRes)) * 31) + Integer.hashCode(this.diamondRes)) * 31) + this.outlineColors.hashCode()) * 31) + Integer.hashCode(this.triangleNameRes)) * 31) + Integer.hashCode(this.squareNameRes)) * 31) + Integer.hashCode(this.circleNameRes)) * 31) + Integer.hashCode(this.diamondNameRes);
    }

    public String toString() {
        int i = this.triangleRes;
        int i2 = this.squareRes;
        int i3 = this.circleRes;
        int i4 = this.diamondRes;
        List<Integer> list = this.outlineColors;
        int i5 = this.triangleNameRes;
        int i6 = this.squareNameRes;
        int i7 = this.circleNameRes;
        return "PowerSequenceCrystals(triangleRes=" + i + ", squareRes=" + i2 + ", circleRes=" + i3 + ", diamondRes=" + i4 + ", outlineColors=" + list + ", triangleNameRes=" + i5 + ", squareNameRes=" + i6 + ", circleNameRes=" + i7 + ", diamondNameRes=" + this.diamondNameRes + ")";
    }

    public PowerSequenceCrystals(int i, int i2, int i3, int i4, List<Integer> outlineColors, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNullParameter(outlineColors, "outlineColors");
        this.triangleRes = i;
        this.squareRes = i2;
        this.circleRes = i3;
        this.diamondRes = i4;
        this.outlineColors = outlineColors;
        this.triangleNameRes = i5;
        this.squareNameRes = i6;
        this.circleNameRes = i7;
        this.diamondNameRes = i8;
    }

    public final int getTriangleRes() {
        return this.triangleRes;
    }

    public final int getSquareRes() {
        return this.squareRes;
    }

    public final int getCircleRes() {
        return this.circleRes;
    }

    public final int getDiamondRes() {
        return this.diamondRes;
    }

    public final List<Integer> getOutlineColors() {
        return this.outlineColors;
    }

    public final int getTriangleNameRes() {
        return this.triangleNameRes;
    }

    public final int getSquareNameRes() {
        return this.squareNameRes;
    }

    public final int getCircleNameRes() {
        return this.circleNameRes;
    }

    public final int getDiamondNameRes() {
        return this.diamondNameRes;
    }
}

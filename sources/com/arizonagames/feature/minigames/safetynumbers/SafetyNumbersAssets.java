package com.arizonagames.feature.minigames.safetynumbers;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\f\b\u0001\u0010\u0002\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0005\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0006\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0007\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\b\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\t\u001a\u00020\u0003:\u0002\b\u0004¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J]\u0010\u0019\u001a\u00020\u00002\f\b\u0003\u0010\u0002\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0005\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0006\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0007\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\b\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\t\u001a\u00020\u0003:\u0002\b\u0004HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001b\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001b\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001b\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006 "}, d2 = {"Lcom/arizonagames/feature/minigames/safetynumbers/SafetyNumbersAssets;", "", "buttonLeftRes", "", "Landroidx/annotation/DrawableRes;", "buttonCenterRes", "buttonRightRes", "correctStateRes", "infoRes", "mouseRes", "<init>", "(IIIIII)V", "getButtonLeftRes", "()I", "getButtonCenterRes", "getButtonRightRes", "getCorrectStateRes", "getInfoRes", "getMouseRes", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "safety-numbers"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SafetyNumbersAssets {
    private final int buttonCenterRes;
    private final int buttonLeftRes;
    private final int buttonRightRes;
    private final int correctStateRes;
    private final int infoRes;
    private final int mouseRes;

    public static SafetyNumbersAssets copy$default(SafetyNumbersAssets safetyNumbersAssets, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = safetyNumbersAssets.buttonLeftRes;
        }
        if ((i7 & 2) != 0) {
            i2 = safetyNumbersAssets.buttonCenterRes;
        }
        if ((i7 & 4) != 0) {
            i3 = safetyNumbersAssets.buttonRightRes;
        }
        if ((i7 & 8) != 0) {
            i4 = safetyNumbersAssets.correctStateRes;
        }
        if ((i7 & 16) != 0) {
            i5 = safetyNumbersAssets.infoRes;
        }
        if ((i7 & 32) != 0) {
            i6 = safetyNumbersAssets.mouseRes;
        }
        int i8 = i5;
        int i9 = i6;
        return safetyNumbersAssets.copy(i, i2, i3, i4, i8, i9);
    }

    public final int component1() {
        return this.buttonLeftRes;
    }

    public final int component2() {
        return this.buttonCenterRes;
    }

    public final int component3() {
        return this.buttonRightRes;
    }

    public final int component4() {
        return this.correctStateRes;
    }

    public final int component5() {
        return this.infoRes;
    }

    public final int component6() {
        return this.mouseRes;
    }

    public final SafetyNumbersAssets copy(int i, int i2, int i3, int i4, int i5, int i6) {
        return new SafetyNumbersAssets(i, i2, i3, i4, i5, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SafetyNumbersAssets) {
            SafetyNumbersAssets safetyNumbersAssets = (SafetyNumbersAssets) obj;
            return this.buttonLeftRes == safetyNumbersAssets.buttonLeftRes && this.buttonCenterRes == safetyNumbersAssets.buttonCenterRes && this.buttonRightRes == safetyNumbersAssets.buttonRightRes && this.correctStateRes == safetyNumbersAssets.correctStateRes && this.infoRes == safetyNumbersAssets.infoRes && this.mouseRes == safetyNumbersAssets.mouseRes;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.buttonLeftRes) * 31) + Integer.hashCode(this.buttonCenterRes)) * 31) + Integer.hashCode(this.buttonRightRes)) * 31) + Integer.hashCode(this.correctStateRes)) * 31) + Integer.hashCode(this.infoRes)) * 31) + Integer.hashCode(this.mouseRes);
    }

    public String toString() {
        int i = this.buttonLeftRes;
        int i2 = this.buttonCenterRes;
        int i3 = this.buttonRightRes;
        int i4 = this.correctStateRes;
        int i5 = this.infoRes;
        return "SafetyNumbersAssets(buttonLeftRes=" + i + ", buttonCenterRes=" + i2 + ", buttonRightRes=" + i3 + ", correctStateRes=" + i4 + ", infoRes=" + i5 + ", mouseRes=" + this.mouseRes + ")";
    }

    public SafetyNumbersAssets(int i, int i2, int i3, int i4, int i5, int i6) {
        this.buttonLeftRes = i;
        this.buttonCenterRes = i2;
        this.buttonRightRes = i3;
        this.correctStateRes = i4;
        this.infoRes = i5;
        this.mouseRes = i6;
    }

    public final int getButtonLeftRes() {
        return this.buttonLeftRes;
    }

    public final int getButtonCenterRes() {
        return this.buttonCenterRes;
    }

    public final int getButtonRightRes() {
        return this.buttonRightRes;
    }

    public final int getCorrectStateRes() {
        return this.correctStateRes;
    }

    public final int getInfoRes() {
        return this.infoRes;
    }

    public final int getMouseRes() {
        return this.mouseRes;
    }
}

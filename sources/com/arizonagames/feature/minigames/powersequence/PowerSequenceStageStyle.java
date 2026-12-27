package com.arizonagames.feature.minigames.powersequence;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001b\u001a\u00020\bHÆ\u0003JL\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceStageStyle;", "", "shiftX", "", "segmentWidth", "segmentStep", "segmentHeight", "segmentColor", "", "signalColor", "<init>", "(FFFFLjava/lang/Integer;I)V", "getShiftX", "()F", "getSegmentWidth", "getSegmentStep", "getSegmentHeight", "getSegmentColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSignalColor", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(FFFFLjava/lang/Integer;I)Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceStageStyle;", "equals", "", "other", "hashCode", "toString", "", "power-sequence"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PowerSequenceStageStyle {
    private final Integer segmentColor;
    private final float segmentHeight;
    private final float segmentStep;
    private final float segmentWidth;
    private final float shiftX;
    private final int signalColor;

    public PowerSequenceStageStyle() {
        this(0.0f, 0.0f, 0.0f, 0.0f, null, 0, 63, null);
    }

    public static PowerSequenceStageStyle copy$default(PowerSequenceStageStyle powerSequenceStageStyle, float f, float f2, float f3, float f4, Integer num, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = powerSequenceStageStyle.shiftX;
        }
        if ((i2 & 2) != 0) {
            f2 = powerSequenceStageStyle.segmentWidth;
        }
        if ((i2 & 4) != 0) {
            f3 = powerSequenceStageStyle.segmentStep;
        }
        if ((i2 & 8) != 0) {
            f4 = powerSequenceStageStyle.segmentHeight;
        }
        if ((i2 & 16) != 0) {
            num = powerSequenceStageStyle.segmentColor;
        }
        if ((i2 & 32) != 0) {
            i = powerSequenceStageStyle.signalColor;
        }
        Integer num2 = num;
        int i3 = i;
        return powerSequenceStageStyle.copy(f, f2, f3, f4, num2, i3);
    }

    public final float component1() {
        return this.shiftX;
    }

    public final float component2() {
        return this.segmentWidth;
    }

    public final float component3() {
        return this.segmentStep;
    }

    public final float component4() {
        return this.segmentHeight;
    }

    public final Integer component5() {
        return this.segmentColor;
    }

    public final int component6() {
        return this.signalColor;
    }

    public final PowerSequenceStageStyle copy(float f, float f2, float f3, float f4, Integer num, int i) {
        return new PowerSequenceStageStyle(f, f2, f3, f4, num, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PowerSequenceStageStyle) {
            PowerSequenceStageStyle powerSequenceStageStyle = (PowerSequenceStageStyle) obj;
            return Float.compare(this.shiftX, powerSequenceStageStyle.shiftX) == 0 && Float.compare(this.segmentWidth, powerSequenceStageStyle.segmentWidth) == 0 && Float.compare(this.segmentStep, powerSequenceStageStyle.segmentStep) == 0 && Float.compare(this.segmentHeight, powerSequenceStageStyle.segmentHeight) == 0 && Intrinsics.areEqual(this.segmentColor, powerSequenceStageStyle.segmentColor) && this.signalColor == powerSequenceStageStyle.signalColor;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((Float.hashCode(this.shiftX) * 31) + Float.hashCode(this.segmentWidth)) * 31) + Float.hashCode(this.segmentStep)) * 31) + Float.hashCode(this.segmentHeight)) * 31;
        Integer num = this.segmentColor;
        return ((hashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.signalColor);
    }

    public String toString() {
        float f = this.shiftX;
        float f2 = this.segmentWidth;
        float f3 = this.segmentStep;
        float f4 = this.segmentHeight;
        Integer num = this.segmentColor;
        return "PowerSequenceStageStyle(shiftX=" + f + ", segmentWidth=" + f2 + ", segmentStep=" + f3 + ", segmentHeight=" + f4 + ", segmentColor=" + num + ", signalColor=" + this.signalColor + ")";
    }

    public PowerSequenceStageStyle(float f, float f2, float f3, float f4, Integer num, int i) {
        this.shiftX = f;
        this.segmentWidth = f2;
        this.segmentStep = f3;
        this.segmentHeight = f4;
        this.segmentColor = num;
        this.signalColor = i;
    }

    public PowerSequenceStageStyle(float f, float f2, float f3, float f4, Integer num, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0f : f, (i2 & 2) != 0 ? 15.0f : f2, (i2 & 4) != 0 ? 20.0f : f3, (i2 & 8) != 0 ? 6.0f : f4, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? -1 : i);
    }

    public final float getShiftX() {
        return this.shiftX;
    }

    public final float getSegmentWidth() {
        return this.segmentWidth;
    }

    public final float getSegmentStep() {
        return this.segmentStep;
    }

    public final float getSegmentHeight() {
        return this.segmentHeight;
    }

    public final Integer getSegmentColor() {
        return this.segmentColor;
    }

    public final int getSignalColor() {
        return this.signalColor;
    }
}

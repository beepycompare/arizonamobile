package ru.mrlargha.commonui.minigames;

import kotlin.Metadata;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\f\b\u0001\u0010\u0002\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0005\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0006\u001a\u00020\u0003:\u0002\b\u0007\u0012\f\b\u0001\u0010\b\u001a\u00020\u0003:\u0002\b\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003JA\u0010\u0015\u001a\u00020\u00002\f\b\u0003\u0010\u0002\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0005\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0006\u001a\u00020\u0003:\u0002\b\u00072\f\b\u0003\u0010\b\u001a\u00020\u0003:\u0002\b\tHÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001b\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001b\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001c"}, d2 = {"Lru/mrlargha/commonui/minigames/MinigameAppearance;", "", "titleRes", "", "Landroidx/annotation/StringRes;", "instructionRes", "backgroundRes", "Landroidx/annotation/DrawableRes;", "accentColor", "Landroidx/annotation/ColorInt;", "<init>", "(IIII)V", "getTitleRes", "()I", "getInstructionRes", "getBackgroundRes", "getAccentColor", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MinigameAppearance {
    private final int accentColor;
    private final int backgroundRes;
    private final int instructionRes;
    private final int titleRes;

    public static MinigameAppearance copy$default(MinigameAppearance minigameAppearance, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = minigameAppearance.titleRes;
        }
        if ((i5 & 2) != 0) {
            i2 = minigameAppearance.instructionRes;
        }
        if ((i5 & 4) != 0) {
            i3 = minigameAppearance.backgroundRes;
        }
        if ((i5 & 8) != 0) {
            i4 = minigameAppearance.accentColor;
        }
        return minigameAppearance.copy(i, i2, i3, i4);
    }

    public final int component1() {
        return this.titleRes;
    }

    public final int component2() {
        return this.instructionRes;
    }

    public final int component3() {
        return this.backgroundRes;
    }

    public final int component4() {
        return this.accentColor;
    }

    public final MinigameAppearance copy(int i, int i2, int i3, int i4) {
        return new MinigameAppearance(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MinigameAppearance) {
            MinigameAppearance minigameAppearance = (MinigameAppearance) obj;
            return this.titleRes == minigameAppearance.titleRes && this.instructionRes == minigameAppearance.instructionRes && this.backgroundRes == minigameAppearance.backgroundRes && this.accentColor == minigameAppearance.accentColor;
        }
        return false;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.titleRes) * 31) + Integer.hashCode(this.instructionRes)) * 31) + Integer.hashCode(this.backgroundRes)) * 31) + Integer.hashCode(this.accentColor);
    }

    public String toString() {
        int i = this.titleRes;
        int i2 = this.instructionRes;
        int i3 = this.backgroundRes;
        return "MinigameAppearance(titleRes=" + i + ", instructionRes=" + i2 + ", backgroundRes=" + i3 + ", accentColor=" + this.accentColor + ")";
    }

    public MinigameAppearance(int i, int i2, int i3, int i4) {
        this.titleRes = i;
        this.instructionRes = i2;
        this.backgroundRes = i3;
        this.accentColor = i4;
    }

    public final int getTitleRes() {
        return this.titleRes;
    }

    public final int getInstructionRes() {
        return this.instructionRes;
    }

    public final int getBackgroundRes() {
        return this.backgroundRes;
    }

    public final int getAccentColor() {
        return this.accentColor;
    }
}

package com.arizonagames.feature.minigames.wireconnection;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\f\b\u0001\u0010\u0002\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0005\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0006\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0007\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\b\u001a\u00020\u0003:\u0002\b\u0004¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003JO\u0010\u0016\u001a\u00020\u00002\f\b\u0003\u0010\u0002\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0005\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0006\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0007\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\b\u001a\u00020\u0003:\u0002\b\u0004HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001b\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001b\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001b\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/arizonagames/feature/minigames/wireconnection/WireConnectionAssets;", "", "infoRes", "", "Landroidx/annotation/DrawableRes;", "stageIconRes", "mouseRes", "positiveTerminalRes", "negativeTerminalRes", "<init>", "(IIIII)V", "getInfoRes", "()I", "getStageIconRes", "getMouseRes", "getPositiveTerminalRes", "getNegativeTerminalRes", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "wire-connection"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WireConnectionAssets {
    private final int infoRes;
    private final int mouseRes;
    private final int negativeTerminalRes;
    private final int positiveTerminalRes;
    private final int stageIconRes;

    public static WireConnectionAssets copy$default(WireConnectionAssets wireConnectionAssets, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = wireConnectionAssets.infoRes;
        }
        if ((i6 & 2) != 0) {
            i2 = wireConnectionAssets.stageIconRes;
        }
        if ((i6 & 4) != 0) {
            i3 = wireConnectionAssets.mouseRes;
        }
        if ((i6 & 8) != 0) {
            i4 = wireConnectionAssets.positiveTerminalRes;
        }
        if ((i6 & 16) != 0) {
            i5 = wireConnectionAssets.negativeTerminalRes;
        }
        int i7 = i5;
        int i8 = i3;
        return wireConnectionAssets.copy(i, i2, i8, i4, i7);
    }

    public final int component1() {
        return this.infoRes;
    }

    public final int component2() {
        return this.stageIconRes;
    }

    public final int component3() {
        return this.mouseRes;
    }

    public final int component4() {
        return this.positiveTerminalRes;
    }

    public final int component5() {
        return this.negativeTerminalRes;
    }

    public final WireConnectionAssets copy(int i, int i2, int i3, int i4, int i5) {
        return new WireConnectionAssets(i, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WireConnectionAssets) {
            WireConnectionAssets wireConnectionAssets = (WireConnectionAssets) obj;
            return this.infoRes == wireConnectionAssets.infoRes && this.stageIconRes == wireConnectionAssets.stageIconRes && this.mouseRes == wireConnectionAssets.mouseRes && this.positiveTerminalRes == wireConnectionAssets.positiveTerminalRes && this.negativeTerminalRes == wireConnectionAssets.negativeTerminalRes;
        }
        return false;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.infoRes) * 31) + Integer.hashCode(this.stageIconRes)) * 31) + Integer.hashCode(this.mouseRes)) * 31) + Integer.hashCode(this.positiveTerminalRes)) * 31) + Integer.hashCode(this.negativeTerminalRes);
    }

    public String toString() {
        int i = this.infoRes;
        int i2 = this.stageIconRes;
        int i3 = this.mouseRes;
        int i4 = this.positiveTerminalRes;
        return "WireConnectionAssets(infoRes=" + i + ", stageIconRes=" + i2 + ", mouseRes=" + i3 + ", positiveTerminalRes=" + i4 + ", negativeTerminalRes=" + this.negativeTerminalRes + ")";
    }

    public WireConnectionAssets(int i, int i2, int i3, int i4, int i5) {
        this.infoRes = i;
        this.stageIconRes = i2;
        this.mouseRes = i3;
        this.positiveTerminalRes = i4;
        this.negativeTerminalRes = i5;
    }

    public final int getInfoRes() {
        return this.infoRes;
    }

    public final int getStageIconRes() {
        return this.stageIconRes;
    }

    public final int getMouseRes() {
        return this.mouseRes;
    }

    public final int getPositiveTerminalRes() {
        return this.positiveTerminalRes;
    }

    public final int getNegativeTerminalRes() {
        return this.negativeTerminalRes;
    }
}

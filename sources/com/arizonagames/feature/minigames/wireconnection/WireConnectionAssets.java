package com.arizonagames.feature.minigames.wireconnection;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\f\b\u0001\u0010\u0002\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0005\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0006\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0007\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\b\u001a\u00020\u0003:\u0002\b\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JY\u0010\u001b\u001a\u00020\u00002\f\b\u0003\u0010\u0002\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0005\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0006\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0007\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\b\u001a\u00020\u0003:\u0002\b\u00042\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001b\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001b\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u001b\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/arizonagames/feature/minigames/wireconnection/WireConnectionAssets;", "", "infoRes", "", "Landroidx/annotation/DrawableRes;", "stageIconRes", "mouseRes", "positiveTerminalRes", "negativeTerminalRes", "drawPolarityGlyphs", "", "<init>", "(IIIIIZ)V", "getInfoRes", "()I", "getStageIconRes", "getMouseRes", "getPositiveTerminalRes", "getNegativeTerminalRes", "getDrawPolarityGlyphs", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "wire-connection"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WireConnectionAssets {
    private final boolean drawPolarityGlyphs;
    private final int infoRes;
    private final int mouseRes;
    private final int negativeTerminalRes;
    private final int positiveTerminalRes;
    private final int stageIconRes;

    public static WireConnectionAssets copy$default(WireConnectionAssets wireConnectionAssets, int i, int i2, int i3, int i4, int i5, boolean z, int i6, Object obj) {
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
        if ((i6 & 32) != 0) {
            z = wireConnectionAssets.drawPolarityGlyphs;
        }
        int i7 = i5;
        boolean z2 = z;
        return wireConnectionAssets.copy(i, i2, i3, i4, i7, z2);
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

    public final boolean component6() {
        return this.drawPolarityGlyphs;
    }

    public final WireConnectionAssets copy(int i, int i2, int i3, int i4, int i5, boolean z) {
        return new WireConnectionAssets(i, i2, i3, i4, i5, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WireConnectionAssets) {
            WireConnectionAssets wireConnectionAssets = (WireConnectionAssets) obj;
            return this.infoRes == wireConnectionAssets.infoRes && this.stageIconRes == wireConnectionAssets.stageIconRes && this.mouseRes == wireConnectionAssets.mouseRes && this.positiveTerminalRes == wireConnectionAssets.positiveTerminalRes && this.negativeTerminalRes == wireConnectionAssets.negativeTerminalRes && this.drawPolarityGlyphs == wireConnectionAssets.drawPolarityGlyphs;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.infoRes) * 31) + Integer.hashCode(this.stageIconRes)) * 31) + Integer.hashCode(this.mouseRes)) * 31) + Integer.hashCode(this.positiveTerminalRes)) * 31) + Integer.hashCode(this.negativeTerminalRes)) * 31) + Boolean.hashCode(this.drawPolarityGlyphs);
    }

    public String toString() {
        int i = this.infoRes;
        int i2 = this.stageIconRes;
        int i3 = this.mouseRes;
        int i4 = this.positiveTerminalRes;
        int i5 = this.negativeTerminalRes;
        return "WireConnectionAssets(infoRes=" + i + ", stageIconRes=" + i2 + ", mouseRes=" + i3 + ", positiveTerminalRes=" + i4 + ", negativeTerminalRes=" + i5 + ", drawPolarityGlyphs=" + this.drawPolarityGlyphs + ")";
    }

    public WireConnectionAssets(int i, int i2, int i3, int i4, int i5, boolean z) {
        this.infoRes = i;
        this.stageIconRes = i2;
        this.mouseRes = i3;
        this.positiveTerminalRes = i4;
        this.negativeTerminalRes = i5;
        this.drawPolarityGlyphs = z;
    }

    public WireConnectionAssets(int i, int i2, int i3, int i4, int i5, boolean z, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, i5, (i6 & 32) != 0 ? true : z);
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

    public final boolean getDrawPolarityGlyphs() {
        return this.drawPolarityGlyphs;
    }
}

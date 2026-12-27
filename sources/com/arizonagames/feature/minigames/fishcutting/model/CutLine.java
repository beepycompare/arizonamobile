package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/CutLine;", "", "x", "", "cut", "", "<init>", "(DZ)V", "getX", "()D", "getCut", "()Z", "setCut", "(Z)V", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CutLine {
    private boolean cut;
    private final double x;

    public CutLine(double d, boolean z) {
        this.x = d;
        this.cut = z;
    }

    public CutLine(double d, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, (i & 2) != 0 ? false : z);
    }

    public final boolean getCut() {
        return this.cut;
    }

    public final double getX() {
        return this.x;
    }

    public final void setCut(boolean z) {
        this.cut = z;
    }
}

package com.arizonagames.feature.minigames.cupgame.model;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/arizonagames/feature/minigames/cupgame/model/CupSwap;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "b", "<init>", "(II)V", "getA", "()I", "getB", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "cup-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CupSwap {
    private final int f209a;
    private final int b;

    public static CupSwap copy$default(CupSwap cupSwap, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = cupSwap.f209a;
        }
        if ((i3 & 2) != 0) {
            i2 = cupSwap.b;
        }
        return cupSwap.copy(i, i2);
    }

    public final int component1() {
        return this.f209a;
    }

    public final int component2() {
        return this.b;
    }

    public final CupSwap copy(int i, int i2) {
        return new CupSwap(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CupSwap) {
            CupSwap cupSwap = (CupSwap) obj;
            return this.f209a == cupSwap.f209a && this.b == cupSwap.b;
        }
        return false;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f209a) * 31) + Integer.hashCode(this.b);
    }

    public String toString() {
        int i = this.f209a;
        return "CupSwap(a=" + i + ", b=" + this.b + ")";
    }

    public CupSwap(int i, int i2) {
        this.f209a = i;
        this.b = i2;
    }

    public final int getA() {
        return this.f209a;
    }

    public final int getB() {
        return this.b;
    }
}

package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/CutEvent;", "", "type", "Lcom/arizonagames/feature/minigames/fishcutting/model/CutEventType;", "position", "Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "<init>", "(Lcom/arizonagames/feature/minigames/fishcutting/model/CutEventType;Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;)V", "getType", "()Lcom/arizonagames/feature/minigames/fishcutting/model/CutEventType;", "getPosition", "()Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CutEvent {
    private final BoardPoint position;
    private final CutEventType type;

    public static CutEvent copy$default(CutEvent cutEvent, CutEventType cutEventType, BoardPoint boardPoint, int i, Object obj) {
        if ((i & 1) != 0) {
            cutEventType = cutEvent.type;
        }
        if ((i & 2) != 0) {
            boardPoint = cutEvent.position;
        }
        return cutEvent.copy(cutEventType, boardPoint);
    }

    public final CutEventType component1() {
        return this.type;
    }

    public final BoardPoint component2() {
        return this.position;
    }

    public final CutEvent copy(CutEventType type, BoardPoint position) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(position, "position");
        return new CutEvent(type, position);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CutEvent) {
            CutEvent cutEvent = (CutEvent) obj;
            return this.type == cutEvent.type && Intrinsics.areEqual(this.position, cutEvent.position);
        }
        return false;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.position.hashCode();
    }

    public String toString() {
        CutEventType cutEventType = this.type;
        return "CutEvent(type=" + cutEventType + ", position=" + this.position + ")";
    }

    public CutEvent(CutEventType type, BoardPoint position) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(position, "position");
        this.type = type;
        this.position = position;
    }

    public final BoardPoint getPosition() {
        return this.position;
    }

    public final CutEventType getType() {
        return this.type;
    }
}

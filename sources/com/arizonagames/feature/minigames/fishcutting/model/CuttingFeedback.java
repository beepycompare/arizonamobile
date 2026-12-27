package com.arizonagames.feature.minigames.fishcutting.model;

import com.arizonagames.feature.minigames.ashinspection.AshInspectionProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/CuttingFeedback;", "", "type", "Lcom/arizonagames/feature/minigames/fishcutting/model/FeedbackType;", "value", "", "position", "Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", AshInspectionProtocol.REASON_TIME, "", "<init>", "(Lcom/arizonagames/feature/minigames/fishcutting/model/FeedbackType;ILcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;D)V", "getType", "()Lcom/arizonagames/feature/minigames/fishcutting/model/FeedbackType;", "getValue", "()I", "getPosition", "()Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "getTime", "()D", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CuttingFeedback {
    private final BoardPoint position;
    private final double time;
    private final FeedbackType type;
    private final int value;

    public CuttingFeedback(FeedbackType type, int i, BoardPoint position, double d) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(position, "position");
        this.type = type;
        this.value = i;
        this.position = position;
        this.time = d;
    }

    public final BoardPoint getPosition() {
        return this.position;
    }

    public final double getTime() {
        return this.time;
    }

    public final FeedbackType getType() {
        return this.type;
    }

    public final int getValue() {
        return this.value;
    }
}

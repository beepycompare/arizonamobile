package com.arizonagames.feature.minigames.fishcutting.model;

import com.arizonagames.feature.minigames.ashinspection.AshInspectionProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/CuttingEffect;", "", "type", "Lcom/arizonagames/feature/minigames/fishcutting/model/PenaltyType;", "amount", "", "position", "Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "obstacle", "Lcom/arizonagames/feature/minigames/fishcutting/model/ObstacleType;", AshInspectionProtocol.REASON_TIME, "", "<init>", "(Lcom/arizonagames/feature/minigames/fishcutting/model/PenaltyType;ILcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;Lcom/arizonagames/feature/minigames/fishcutting/model/ObstacleType;D)V", "getType", "()Lcom/arizonagames/feature/minigames/fishcutting/model/PenaltyType;", "getAmount", "()I", "getPosition", "()Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "getObstacle", "()Lcom/arizonagames/feature/minigames/fishcutting/model/ObstacleType;", "getTime", "()D", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CuttingEffect {
    private final int amount;
    private final ObstacleType obstacle;
    private final BoardPoint position;
    private final double time;
    private final PenaltyType type;

    public CuttingEffect(PenaltyType type, int i, BoardPoint boardPoint, ObstacleType obstacleType, double d) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.amount = i;
        this.position = boardPoint;
        this.obstacle = obstacleType;
        this.time = d;
    }

    public final PenaltyType getType() {
        return this.type;
    }

    public final int getAmount() {
        return this.amount;
    }

    public final BoardPoint getPosition() {
        return this.position;
    }

    public final ObstacleType getObstacle() {
        return this.obstacle;
    }

    public final double getTime() {
        return this.time;
    }
}

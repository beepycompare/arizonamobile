package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bà\u0080\u0001\u0018\u00002\u00020\u0001J-\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH¦\u0002¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/Penalize;", "", "invoke", "", "type", "Lcom/arizonagames/feature/minigames/fishcutting/model/PenaltyType;", "amount", "", "position", "Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "obstacle", "Lcom/arizonagames/feature/minigames/fishcutting/model/ObstacleType;", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface Penalize {
    void invoke(PenaltyType penaltyType, int i, BoardPoint boardPoint, ObstacleType obstacleType);
}

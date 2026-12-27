package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class FishCuttingSession$penalizer$1 implements Penalize, FunctionAdapter {
    final FishCuttingSession $tmp0;

    FishCuttingSession$penalizer$1(FishCuttingSession fishCuttingSession) {
        this.$tmp0 = fishCuttingSession;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Penalize) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(4, this.$tmp0, FishCuttingSession.class, "penalize", "penalize(Lcom/arizonagames/feature/minigames/fishcutting/model/PenaltyType;ILcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;Lcom/arizonagames/feature/minigames/fishcutting/model/ObstacleType;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override
    public final void invoke(PenaltyType p0, int i, BoardPoint boardPoint, ObstacleType obstacleType) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.$tmp0.penalize(p0, i, boardPoint, obstacleType);
    }
}

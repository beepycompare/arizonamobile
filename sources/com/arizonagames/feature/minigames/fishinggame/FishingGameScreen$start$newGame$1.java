package com.arizonagames.feature.minigames.fishinggame;

import com.arizonagames.feature.minigames.fishinggame.model.FishingSound;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class FishingGameScreen$start$newGame$1 extends AdaptedFunctionReference implements Function1<FishingSound, Unit> {
    FishingGameScreen$start$newGame$1(Object obj) {
        super(1, obj, FishingGameScreen.class, "sendSound", "sendSound(Lcom/arizonagames/feature/minigames/fishinggame/model/FishingSound;Ljava/lang/Float;)V", 0);
    }

    @Override
    public Unit invoke(FishingSound fishingSound) {
        invoke2(fishingSound);
        return Unit.INSTANCE;
    }

    public final void invoke2(FishingSound p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        FishingGameScreen.sendSound$default((FishingGameScreen) this.receiver, p0, null, 2, null);
    }
}

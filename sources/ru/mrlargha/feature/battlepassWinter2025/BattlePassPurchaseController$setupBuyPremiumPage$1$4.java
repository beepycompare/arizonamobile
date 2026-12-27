package ru.mrlargha.feature.battlepassWinter2025;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.commonui.elements.hud.presentation.view.TrainSpeedGaugeView;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassBuyPremiumLayoutBinding;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.BattlePassPurchaseController$setupBuyPremiumPage$1$4", f = "BattlePassPurchaseController.kt", i = {1, 2, 2}, l = {TrainSpeedGaugeView.MAX_SPEED_KMH, 147, 154}, m = "invokeSuspend", n = {"bitmap1", "bitmap1", "bitmap2"}, nl = {143, 150, 157}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class BattlePassPurchaseController$setupBuyPremiumPage$1$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final WinterBattlepassBuyPremiumLayoutBinding $this_apply;
    Object L$0;
    Object L$1;
    int label;
    final BattlePassPurchaseController this$0;

    BattlePassPurchaseController$setupBuyPremiumPage$1$4(WinterBattlepassBuyPremiumLayoutBinding winterBattlepassBuyPremiumLayoutBinding, BattlePassPurchaseController battlePassPurchaseController, Continuation<? super BattlePassPurchaseController$setupBuyPremiumPage$1$4> continuation) {
        super(2, continuation);
        this.$this_apply = winterBattlepassBuyPremiumLayoutBinding;
        this.this$0 = battlePassPurchaseController;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BattlePassPurchaseController$setupBuyPremiumPage$1$4(this.$this_apply, this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BattlePassPurchaseController$setupBuyPremiumPage$1$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.BattlePassPurchaseController$setupBuyPremiumPage$1$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

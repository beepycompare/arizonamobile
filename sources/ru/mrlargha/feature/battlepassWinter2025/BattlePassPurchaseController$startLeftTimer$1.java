package ru.mrlargha.feature.battlepassWinter2025;

import com.arizona.launcher.UpdateServiceContract;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.BattlePassPurchaseController$startLeftTimer$1", f = "BattlePassPurchaseController.kt", i = {0, 0}, l = {337}, m = "invokeSuspend", n = {"$this$launch", UpdateServiceContract.BundleKey.TIME_LEFT}, nl = {338}, s = {"L$0", "J$0"}, v = 2)
final class BattlePassPurchaseController$startLeftTimer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final long $remainingMillis;
    long J$0;
    private Object L$0;
    int label;
    final BattlePassPurchaseController this$0;

    BattlePassPurchaseController$startLeftTimer$1(long j, BattlePassPurchaseController battlePassPurchaseController, Continuation<? super BattlePassPurchaseController$startLeftTimer$1> continuation) {
        super(2, continuation);
        this.$remainingMillis = j;
        this.this$0 = battlePassPurchaseController;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BattlePassPurchaseController$startLeftTimer$1 battlePassPurchaseController$startLeftTimer$1 = new BattlePassPurchaseController$startLeftTimer$1(this.$remainingMillis, this.this$0, continuation);
        battlePassPurchaseController$startLeftTimer$1.L$0 = obj;
        return battlePassPurchaseController$startLeftTimer$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BattlePassPurchaseController$startLeftTimer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r10.label
            r3 = 0
            r5 = 1000(0x3e8, double:4.94E-321)
            r7 = 1
            if (r2 == 0) goto L21
            if (r2 != r7) goto L19
            long r8 = r10.J$0
            kotlin.ResultKt.throwOnFailure(r11)
            goto L40
        L19:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L21:
            kotlin.ResultKt.throwOnFailure(r11)
            long r8 = r10.$remainingMillis
        L26:
            boolean r11 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
            if (r11 == 0) goto L54
            int r11 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r11 <= 0) goto L54
            r11 = r10
            kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
            r10.L$0 = r0
            r10.J$0 = r8
            r10.label = r7
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r5, r11)
            if (r11 != r1) goto L40
            return r1
        L40:
            long r8 = r8 - r5
            int r11 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            ru.mrlargha.feature.battlepassWinter2025.BattlePassPurchaseController r2 = r10.this$0
            if (r11 > 0) goto L4c
            r10 = 0
            ru.mrlargha.feature.battlepassWinter2025.BattlePassPurchaseController.access$updateBlockTime(r2, r10)
            goto L54
        L4c:
            java.lang.String r11 = ru.mrlargha.feature.battlepassWinter2025.BattlePassPurchaseController.access$setLeftTime(r2, r8)
            ru.mrlargha.feature.battlepassWinter2025.BattlePassPurchaseController.access$updateBlockTime(r2, r11)
            goto L26
        L54:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.BattlePassPurchaseController$startLeftTimer$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

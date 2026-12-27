package ru.mrlargha.feature.battlepassWinter2025;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.feature.battlepassWinter2025.data.BpModalWindowModel;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController$restartModalTimer$1", f = "ArizonaBattlePassPurchaseController.kt", i = {0}, l = {TypedValues.TransitionType.TYPE_INTERPOLATOR}, m = "invokeSuspend", n = {"$this$launch"}, nl = {TypedValues.TransitionType.TYPE_STAGGERED}, s = {"L$0"}, v = 2)
final class ArizonaBattlePassPurchaseController$restartModalTimer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final BpModalWindowModel $current;
    private Object L$0;
    int label;
    final ArizonaBattlePassPurchaseController this$0;

    ArizonaBattlePassPurchaseController$restartModalTimer$1(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController, BpModalWindowModel bpModalWindowModel, Continuation<? super ArizonaBattlePassPurchaseController$restartModalTimer$1> continuation) {
        super(2, continuation);
        this.this$0 = arizonaBattlePassPurchaseController;
        this.$current = bpModalWindowModel;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ArizonaBattlePassPurchaseController$restartModalTimer$1 arizonaBattlePassPurchaseController$restartModalTimer$1 = new ArizonaBattlePassPurchaseController$restartModalTimer$1(this.this$0, this.$current, continuation);
        arizonaBattlePassPurchaseController$restartModalTimer$1.L$0 = obj;
        return arizonaBattlePassPurchaseController$restartModalTimer$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ArizonaBattlePassPurchaseController$restartModalTimer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r6.label
            r3 = 1
            if (r2 == 0) goto L1b
            if (r2 != r3) goto L13
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5a
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1b:
            kotlin.ResultKt.throwOnFailure(r7)
        L1e:
            boolean r7 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
            if (r7 == 0) goto L91
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController r7 = r6.this$0
            boolean r7 = ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController.access$getDisposed$p(r7)
            if (r7 != 0) goto L91
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController r7 = r6.this$0
            boolean r7 = ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController.access$getVisible$p(r7)
            if (r7 == 0) goto L91
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController r7 = r6.this$0
            boolean r7 = ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController.access$getModalVisible$p(r7)
            if (r7 == 0) goto L91
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController r7 = r6.this$0
            ru.mrlargha.feature.battlepassWinter2025.data.BpModalWindowModel r7 = ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController.access$getModal$p(r7)
            ru.mrlargha.feature.battlepassWinter2025.data.BpModalWindowModel r2 = r6.$current
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            if (r7 == 0) goto L91
            r7 = r6
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r6.L$0 = r0
            r6.label = r3
            r4 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r7)
            if (r7 != r1) goto L5a
            return r1
        L5a:
            boolean r7 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
            if (r7 == 0) goto L91
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController r7 = r6.this$0
            boolean r7 = ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController.access$getDisposed$p(r7)
            if (r7 != 0) goto L91
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController r7 = r6.this$0
            boolean r7 = ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController.access$getVisible$p(r7)
            if (r7 == 0) goto L91
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController r7 = r6.this$0
            boolean r7 = ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController.access$getModalVisible$p(r7)
            if (r7 == 0) goto L91
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController r7 = r6.this$0
            ru.mrlargha.feature.battlepassWinter2025.data.BpModalWindowModel r7 = ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController.access$getModal$p(r7)
            ru.mrlargha.feature.battlepassWinter2025.data.BpModalWindowModel r2 = r6.$current
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            if (r7 != 0) goto L87
            goto L91
        L87:
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController r7 = r6.this$0
            ru.mrlargha.feature.battlepassWinter2025.data.BpModalWindowModel r2 = r6.$current
            boolean r7 = ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController.access$updateModalTimer(r7, r2)
            if (r7 != 0) goto L1e
        L91:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController$restartModalTimer$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

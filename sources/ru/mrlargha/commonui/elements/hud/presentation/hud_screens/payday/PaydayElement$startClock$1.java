package ru.mrlargha.commonui.elements.hud.presentation.hud_screens.payday;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.hud.presentation.hud_screens.payday.PaydayElement$startClock$1", f = "PaydayElement.kt", i = {0, 1, 1}, l = {100, 103}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "e"}, nl = {101, 106}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class PaydayElement$startClock$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Object L$0;
    Object L$1;
    int label;
    final PaydayElement this$0;

    PaydayElement$startClock$1(PaydayElement paydayElement, Continuation<? super PaydayElement$startClock$1> continuation) {
        super(2, continuation);
        this.this$0 = paydayElement;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PaydayElement$startClock$1 paydayElement$startClock$1 = new PaydayElement$startClock$1(this.this$0, continuation);
        paydayElement$startClock$1.L$0 = obj;
        return paydayElement$startClock$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaydayElement$startClock$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r11.label
            r3 = 1000(0x3e8, double:4.94E-321)
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L27
            if (r2 == r6) goto L21
            if (r2 != r5) goto L19
            java.lang.Object r2 = r11.L$1
            java.lang.Exception r2 = (java.lang.Exception) r2
            goto L27
        L19:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L21:
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L25
            goto L2a
        L25:
            r12 = move-exception
            goto L5c
        L27:
            kotlin.ResultKt.throwOnFailure(r12)
        L2a:
            boolean r12 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
            if (r12 == 0) goto L73
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.payday.PaydayElement r12 = r11.this$0     // Catch: java.lang.Exception -> L25
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.payday.PaydayData r12 = ru.mrlargha.commonui.elements.hud.presentation.hud_screens.payday.PaydayElement.access$getCurrentData$p(r12)     // Catch: java.lang.Exception -> L25
            if (r12 == 0) goto L3d
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.payday.PaydayElement r2 = r11.this$0     // Catch: java.lang.Exception -> L25
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.payday.PaydayElement.access$render(r2, r12)     // Catch: java.lang.Exception -> L25
        L3d:
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.payday.PaydayElement r12 = r11.this$0     // Catch: java.lang.Exception -> L25
            long r7 = ru.mrlargha.commonui.elements.hud.presentation.hud_screens.payday.PaydayElement.access$getSecondsPassed$p(r12)     // Catch: java.lang.Exception -> L25
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.payday.PaydayElement r12 = r11.this$0     // Catch: java.lang.Exception -> L25
            r9 = 1
            long r7 = r7 + r9
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.payday.PaydayElement.access$setSecondsPassed$p(r12, r7)     // Catch: java.lang.Exception -> L25
            r12 = r11
            kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12     // Catch: java.lang.Exception -> L25
            r11.L$0 = r0     // Catch: java.lang.Exception -> L25
            r2 = 0
            r11.L$1 = r2     // Catch: java.lang.Exception -> L25
            r11.label = r6     // Catch: java.lang.Exception -> L25
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r3, r12)     // Catch: java.lang.Exception -> L25
            if (r12 != r1) goto L2a
            goto L72
        L5c:
            r12.printStackTrace()
            r2 = r11
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r11.L$0 = r0
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r11.L$1 = r12
            r11.label = r5
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r3, r2)
            if (r12 != r1) goto L2a
        L72:
            return r1
        L73:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.hud.presentation.hud_screens.payday.PaydayElement$startClock$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

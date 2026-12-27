package ru.mrlargha.commonui.elements.hud.presentation.hud_screens.time;

import androidx.compose.runtime.GapComposerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.hud.presentation.hud_screens.time.TimeElement$startClock$1", f = "TimeElement.kt", i = {0, 1, 1}, l = {119, 122}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "e"}, nl = {120, GapComposerKt.nodeKey}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class TimeElement$startClock$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final TimeData $info;
    private Object L$0;
    Object L$1;
    int label;
    final TimeElement this$0;

    TimeElement$startClock$1(TimeElement timeElement, TimeData timeData, Continuation<? super TimeElement$startClock$1> continuation) {
        super(2, continuation);
        this.this$0 = timeElement;
        this.$info = timeData;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TimeElement$startClock$1 timeElement$startClock$1 = new TimeElement$startClock$1(this.this$0, this.$info, continuation);
        timeElement$startClock$1.L$0 = obj;
        return timeElement$startClock$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimeElement$startClock$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            goto L56
        L27:
            kotlin.ResultKt.throwOnFailure(r12)
        L2a:
            boolean r12 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
            if (r12 == 0) goto L6d
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.time.TimeElement r12 = r11.this$0     // Catch: java.lang.Exception -> L25
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.time.TimeData r2 = r11.$info     // Catch: java.lang.Exception -> L25
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.time.TimeElement.access$setView(r12, r2)     // Catch: java.lang.Exception -> L25
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.time.TimeElement r12 = r11.this$0     // Catch: java.lang.Exception -> L25
            long r7 = ru.mrlargha.commonui.elements.hud.presentation.hud_screens.time.TimeElement.access$getTimesLeft$p(r12)     // Catch: java.lang.Exception -> L25
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.time.TimeElement r12 = r11.this$0     // Catch: java.lang.Exception -> L25
            r9 = 1
            long r7 = r7 + r9
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.time.TimeElement.access$setTimesLeft$p(r12, r7)     // Catch: java.lang.Exception -> L25
            r12 = r11
            kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12     // Catch: java.lang.Exception -> L25
            r11.L$0 = r0     // Catch: java.lang.Exception -> L25
            r2 = 0
            r11.L$1 = r2     // Catch: java.lang.Exception -> L25
            r11.label = r6     // Catch: java.lang.Exception -> L25
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r3, r12)     // Catch: java.lang.Exception -> L25
            if (r12 != r1) goto L2a
            goto L6c
        L56:
            r12.printStackTrace()
            r2 = r11
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r11.L$0 = r0
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r11.L$1 = r12
            r11.label = r5
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r3, r2)
            if (r12 != r1) goto L2a
        L6c:
            return r1
        L6d:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.hud.presentation.hud_screens.time.TimeElement$startClock$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

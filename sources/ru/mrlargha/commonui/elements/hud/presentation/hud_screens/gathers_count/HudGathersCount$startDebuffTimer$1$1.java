package ru.mrlargha.commonui.elements.hud.presentation.hud_screens.gathers_count;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.commonui.databinding.HudGathersCountBinding;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.hud.presentation.hud_screens.gathers_count.HudGathersCount$startDebuffTimer$1$1", f = "HudGathersCount.kt", i = {0, 0}, l = {94}, m = "invokeSuspend", n = {"$this$launch", "seconds"}, nl = {95}, s = {"L$0", "I$0"}, v = 2)
final class HudGathersCount$startDebuffTimer$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final HudGathersCountBinding $this_with;
    final int $time;
    int I$0;
    private Object L$0;
    int label;
    final HudGathersCount this$0;

    HudGathersCount$startDebuffTimer$1$1(int i, HudGathersCount hudGathersCount, HudGathersCountBinding hudGathersCountBinding, Continuation<? super HudGathersCount$startDebuffTimer$1$1> continuation) {
        super(2, continuation);
        this.$time = i;
        this.this$0 = hudGathersCount;
        this.$this_with = hudGathersCountBinding;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HudGathersCount$startDebuffTimer$1$1 hudGathersCount$startDebuffTimer$1$1 = new HudGathersCount$startDebuffTimer$1$1(this.$time, this.this$0, this.$this_with, continuation);
        hudGathersCount$startDebuffTimer$1$1.L$0 = obj;
        return hudGathersCount$startDebuffTimer$1$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HudGathersCount$startDebuffTimer$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            if (r2 == 0) goto L1d
            if (r2 != r3) goto L15
            int r2 = r6.I$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3d
        L15:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1d:
            kotlin.ResultKt.throwOnFailure(r7)
            int r7 = r6.$time
            r2 = r7
        L23:
            boolean r7 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
            if (r7 == 0) goto L65
            if (r2 < 0) goto L65
            r7 = r6
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r6.L$0 = r0
            r6.I$0 = r2
            r6.label = r3
            r4 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r7)
            if (r7 != r1) goto L3d
            return r1
        L3d:
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.gathers_count.HudGathersCount r7 = r6.this$0
            ru.mrlargha.commonui.databinding.HudGathersCountBinding r4 = r6.$this_with
            android.widget.TextView r4 = r4.tvDebuffTimer
            java.lang.String r5 = "tvDebuffTimer"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            r7.timeConvertor(r4, r2)
            if (r2 != 0) goto L62
            ru.mrlargha.commonui.databinding.HudGathersCountBinding r7 = r6.$this_with
            android.widget.FrameLayout r7 = r7.debuffContainer
            java.lang.String r4 = "debuffContainer"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r4)
            android.view.View r7 = (android.view.View) r7
            r4 = 8
            r7.setVisibility(r4)
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.gathers_count.HudGathersCount r7 = r6.this$0
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.gathers_count.HudGathersCount.access$stopDebuffTimer(r7)
        L62:
            int r2 = r2 + (-1)
            goto L23
        L65:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.hud.presentation.hud_screens.gathers_count.HudGathersCount$startDebuffTimer$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

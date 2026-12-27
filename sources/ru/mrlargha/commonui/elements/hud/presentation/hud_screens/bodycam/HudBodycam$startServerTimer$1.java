package ru.mrlargha.commonui.elements.hud.presentation.hud_screens.bodycam;

import androidx.media3.container.MdtaMetadataEntry;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.hud.presentation.hud_screens.bodycam.HudBodycam$startServerTimer$1", f = "HudBodycam.kt", i = {0, 0}, l = {74}, m = "invokeSuspend", n = {"$this$launch", "seconds"}, nl = {MdtaMetadataEntry.TYPE_INDICATOR_8_BIT_UNSIGNED_INT}, s = {"L$0", "J$0"}, v = 2)
final class HudBodycam$startServerTimer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final long $currentTime;
    long J$0;
    private Object L$0;
    int label;
    final HudBodycam this$0;

    HudBodycam$startServerTimer$1(long j, HudBodycam hudBodycam, Continuation<? super HudBodycam$startServerTimer$1> continuation) {
        super(2, continuation);
        this.$currentTime = j;
        this.this$0 = hudBodycam;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HudBodycam$startServerTimer$1 hudBodycam$startServerTimer$1 = new HudBodycam$startServerTimer$1(this.$currentTime, this.this$0, continuation);
        hudBodycam$startServerTimer$1.L$0 = obj;
        return hudBodycam$startServerTimer$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HudBodycam$startServerTimer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            java.lang.Object r1 = r0.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            r4 = 1000(0x3e8, double:4.94E-321)
            r6 = 1
            if (r3 == 0) goto L21
            if (r3 != r6) goto L19
            long r7 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r18)
            goto L3c
        L19:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L21:
            kotlin.ResultKt.throwOnFailure(r18)
            long r7 = r0.$currentTime
        L26:
            boolean r3 = kotlinx.coroutines.CoroutineScopeKt.isActive(r1)
            if (r3 == 0) goto L83
            r3 = r0
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r0.L$0 = r1
            r0.J$0 = r7
            r0.label = r6
            java.lang.Object r3 = kotlinx.coroutines.DelayKt.delay(r4, r3)
            if (r3 != r2) goto L3c
            return r2
        L3c:
            long r7 = r7 + r4
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r9 = r3.toHours(r7)
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r11 = r3.toMinutes(r7)
            r13 = 60
            long r11 = r11 % r13
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r15 = r3.toSeconds(r7)
            long r15 = r15 % r13
            kotlin.jvm.internal.StringCompanionObject r3 = kotlin.jvm.internal.StringCompanionObject.INSTANCE
            java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r9)
            java.lang.Long r9 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r11)
            java.lang.Long r10 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r15)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r9, r10}
            r9 = 3
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r9)
            java.lang.String r9 = "%02d:%02d:%02d"
            java.lang.String r3 = java.lang.String.format(r9, r3)
            java.lang.String r9 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r9)
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.bodycam.HudBodycam r9 = r0.this$0
            ru.mrlargha.commonui.databinding.HudBodycamBinding r9 = ru.mrlargha.commonui.elements.hud.presentation.hud_screens.bodycam.HudBodycam.access$getBinding$p(r9)
            android.widget.TextView r9 = r9.tvStartTime
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r9.setText(r3)
            goto L26
        L83:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.hud.presentation.hud_screens.bodycam.HudBodycam$startServerTimer$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

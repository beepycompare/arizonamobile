package com.miami.game.core.design.system.component.background;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import ru.mrlargha.commonui.elements.hud.presentation.hud_screens.chicken_charge.ExpressTestRenderer;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$start$initialJob$1", f = "BackgroundManager.kt", i = {1, 2, 3}, l = {ExpressTestRenderer.CLICK_CLOSE, 682, 94, 95}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, nl = {93, 683, 95, 96}, s = {"L$0", "L$0", "L$0"}, v = 2)
final class LauncherBackgroundWriter$start$initialJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final Job $previousInitialization;
    Object L$0;
    int label;

    LauncherBackgroundWriter$start$initialJob$1(Job job, Continuation<? super LauncherBackgroundWriter$start$initialJob$1> continuation) {
        super(2, continuation);
        this.$previousInitialization = job;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LauncherBackgroundWriter$start$initialJob$1(this.$previousInitialization, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LauncherBackgroundWriter$start$initialJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L42
            if (r1 == r5) goto L3e
            if (r1 == r4) goto L35
            if (r1 == r3) goto L29
            if (r1 != r2) goto L21
            java.lang.Object r8 = r8.L$0
            kotlinx.coroutines.sync.Mutex r8 = (kotlinx.coroutines.sync.Mutex) r8
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L1e
            goto L84
        L1e:
            r9 = move-exception
            goto L90
        L21:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L29:
            java.lang.Object r1 = r8.L$0
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L32
            r9 = r1
            goto L76
        L32:
            r9 = move-exception
            r8 = r1
            goto L90
        L35:
            java.lang.Object r1 = r8.L$0
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r1
            goto L69
        L3e:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L55
        L42:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.Job r9 = r8.$previousInitialization
            if (r9 == 0) goto L57
            r1 = r8
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r8.label = r5
            java.lang.Object r9 = r9.join(r1)
            if (r9 != r0) goto L55
            goto L82
        L55:
            kotlin.Unit r9 = (kotlin.Unit) r9
        L57:
            kotlinx.coroutines.sync.Mutex r9 = com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.access$getSyncMutex$p()
            r1 = r8
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r8.L$0 = r9
            r8.label = r4
            java.lang.Object r1 = r9.lock(r6, r1)
            if (r1 != r0) goto L69
            goto L82
        L69:
            com.miami.game.core.design.system.component.background.LauncherBackgroundWriter r1 = com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.INSTANCE     // Catch: java.lang.Throwable -> L8c
            r8.L$0 = r9     // Catch: java.lang.Throwable -> L8c
            r8.label = r3     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r1 = com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.access$loadLocal(r1, r8)     // Catch: java.lang.Throwable -> L8c
            if (r1 != r0) goto L76
            goto L82
        L76:
            com.miami.game.core.design.system.component.background.LauncherBackgroundWriter r1 = com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.INSTANCE     // Catch: java.lang.Throwable -> L8c
            r8.L$0 = r9     // Catch: java.lang.Throwable -> L8c
            r8.label = r2     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r8 = com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.access$syncRemoteAndStore(r1, r8)     // Catch: java.lang.Throwable -> L8c
            if (r8 != r0) goto L83
        L82:
            return r0
        L83:
            r8 = r9
        L84:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1e
            r8.unlock(r6)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L8c:
            r8 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
        L90:
            r8.unlock(r6)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$start$initialJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

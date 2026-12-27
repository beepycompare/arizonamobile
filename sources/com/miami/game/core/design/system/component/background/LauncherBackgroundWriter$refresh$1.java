package com.miami.game.core.design.system.component.background;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$refresh$1", f = "BackgroundManager.kt", i = {0, 1}, l = {682, 116}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, nl = {683, 117}, s = {"L$0", "L$0"}, v = 2)
final class LauncherBackgroundWriter$refresh$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;

    LauncherBackgroundWriter$refresh$1(Continuation<? super LauncherBackgroundWriter$refresh$1> continuation) {
        super(2, continuation);
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LauncherBackgroundWriter$refresh$1(continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LauncherBackgroundWriter$refresh$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L2a
            if (r1 == r3) goto L21
            if (r1 != r2) goto L19
            java.lang.Object r6 = r6.L$0
            kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L17
            goto L4d
        L17:
            r7 = move-exception
            goto L59
        L19:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L21:
            java.lang.Object r1 = r6.L$0
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r1
            goto L3f
        L2a:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.sync.Mutex r7 = com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.access$getSyncMutex$p()
            r1 = r6
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r1 = r7.lock(r4, r1)
            if (r1 != r0) goto L3f
            goto L4b
        L3f:
            com.miami.game.core.design.system.component.background.LauncherBackgroundWriter r1 = com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.INSTANCE     // Catch: java.lang.Throwable -> L55
            r6.L$0 = r7     // Catch: java.lang.Throwable -> L55
            r6.label = r2     // Catch: java.lang.Throwable -> L55
            java.lang.Object r6 = com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.access$syncRemoteAndStore(r1, r6)     // Catch: java.lang.Throwable -> L55
            if (r6 != r0) goto L4c
        L4b:
            return r0
        L4c:
            r6 = r7
        L4d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L17
            r6.unlock(r4)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L55:
            r6 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L59:
            r6.unlock(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$refresh$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

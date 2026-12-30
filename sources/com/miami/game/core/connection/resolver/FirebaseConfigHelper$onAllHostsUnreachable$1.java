package com.miami.game.core.connection.resolver;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.connection.resolver.FirebaseConfigHelper$onAllHostsUnreachable$1", f = "FirebaseServerHandler.kt", i = {}, l = {230, 230}, m = "invokeSuspend", n = {}, nl = {230, 231}, s = {}, v = 2)
final class FirebaseConfigHelper$onAllHostsUnreachable$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    FirebaseConfigHelper$onAllHostsUnreachable$1(Continuation<? super FirebaseConfigHelper$onAllHostsUnreachable$1> continuation) {
        super(2, continuation);
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FirebaseConfigHelper$onAllHostsUnreachable$1(continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FirebaseConfigHelper$onAllHostsUnreachable$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r5)
            goto L45
        L12:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L1a:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L2f
        L1e:
            kotlin.ResultKt.throwOnFailure(r5)
            com.miami.game.core.connection.resolver.FirebaseConfigHelper r5 = com.miami.game.core.connection.resolver.FirebaseConfigHelper.INSTANCE
            r1 = r4
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r4.label = r3
            java.lang.Object r5 = com.miami.game.core.connection.resolver.FirebaseConfigHelper.access$refreshStaleAddresses(r5, r1)
            if (r5 != r0) goto L2f
            goto L44
        L2f:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L45
            com.miami.game.core.connection.resolver.FirebaseConfigHelper r5 = com.miami.game.core.connection.resolver.FirebaseConfigHelper.INSTANCE
            r1 = r4
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r4.label = r2
            java.lang.Object r4 = r5.fetchAll(r1)
            if (r4 != r0) goto L45
        L44:
            return r0
        L45:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.connection.resolver.FirebaseConfigHelper$onAllHostsUnreachable$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

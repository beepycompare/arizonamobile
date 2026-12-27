package com.miami.game.core.decompose.utils;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 176)
@DebugMetadata(c = "com.miami.game.core.decompose.utils.CoroutineFeatureExtensionsKt$launchSafe$1", f = "CoroutineFeatureExtensions.kt", i = {0, 1, 1}, l = {20, 22}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "exception"}, nl = {21, 24}, s = {"L$0", "L$0", "L$1"}, v = 2)
public final class CoroutineFeatureExtensionsKt$launchSafe$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
    final Function2<Exception, Continuation<? super Unit>, Object> $errorHandler;
    private Object L$0;
    Object L$1;
    int label;

    public CoroutineFeatureExtensionsKt$launchSafe$1(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Function2<? super Exception, ? super Continuation<? super Unit>, ? extends Object> function22, Continuation<? super CoroutineFeatureExtensionsKt$launchSafe$1> continuation) {
        super(2, continuation);
        this.$block = function2;
        this.$errorHandler = function22;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoroutineFeatureExtensionsKt$launchSafe$1 coroutineFeatureExtensionsKt$launchSafe$1 = new CoroutineFeatureExtensionsKt$launchSafe$1(this.$block, this.$errorHandler, continuation);
        coroutineFeatureExtensionsKt$launchSafe$1.L$0 = obj;
        return coroutineFeatureExtensionsKt$launchSafe$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CoroutineFeatureExtensionsKt$launchSafe$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r5.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L28
            if (r2 == r4) goto L22
            if (r2 != r3) goto L1a
            java.lang.Object r5 = r5.L$1
            java.lang.Exception r5 = (java.lang.Exception) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L53
        L1a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L22:
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L26
            goto L53
        L26:
            r6 = move-exception
            goto L3c
        L28:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r6 = r5.$block     // Catch: java.lang.Exception -> L26
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Exception -> L26
            r5.L$0 = r2     // Catch: java.lang.Exception -> L26
            r5.label = r4     // Catch: java.lang.Exception -> L26
            java.lang.Object r5 = r6.invoke(r0, r5)     // Catch: java.lang.Exception -> L26
            if (r5 != r1) goto L53
            goto L52
        L3c:
            kotlin.jvm.functions.Function2<java.lang.Exception, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r5.$errorHandler
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r5.L$0 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r5.L$1 = r0
            r5.label = r3
            java.lang.Object r5 = r2.invoke(r6, r5)
            if (r5 != r1) goto L53
        L52:
            return r1
        L53:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.decompose.utils.CoroutineFeatureExtensionsKt$launchSafe$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        try {
            this.$block.invoke((CoroutineScope) this.L$0, this);
        } catch (Exception e) {
            this.$errorHandler.invoke(e, this);
        }
        return Unit.INSTANCE;
    }
}

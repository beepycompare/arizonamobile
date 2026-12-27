package com.arizona.launcher;

import com.android.volley.RequestQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.MainEntrench$sendRequests$1", f = "MainEntrench.kt", i = {0, 0}, l = {1396}, m = "invokeSuspend", n = {"request", "it"}, nl = {1397}, s = {"L$2", "I$2"}, v = 2)
final class MainEntrench$sendRequests$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final int $iterations;
    final RequestQueue $queue;
    final String $url;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    MainEntrench$sendRequests$1(int i, RequestQueue requestQueue, String str, Continuation<? super MainEntrench$sendRequests$1> continuation) {
        super(2, continuation);
        this.$iterations = i;
        this.$queue = requestQueue;
        this.$url = str;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainEntrench$sendRequests$1(this.$iterations, this.$queue, this.$url, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainEntrench$sendRequests$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            r2 = 1
            if (r1 == 0) goto L27
            if (r1 != r2) goto L1f
            int r1 = r8.I$1
            int r3 = r8.I$0
            java.lang.Object r4 = r8.L$2
            com.arizona.launcher.MainEntrench$sendRequests$1$1$request$1 r4 = (com.arizona.launcher.MainEntrench$sendRequests$1$1$request$1) r4
            java.lang.Object r4 = r8.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r8.L$0
            com.android.volley.RequestQueue r5 = (com.android.volley.RequestQueue) r5
            kotlin.ResultKt.throwOnFailure(r9)
            goto L67
        L1f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L27:
            kotlin.ResultKt.throwOnFailure(r9)
            int r9 = r8.$iterations
            com.android.volley.RequestQueue r1 = r8.$queue
            java.lang.String r3 = r8.$url
            r4 = 0
            r5 = r1
            r1 = r4
            r4 = r3
            r3 = r9
        L35:
            if (r1 >= r3) goto L69
            com.arizona.launcher.MainEntrench$sendRequests$1$$ExternalSyntheticLambda0 r9 = new com.arizona.launcher.MainEntrench$sendRequests$1$$ExternalSyntheticLambda0
            r9.<init>()
            com.arizona.launcher.MainEntrench$sendRequests$1$$ExternalSyntheticLambda1 r6 = new com.arizona.launcher.MainEntrench$sendRequests$1$$ExternalSyntheticLambda1
            r6.<init>()
            com.arizona.launcher.MainEntrench$sendRequests$1$1$request$1 r7 = new com.arizona.launcher.MainEntrench$sendRequests$1$1$request$1
            r7.<init>(r4, r9, r6)
            r9 = r7
            com.android.volley.Request r9 = (com.android.volley.Request) r9
            r5.add(r9)
            r8.L$0 = r5
            r8.L$1 = r4
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r8.L$2 = r9
            r8.I$0 = r3
            r8.I$1 = r1
            r8.I$2 = r1
            r8.label = r2
            r6 = 300(0x12c, double:1.48E-321)
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r6, r8)
            if (r9 != r0) goto L67
            return r0
        L67:
            int r1 = r1 + r2
            goto L35
        L69:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.MainEntrench$sendRequests$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package com.miami.game.core.downloader;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.downloader.AndroidDownloader$downloadBytesFlow$1", f = "AndroidDownloader.kt", i = {0, 0, 1, 1}, l = {34, 35}, m = "invokeSuspend", n = {"$this$flow", "progress", "$this$flow", "progress"}, nl = {35, -1}, s = {"L$0", "J$0", "L$0", "J$0"}, v = 2)
final class AndroidDownloader$downloadBytesFlow$1 extends SuspendLambda implements Function2<FlowCollector<? super Long>, Continuation<? super Unit>, Object> {
    long J$0;
    private Object L$0;
    int label;
    final AndroidDownloader this$0;

    AndroidDownloader$downloadBytesFlow$1(AndroidDownloader androidDownloader, Continuation<? super AndroidDownloader$downloadBytesFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = androidDownloader;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidDownloader$downloadBytesFlow$1 androidDownloader$downloadBytesFlow$1 = new AndroidDownloader$downloadBytesFlow$1(this.this$0, continuation);
        androidDownloader$downloadBytesFlow$1.L$0 = obj;
        return androidDownloader$downloadBytesFlow$1;
    }

    @Override
    public final Object invoke(FlowCollector<? super Long> flowCollector, Continuation<? super Unit> continuation) {
        return ((AndroidDownloader$downloadBytesFlow$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L21
            if (r2 == r4) goto L1b
            if (r2 != r3) goto L13
            goto L21
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1b:
            long r5 = r7.J$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L42
        L21:
            kotlin.ResultKt.throwOnFailure(r8)
        L24:
            com.miami.game.core.downloader.AndroidDownloader r8 = r7.this$0
            long r5 = com.miami.game.core.downloader.AndroidDownloader.access$getDownloadId$p(r8)
            long r5 = com.miami.game.core.downloader.AndroidDownloader.access$getDownloadProgress(r8, r5)
            java.lang.Long r8 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)
            r2 = r7
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r7.L$0 = r0
            r7.J$0 = r5
            r7.label = r4
            java.lang.Object r8 = r0.emit(r8, r2)
            if (r8 != r1) goto L42
            goto L53
        L42:
            r8 = r7
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r7.L$0 = r0
            r7.J$0 = r5
            r7.label = r3
            r5 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r8)
            if (r8 != r1) goto L24
        L53:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.downloader.AndroidDownloader$downloadBytesFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

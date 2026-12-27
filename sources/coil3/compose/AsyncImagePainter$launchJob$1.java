package coil3.compose;

import coil3.compose.AsyncImagePainter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "coil3.compose.AsyncImagePainter$launchJob$1", f = "AsyncImagePainter.kt", i = {0, 0, 1, 1}, l = {234, 238}, m = "invokeSuspend", n = {"previewHandler", "request", "previewHandler", "request"}, s = {"L$0", "L$1", "L$0", "L$1"})
final class AsyncImagePainter$launchJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final AsyncImagePainter.Input $input;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final AsyncImagePainter this$0;

    AsyncImagePainter$launchJob$1(AsyncImagePainter asyncImagePainter, AsyncImagePainter.Input input, Continuation<? super AsyncImagePainter$launchJob$1> continuation) {
        super(2, continuation);
        this.this$0 = asyncImagePainter;
        this.$input = input;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AsyncImagePainter$launchJob$1(this.this$0, this.$input, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AsyncImagePainter$launchJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            if (r1 == 0) goto L33
            if (r1 == r3) goto L27
            if (r1 != r2) goto L1f
            java.lang.Object r0 = r6.L$2
            coil3.compose.AsyncImagePainter r0 = (coil3.compose.AsyncImagePainter) r0
            java.lang.Object r1 = r6.L$1
            coil3.request.ImageRequest r1 = (coil3.request.ImageRequest) r1
            java.lang.Object r1 = r6.L$0
            coil3.compose.AsyncImagePreviewHandler r1 = (coil3.compose.AsyncImagePreviewHandler) r1
            kotlin.ResultKt.throwOnFailure(r7)
            goto L99
        L1f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L27:
            java.lang.Object r0 = r6.L$1
            coil3.request.ImageRequest r0 = (coil3.request.ImageRequest) r0
            java.lang.Object r0 = r6.L$0
            coil3.compose.AsyncImagePreviewHandler r0 = (coil3.compose.AsyncImagePreviewHandler) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L68
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            coil3.compose.AsyncImagePainter r7 = r6.this$0
            coil3.compose.AsyncImagePreviewHandler r7 = r7.getPreviewHandler$coil_compose_core_release()
            coil3.compose.AsyncImagePainter r1 = r6.this$0
            if (r7 == 0) goto L6b
            coil3.compose.AsyncImagePainter$Input r2 = r6.$input
            coil3.request.ImageRequest r2 = r2.getRequest()
            coil3.request.ImageRequest r1 = coil3.compose.AsyncImagePainter.access$updateRequest(r1, r2, r3)
            coil3.compose.AsyncImagePainter$Input r2 = r6.$input
            coil3.ImageLoader r2 = r2.getImageLoader()
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r6.L$1 = r5
            r6.label = r3
            java.lang.Object r7 = r7.handle(r2, r1, r4)
            if (r7 != r0) goto L68
            goto L97
        L68:
            coil3.compose.AsyncImagePainter$State r7 = (coil3.compose.AsyncImagePainter.State) r7
            goto L9f
        L6b:
            coil3.compose.AsyncImagePainter$Input r3 = r6.$input
            coil3.request.ImageRequest r3 = r3.getRequest()
            r4 = 0
            coil3.request.ImageRequest r1 = coil3.compose.AsyncImagePainter.access$updateRequest(r1, r3, r4)
            coil3.compose.AsyncImagePainter r3 = r6.this$0
            coil3.compose.AsyncImagePainter$Input r4 = r6.$input
            coil3.ImageLoader r4 = r4.getImageLoader()
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r6.L$1 = r7
            r6.L$2 = r3
            r6.label = r2
            java.lang.Object r7 = r4.execute(r1, r5)
            if (r7 != r0) goto L98
        L97:
            return r0
        L98:
            r0 = r3
        L99:
            coil3.request.ImageResult r7 = (coil3.request.ImageResult) r7
            coil3.compose.AsyncImagePainter$State r7 = coil3.compose.AsyncImagePainter.access$toState(r0, r7)
        L9f:
            coil3.compose.AsyncImagePainter r6 = r6.this$0
            coil3.compose.AsyncImagePainter.access$updateState(r6, r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: coil3.compose.AsyncImagePainter$launchJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

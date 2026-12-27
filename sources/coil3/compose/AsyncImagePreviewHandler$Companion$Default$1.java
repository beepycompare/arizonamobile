package coil3.compose;

import kotlin.Metadata;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final class AsyncImagePreviewHandler$Companion$Default$1 implements AsyncImagePreviewHandler {
    public static final AsyncImagePreviewHandler$Companion$Default$1 INSTANCE = new AsyncImagePreviewHandler$Companion$Default$1();

    AsyncImagePreviewHandler$Companion$Default$1() {
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handle(coil3.ImageLoader r4, coil3.request.ImageRequest r5, kotlin.coroutines.Continuation<? super coil3.compose.AsyncImagePainter.State> r6) {
        /*
            r3 = this;
            boolean r0 = r6 instanceof coil3.compose.AsyncImagePreviewHandler$Companion$Default$1$handle$1
            if (r0 == 0) goto L14
            r0 = r6
            coil3.compose.AsyncImagePreviewHandler$Companion$Default$1$handle$1 r0 = (coil3.compose.AsyncImagePreviewHandler$Companion$Default$1$handle$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r3 = r0.label
            int r3 = r3 - r2
            r0.label = r3
            goto L19
        L14:
            coil3.compose.AsyncImagePreviewHandler$Companion$Default$1$handle$1 r0 = new coil3.compose.AsyncImagePreviewHandler$Companion$Default$1$handle$1
            r0.<init>(r3, r6)
        L19:
            java.lang.Object r3 = r0.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L3b
            if (r1 != r2) goto L33
            java.lang.Object r4 = r0.L$1
            r5 = r4
            coil3.request.ImageRequest r5 = (coil3.request.ImageRequest) r5
            java.lang.Object r4 = r0.L$0
            coil3.ImageLoader r4 = (coil3.ImageLoader) r4
            kotlin.ResultKt.throwOnFailure(r3)
            goto L4f
        L33:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L3b:
            kotlin.ResultKt.throwOnFailure(r3)
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r0.L$0 = r3
            r0.L$1 = r5
            r0.label = r2
            java.lang.Object r3 = r4.execute(r5, r0)
            if (r3 != r6) goto L4f
            return r6
        L4f:
            coil3.request.ImageResult r3 = (coil3.request.ImageResult) r3
            boolean r4 = r3 instanceof coil3.request.SuccessResult
            r6 = 2
            r0 = 0
            r1 = 0
            if (r4 == 0) goto L6e
            coil3.compose.AsyncImagePainter$State$Success r4 = new coil3.compose.AsyncImagePainter$State$Success
            coil3.request.SuccessResult r3 = (coil3.request.SuccessResult) r3
            coil3.Image r2 = r3.getImage()
            android.content.Context r5 = r5.getContext()
            androidx.compose.ui.graphics.painter.Painter r5 = coil3.compose.ImagePainter_androidKt.m9218asPainter55t9rM$default(r2, r5, r0, r6, r1)
            r4.<init>(r5, r3)
            coil3.compose.AsyncImagePainter$State r4 = (coil3.compose.AsyncImagePainter.State) r4
            return r4
        L6e:
            boolean r4 = r3 instanceof coil3.request.ErrorResult
            if (r4 == 0) goto L8a
            coil3.compose.AsyncImagePainter$State$Error r4 = new coil3.compose.AsyncImagePainter$State$Error
            coil3.request.ErrorResult r3 = (coil3.request.ErrorResult) r3
            coil3.Image r2 = r3.getImage()
            if (r2 == 0) goto L84
            android.content.Context r5 = r5.getContext()
            androidx.compose.ui.graphics.painter.Painter r1 = coil3.compose.ImagePainter_androidKt.m9218asPainter55t9rM$default(r2, r5, r0, r6, r1)
        L84:
            r4.<init>(r1, r3)
            coil3.compose.AsyncImagePainter$State r4 = (coil3.compose.AsyncImagePainter.State) r4
            return r4
        L8a:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: coil3.compose.AsyncImagePreviewHandler$Companion$Default$1.handle(coil3.ImageLoader, coil3.request.ImageRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

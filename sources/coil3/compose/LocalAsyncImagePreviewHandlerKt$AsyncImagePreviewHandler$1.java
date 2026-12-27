package coil3.compose;

import coil3.Image;
import coil3.ImageLoader;
import coil3.compose.AsyncImagePainter;
import coil3.request.ImageRequest;
import coil3.request.SuccessResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
public final class LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$1 implements AsyncImagePreviewHandler {
    final Function2<ImageRequest, Continuation<? super Image>, Object> $image;

    public LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$1(Function2<? super ImageRequest, ? super Continuation<? super Image>, ? extends Object> function2) {
        this.$image = function2;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handle(coil3.ImageLoader r12, coil3.request.ImageRequest r13, kotlin.coroutines.Continuation<? super coil3.compose.AsyncImagePainter.State> r14) {
        /*
            r11 = this;
            boolean r12 = r14 instanceof coil3.compose.LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$1$handle$1
            if (r12 == 0) goto L14
            r12 = r14
            coil3.compose.LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$1$handle$1 r12 = (coil3.compose.LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$1$handle$1) r12
            int r0 = r12.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L14
            int r14 = r12.label
            int r14 = r14 - r1
            r12.label = r14
            goto L19
        L14:
            coil3.compose.LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$1$handle$1 r12 = new coil3.compose.LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$1$handle$1
            r12.<init>(r11, r14)
        L19:
            java.lang.Object r14 = r12.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r11 = r12.L$0
            r13 = r11
            coil3.request.ImageRequest r13 = (coil3.request.ImageRequest) r13
            kotlin.ResultKt.throwOnFailure(r14)
            goto L47
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L37:
            kotlin.ResultKt.throwOnFailure(r14)
            kotlin.jvm.functions.Function2<coil3.request.ImageRequest, kotlin.coroutines.Continuation<? super coil3.Image>, java.lang.Object> r11 = r11.$image
            r12.L$0 = r13
            r12.label = r2
            java.lang.Object r14 = r11.invoke(r13, r12)
            if (r14 != r0) goto L47
            return r0
        L47:
            r3 = r13
            r2 = r14
            coil3.Image r2 = (coil3.Image) r2
            coil3.compose.AsyncImagePainter$State$Success r11 = new coil3.compose.AsyncImagePainter$State$Success
            android.content.Context r12 = r3.getContext()
            r13 = 2
            r14 = 0
            r0 = 0
            androidx.compose.ui.graphics.painter.Painter r12 = coil3.compose.ImagePainter_androidKt.m9218asPainter55t9rM$default(r2, r12, r0, r13, r14)
            coil3.request.SuccessResult r1 = new coil3.request.SuccessResult
            r9 = 124(0x7c, float:1.74E-43)
            r10 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.<init>(r12, r1)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: coil3.compose.LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$1.handle(coil3.ImageLoader, coil3.request.ImageRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object handle$$forInline(ImageLoader imageLoader, ImageRequest imageRequest, Continuation<? super AsyncImagePainter.State> continuation) {
        new LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$1$handle$1(this, continuation);
        Image image = (Image) this.$image.invoke(imageRequest, continuation);
        return new AsyncImagePainter.State.Success(ImagePainter_androidKt.m9218asPainter55t9rM$default(image, imageRequest.getContext(), 0, 2, null), new SuccessResult(image, imageRequest, null, null, null, false, false, 124, null));
    }
}

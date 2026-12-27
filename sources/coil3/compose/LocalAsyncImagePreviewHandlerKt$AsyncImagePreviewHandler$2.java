package coil3.compose;

import coil3.Image;
import coil3.ImageLoader;
import coil3.compose.AsyncImagePainter;
import coil3.request.ImageRequest;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
public final class LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$2 implements AsyncImagePreviewHandler {
    final Function2<ImageRequest, Continuation<? super Image>, Object> $image;

    public LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$2(Function2<? super ImageRequest, ? super Continuation<? super Image>, ? extends Object> function2) {
        this.$image = function2;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handle(coil3.ImageLoader r4, coil3.request.ImageRequest r5, kotlin.coroutines.Continuation<? super coil3.compose.AsyncImagePainter.State> r6) {
        /*
            r3 = this;
            boolean r4 = r6 instanceof coil3.compose.LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$2$handle$1
            if (r4 == 0) goto L14
            r4 = r6
            coil3.compose.LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$2$handle$1 r4 = (coil3.compose.LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$2$handle$1) r4
            int r0 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L14
            int r6 = r4.label
            int r6 = r6 - r1
            r4.label = r6
            goto L19
        L14:
            coil3.compose.LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$2$handle$1 r4 = new coil3.compose.LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$2$handle$1
            r4.<init>(r3, r6)
        L19:
            java.lang.Object r6 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r3 = r4.L$0
            r5 = r3
            coil3.request.ImageRequest r5 = (coil3.request.ImageRequest) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L2f:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.functions.Function2<coil3.request.ImageRequest, kotlin.coroutines.Continuation<? super coil3.Image>, java.lang.Object> r3 = r3.$image
            r4.L$0 = r5
            r4.label = r2
            java.lang.Object r6 = r3.invoke(r5, r4)
            if (r6 != r0) goto L47
            return r0
        L47:
            coil3.Image r6 = (coil3.Image) r6
            r3 = 0
            if (r6 == 0) goto L56
            android.content.Context r4 = r5.getContext()
            r5 = 0
            r0 = 2
            androidx.compose.ui.graphics.painter.Painter r3 = coil3.compose.ImagePainter_androidKt.m9218asPainter55t9rM$default(r6, r4, r5, r0, r3)
        L56:
            coil3.compose.AsyncImagePainter$State$Loading r4 = new coil3.compose.AsyncImagePainter$State$Loading
            r4.<init>(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: coil3.compose.LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$2.handle(coil3.ImageLoader, coil3.request.ImageRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object handle$$forInline(ImageLoader imageLoader, ImageRequest imageRequest, Continuation<? super AsyncImagePainter.State> continuation) {
        new LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$2$handle$1(this, continuation);
        Image image = (Image) this.$image.invoke(imageRequest, continuation);
        return new AsyncImagePainter.State.Loading(image != null ? ImagePainter_androidKt.m9218asPainter55t9rM$default(image, imageRequest.getContext(), 0, 2, null) : null);
    }
}

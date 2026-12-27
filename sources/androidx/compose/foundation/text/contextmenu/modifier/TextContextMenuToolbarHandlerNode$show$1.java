package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider;
import com.arizona.launcher.updater.archive.download.ArchiveResumableHttpEngine;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode$show$1", f = "TextContextMenuToolbarHandlerModifier.kt", i = {}, l = {ArchiveResumableHttpEngine.HTTP_RESET_CONTENT, 206, 208, 208}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class TextContextMenuToolbarHandlerNode$show$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final TextContextMenuProvider $provider;
    Object L$0;
    int label;
    final TextContextMenuToolbarHandlerNode this$0;

    TextContextMenuToolbarHandlerNode$show$1(TextContextMenuToolbarHandlerNode textContextMenuToolbarHandlerNode, TextContextMenuProvider textContextMenuProvider, Continuation<? super TextContextMenuToolbarHandlerNode$show$1> continuation) {
        super(2, continuation);
        this.this$0 = textContextMenuToolbarHandlerNode;
        this.$provider = textContextMenuProvider;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TextContextMenuToolbarHandlerNode$show$1(this.this$0, this.$provider, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TextContextMenuToolbarHandlerNode$show$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L32
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L28
            if (r1 == r3) goto L24
            if (r1 == r2) goto L1c
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1c:
            java.lang.Object r6 = r6.L$0
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L80
        L24:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L69
        L28:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L30
            goto L58
        L2c:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L30
            goto L46
        L30:
            r7 = move-exception
            goto L6c
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode r7 = r6.this$0     // Catch: java.lang.Throwable -> L30
            kotlin.jvm.functions.Function1 r7 = r7.getOnShow()     // Catch: java.lang.Throwable -> L30
            if (r7 == 0) goto L46
            r6.label = r5     // Catch: java.lang.Throwable -> L30
            java.lang.Object r7 = r7.invoke(r6)     // Catch: java.lang.Throwable -> L30
            if (r7 != r0) goto L46
            goto L7e
        L46:
            androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider r7 = r6.$provider     // Catch: java.lang.Throwable -> L30
            androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode r1 = r6.this$0     // Catch: java.lang.Throwable -> L30
            androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider r1 = (androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider) r1     // Catch: java.lang.Throwable -> L30
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: java.lang.Throwable -> L30
            r6.label = r4     // Catch: java.lang.Throwable -> L30
            java.lang.Object r7 = r7.showTextContextMenu(r1, r5)     // Catch: java.lang.Throwable -> L30
            if (r7 != r0) goto L58
            goto L7e
        L58:
            androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode r7 = r6.this$0
            kotlin.jvm.functions.Function1 r7 = r7.getOnHide()
            if (r7 == 0) goto L69
            r6.label = r3
            java.lang.Object r6 = r7.invoke(r6)
            if (r6 != r0) goto L69
            goto L7e
        L69:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L6c:
            androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode r1 = r6.this$0
            kotlin.jvm.functions.Function1 r1 = r1.getOnHide()
            if (r1 == 0) goto L81
            r6.L$0 = r7
            r6.label = r2
            java.lang.Object r6 = r1.invoke(r6)
            if (r6 != r0) goto L7f
        L7e:
            return r0
        L7f:
            r6 = r7
        L80:
            r7 = r6
        L81:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode$show$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

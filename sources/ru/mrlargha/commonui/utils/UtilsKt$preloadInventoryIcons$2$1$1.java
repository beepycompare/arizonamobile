package ru.mrlargha.commonui.utils;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.utils.UtilsKt$preloadInventoryIcons$2$1$1", f = "Utils.kt", i = {0, 1}, l = {950, 240}, m = "invokeSuspend", n = {"$this$withPermit$iv", "$this$withPermit$iv"}, nl = {951, 952}, s = {"L$0", "L$0"}, v = 2)
final class UtilsKt$preloadInventoryIcons$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final InventoryIconRequest $request;
    Object L$0;
    Object L$1;
    int label;

    UtilsKt$preloadInventoryIcons$2$1$1(InventoryIconRequest inventoryIconRequest, Continuation<? super UtilsKt$preloadInventoryIcons$2$1$1> continuation) {
        super(2, continuation);
        this.$request = inventoryIconRequest;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UtilsKt$preloadInventoryIcons$2$1$1(this.$request, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((UtilsKt$preloadInventoryIcons$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            if (r1 == 0) goto L2d
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            java.lang.Object r6 = r6.L$0
            kotlinx.coroutines.sync.Semaphore r6 = (kotlinx.coroutines.sync.Semaphore) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L16
            goto L57
        L16:
            r7 = move-exception
            goto L61
        L18:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L20:
            java.lang.Object r1 = r6.L$1
            ru.mrlargha.commonui.utils.InventoryIconRequest r1 = (ru.mrlargha.commonui.utils.InventoryIconRequest) r1
            java.lang.Object r3 = r6.L$0
            kotlinx.coroutines.sync.Semaphore r3 = (kotlinx.coroutines.sync.Semaphore) r3
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r3
            goto L46
        L2d:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.sync.Semaphore r7 = ru.mrlargha.commonui.utils.UtilsKt.access$getInventoryIconPreloadSemaphore$p()
            ru.mrlargha.commonui.utils.InventoryIconRequest r1 = r6.$request
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.L$0 = r7
            r6.L$1 = r1
            r6.label = r3
            java.lang.Object r3 = r7.acquire(r4)
            if (r3 != r0) goto L46
            goto L53
        L46:
            r6.L$0 = r7     // Catch: java.lang.Throwable -> L5d
            r3 = 0
            r6.L$1 = r3     // Catch: java.lang.Throwable -> L5d
            r6.label = r2     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r6 = ru.mrlargha.commonui.utils.UtilsKt.loadInventoryIcon(r1, r6)     // Catch: java.lang.Throwable -> L5d
            if (r6 != r0) goto L54
        L53:
            return r0
        L54:
            r5 = r7
            r7 = r6
            r6 = r5
        L57:
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7     // Catch: java.lang.Throwable -> L16
            r6.release()
            return r7
        L5d:
            r6 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L61:
            r6.release()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.utils.UtilsKt$preloadInventoryIcons$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

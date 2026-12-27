package ru.mrlargha.commonui.utils;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.commonui.elements.inventory.domain.InventoryApi;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.utils.UtilsKt$checkItemsName$3", f = "Utils.kt", i = {1, 2, 2}, l = {560, 562, 569}, m = "invokeSuspend", n = {"exception", "result", "loadedCatalog"}, nl = {561, 563, 574}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class UtilsKt$checkItemsName$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final InventoryApi $api;
    final String $key;
    Object L$0;
    Object L$1;
    int label;

    UtilsKt$checkItemsName$3(InventoryApi inventoryApi, String str, Continuation<? super UtilsKt$checkItemsName$3> continuation) {
        super(2, continuation);
        this.$api = inventoryApi;
        this.$key = str;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UtilsKt$checkItemsName$3(this.$api, this.$key, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UtilsKt$checkItemsName$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            r2 = 0
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L38
            if (r1 == r6) goto L2f
            if (r1 == r5) goto L26
            if (r1 != r4) goto L1e
            java.lang.Object r0 = r8.L$1
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = r8.L$0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L87
        L1e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L26:
            java.lang.Object r8 = r8.L$0
            java.util.concurrent.CancellationException r8 = (java.util.concurrent.CancellationException) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lbd
        L2f:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            goto L4e
        L33:
            r9 = move-exception
            goto L59
        L35:
            r9 = move-exception
            goto Lac
        L38:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlin.Result$Companion r9 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            ru.mrlargha.commonui.elements.inventory.domain.InventoryApi r9 = r8.$api     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            java.lang.String r1 = r8.$key     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            r7 = r8
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            r8.label = r6     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            java.lang.Object r9 = r9.get(r1, r7)     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            if (r9 != r0) goto L4e
            goto Lbb
        L4e:
            java.util.List r9 = (java.util.List) r9     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            java.util.List r9 = ru.mrlargha.commonui.elements.inventory.domain.InventoryCatalogKt.normalizeInventoryCatalog(r9)     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            java.lang.Object r9 = kotlin.Result.m9975constructorimpl(r9)     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            goto L63
        L59:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m9975constructorimpl(r9)
        L63:
            boolean r1 = kotlin.Result.m9981isFailureimpl(r9)
            if (r1 == 0) goto L6a
            goto L6b
        L6a:
            r3 = r9
        L6b:
            java.util.List r3 = (java.util.List) r3
            java.lang.String r1 = r8.$key
            if (r3 == 0) goto L72
            r2 = r6
        L72:
            r5 = r8
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r8.L$0 = r9
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
            r8.L$1 = r6
            r8.label = r4
            java.lang.Object r1 = ru.mrlargha.commonui.utils.UtilsKt.access$completeInventoryCatalogLoad(r1, r3, r2, r5)
            if (r1 != r0) goto L86
            goto Lbb
        L86:
            r0 = r9
        L87:
            java.lang.Throwable r9 = kotlin.Result.m9978exceptionOrNullimpl(r0)
            if (r9 == 0) goto La9
            java.lang.String r8 = r8.$key
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unable to load catalog '"
            r0.<init>(r1)
            java.lang.StringBuilder r8 = r0.append(r8)
            java.lang.String r0 = "'"
            java.lang.StringBuilder r8 = r8.append(r0)
            java.lang.String r8 = r8.toString()
            java.lang.String r0 = "InventoryCatalog"
            android.util.Log.e(r0, r8, r9)
        La9:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        Lac:
            java.lang.String r1 = r8.$key
            r4 = r8
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r8.L$0 = r9
            r8.label = r5
            java.lang.Object r8 = ru.mrlargha.commonui.utils.UtilsKt.access$completeInventoryCatalogLoad(r1, r3, r2, r4)
            if (r8 != r0) goto Lbc
        Lbb:
            return r0
        Lbc:
            r8 = r9
        Lbd:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.utils.UtilsKt$checkItemsName$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package ru.mrlargha.commonui.utils;

import android.util.Log;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.utils.UtilsKt$dispatchInventoryCatalogCallback$1", f = "Utils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class UtilsKt$dispatchInventoryCatalogCallback$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final Function1<Boolean, Unit> $callback;
    final boolean $success;
    private Object L$0;
    int label;

    UtilsKt$dispatchInventoryCatalogCallback$1(Function1<? super Boolean, Unit> function1, boolean z, Continuation<? super UtilsKt$dispatchInventoryCatalogCallback$1> continuation) {
        super(2, continuation);
        this.$callback = function1;
        this.$success = z;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UtilsKt$dispatchInventoryCatalogCallback$1 utilsKt$dispatchInventoryCatalogCallback$1 = new UtilsKt$dispatchInventoryCatalogCallback$1(this.$callback, this.$success, continuation);
        utilsKt$dispatchInventoryCatalogCallback$1.L$0 = obj;
        return utilsKt$dispatchInventoryCatalogCallback$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UtilsKt$dispatchInventoryCatalogCallback$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object m9987constructorimpl;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Function1<Boolean, Unit> function1 = this.$callback;
        boolean z = this.$success;
        try {
            Result.Companion companion = Result.Companion;
            function1.invoke(Boxing.boxBoolean(z));
            m9987constructorimpl = Result.m9987constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m9990exceptionOrNullimpl = Result.m9990exceptionOrNullimpl(m9987constructorimpl);
        if (m9990exceptionOrNullimpl != null) {
            Log.e("InventoryCatalog", "Inventory catalog callback failed", m9990exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }
}

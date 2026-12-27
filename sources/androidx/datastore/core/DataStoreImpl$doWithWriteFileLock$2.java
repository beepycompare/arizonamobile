package androidx.datastore.core;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
@Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", "R"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$doWithWriteFileLock$2", f = "DataStoreImpl.kt", i = {}, l = {434}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class DataStoreImpl$doWithWriteFileLock$2<R> extends SuspendLambda implements Function1<Continuation<? super R>, Object> {
    final Function1<Continuation<? super R>, Object> $block;
    int label;

    DataStoreImpl$doWithWriteFileLock$2(Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super DataStoreImpl$doWithWriteFileLock$2> continuation) {
        super(1, continuation);
        this.$block = function1;
    }

    @Override
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new DataStoreImpl$doWithWriteFileLock$2(this.$block, continuation);
    }

    @Override
    public Object invoke(Object obj) {
        return invoke((Continuation) ((Continuation) obj));
    }

    public final Object invoke(Continuation<? super R> continuation) {
        return ((DataStoreImpl$doWithWriteFileLock$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Function1<Continuation<? super R>, Object> function1 = this.$block;
        this.label = 1;
        Object invoke = function1.invoke(this);
        return invoke == coroutine_suspended ? coroutine_suspended : invoke;
    }
}

package androidx.datastore.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {}, l = {251}, m = "handleUpdate", n = {}, s = {}, v = 1)
final class DataStoreImpl$handleUpdate$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final DataStoreImpl<T> this$0;

    DataStoreImpl$handleUpdate$1(DataStoreImpl<T> dataStoreImpl, Continuation<? super DataStoreImpl$handleUpdate$1> continuation) {
        super(continuation);
        this.this$0 = dataStoreImpl;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object handleUpdate;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        handleUpdate = this.this$0.handleUpdate(null, this);
        return handleUpdate;
    }
}

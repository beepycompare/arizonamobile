package androidx.datastore.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {}, l = {120}, m = "currentData", n = {}, s = {}, v = 1)
final class DataStoreImpl$currentData$1 extends ContinuationImpl {
    int label;
    Object result;
    final DataStoreImpl<T> this$0;

    DataStoreImpl$currentData$1(DataStoreImpl<T> dataStoreImpl, Continuation<? super DataStoreImpl$currentData$1> continuation) {
        super(continuation);
        this.this$0 = dataStoreImpl;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.currentData(this);
    }
}

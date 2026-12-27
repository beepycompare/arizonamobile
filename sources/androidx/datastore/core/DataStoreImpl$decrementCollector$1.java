package androidx.datastore.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0}, l = {566}, m = "decrementCollector", n = {"$this$withLock_u24default$iv"}, s = {"L$0"}, v = 1)
final class DataStoreImpl$decrementCollector$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final DataStoreImpl<T> this$0;

    DataStoreImpl$decrementCollector$1(DataStoreImpl<T> dataStoreImpl, Continuation<? super DataStoreImpl$decrementCollector$1> continuation) {
        super(continuation);
        this.this$0 = dataStoreImpl;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object decrementCollector;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        decrementCollector = this.this$0.decrementCollector(this);
        return decrementCollector;
    }
}

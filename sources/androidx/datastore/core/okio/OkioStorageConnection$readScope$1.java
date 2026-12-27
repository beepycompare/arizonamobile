package androidx.datastore.core.okio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.datastore.core.okio.OkioStorageConnection", f = "OkioStorage.kt", i = {0, 0}, l = {113}, m = "readScope", n = {"$this$use$iv", "lock"}, s = {"L$0", "Z$0"}, v = 1)
final class OkioStorageConnection$readScope$1<R> extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    Object result;
    final OkioStorageConnection<T> this$0;

    OkioStorageConnection$readScope$1(OkioStorageConnection<T> okioStorageConnection, Continuation<? super OkioStorageConnection$readScope$1> continuation) {
        super(continuation);
        this.this$0 = okioStorageConnection;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.readScope(null, this);
    }
}

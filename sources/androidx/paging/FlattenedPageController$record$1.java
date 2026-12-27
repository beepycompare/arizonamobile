package androidx.paging;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.paging.FlattenedPageController", f = "CachedPageEventFlow.kt", i = {0, 0}, l = {274}, m = "record", n = {"event", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"}, v = 1)
final class FlattenedPageController$record$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final FlattenedPageController<T> this$0;

    FlattenedPageController$record$1(FlattenedPageController<T> flattenedPageController, Continuation<? super FlattenedPageController$record$1> continuation) {
        super(continuation);
        this.this$0 = flattenedPageController;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.record(null, this);
    }
}

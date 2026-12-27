package androidx.room;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.room.ObservedTableVersions", f = "InvalidationTracker.kt", i = {}, l = {638}, m = "collect", n = {}, s = {})
final class ObservedTableVersions$collect$1 extends ContinuationImpl {
    int label;
    Object result;
    final ObservedTableVersions this$0;

    ObservedTableVersions$collect$1(ObservedTableVersions observedTableVersions, Continuation<? super ObservedTableVersions$collect$1> continuation) {
        super(continuation);
        this.this$0 = observedTableVersions;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.collect(null, this);
    }
}

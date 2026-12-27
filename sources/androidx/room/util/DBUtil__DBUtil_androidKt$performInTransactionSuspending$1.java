package androidx.room.util;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt", f = "DBUtil.android.kt", i = {2, 2}, l = {97, 262, 264, 264}, m = "performInTransactionSuspending", n = {"db", "block"}, s = {"L$0", "L$1"})
final class DBUtil__DBUtil_androidKt$performInTransactionSuspending$1<R> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    DBUtil__DBUtil_androidKt$performInTransactionSuspending$1(Continuation<? super DBUtil__DBUtil_androidKt$performInTransactionSuspending$1> continuation) {
        super(continuation);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return DBUtil.performInTransactionSuspending(null, null, this);
    }
}

package androidx.room.coroutines;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.room.coroutines.PassthroughConnection", f = "PassthroughConnectionPool.kt", i = {0}, l = {127}, m = "transaction", n = {FirebaseAnalytics.Param.SUCCESS}, s = {"I$0"})
final class PassthroughConnection$transaction$1<R> extends ContinuationImpl {
    int I$0;
    int label;
    Object result;
    final PassthroughConnection this$0;

    PassthroughConnection$transaction$1(PassthroughConnection passthroughConnection, Continuation<? super PassthroughConnection$transaction$1> continuation) {
        super(continuation);
        this.this$0 = passthroughConnection;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.transaction(null, null, this);
    }
}

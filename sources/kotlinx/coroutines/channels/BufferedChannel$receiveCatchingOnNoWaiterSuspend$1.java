package kotlinx.coroutines.channels;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", i = {0, 0, 0, 0}, l = {3093}, m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk", n = {"segment", FirebaseAnalytics.Param.INDEX, "r", "$i$f$suspendCancellableCoroutineReusable"}, s = {"L$0", "I$0", "J$0", "I$1"}, v = 1)
final class BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    int label;
    Object result;
    final BufferedChannel<E> this$0;

    BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(BufferedChannel<E> bufferedChannel, Continuation<? super BufferedChannel$receiveCatchingOnNoWaiterSuspend$1> continuation) {
        super(continuation);
        this.this$0 = bufferedChannel;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object m11527receiveCatchingOnNoWaiterSuspendGKJJFZk;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        m11527receiveCatchingOnNoWaiterSuspendGKJJFZk = this.this$0.m11527receiveCatchingOnNoWaiterSuspendGKJJFZk(null, 0, 0L, this);
        return m11527receiveCatchingOnNoWaiterSuspendGKJJFZk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? m11527receiveCatchingOnNoWaiterSuspendGKJJFZk : ChannelResult.m11535boximpl(m11527receiveCatchingOnNoWaiterSuspendGKJJFZk);
    }
}

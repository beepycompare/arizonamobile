package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelIterator", f = "Channel.kt", i = {0}, l = {1136}, m = "next", n = {"$this"}, s = {"L$0"}, v = 1)
final class ChannelIterator$next0$1<E> extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final ChannelIterator<E> this$0;

    ChannelIterator$next0$1(ChannelIterator<? extends E> channelIterator, Continuation<? super ChannelIterator$next0$1> continuation) {
        super(continuation);
        this.this$0 = channelIterator;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ChannelIterator.next(this.this$0, this);
    }
}

package coil3.network;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", i = {0, 0}, l = {245}, m = "toImageSource", n = {"$this$toImageSource", "buffer"}, s = {"L$0", "L$1"})
final class NetworkFetcher$toImageSource$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final NetworkFetcher this$0;

    NetworkFetcher$toImageSource$1(NetworkFetcher networkFetcher, Continuation<? super NetworkFetcher$toImageSource$1> continuation) {
        super(continuation);
        this.this$0 = networkFetcher;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object imageSource;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        imageSource = this.this$0.toImageSource(null, this);
        return imageSource;
    }
}

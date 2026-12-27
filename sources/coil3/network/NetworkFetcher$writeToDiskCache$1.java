package coil3.network;

import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.metadata.internal.metadata.builtins.BuiltInsProtoBuf;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {TsExtractor.TS_STREAM_TYPE_DTS, BuiltInsProtoBuf.PROPERTY_SETTER_ANNOTATION_FIELD_NUMBER}, m = "writeToDiskCache", n = {"snapshot", "cacheResponse", "networkRequest", "networkResponse", "snapshot", "cacheResponse", "networkRequest", "networkResponse", "writeResult", "modifiedNetworkResponse", "editor"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
final class NetworkFetcher$writeToDiskCache$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    Object result;
    final NetworkFetcher this$0;

    NetworkFetcher$writeToDiskCache$1(NetworkFetcher networkFetcher, Continuation<? super NetworkFetcher$writeToDiskCache$1> continuation) {
        super(continuation);
        this.this$0 = networkFetcher;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object writeToDiskCache;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        writeToDiskCache = this.this$0.writeToDiskCache(null, null, null, null, this);
        return writeToDiskCache;
    }
}

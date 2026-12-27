package coil3.network.okhttp.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "coil3.network.okhttp.internal.UtilsKt", f = "utils.kt", i = {0, 0}, l = {39}, m = "readByteString", n = {"$this$readByteString", "buffer"}, s = {"L$0", "L$1"})
final class UtilsKt$readByteString$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    UtilsKt$readByteString$1(Continuation<? super UtilsKt$readByteString$1> continuation) {
        super(continuation);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object readByteString;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        readByteString = UtilsKt.readByteString(null, this);
        return readByteString;
    }
}

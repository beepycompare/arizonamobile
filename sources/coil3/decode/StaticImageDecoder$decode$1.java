package coil3.decode;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "coil3.decode.StaticImageDecoder", f = "StaticImageDecoder.kt", i = {0, 0}, l = {168}, m = "decode", n = {"$this$withPermit$iv", "$i$f$withPermit"}, s = {"L$0", "I$0"})
final class StaticImageDecoder$decode$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    Object result;
    final StaticImageDecoder this$0;

    StaticImageDecoder$decode$1(StaticImageDecoder staticImageDecoder, Continuation<? super StaticImageDecoder$decode$1> continuation) {
        super(continuation);
        this.this$0 = staticImageDecoder;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.decode(this);
    }
}

package coil3;

import androidx.media3.extractor.ts.TsExtractor;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "coil3.RealImageLoader", f = "RealImageLoader.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {117, TsExtractor.TS_STREAM_TYPE_AC3, 133}, m = "execute", n = {"initialRequest", "requestDelegate", "request", "eventListener", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "initialRequest", "requestDelegate", "request", "eventListener", "cachedPlaceholder", "sizeResolver", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "initialRequest", "requestDelegate", "request", "eventListener", "cachedPlaceholder", "sizeResolver", "size", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"})
final class RealImageLoader$execute$3 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    Object result;
    final RealImageLoader this$0;

    RealImageLoader$execute$3(RealImageLoader realImageLoader, Continuation<? super RealImageLoader$execute$3> continuation) {
        super(continuation);
        this.this$0 = realImageLoader;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object execute;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        execute = this.this$0.execute(null, 0, this);
        return execute;
    }
}

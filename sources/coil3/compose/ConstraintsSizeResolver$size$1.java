package coil3.compose;

import com.arizonagames.feature.arizona.newyeargifts.pages.NewYearGiftsOpenPage;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "coil3.compose.ConstraintsSizeResolver", f = "ConstraintsSizeResolver.kt", i = {0, 0}, l = {NewYearGiftsOpenPage.CLOSED_BACKGROUND_ALPHA}, m = "size", n = {"continuation", "$i$f$suspendCancellableCoroutine"}, s = {"L$0", "I$0"})
final class ConstraintsSizeResolver$size$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    Object result;
    final ConstraintsSizeResolver this$0;

    ConstraintsSizeResolver$size$1(ConstraintsSizeResolver constraintsSizeResolver, Continuation<? super ConstraintsSizeResolver$size$1> continuation) {
        super(continuation);
        this.this$0 = constraintsSizeResolver;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.size(this);
    }
}

package androidx.compose.material.ripple;

import com.arizonagames.feature.arizona.newyeargifts.pages.NewYearGiftsOpenPage;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.material.ripple.RippleAnimation", f = "RippleAnimation.kt", i = {}, l = {NewYearGiftsOpenPage.CLOSED_BACKGROUND_ALPHA, 79, 80}, m = "animate", n = {}, s = {}, v = 1)
final class RippleAnimation$animate$1 extends ContinuationImpl {
    int label;
    Object result;
    final RippleAnimation this$0;

    RippleAnimation$animate$1(RippleAnimation rippleAnimation, Continuation<? super RippleAnimation$animate$1> continuation) {
        super(continuation);
        this.this$0 = rippleAnimation;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.animate(this);
    }
}

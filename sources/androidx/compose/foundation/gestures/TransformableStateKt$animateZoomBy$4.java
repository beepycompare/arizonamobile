package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.SuspendAnimationKt;
import com.arizona.launcher.updater.apk.LauncherApkNetworkPolicy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/TransformScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableStateKt$animateZoomBy$4", f = "TransformableState.kt", i = {}, l = {LauncherApkNetworkPolicy.IPV6_UNIQUE_LOCAL_PREFIX}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class TransformableStateKt$animateZoomBy$4 extends SuspendLambda implements Function2<TransformScope, Continuation<? super Unit>, Object> {
    final AnimationSpec<Float> $animationSpec;
    final long $centroid;
    final Ref.FloatRef $previous;
    final float $zoomFactor;
    private Object L$0;
    int label;

    TransformableStateKt$animateZoomBy$4(Ref.FloatRef floatRef, float f, AnimationSpec<Float> animationSpec, long j, Continuation<? super TransformableStateKt$animateZoomBy$4> continuation) {
        super(2, continuation);
        this.$previous = floatRef;
        this.$zoomFactor = f;
        this.$animationSpec = animationSpec;
        this.$centroid = j;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TransformableStateKt$animateZoomBy$4 transformableStateKt$animateZoomBy$4 = new TransformableStateKt$animateZoomBy$4(this.$previous, this.$zoomFactor, this.$animationSpec, this.$centroid, continuation);
        transformableStateKt$animateZoomBy$4.L$0 = obj;
        return transformableStateKt$animateZoomBy$4;
    }

    @Override
    public final Object invoke(TransformScope transformScope, Continuation<? super Unit> continuation) {
        return ((TransformableStateKt$animateZoomBy$4) create(transformScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final TransformScope transformScope = (TransformScope) this.L$0;
            AnimationState AnimationState$default = AnimationStateKt.AnimationState$default(this.$previous.element, 0.0f, 0L, 0L, false, 30, null);
            Float boxFloat = Boxing.boxFloat(this.$zoomFactor);
            AnimationSpec<Float> animationSpec = this.$animationSpec;
            final Ref.FloatRef floatRef = this.$previous;
            final long j = this.$centroid;
            this.label = 1;
            if (SuspendAnimationKt.animateTo$default(AnimationState$default, boxFloat, animationSpec, false, new Function1() {
                @Override
                public final Object invoke(Object obj2) {
                    return TransformableStateKt$animateZoomBy$4.invokeSuspend$lambda$0(Ref.FloatRef.this, transformScope, j, (AnimationScope) obj2);
                }
            }, this, 4, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$0(Ref.FloatRef floatRef, TransformScope transformScope, long j, AnimationScope animationScope) {
        TransformScope.m649transformByWithCentroidIEwrmTk$default(transformScope, j, floatRef.element == 0.0f ? 1.0f : ((Number) animationScope.getValue()).floatValue() / floatRef.element, 0L, 0.0f, 12, null);
        floatRef.element = ((Number) animationScope.getValue()).floatValue();
        return Unit.INSTANCE;
    }
}

package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.material3.IndicatorLineNode$invalidateIndicator$2", f = "TextField.kt", i = {}, l = {1611}, m = "invokeSuspend", n = {}, s = {})
final class IndicatorLineNode$invalidateIndicator$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final IndicatorLineNode this$0;

    IndicatorLineNode$invalidateIndicator$2(IndicatorLineNode indicatorLineNode, Continuation<? super IndicatorLineNode$invalidateIndicator$2> continuation) {
        super(2, continuation);
        this.this$0 = indicatorLineNode;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IndicatorLineNode$invalidateIndicator$2(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((IndicatorLineNode$invalidateIndicator$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r12)
            goto L7c
        Lf:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L17:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.compose.material3.IndicatorLineNode r12 = r11.this$0
            androidx.compose.animation.core.Animatable r3 = androidx.compose.material3.IndicatorLineNode.access$getWidthAnimatable$p(r12)
            androidx.compose.material3.IndicatorLineNode r12 = r11.this$0
            boolean r12 = androidx.compose.material3.IndicatorLineNode.access$getFocused$p(r12)
            if (r12 == 0) goto L37
            androidx.compose.material3.IndicatorLineNode r12 = r11.this$0
            boolean r12 = androidx.compose.material3.IndicatorLineNode.access$getEnabled$p(r12)
            if (r12 == 0) goto L37
            androidx.compose.material3.IndicatorLineNode r12 = r11.this$0
            float r12 = androidx.compose.material3.IndicatorLineNode.access$getFocusedIndicatorWidth$p(r12)
            goto L3d
        L37:
            androidx.compose.material3.IndicatorLineNode r12 = r11.this$0
            float r12 = androidx.compose.material3.IndicatorLineNode.access$getUnfocusedIndicatorWidth$p(r12)
        L3d:
            androidx.compose.ui.unit.Dp r4 = androidx.compose.ui.unit.Dp.m8158boximpl(r12)
            androidx.compose.material3.IndicatorLineNode r12 = r11.this$0
            boolean r12 = androidx.compose.material3.IndicatorLineNode.access$getEnabled$p(r12)
            if (r12 == 0) goto L60
            androidx.compose.material3.IndicatorLineNode r12 = r11.this$0
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r12 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r12
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.runtime.CompositionLocal r1 = r1.getLocalMotionScheme$material3()
            java.lang.Object r12 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r12, r1)
            androidx.compose.material3.MotionScheme r12 = (androidx.compose.material3.MotionScheme) r12
            androidx.compose.material3.tokens.MotionSchemeKeyTokens r1 = androidx.compose.material3.tokens.MotionSchemeKeyTokens.FastSpatial
            androidx.compose.animation.core.FiniteAnimationSpec r12 = androidx.compose.material3.MotionSchemeKt.fromToken(r12, r1)
            goto L68
        L60:
            r12 = 0
            r1 = 0
            androidx.compose.animation.core.SnapSpec r12 = androidx.compose.animation.core.AnimationSpecKt.snap$default(r12, r2, r1)
            androidx.compose.animation.core.FiniteAnimationSpec r12 = (androidx.compose.animation.core.FiniteAnimationSpec) r12
        L68:
            r5 = r12
            androidx.compose.animation.core.AnimationSpec r5 = (androidx.compose.animation.core.AnimationSpec) r5
            r8 = r11
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r11.label = r2
            r6 = 0
            r7 = 0
            r9 = 12
            r10 = 0
            java.lang.Object r11 = androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L7c
            return r0
        L7c:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.IndicatorLineNode$invalidateIndicator$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

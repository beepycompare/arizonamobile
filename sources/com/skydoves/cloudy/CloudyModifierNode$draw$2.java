package com.skydoves.cloudy;

import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.skydoves.cloudy.CloudyModifierNode$draw$2", f = "CloudyLegacyBlurStrategy.kt", i = {1, 1}, l = {195, 222}, m = "invokeSuspend", n = {"capturedBitmap", "softwareBitmap"}, nl = {196, 232}, s = {"L$0", "L$1"}, v = 2)
final class CloudyModifierNode$draw$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final int $currentRadius;
    final GraphicsContext $graphicsContext;
    final GraphicsLayer $graphicsLayer;
    final CloudyModifierNode $node;
    Object L$0;
    Object L$1;
    int label;
    final CloudyModifierNode this$0;

    CloudyModifierNode$draw$2(GraphicsLayer graphicsLayer, CloudyModifierNode cloudyModifierNode, CloudyModifierNode cloudyModifierNode2, int i, GraphicsContext graphicsContext, Continuation<? super CloudyModifierNode$draw$2> continuation) {
        super(2, continuation);
        this.$graphicsLayer = graphicsLayer;
        this.this$0 = cloudyModifierNode;
        this.$node = cloudyModifierNode2;
        this.$currentRadius = i;
        this.$graphicsContext = graphicsContext;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CloudyModifierNode$draw$2(this.$graphicsLayer, this.this$0, this.$node, this.$currentRadius, this.$graphicsContext, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CloudyModifierNode$draw$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.skydoves.cloudy.CloudyModifierNode$draw$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

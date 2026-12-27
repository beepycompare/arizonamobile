package com.skydoves.cloudy;

import androidx.compose.ui.graphics.layer.GraphicsLayer;
import com.skydoves.cloudy.internals.SkySnapshot;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.skydoves.cloudy.CloudyBackgroundModifierNode$drawWithBitmap$3", f = "CloudyBackground.android.kt", i = {1, 1, 1, 1}, l = {524, 579}, m = "invokeSuspend", n = {"capturedBitmap", "softwareBitmap", "outputBitmap", "progressiveDir"}, nl = {525, 593}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
final class CloudyBackgroundModifierNode$drawWithBitmap$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final SkySnapshot $capturedSnapshot;
    final GraphicsLayer $layer;
    final CloudyBackgroundModifierNode $node;
    final int $outputHeight;
    final int $outputWidth;
    final long $processingVersion;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final CloudyBackgroundModifierNode this$0;

    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SkySnapshot.ProgressiveDirection.values().length];
            try {
                iArr[SkySnapshot.ProgressiveDirection.TOP_TO_BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SkySnapshot.ProgressiveDirection.BOTTOM_TO_TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SkySnapshot.ProgressiveDirection.EDGES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SkySnapshot.ProgressiveDirection.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    CloudyBackgroundModifierNode$drawWithBitmap$3(GraphicsLayer graphicsLayer, CloudyBackgroundModifierNode cloudyBackgroundModifierNode, int i, int i2, SkySnapshot skySnapshot, CloudyBackgroundModifierNode cloudyBackgroundModifierNode2, long j, Continuation<? super CloudyBackgroundModifierNode$drawWithBitmap$3> continuation) {
        super(2, continuation);
        this.$layer = graphicsLayer;
        this.this$0 = cloudyBackgroundModifierNode;
        this.$outputWidth = i;
        this.$outputHeight = i2;
        this.$capturedSnapshot = skySnapshot;
        this.$node = cloudyBackgroundModifierNode2;
        this.$processingVersion = j;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CloudyBackgroundModifierNode$drawWithBitmap$3(this.$layer, this.this$0, this.$outputWidth, this.$outputHeight, this.$capturedSnapshot, this.$node, this.$processingVersion, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CloudyBackgroundModifierNode$drawWithBitmap$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.skydoves.cloudy.CloudyBackgroundModifierNode$drawWithBitmap$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

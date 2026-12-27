package com.miami.game.core.ui.utils.extensions;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.FlowExtKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.exoplayer.RendererCapabilities;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\t¢\u0006\u0002\u0010\b\u001a|\u0010\n\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000e0\r\"\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072-\u0010\u000f\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0010¢\u0006\u0002\b\u0013H\u0007b\u0002\b\t¢\u0006\u0002\u0010\u0014¨\u0006\u0015²\u00067\u0010\u0016\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0010¢\u0006\u0002\b\u0013\"\u0004\b\u0000\u0010\u0002X\u008a\u0084\u0002"}, d2 = {"rememberFlowWithLifecycle", "Lkotlinx/coroutines/flow/Flow;", ExifInterface.GPS_DIRECTION_TRUE, "flow", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "minActiveState", "Landroidx/lifecycle/Lifecycle$State;", "(Lkotlinx/coroutines/flow/Flow;Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;Landroidx/compose/runtime/Composer;II)Lkotlinx/coroutines/flow/Flow;", "Landroidx/compose/runtime/Composable;", "collectInLaunchedEffectWithLifecycle", "", UserMetadata.KEYDATA_FILENAME, "", "", "collector", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/Flow;[Ljava/lang/Object;Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "ui-utils", "currentCollector"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class FlowExtensionsKt {
    static final Unit collectInLaunchedEffectWithLifecycle$lambda$2(Flow flow, Object[] objArr, Lifecycle lifecycle, Lifecycle.State state, Function3 function3, int i, int i2, Composer composer, int i3) {
        collectInLaunchedEffectWithLifecycle(flow, objArr, lifecycle, state, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final <T> Flow<T> rememberFlowWithLifecycle(Flow<? extends T> flow, Lifecycle lifecycle, Lifecycle.State state, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        ComposerKt.sourceInformationMarkerStart(composer, 1523529420, "C(rememberFlowWithLifecycle)N(flow,lifecycle,minActiveState)19@721L7,21@815L150:FlowExtensions.kt#iw6472");
        if ((i2 & 2) != 0) {
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            ComposerKt.sourceInformationMarkerEnd(composer);
            lifecycle = ((LifecycleOwner) consume).getLifecycle();
        }
        if ((i2 & 4) != 0) {
            state = Lifecycle.State.STARTED;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1523529420, i, -1, "com.miami.game.core.ui.utils.extensions.rememberFlowWithLifecycle (FlowExtensions.kt:21)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -472068926, "CC(remember):FlowExtensions.kt#9igjgp");
        boolean changed = ((((i & 14) ^ 6) > 4 && composer.changed(flow)) || (i & 6) == 4) | composer.changed(lifecycle) | ((((i & 896) ^ RendererCapabilities.DECODER_SUPPORT_MASK) > 256 && composer.changed(state.ordinal())) || (i & RendererCapabilities.DECODER_SUPPORT_MASK) == 256);
        Object rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.Companion.getEmpty()) {
            rememberedValue = FlowExtKt.flowWithLifecycle(flow, lifecycle, state);
            composer.updateRememberedValue(rememberedValue);
        }
        Flow<T> flow2 = (Flow) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return flow2;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void collectInLaunchedEffectWithLifecycle(final kotlinx.coroutines.flow.Flow<? extends T> r17, final java.lang.Object[] r18, androidx.lifecycle.Lifecycle r19, androidx.lifecycle.Lifecycle.State r20, final kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super T, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r21, androidx.compose.runtime.Composer r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.ui.utils.extensions.FlowExtensionsKt.collectInLaunchedEffectWithLifecycle(kotlinx.coroutines.flow.Flow, java.lang.Object[], androidx.lifecycle.Lifecycle, androidx.lifecycle.Lifecycle$State, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final <T> Function3<CoroutineScope, T, Continuation<? super Unit>, Object> collectInLaunchedEffectWithLifecycle$lambda$0(State<? extends Function3<? super CoroutineScope, ? super T, ? super Continuation<? super Unit>, ? extends Object>> state) {
        return (Function3) ((Function3<? super CoroutineScope, ? super T, ? super Continuation<? super Unit>, ? extends Object>) state.getValue());
    }
}

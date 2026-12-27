package androidx.compose.foundation.gestures;

import androidx.compose.foundation.ComposeFoundationFlags;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.HistoricalChange;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.PointerEvent_androidKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.Channel;
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a&\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u001a:\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u001a(\u0010\f\u001a\u00020\r*\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010\u0014\u001a\u001e\u0010\u0015\u001a\u0004\u0018\u00010\t*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0013H\u0002\u001a\u0016\u0010\u0019\u001a\u0004\u0018\u00010\t*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002\u001a\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u000b*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002¢\u0006\u0002\u0010\u001b\u001a<\u0010\u001c\u001a\u00020\r*\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\bH\u0082@¢\u0006\u0002\u0010\u001e\"\u000e\u0010\n\u001a\u00020\u000bX\u0080T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"transformable", "Landroidx/compose/ui/Modifier;", RemoteConfigConstants.ResponseFieldKey.STATE, "Landroidx/compose/foundation/gestures/TransformableState;", "lockRotationOnZoomPan", "", "enabled", "canPan", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Offset;", "SCROLL_FACTOR", "", "detectNonTouchGestures", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "channel", "Lkotlinx/coroutines/channels/Channel;", "Landroidx/compose/foundation/gestures/TransformEvent;", "scrollConfig", "Landroidx/compose/foundation/gestures/ScrollConfig;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlinx/coroutines/channels/Channel;Landroidx/compose/foundation/gestures/ScrollConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumePointerEventAsCtrlScrollOrNull", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "pointer", "Landroidx/compose/ui/input/pointer/PointerEvent;", "consumePointerEventAsPanOrNull", "consumePointerEventAsScaleOrNull", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/ui/input/pointer/PointerEvent;)Ljava/lang/Float;", "detectZoom", "panZoomLock", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;ZLkotlinx/coroutines/channels/Channel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TransformableKt {
    public static final float SCROLL_FACTOR = 545.0f;

    static final boolean transformable$lambda$0(Offset offset) {
        return true;
    }

    public static Modifier transformable$default(Modifier modifier, TransformableState transformableState, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        return transformable(modifier, transformableState, z, z2);
    }

    public static final Modifier transformable(Modifier modifier, TransformableState transformableState, boolean z, boolean z2) {
        return transformable(modifier, transformableState, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TransformableKt.transformable$lambda$0((Offset) obj));
            }
        }, z, z2);
    }

    public static Modifier transformable$default(Modifier modifier, TransformableState transformableState, Function1 function1, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        return transformable(modifier, transformableState, function1, z, z2);
    }

    public static final Modifier transformable(Modifier modifier, TransformableState transformableState, Function1<? super Offset, Boolean> function1, boolean z, boolean z2) {
        return modifier.then(new TransformableElement(transformableState, function1, z, z2));
    }

    public static final Offset consumePointerEventAsCtrlScrollOrNull(AwaitPointerEventScope awaitPointerEventScope, PointerEvent pointerEvent, ScrollConfig scrollConfig) {
        long m5119getZeroF1C5BW0;
        if (PointerEvent_androidKt.m6649isCtrlPressed5xRPYO0(pointerEvent.m6617getKeyboardModifiersk7X9c1A()) && (PointerEventType.m6625equalsimpl0(pointerEvent.m6618getType7fucELk(), PointerEventType.Companion.m6640getScroll7fucELk()) || PointerEventType.m6625equalsimpl0(pointerEvent.m6618getType7fucELk(), PointerEventType.Companion.m6634getPanStart7fucELk()) || PointerEventType.m6625equalsimpl0(pointerEvent.m6618getType7fucELk(), PointerEventType.Companion.m6633getPanMove7fucELk()) || PointerEventType.m6625equalsimpl0(pointerEvent.m6618getType7fucELk(), PointerEventType.Companion.m6632getPanEnd7fucELk()))) {
            long mo455calculateMouseWheelScroll8xgXZGE = scrollConfig.mo455calculateMouseWheelScroll8xgXZGE(awaitPointerEventScope, pointerEvent, awaitPointerEventScope.mo6570getSizeYbymL2g());
            if (ComposeFoundationFlags.isTrackpadGestureHandlingEnabled) {
                PointerInputChange pointerInputChange = (PointerInputChange) CollectionsKt.firstOrNull((List<? extends Object>) pointerEvent.getChanges());
                if (pointerInputChange == null) {
                    m5119getZeroF1C5BW0 = Offset.Companion.m5119getZeroF1C5BW0();
                } else {
                    long m5095constructorimpl = Offset.m5095constructorimpl(pointerInputChange.m6684getPanOffsetF1C5BW0() ^ (-9223372034707292160L));
                    List<HistoricalChange> historical = pointerInputChange.getHistorical();
                    Offset m5092boximpl = Offset.m5092boximpl(Offset.Companion.m5119getZeroF1C5BW0());
                    int size = historical.size();
                    for (int i = 0; i < size; i++) {
                        m5092boximpl = Offset.m5092boximpl(Offset.m5107minusMKHz9U(m5092boximpl.m5113unboximpl(), historical.get(i).m6585getPanOffsetF1C5BW0()));
                    }
                    m5119getZeroF1C5BW0 = Offset.m5108plusMKHz9U(m5095constructorimpl, m5092boximpl.m5113unboximpl());
                }
            } else {
                m5119getZeroF1C5BW0 = Offset.Companion.m5119getZeroF1C5BW0();
            }
            long m5108plusMKHz9U = Offset.m5108plusMKHz9U(mo455calculateMouseWheelScroll8xgXZGE, m5119getZeroF1C5BW0);
            if (Offset.m5100equalsimpl0(m5108plusMKHz9U, Offset.Companion.m5119getZeroF1C5BW0())) {
                return null;
            }
            List<PointerInputChange> changes = pointerEvent.getChanges();
            int size2 = changes.size();
            for (int i2 = 0; i2 < size2; i2++) {
                changes.get(i2).consume();
            }
            return Offset.m5092boximpl(m5108plusMKHz9U);
        }
        return null;
    }

    public static final Offset consumePointerEventAsPanOrNull(AwaitPointerEventScope awaitPointerEventScope, PointerEvent pointerEvent) {
        long m5119getZeroF1C5BW0;
        if (ComposeFoundationFlags.isTrackpadGestureHandlingEnabled && (PointerEventType.m6625equalsimpl0(pointerEvent.m6618getType7fucELk(), PointerEventType.Companion.m6634getPanStart7fucELk()) || PointerEventType.m6625equalsimpl0(pointerEvent.m6618getType7fucELk(), PointerEventType.Companion.m6633getPanMove7fucELk()) || PointerEventType.m6625equalsimpl0(pointerEvent.m6618getType7fucELk(), PointerEventType.Companion.m6632getPanEnd7fucELk()))) {
            PointerInputChange pointerInputChange = (PointerInputChange) CollectionsKt.firstOrNull((List<? extends Object>) pointerEvent.getChanges());
            if (pointerInputChange == null) {
                m5119getZeroF1C5BW0 = Offset.Companion.m5119getZeroF1C5BW0();
            } else {
                long m5095constructorimpl = Offset.m5095constructorimpl(pointerInputChange.m6684getPanOffsetF1C5BW0() ^ (-9223372034707292160L));
                List<HistoricalChange> historical = pointerInputChange.getHistorical();
                Offset m5092boximpl = Offset.m5092boximpl(Offset.Companion.m5119getZeroF1C5BW0());
                int size = historical.size();
                for (int i = 0; i < size; i++) {
                    m5092boximpl = Offset.m5092boximpl(Offset.m5107minusMKHz9U(m5092boximpl.m5113unboximpl(), historical.get(i).m6585getPanOffsetF1C5BW0()));
                }
                m5119getZeroF1C5BW0 = Offset.m5108plusMKHz9U(m5095constructorimpl, m5092boximpl.m5113unboximpl());
            }
            if (Offset.m5100equalsimpl0(m5119getZeroF1C5BW0, Offset.Companion.m5119getZeroF1C5BW0())) {
                return null;
            }
            List<PointerInputChange> changes = pointerEvent.getChanges();
            int size2 = changes.size();
            for (int i2 = 0; i2 < size2; i2++) {
                changes.get(i2).consume();
            }
            return Offset.m5092boximpl(m5119getZeroF1C5BW0);
        }
        return null;
    }

    public static final Float consumePointerEventAsScaleOrNull(AwaitPointerEventScope awaitPointerEventScope, PointerEvent pointerEvent) {
        if (ComposeFoundationFlags.isTrackpadGestureHandlingEnabled && (PointerEventType.m6625equalsimpl0(pointerEvent.m6618getType7fucELk(), PointerEventType.Companion.m6639getScaleStart7fucELk()) || PointerEventType.m6625equalsimpl0(pointerEvent.m6618getType7fucELk(), PointerEventType.Companion.m6637getScaleChange7fucELk()) || PointerEventType.m6625equalsimpl0(pointerEvent.m6618getType7fucELk(), PointerEventType.Companion.m6638getScaleEnd7fucELk()))) {
            List<PointerInputChange> changes = pointerEvent.getChanges();
            int size = changes.size();
            float f = 1.0f;
            for (int i = 0; i < size; i++) {
                PointerInputChange pointerInputChange = changes.get(i);
                f *= pointerInputChange.getScaleFactor();
                List<HistoricalChange> historical = pointerInputChange.getHistorical();
                int size2 = historical.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    f *= historical.get(i2).getScaleFactor();
                }
            }
            if (f == 1.0f) {
                return null;
            }
            List<PointerInputChange> changes2 = pointerEvent.getChanges();
            int size3 = changes2.size();
            for (int i3 = 0; i3 < size3; i3++) {
                changes2.get(i3).consume();
            }
            return Float.valueOf(f);
        }
        return null;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object detectZoom(androidx.compose.ui.input.pointer.AwaitPointerEventScope r29, boolean r30, kotlinx.coroutines.channels.Channel<androidx.compose.foundation.gestures.TransformEvent> r31, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, java.lang.Boolean> r32, kotlin.coroutines.Continuation<? super kotlin.Unit> r33) {
        /*
            Method dump skipped, instructions count: 855
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TransformableKt.detectZoom(androidx.compose.ui.input.pointer.AwaitPointerEventScope, boolean, kotlinx.coroutines.channels.Channel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object detectNonTouchGestures(PointerInputScope pointerInputScope, Channel<TransformEvent> channel, ScrollConfig scrollConfig, Continuation<? super Unit> continuation) {
        Object awaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new TransformableKt$detectNonTouchGestures$2(continuation.getContext(), scrollConfig, channel, null), continuation);
        return awaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? awaitPointerEventScope : Unit.INSTANCE;
    }
}

package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.media3.exoplayer.RendererCapabilities;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5", f = "DragGestureDetector.kt", i = {0, 1, 2}, l = {RendererCapabilities.DECODER_SUPPORT_MASK, 385, 390}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "$this$awaitEachGesture"}, s = {"L$0", "L$0", "L$0"}, v = 1)
final class DragGestureDetectorKt$detectDragGesturesAfterLongPress$5 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
    final Function2<PointerInputChange, Offset, Unit> $onDrag;
    final Function0<Unit> $onDragCancel;
    final Function0<Unit> $onDragEnd;
    final Function1<Offset, Unit> $onDragStart;
    private Object L$0;
    int label;

    DragGestureDetectorKt$detectDragGesturesAfterLongPress$5(Function1<? super Offset, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, Function2<? super PointerInputChange, ? super Offset, Unit> function2, Continuation<? super DragGestureDetectorKt$detectDragGesturesAfterLongPress$5> continuation) {
        super(2, continuation);
        this.$onDragStart = function1;
        this.$onDragEnd = function0;
        this.$onDragCancel = function02;
        this.$onDrag = function2;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DragGestureDetectorKt$detectDragGesturesAfterLongPress$5 dragGestureDetectorKt$detectDragGesturesAfterLongPress$5 = new DragGestureDetectorKt$detectDragGesturesAfterLongPress$5(this.$onDragStart, this.$onDragEnd, this.$onDragCancel, this.$onDrag, continuation);
        dragGestureDetectorKt$detectDragGesturesAfterLongPress$5.L$0 = obj;
        return dragGestureDetectorKt$detectDragGesturesAfterLongPress$5;
    }

    @Override
    public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
        return ((DragGestureDetectorKt$detectDragGesturesAfterLongPress$5) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L32
            if (r1 == r4) goto L2a
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            java.lang.Object r0 = r11.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r0 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r0
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.util.concurrent.CancellationException -> Lc6
            goto L8c
        L1a:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L22:
            java.lang.Object r1 = r11.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.util.concurrent.CancellationException -> Lc6
            goto L61
        L2a:
            java.lang.Object r1 = r11.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.util.concurrent.CancellationException -> Lc6
            goto L4d
        L32:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.L$0
            r5 = r12
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r5 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r5
            r8 = r11
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8     // Catch: java.util.concurrent.CancellationException -> Lc6
            r11.L$0 = r5     // Catch: java.util.concurrent.CancellationException -> Lc6
            r11.label = r4     // Catch: java.util.concurrent.CancellationException -> Lc6
            r6 = 0
            r7 = 0
            r9 = 2
            r10 = 0
            java.lang.Object r12 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r5, r6, r7, r8, r9, r10)     // Catch: java.util.concurrent.CancellationException -> Lc6
            if (r12 != r0) goto L4c
            goto L8a
        L4c:
            r1 = r5
        L4d:
            androidx.compose.ui.input.pointer.PointerInputChange r12 = (androidx.compose.ui.input.pointer.PointerInputChange) r12     // Catch: java.util.concurrent.CancellationException -> Lc6
            long r4 = r12.m6682getIdJ3iCeTQ()     // Catch: java.util.concurrent.CancellationException -> Lc6
            r12 = r11
            kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12     // Catch: java.util.concurrent.CancellationException -> Lc6
            r11.L$0 = r1     // Catch: java.util.concurrent.CancellationException -> Lc6
            r11.label = r3     // Catch: java.util.concurrent.CancellationException -> Lc6
            java.lang.Object r12 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m496awaitLongPressOrCancellationrnUCldI(r1, r4, r12)     // Catch: java.util.concurrent.CancellationException -> Lc6
            if (r12 != r0) goto L61
            goto L8a
        L61:
            androidx.compose.ui.input.pointer.PointerInputChange r12 = (androidx.compose.ui.input.pointer.PointerInputChange) r12     // Catch: java.util.concurrent.CancellationException -> Lc6
            if (r12 == 0) goto Lc3
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r3 = r11.$onDragStart     // Catch: java.util.concurrent.CancellationException -> Lc6
            long r4 = r12.m6685getPositionF1C5BW0()     // Catch: java.util.concurrent.CancellationException -> Lc6
            androidx.compose.ui.geometry.Offset r4 = androidx.compose.ui.geometry.Offset.m5092boximpl(r4)     // Catch: java.util.concurrent.CancellationException -> Lc6
            r3.invoke(r4)     // Catch: java.util.concurrent.CancellationException -> Lc6
            long r3 = r12.m6682getIdJ3iCeTQ()     // Catch: java.util.concurrent.CancellationException -> Lc6
            kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputChange, androidx.compose.ui.geometry.Offset, kotlin.Unit> r12 = r11.$onDrag     // Catch: java.util.concurrent.CancellationException -> Lc6
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5$$ExternalSyntheticLambda0 r5 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5$$ExternalSyntheticLambda0     // Catch: java.util.concurrent.CancellationException -> Lc6
            r5.<init>()     // Catch: java.util.concurrent.CancellationException -> Lc6
            r12 = r11
            kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12     // Catch: java.util.concurrent.CancellationException -> Lc6
            r11.L$0 = r1     // Catch: java.util.concurrent.CancellationException -> Lc6
            r11.label = r2     // Catch: java.util.concurrent.CancellationException -> Lc6
            java.lang.Object r12 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m506dragjO51t88(r1, r3, r5, r12)     // Catch: java.util.concurrent.CancellationException -> Lc6
            if (r12 != r0) goto L8b
        L8a:
            return r0
        L8b:
            r0 = r1
        L8c:
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch: java.util.concurrent.CancellationException -> Lc6
            boolean r12 = r12.booleanValue()     // Catch: java.util.concurrent.CancellationException -> Lc6
            if (r12 == 0) goto Lbe
            androidx.compose.ui.input.pointer.PointerEvent r12 = r0.getCurrentEvent()     // Catch: java.util.concurrent.CancellationException -> Lc6
            java.util.List r12 = r12.getChanges()     // Catch: java.util.concurrent.CancellationException -> Lc6
            r0 = r12
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.util.concurrent.CancellationException -> Lc6
            int r0 = r0.size()     // Catch: java.util.concurrent.CancellationException -> Lc6
            r1 = 0
        La4:
            if (r1 >= r0) goto Lb8
            java.lang.Object r2 = r12.get(r1)     // Catch: java.util.concurrent.CancellationException -> Lc6
            androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2     // Catch: java.util.concurrent.CancellationException -> Lc6
            boolean r3 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUp(r2)     // Catch: java.util.concurrent.CancellationException -> Lc6
            if (r3 == 0) goto Lb5
            r2.consume()     // Catch: java.util.concurrent.CancellationException -> Lc6
        Lb5:
            int r1 = r1 + 1
            goto La4
        Lb8:
            kotlin.jvm.functions.Function0<kotlin.Unit> r12 = r11.$onDragEnd     // Catch: java.util.concurrent.CancellationException -> Lc6
            r12.invoke()     // Catch: java.util.concurrent.CancellationException -> Lc6
            goto Lc3
        Lbe:
            kotlin.jvm.functions.Function0<kotlin.Unit> r12 = r11.$onDragCancel     // Catch: java.util.concurrent.CancellationException -> Lc6
            r12.invoke()     // Catch: java.util.concurrent.CancellationException -> Lc6
        Lc3:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        Lc6:
            r0 = move-exception
            r12 = r0
            kotlin.jvm.functions.Function0<kotlin.Unit> r11 = r11.$onDragCancel
            r11.invoke()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final Unit invokeSuspend$lambda$0(Function2 function2, PointerInputChange pointerInputChange) {
        function2.invoke(pointerInputChange, Offset.m5092boximpl(PointerEventKt.positionChange(pointerInputChange)));
        pointerInputChange.consume();
        return Unit.INSTANCE;
    }
}

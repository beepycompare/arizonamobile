package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import com.arizona.launcher.updater.archive.download.ArchiveResumableHttpEngine;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.gestures.Scrollable2DNode$onDragStopped$1", f = "Scrollable2D.kt", i = {}, l = {ArchiveResumableHttpEngine.HTTP_RESET_CONTENT}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class Scrollable2DNode$onDragStopped$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final DragEvent.DragStopped $event;
    int label;
    final Scrollable2DNode this$0;

    Scrollable2DNode$onDragStopped$1(Scrollable2DNode scrollable2DNode, DragEvent.DragStopped dragStopped, Continuation<? super Scrollable2DNode$onDragStopped$1> continuation) {
        super(2, continuation);
        this.this$0 = scrollable2DNode;
        this.$event = dragStopped;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Scrollable2DNode$onDragStopped$1(this.this$0, this.$event, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((Scrollable2DNode$onDragStopped$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        ScrollingLogic2D scrollingLogic2D;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            scrollingLogic2D = this.this$0.scrollingLogic;
            this.label = 1;
            if (scrollingLogic2D.m629onScrollStoppedsFctU(this.$event.m489getVelocity9UxMQ8M(), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}

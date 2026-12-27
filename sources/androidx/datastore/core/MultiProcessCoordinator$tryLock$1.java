package androidx.datastore.core;

import androidx.compose.ui.spatial.RectListKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import ru.mrlargha.commonui.elements.hud.presentation.hud_screens.chicken_charge.ExpressTestRenderer;
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.datastore.core.MultiProcessCoordinator", f = "MultiProcessCoordinator.android.kt", i = {0, 0, 1, 1, 1}, l = {RectListKt.BitOffsetForGesturable, ExpressTestRenderer.CLICK_CLOSE}, m = "tryLock", n = {"$this$withTryLock_u24default$iv", "locked$iv", "$this$withTryLock_u24default$iv", "lock", "locked$iv"}, s = {"L$0", "Z$0", "L$0", "L$2", "Z$0"}, v = 1)
final class MultiProcessCoordinator$tryLock$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    Object result;
    final MultiProcessCoordinator this$0;

    MultiProcessCoordinator$tryLock$1(MultiProcessCoordinator multiProcessCoordinator, Continuation<? super MultiProcessCoordinator$tryLock$1> continuation) {
        super(continuation);
        this.this$0 = multiProcessCoordinator;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.tryLock(null, this);
    }
}

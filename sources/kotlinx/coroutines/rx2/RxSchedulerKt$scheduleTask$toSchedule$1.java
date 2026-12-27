package kotlinx.coroutines.rx2;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final class RxSchedulerKt$scheduleTask$toSchedule$1 extends FunctionReferenceImpl implements Function1<Continuation<? super Unit>, Object>, SuspendFunction {
    final CoroutineContext $ctx;
    final Runnable $decoratedBlock;
    final AtomicReference<Object> $disposableRef;

    RxSchedulerKt$scheduleTask$toSchedule$1(AtomicReference<Object> atomicReference, CoroutineContext coroutineContext, Runnable runnable) {
        super(1, Intrinsics.Kotlin.class, "task", "scheduleTask$task(Ljava/util/concurrent/atomic/AtomicReference;Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.$disposableRef = atomicReference;
        this.$ctx = coroutineContext;
        this.$decoratedBlock = runnable;
    }

    @Override
    public final Object invoke(Continuation<? super Unit> continuation) {
        Object scheduleTask$task;
        scheduleTask$task = RxSchedulerKt.scheduleTask$task(this.$disposableRef, this.$ctx, this.$decoratedBlock, continuation);
        return scheduleTask$task;
    }
}

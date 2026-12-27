package kotlinx.coroutines.rx2;

import androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.JobKt;
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0011\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0007¢\u0006\u0002\b\u0000\u001a\n\u0010\u0005\u001a\u00020\u0002*\u00020\u0001\u001aR\u0010\u000b\u001a\u00020\f*\u00020\r2\n\u0010\u000e\u001a\u00060\u000fj\u0002`\u00102\u0006\u0010\u0011\u001a\u00020\u001220\u0010\u0013\u001a,\u0012\u001e\u0012\u001c\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007j\u0002`\u0014\u0012\b\u0012\u00060\u000fj\u0002`\u00100\u0007H\u0002\"\u000e\u0010\u0015\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000*8\b\u0002\u0010\u0006\"\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007¨\u0006\u0016"}, d2 = {"asCoroutineDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lio/reactivex/Scheduler;", "asCoroutineDispatcher0", "Lkotlinx/coroutines/rx2/SchedulerCoroutineDispatcher;", "asScheduler", "Task", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "scheduleTask", "Lio/reactivex/disposables/Disposable;", "Lkotlinx/coroutines/CoroutineScope;", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "delayMillis", "", "adaptForScheduling", "Lkotlinx/coroutines/rx2/Task;", "TASK_FINISHED", "kotlinx-coroutines-rx2"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class RxSchedulerKt {
    private static final Object TASK_FINISHED = new Object();

    public static final CoroutineDispatcher asCoroutineDispatcher(Scheduler scheduler) {
        if (scheduler instanceof DispatcherScheduler) {
            return ((DispatcherScheduler) scheduler).dispatcher;
        }
        return new SchedulerCoroutineDispatcher(scheduler);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.4.2, binary compatibility with earlier versions")
    public static final SchedulerCoroutineDispatcher m11587asCoroutineDispatcher(Scheduler scheduler) {
        return new SchedulerCoroutineDispatcher(scheduler);
    }

    public static final Scheduler asScheduler(CoroutineDispatcher coroutineDispatcher) {
        if (coroutineDispatcher instanceof SchedulerCoroutineDispatcher) {
            return ((SchedulerCoroutineDispatcher) coroutineDispatcher).getScheduler();
        }
        return new DispatcherScheduler(coroutineDispatcher);
    }

    public static final Disposable scheduleTask(CoroutineScope coroutineScope, Runnable runnable, long j, Function1<? super Function1<? super Continuation<? super Unit>, ? extends Object>, ? extends Runnable> function1) {
        CoroutineContext coroutineContext = coroutineScope.getCoroutineContext();
        Runnable onSchedule = RxJavaPlugins.onSchedule(runnable);
        AtomicReference atomicReference = new AtomicReference(null);
        Runnable invoke = function1.invoke(new RxSchedulerKt$scheduleTask$toSchedule$1(atomicReference, coroutineContext, onSchedule));
        if (CoroutineScopeKt.isActive(coroutineScope)) {
            if (j <= 0) {
                invoke.run();
                Disposable empty = Disposables.empty();
                atomicReference.set(empty);
                return empty;
            }
            DisposableHandle invokeOnTimeout = DelayKt.getDelay(coroutineContext).invokeOnTimeout(j, invoke, coroutineContext);
            DisposableHandle disposeOnCompletion = JobKt.disposeOnCompletion(JobKt.getJob(coroutineContext), invokeOnTimeout);
            WorkerTaskDisposable workerTaskDisposable = new WorkerTaskDisposable(invokeOnTimeout, disposeOnCompletion);
            if (MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(atomicReference, null, workerTaskDisposable)) {
                return workerTaskDisposable;
            }
            disposeOnCompletion.dispose();
            return Disposables.empty();
        }
        return Disposables.disposed();
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object scheduleTask$task(java.util.concurrent.atomic.AtomicReference<java.lang.Object> r5, kotlin.coroutines.CoroutineContext r6, final java.lang.Runnable r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            boolean r0 = r8 instanceof kotlinx.coroutines.rx2.RxSchedulerKt$scheduleTask$task$1
            if (r0 == 0) goto L14
            r0 = r8
            kotlinx.coroutines.rx2.RxSchedulerKt$scheduleTask$task$1 r0 = (kotlinx.coroutines.rx2.RxSchedulerKt$scheduleTask$task$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            kotlinx.coroutines.rx2.RxSchedulerKt$scheduleTask$task$1 r0 = new kotlinx.coroutines.rx2.RxSchedulerKt$scheduleTask$task$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            java.lang.Object r5 = r0.L$2
            java.lang.Runnable r5 = (java.lang.Runnable) r5
            java.lang.Object r5 = r0.L$1
            r6 = r5
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            java.lang.Object r5 = r0.L$0
            java.util.concurrent.atomic.AtomicReference r5 = (java.util.concurrent.atomic.AtomicReference) r5
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L38
            goto L74
        L38:
            r7 = move-exception
            goto L93
        L3a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L42:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r5.get()
            boolean r2 = r8 instanceof io.reactivex.disposables.Disposable
            if (r2 == 0) goto L50
            io.reactivex.disposables.Disposable r8 = (io.reactivex.disposables.Disposable) r8
            goto L51
        L50:
            r8 = r4
        L51:
            if (r8 == 0) goto L5c
            boolean r8 = r8.isDisposed()
            if (r8 != r3) goto L5c
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L5c:
            kotlinx.coroutines.rx2.RxSchedulerKt$$ExternalSyntheticLambda0 r8 = new kotlinx.coroutines.rx2.RxSchedulerKt$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L38
            r8.<init>()     // Catch: java.lang.Throwable -> L38
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L38
            r0.L$1 = r6     // Catch: java.lang.Throwable -> L38
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Throwable -> L38
            r0.L$2 = r7     // Catch: java.lang.Throwable -> L38
            r0.label = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r6 = kotlinx.coroutines.InterruptibleKt.runInterruptible$default(r4, r8, r0, r3, r4)     // Catch: java.lang.Throwable -> L38
            if (r6 != r1) goto L74
            return r1
        L74:
            java.lang.Object r6 = kotlinx.coroutines.rx2.RxSchedulerKt.TASK_FINISHED
            boolean r6 = androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(r5, r4, r6)
            if (r6 != 0) goto Lb2
            java.lang.Object r5 = r5.get()
            boolean r6 = r5 instanceof kotlinx.coroutines.rx2.WorkerTaskDisposable
            if (r6 == 0) goto L87
            r4 = r5
            kotlinx.coroutines.rx2.WorkerTaskDisposable r4 = (kotlinx.coroutines.rx2.WorkerTaskDisposable) r4
        L87:
            if (r4 == 0) goto Lb2
            kotlinx.coroutines.DisposableHandle r5 = r4.getCleanupOnScopeCancellationHandle()
            if (r5 == 0) goto Lb2
        L8f:
            r5.dispose()
            goto Lb2
        L93:
            kotlinx.coroutines.rx2.RxCancellableKt.handleUndeliverableException(r7, r6)     // Catch: java.lang.Throwable -> Lb5
            java.lang.Object r6 = kotlinx.coroutines.rx2.RxSchedulerKt.TASK_FINISHED
            boolean r6 = androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(r5, r4, r6)
            if (r6 != 0) goto Lb2
            java.lang.Object r5 = r5.get()
            boolean r6 = r5 instanceof kotlinx.coroutines.rx2.WorkerTaskDisposable
            if (r6 == 0) goto La9
            r4 = r5
            kotlinx.coroutines.rx2.WorkerTaskDisposable r4 = (kotlinx.coroutines.rx2.WorkerTaskDisposable) r4
        La9:
            if (r4 == 0) goto Lb2
            kotlinx.coroutines.DisposableHandle r5 = r4.getCleanupOnScopeCancellationHandle()
            if (r5 == 0) goto Lb2
            goto L8f
        Lb2:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        Lb5:
            r6 = move-exception
            java.lang.Object r7 = kotlinx.coroutines.rx2.RxSchedulerKt.TASK_FINISHED
            boolean r7 = androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(r5, r4, r7)
            if (r7 != 0) goto Ld4
            java.lang.Object r5 = r5.get()
            boolean r7 = r5 instanceof kotlinx.coroutines.rx2.WorkerTaskDisposable
            if (r7 == 0) goto Lc9
            r4 = r5
            kotlinx.coroutines.rx2.WorkerTaskDisposable r4 = (kotlinx.coroutines.rx2.WorkerTaskDisposable) r4
        Lc9:
            if (r4 == 0) goto Ld4
            kotlinx.coroutines.DisposableHandle r5 = r4.getCleanupOnScopeCancellationHandle()
            if (r5 == 0) goto Ld4
            r5.dispose()
        Ld4:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx2.RxSchedulerKt.scheduleTask$task(java.util.concurrent.atomic.AtomicReference, kotlin.coroutines.CoroutineContext, java.lang.Runnable, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final Unit scheduleTask$task$lambda$0(Runnable runnable) {
        runnable.run();
        return Unit.INSTANCE;
    }
}

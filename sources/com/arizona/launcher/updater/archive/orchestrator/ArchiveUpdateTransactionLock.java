package com.arizona.launcher.updater.archive.orchestrator;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0086@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bÊ\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000f"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdateTransactionLock;", "", "<init>", "()V", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "isLocked", "", "()Z", "withLock", ExifInterface.GPS_DIRECTION_TRUE, "action", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArchiveUpdateTransactionLock {
    public static final int $stable = 0;
    public static final ArchiveUpdateTransactionLock INSTANCE = new ArchiveUpdateTransactionLock();
    private static final Mutex mutex = MutexKt.Mutex$default(false, 1, null);

    private ArchiveUpdateTransactionLock() {
    }

    public final boolean isLocked() {
        return mutex.isLocked();
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object withLock(kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super T> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateTransactionLock$withLock$1
            if (r0 == 0) goto L14
            r0 = r8
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateTransactionLock$withLock$1 r0 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateTransactionLock$withLock$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateTransactionLock$withLock$1 r0 = new com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateTransactionLock$withLock$1
            r0.<init>(r6, r8)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L4e
            if (r1 == r3) goto L40
            if (r1 != r2) goto L38
            java.lang.Object r7 = r0.L$1
            kotlinx.coroutines.sync.Mutex r7 = (kotlinx.coroutines.sync.Mutex) r7
            java.lang.Object r8 = r0.L$0
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L36
            goto L74
        L36:
            r6 = move-exception
            goto L7c
        L38:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L40:
            java.lang.Object r7 = r0.L$1
            kotlinx.coroutines.sync.Mutex r7 = (kotlinx.coroutines.sync.Mutex) r7
            java.lang.Object r1 = r0.L$0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = r7
            r7 = r1
            goto L60
        L4e:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.sync.Mutex r6 = com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateTransactionLock.mutex
            r0.L$0 = r7
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r1 = r6.lock(r4, r0)
            if (r1 != r8) goto L60
            goto L70
        L60:
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Throwable -> L78
            r0.L$0 = r1     // Catch: java.lang.Throwable -> L78
            r0.L$1 = r6     // Catch: java.lang.Throwable -> L78
            r0.label = r2     // Catch: java.lang.Throwable -> L78
            java.lang.Object r7 = r7.invoke(r0)     // Catch: java.lang.Throwable -> L78
            if (r7 != r8) goto L71
        L70:
            return r8
        L71:
            r5 = r7
            r7 = r6
            r6 = r5
        L74:
            r7.unlock(r4)
            return r6
        L78:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L7c:
            r7.unlock(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateTransactionLock.withLock(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

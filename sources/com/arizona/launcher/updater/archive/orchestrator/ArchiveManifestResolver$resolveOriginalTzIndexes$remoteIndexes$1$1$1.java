package com.arizona.launcher.updater.archive.orchestrator;

import com.arizona.launcher.updater.archive.manifest.OriginalTzArchiveManifestDescriptor;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Semaphore;
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/arizona/launcher/updater/archive/orchestrator/OriginalTzArchivePackageIndex;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolver$resolveOriginalTzIndexes$remoteIndexes$1$1$1", f = "ArchiveManifestResolver.kt", i = {0, 1, 1}, l = {1003, 210}, m = "invokeSuspend", n = {"$this$withPermit$iv", "$this$withPermit$iv", "packageDescriptor"}, nl = {1004, 209}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class ArchiveManifestResolver$resolveOriginalTzIndexes$remoteIndexes$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Integer, ? extends OriginalTzArchivePackageIndex>>, Object> {
    final OriginalTzArchiveManifestDescriptor $descriptor;
    final Semaphore $limiter;
    final String $serverBaseUrl;
    final int $slot;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final ArchiveManifestResolver this$0;

    ArchiveManifestResolver$resolveOriginalTzIndexes$remoteIndexes$1$1$1(Semaphore semaphore, OriginalTzArchiveManifestDescriptor originalTzArchiveManifestDescriptor, int i, ArchiveManifestResolver archiveManifestResolver, String str, Continuation<? super ArchiveManifestResolver$resolveOriginalTzIndexes$remoteIndexes$1$1$1> continuation) {
        super(2, continuation);
        this.$limiter = semaphore;
        this.$descriptor = originalTzArchiveManifestDescriptor;
        this.$slot = i;
        this.this$0 = archiveManifestResolver;
        this.$serverBaseUrl = str;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArchiveManifestResolver$resolveOriginalTzIndexes$remoteIndexes$1$1$1(this.$limiter, this.$descriptor, this.$slot, this.this$0, this.$serverBaseUrl, continuation);
    }

    @Override
    public Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Integer, ? extends OriginalTzArchivePackageIndex>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<Integer, OriginalTzArchivePackageIndex>>) continuation);
    }

    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Integer, OriginalTzArchivePackageIndex>> continuation) {
        return ((ArchiveManifestResolver$resolveOriginalTzIndexes$remoteIndexes$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3f
            if (r1 == r3) goto L28
            if (r1 != r2) goto L20
            int r0 = r9.I$0
            java.lang.Object r1 = r9.L$1
            com.arizona.launcher.updater.archive.manifest.OriginalTzArchivePackageDescriptor r1 = (com.arizona.launcher.updater.archive.manifest.OriginalTzArchivePackageDescriptor) r1
            java.lang.Object r9 = r9.L$0
            kotlinx.coroutines.sync.Semaphore r9 = (kotlinx.coroutines.sync.Semaphore) r9
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L1d
            goto L8d
        L1d:
            r10 = move-exception
            goto Lca
        L20:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L28:
            int r1 = r9.I$0
            java.lang.Object r3 = r9.L$3
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r9.L$2
            com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolver r4 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolver) r4
            java.lang.Object r5 = r9.L$1
            com.arizona.launcher.updater.archive.manifest.OriginalTzArchiveManifestDescriptor r5 = (com.arizona.launcher.updater.archive.manifest.OriginalTzArchiveManifestDescriptor) r5
            java.lang.Object r6 = r9.L$0
            kotlinx.coroutines.sync.Semaphore r6 = (kotlinx.coroutines.sync.Semaphore) r6
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r6
            goto L63
        L3f:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.sync.Semaphore r10 = r9.$limiter
            com.arizona.launcher.updater.archive.manifest.OriginalTzArchiveManifestDescriptor r5 = r9.$descriptor
            int r1 = r9.$slot
            com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolver r4 = r9.this$0
            java.lang.String r6 = r9.$serverBaseUrl
            r7 = r9
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r9.L$0 = r10
            r9.L$1 = r5
            r9.L$2 = r4
            r9.L$3 = r6
            r9.I$0 = r1
            r9.label = r3
            java.lang.Object r3 = r10.acquire(r7)
            if (r3 != r0) goto L62
            goto L87
        L62:
            r3 = r6
        L63:
            kotlin.coroutines.CoroutineContext r6 = r9.getContext()     // Catch: java.lang.Throwable -> Lc6
            kotlinx.coroutines.JobKt.ensureActive(r6)     // Catch: java.lang.Throwable -> Lc6
            java.util.List r5 = r5.getPackages()     // Catch: java.lang.Throwable -> Lc6
            java.lang.Object r5 = r5.get(r1)     // Catch: java.lang.Throwable -> Lc6
            com.arizona.launcher.updater.archive.manifest.OriginalTzArchivePackageDescriptor r5 = (com.arizona.launcher.updater.archive.manifest.OriginalTzArchivePackageDescriptor) r5     // Catch: java.lang.Throwable -> Lc6
            r9.L$0 = r10     // Catch: java.lang.Throwable -> Lc6
            r9.L$1 = r5     // Catch: java.lang.Throwable -> Lc6
            r6 = 0
            r9.L$2 = r6     // Catch: java.lang.Throwable -> Lc6
            r9.L$3 = r6     // Catch: java.lang.Throwable -> Lc6
            r9.I$0 = r1     // Catch: java.lang.Throwable -> Lc6
            r9.label = r2     // Catch: java.lang.Throwable -> Lc6
            java.lang.Object r9 = com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolver.access$readRemoteIndex(r4, r5, r3, r9)     // Catch: java.lang.Throwable -> Lc6
            if (r9 != r0) goto L88
        L87:
            return r0
        L88:
            r0 = r10
            r10 = r9
            r9 = r0
            r0 = r1
            r1 = r5
        L8d:
            com.arizona.launcher.updater.archive.orchestrator.OriginalTzArchivePackageIndexResult r10 = (com.arizona.launcher.updater.archive.orchestrator.OriginalTzArchivePackageIndexResult) r10     // Catch: java.lang.Throwable -> L1d
            boolean r2 = r10 instanceof com.arizona.launcher.updater.archive.orchestrator.OriginalTzArchivePackageIndexResult.Success     // Catch: java.lang.Throwable -> L1d
            if (r2 == 0) goto La5
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Throwable -> L1d
            com.arizona.launcher.updater.archive.orchestrator.OriginalTzArchivePackageIndexResult$Success r10 = (com.arizona.launcher.updater.archive.orchestrator.OriginalTzArchivePackageIndexResult.Success) r10     // Catch: java.lang.Throwable -> L1d
            com.arizona.launcher.updater.archive.orchestrator.OriginalTzArchivePackageIndex r10 = r10.getIndex()     // Catch: java.lang.Throwable -> L1d
            kotlin.Pair r10 = kotlin.TuplesKt.to(r0, r10)     // Catch: java.lang.Throwable -> L1d
            r9.release()
            return r10
        La5:
            boolean r0 = r10 instanceof com.arizona.launcher.updater.archive.orchestrator.OriginalTzArchivePackageIndexResult.Failure     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto Lc0
            com.arizona.launcher.updater.archive.orchestrator.OriginalTzRemoteIndexException r0 = new com.arizona.launcher.updater.archive.orchestrator.OriginalTzRemoteIndexException     // Catch: java.lang.Throwable -> L1d
            java.lang.String r1 = r1.getId()     // Catch: java.lang.Throwable -> L1d
            r2 = r10
            com.arizona.launcher.updater.archive.orchestrator.OriginalTzArchivePackageIndexResult$Failure r2 = (com.arizona.launcher.updater.archive.orchestrator.OriginalTzArchivePackageIndexResult.Failure) r2     // Catch: java.lang.Throwable -> L1d
            com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolutionErrorCode r2 = r2.getCode()     // Catch: java.lang.Throwable -> L1d
            com.arizona.launcher.updater.archive.orchestrator.OriginalTzArchivePackageIndexResult$Failure r10 = (com.arizona.launcher.updater.archive.orchestrator.OriginalTzArchivePackageIndexResult.Failure) r10     // Catch: java.lang.Throwable -> L1d
            java.lang.String r10 = r10.getDetail()     // Catch: java.lang.Throwable -> L1d
            r0.<init>(r1, r2, r10)     // Catch: java.lang.Throwable -> L1d
            throw r0     // Catch: java.lang.Throwable -> L1d
        Lc0:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L1d
            r10.<init>()     // Catch: java.lang.Throwable -> L1d
            throw r10     // Catch: java.lang.Throwable -> L1d
        Lc6:
            r9 = move-exception
            r8 = r10
            r10 = r9
            r9 = r8
        Lca:
            r9.release()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolver$resolveOriginalTzIndexes$remoteIndexes$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package com.arizona.launcher.updater.archive.orchestrator;

import com.arizona.launcher.updater.archive.manifest.OriginalTzArchiveManifestDescriptor;
import com.arizona.launcher.updater.archive.state.ArchiveUpdaterState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveManifestResolutionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateCheckCoordinator$resolveWithBootstrapPrefetch$2", f = "ArchiveUpdateCheckCoordinator.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {455, 461, 461}, m = "invokeSuspend", n = {"$this$coroutineScope", "prefetch", "resolution", "$this$coroutineScope", "prefetch", "resolution", "$this$coroutineScope", "prefetch", "resolution"}, nl = {456, 464, 464}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 2)
final class ArchiveUpdateCheckCoordinator$resolveWithBootstrapPrefetch$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ArchiveManifestResolutionResult>, Object> {
    final ArchiveBootstrapPrefetcher $bootstrapPrefetcher;
    final ArchiveManifestCandidate $candidate;
    final OriginalTzArchiveManifestDescriptor $descriptor;
    final ArchiveUpdaterState $loadedState;
    final String $serverBaseUrl;
    private Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final ArchiveUpdateCheckCoordinator this$0;

    ArchiveUpdateCheckCoordinator$resolveWithBootstrapPrefetch$2(ArchiveUpdateCheckCoordinator archiveUpdateCheckCoordinator, ArchiveManifestCandidate archiveManifestCandidate, String str, ArchiveUpdaterState archiveUpdaterState, OriginalTzArchiveManifestDescriptor originalTzArchiveManifestDescriptor, ArchiveBootstrapPrefetcher archiveBootstrapPrefetcher, Continuation<? super ArchiveUpdateCheckCoordinator$resolveWithBootstrapPrefetch$2> continuation) {
        super(2, continuation);
        this.this$0 = archiveUpdateCheckCoordinator;
        this.$candidate = archiveManifestCandidate;
        this.$serverBaseUrl = str;
        this.$loadedState = archiveUpdaterState;
        this.$descriptor = originalTzArchiveManifestDescriptor;
        this.$bootstrapPrefetcher = archiveBootstrapPrefetcher;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ArchiveUpdateCheckCoordinator$resolveWithBootstrapPrefetch$2 archiveUpdateCheckCoordinator$resolveWithBootstrapPrefetch$2 = new ArchiveUpdateCheckCoordinator$resolveWithBootstrapPrefetch$2(this.this$0, this.$candidate, this.$serverBaseUrl, this.$loadedState, this.$descriptor, this.$bootstrapPrefetcher, continuation);
        archiveUpdateCheckCoordinator$resolveWithBootstrapPrefetch$2.L$0 = obj;
        return archiveUpdateCheckCoordinator$resolveWithBootstrapPrefetch$2;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ArchiveManifestResolutionResult> continuation) {
        return ((ArchiveUpdateCheckCoordinator$resolveWithBootstrapPrefetch$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateCheckCoordinator$resolveWithBootstrapPrefetch$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateCheckCoordinator$resolveWithBootstrapPrefetch$2$2", f = "ArchiveUpdateCheckCoordinator.kt", i = {}, l = {462}, m = "invokeSuspend", n = {}, nl = {463}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Job $prefetch;
        int label;

        AnonymousClass2(Job job, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$prefetch = job;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$prefetch, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (JobKt.cancelAndJoin(this.$prefetch, this) == coroutine_suspended) {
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
}

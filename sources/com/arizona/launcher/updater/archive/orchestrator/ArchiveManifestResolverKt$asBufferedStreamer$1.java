package com.arizona.launcher.updater.archive.orchestrator;

import kotlin.Metadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class ArchiveManifestResolverKt$asBufferedStreamer$1 implements ArchiveByteRangeStreamer {
    final ArchiveByteRangeSource $this_asBufferedStreamer;

    ArchiveManifestResolverKt$asBufferedStreamer$1(ArchiveByteRangeSource archiveByteRangeSource) {
        this.$this_asBufferedStreamer = archiveByteRangeSource;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object stream(com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeRequest r5, kotlin.jvm.functions.Function1<? super java.io.InputStream, kotlin.Unit> r6, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeStreamResult> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolverKt$asBufferedStreamer$1$stream$1
            if (r0 == 0) goto L14
            r0 = r7
            com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolverKt$asBufferedStreamer$1$stream$1 r0 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolverKt$asBufferedStreamer$1$stream$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolverKt$asBufferedStreamer$1$stream$1 r0 = new com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolverKt$asBufferedStreamer$1$stream$1
            r0.<init>(r4, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.L$1
            r6 = r4
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            java.lang.Object r4 = r0.L$0
            com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeRequest r4 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeRequest) r4
            kotlin.ResultKt.throwOnFailure(r7)
            goto L51
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            kotlin.ResultKt.throwOnFailure(r7)
            com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeSource r4 = r4.$this_asBufferedStreamer
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r7
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r7 = r4.fetch(r5, r0)
            if (r7 != r1) goto L51
            return r1
        L51:
            com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeResult r7 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeResult) r7
            boolean r4 = r7 instanceof com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeResult.Success
            if (r4 == 0) goto L8b
            java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream
            com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeResult$Success r7 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeResult.Success) r7
            com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeResponse r5 = r7.getResponse()
            byte[] r5 = r5.getBytes()
            r4.<init>(r5)
            r6.invoke(r4)
            com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeStreamResult$Success r4 = new com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeStreamResult$Success
            com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeResponse r5 = r7.getResponse()
            com.arizona.launcher.updater.archive.range.StrongEtag r5 = r5.getStrongEtag()
            com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeResponse r6 = r7.getResponse()
            java.lang.String r6 = r6.getEffectiveUrl()
            com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeResponse r7 = r7.getResponse()
            byte[] r7 = r7.getBytes()
            int r7 = r7.length
            long r0 = (long) r7
            r4.<init>(r5, r6, r0)
            com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeStreamResult r4 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeStreamResult) r4
            return r4
        L8b:
            boolean r4 = r7 instanceof com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeResult.Failure
            if (r4 == 0) goto La5
            com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeStreamResult$Failure r4 = new com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeStreamResult$Failure
            com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeResult$Failure r7 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeResult.Failure) r7
            com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeErrorCode r5 = r7.getCode()
            java.lang.Integer r6 = r7.getHttpStatus()
            java.lang.String r7 = r7.getDetail()
            r4.<init>(r5, r6, r7)
            com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeStreamResult r4 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeStreamResult) r4
            return r4
        La5:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolverKt$asBufferedStreamer$1.stream(com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeRequest, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

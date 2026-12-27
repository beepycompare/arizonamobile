package com.arizona.launcher.updater.archive.download;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0080@¢\u0006\u0002\u0010\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"ARCHIVE_NETWORK_RECONNECT_TIMEOUT_MS", "", "awaitValidatedNetworkWithin", "", "Lcom/arizona/launcher/updater/archive/download/ArchiveNetworkMonitor;", "timeoutMs", "(Lcom/arizona/launcher/updater/archive/download/ArchiveNetworkMonitor;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class ArchiveNetworkMonitorKt {
    public static final long ARCHIVE_NETWORK_RECONNECT_TIMEOUT_MS = 30000;

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object awaitValidatedNetworkWithin(com.arizona.launcher.updater.archive.download.ArchiveNetworkMonitor r6, long r7, kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            boolean r0 = r9 instanceof com.arizona.launcher.updater.archive.download.ArchiveNetworkMonitorKt$awaitValidatedNetworkWithin$1
            if (r0 == 0) goto L14
            r0 = r9
            com.arizona.launcher.updater.archive.download.ArchiveNetworkMonitorKt$awaitValidatedNetworkWithin$1 r0 = (com.arizona.launcher.updater.archive.download.ArchiveNetworkMonitorKt$awaitValidatedNetworkWithin$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.arizona.launcher.updater.archive.download.ArchiveNetworkMonitorKt$awaitValidatedNetworkWithin$1 r0 = new com.arizona.launcher.updater.archive.download.ArchiveNetworkMonitorKt$awaitValidatedNetworkWithin$1
            r0.<init>(r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            long r6 = r0.J$0
            java.lang.Object r6 = r0.L$0
            com.arizona.launcher.updater.archive.download.ArchiveNetworkMonitor r6 = (com.arizona.launcher.updater.archive.download.ArchiveNetworkMonitor) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5a
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            kotlin.ResultKt.throwOnFailure(r9)
            r4 = 0
            int r9 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r9 <= 0) goto L69
            com.arizona.launcher.updater.archive.download.ArchiveNetworkMonitorKt$awaitValidatedNetworkWithin$3 r9 = new com.arizona.launcher.updater.archive.download.ArchiveNetworkMonitorKt$awaitValidatedNetworkWithin$3
            r2 = 0
            r9.<init>(r6, r2)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            r0.J$0 = r7
            r0.label = r3
            java.lang.Object r9 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r7, r9, r0)
            if (r9 != r1) goto L5a
            return r1
        L5a:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            if (r9 == 0) goto L63
            boolean r6 = r9.booleanValue()
            goto L64
        L63:
            r6 = 0
        L64:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            return r6
        L69:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r9 = "timeoutMs must be > 0, was "
            r6.<init>(r9)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.download.ArchiveNetworkMonitorKt.awaitValidatedNetworkWithin(com.arizona.launcher.updater.archive.download.ArchiveNetworkMonitor, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object awaitValidatedNetworkWithin$default(ArchiveNetworkMonitor archiveNetworkMonitor, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 30000;
        }
        return awaitValidatedNetworkWithin(archiveNetworkMonitor, j, continuation);
    }
}

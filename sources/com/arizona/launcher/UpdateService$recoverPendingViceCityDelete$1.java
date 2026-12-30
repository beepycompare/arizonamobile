package com.arizona.launcher;

import android.util.Log;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveViceCityDeleteFinalizeResult;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveViceCityDeleteRecoveryResult;
import com.arizona.launcher.updater.archive.orchestrator.ViceCityArchiveContentManager;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.UpdateService$recoverPendingViceCityDelete$1", f = "UpdateService.kt", i = {0}, l = {1128}, m = "invokeSuspend", n = {"recovered"}, nl = {1158}, s = {"I$0"}, v = 2)
final class UpdateService$recoverPendingViceCityDelete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int label;
    final UpdateService this$0;

    UpdateService$recoverPendingViceCityDelete$1(UpdateService updateService, Continuation<? super UpdateService$recoverPendingViceCityDelete$1> continuation) {
        super(2, continuation);
        this.this$0 = updateService;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateService$recoverPendingViceCityDelete$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UpdateService$recoverPendingViceCityDelete$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.UpdateService$recoverPendingViceCityDelete$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final ArchiveViceCityDeleteRecoveryResult invokeSuspend$lambda$0(UpdateService updateService) {
        boolean persistViceCityPreference;
        ViceCityArchiveContentManager forAndroid$default = ViceCityArchiveContentManager.Companion.forAndroid$default(ViceCityArchiveContentManager.Companion, updateService, null, 2, null);
        if (forAndroid$default == null) {
            return new ArchiveViceCityDeleteRecoveryResult.Failure("Vice-City archive storage is unavailable");
        }
        ArchiveViceCityDeleteRecoveryResult recoverPendingDelete = forAndroid$default.recoverPendingDelete();
        if (!Intrinsics.areEqual(recoverPendingDelete, ArchiveViceCityDeleteRecoveryResult.NoPending.INSTANCE) && !(recoverPendingDelete instanceof ArchiveViceCityDeleteRecoveryResult.Failure)) {
            if (Intrinsics.areEqual(recoverPendingDelete, ArchiveViceCityDeleteRecoveryResult.Recovered.INSTANCE)) {
                persistViceCityPreference = updateService.persistViceCityPreference(false);
                if (!persistViceCityPreference) {
                    return new ArchiveViceCityDeleteRecoveryResult.Failure("Unable to persist the Vice-City setting");
                }
                ArchiveViceCityDeleteFinalizeResult finalizePendingDelete = forAndroid$default.finalizePendingDelete();
                if (finalizePendingDelete instanceof ArchiveViceCityDeleteFinalizeResult.Failure) {
                    Log.w("UPDATE_SERVICE", "Vice-City delete acknowledgement remains pending: " + ((ArchiveViceCityDeleteFinalizeResult.Failure) finalizePendingDelete).getDetail());
                    return recoverPendingDelete;
                } else if (!Intrinsics.areEqual(finalizePendingDelete, ArchiveViceCityDeleteFinalizeResult.Finalized.INSTANCE) && !Intrinsics.areEqual(finalizePendingDelete, ArchiveViceCityDeleteFinalizeResult.NoPending.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        return recoverPendingDelete;
    }
}

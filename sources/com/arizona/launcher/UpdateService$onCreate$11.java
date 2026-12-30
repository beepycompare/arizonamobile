package com.arizona.launcher;

import com.arizona.launcher.updater.archive.orchestrator.ArchivePayloadAuditResult;
import com.miami.game.core.settings.mods.ModsPreferences;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePayloadAuditResult;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.UpdateService$onCreate$11", f = "UpdateService.kt", i = {}, l = {394, 397}, m = "invokeSuspend", n = {}, nl = {397, -1}, s = {}, v = 2)
final class UpdateService$onCreate$11 extends SuspendLambda implements Function1<Continuation<? super ArchivePayloadAuditResult>, Object> {
    int label;
    final UpdateService this$0;

    UpdateService$onCreate$11(UpdateService updateService, Continuation<? super UpdateService$onCreate$11> continuation) {
        super(1, continuation);
        this.this$0 = updateService;
    }

    @Override
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UpdateService$onCreate$11(this.this$0, continuation);
    }

    @Override
    public final Object invoke(Continuation<? super ArchivePayloadAuditResult> continuation) {
        return ((UpdateService$onCreate$11) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "com.arizona.launcher.UpdateService$onCreate$11$1", f = "UpdateService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final UpdateService this$0;

        AnonymousClass1(UpdateService updateService, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = updateService;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ModsPreferences.INSTANCE.setEnabled(this.this$0, false);
            return Unit.INSTANCE;
        }
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            return r7
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3d
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.CoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7
            com.arizona.launcher.UpdateService$onCreate$11$1 r1 = new com.arizona.launcher.UpdateService$onCreate$11$1
            com.arizona.launcher.UpdateService r4 = r6.this$0
            r5 = 0
            r1.<init>(r4, r5)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r1, r4)
            if (r7 != r0) goto L3d
            goto L4a
        L3d:
            com.arizona.launcher.UpdateService r7 = r6.this$0
            r1 = r6
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r6.label = r2
            java.lang.Object r6 = com.arizona.launcher.UpdateService.access$auditEnabledArchiveContent(r7, r1)
            if (r6 != r0) goto L4b
        L4a:
            return r0
        L4b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.UpdateService$onCreate$11.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

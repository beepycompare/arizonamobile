package com.arizona.launcher;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.arizona.launcher.UpdateService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/arizona/launcher/UpdateService$ViceCityRequestResult;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.UpdateService$retainViceCityContent$1", f = "UpdateService.kt", i = {}, l = {897}, m = "invokeSuspend", n = {}, nl = {TypedValues.Custom.TYPE_REFERENCE}, s = {}, v = 2)
final class UpdateService$retainViceCityContent$1 extends SuspendLambda implements Function1<Continuation<? super UpdateService.ViceCityRequestResult>, Object> {
    int label;
    final UpdateService this$0;

    UpdateService$retainViceCityContent$1(UpdateService updateService, Continuation<? super UpdateService$retainViceCityContent$1> continuation) {
        super(1, continuation);
        this.this$0 = updateService;
    }

    @Override
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UpdateService$retainViceCityContent$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(Continuation<? super UpdateService.ViceCityRequestResult> continuation) {
        return ((UpdateService$retainViceCityContent$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object withViceCityArchiveLock;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        final UpdateService updateService = this.this$0;
        this.label = 1;
        withViceCityArchiveLock = updateService.withViceCityArchiveLock(new Function0() {
            @Override
            public final Object invoke() {
                return UpdateService$retainViceCityContent$1.invokeSuspend$lambda$0(UpdateService.this);
            }
        }, this);
        return withViceCityArchiveLock == coroutine_suspended ? coroutine_suspended : withViceCityArchiveLock;
    }

    static final UpdateService.ViceCityRequestResult invokeSuspend$lambda$0(UpdateService updateService) {
        boolean persistViceCityPreference;
        persistViceCityPreference = updateService.persistViceCityPreference(false);
        if (persistViceCityPreference) {
            return new UpdateService.ViceCityRequestResult(true, 0L, null, false, true, 6, null);
        }
        return new UpdateService.ViceCityRequestResult(false, 0L, "Unable to persist the Vice-City setting", null, false, 26, null);
    }
}

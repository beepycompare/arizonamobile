package ru.mrlargha.commonui.elements.donate.presentation;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.donate.presentation.DonateStates$setPayPassLevels$1", f = "DonateStates.kt", i = {1, 2}, l = {310, 312, TypedValues.AttributesType.TYPE_PATH_ROTATE}, m = "invokeSuspend", n = {RemoteConfigConstants.ResponseFieldKey.STATE, RemoteConfigConstants.ResponseFieldKey.STATE}, nl = {311, 315, 310}, s = {"L$0", "L$0"}, v = 2)
final class DonateStates$setPayPassLevels$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final DonateStates this$0;

    DonateStates$setPayPassLevels$1(DonateStates donateStates, Continuation<? super DonateStates$setPayPassLevels$1> continuation) {
        super(2, continuation);
        this.this$0 = donateStates;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DonateStates$setPayPassLevels$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DonateStates$setPayPassLevels$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L27
            if (r1 == r4) goto L23
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            goto L1a
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            java.lang.Object r6 = r6.L$0
            ru.mrlargha.commonui.elements.donate.domain.ResultState r6 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L99
        L23:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3c
        L27:
            kotlin.ResultKt.throwOnFailure(r7)
            ru.mrlargha.commonui.elements.donate.presentation.DonateStates r7 = r6.this$0
            ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl r7 = ru.mrlargha.commonui.elements.donate.presentation.DonateStates.access$getRepository$p(r7)
            r1 = r6
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r6.label = r4
            java.lang.Object r7 = r7.getPayPassLevels(r1)
            if (r7 != r0) goto L3c
            goto L98
        L3c:
            ru.mrlargha.commonui.elements.donate.domain.ResultState r7 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r7
            boolean r1 = r7 instanceof ru.mrlargha.commonui.elements.donate.domain.ResultState.Error
            if (r1 == 0) goto L66
            ru.mrlargha.commonui.elements.donate.presentation.DonateStates r1 = r6.this$0
            kotlinx.coroutines.flow.MutableStateFlow r1 = ru.mrlargha.commonui.elements.donate.presentation.DonateStates.access$get_payPassLevelsState$p(r1)
            ru.mrlargha.commonui.elements.donate.presentation.UiState$Error r2 = new ru.mrlargha.commonui.elements.donate.presentation.UiState$Error
            r4 = r7
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Error r4 = (ru.mrlargha.commonui.elements.donate.domain.ResultState.Error) r4
            java.lang.String r4 = r4.getMessage()
            r2.<init>(r4)
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r6 = r1.emit(r2, r4)
            if (r6 != r0) goto L99
            goto L98
        L66:
            boolean r1 = r7 instanceof ru.mrlargha.commonui.elements.donate.domain.ResultState.Success
            if (r1 == 0) goto L9c
            ru.mrlargha.commonui.elements.donate.presentation.DonateStates r1 = r6.this$0
            kotlinx.coroutines.flow.MutableStateFlow r1 = ru.mrlargha.commonui.elements.donate.presentation.DonateStates.access$get_payPassLevelsState$p(r1)
            ru.mrlargha.commonui.elements.donate.presentation.UiState$Successful r3 = new ru.mrlargha.commonui.elements.donate.presentation.UiState$Successful
            r4 = r7
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Success r4 = (ru.mrlargha.commonui.elements.donate.domain.ResultState.Success) r4
            java.lang.Object r4 = r4.getData()
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.collections.List<ru.mrlargha.commonui.elements.donate.domain.models.DonatePayPassLevelModel>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)
            java.util.List r4 = (java.util.List) r4
            java.util.List r4 = ru.mrlargha.commonui.elements.donate.presentation.models.DonatePayPassStateKt.mapPayPassCatalog(r4)
            r3.<init>(r4)
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r2
            java.lang.Object r6 = r1.emit(r3, r4)
            if (r6 != r0) goto L99
        L98:
            return r0
        L99:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L9c:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.presentation.DonateStates$setPayPassLevels$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

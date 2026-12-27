package ru.mrlargha.commonui.elements.donate.presentation;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.donate.presentation.DonateStates$setBoosts$1", f = "DonateStates.kt", i = {1, 2}, l = {294, 296, 300}, m = "invokeSuspend", n = {RemoteConfigConstants.ResponseFieldKey.STATE, RemoteConfigConstants.ResponseFieldKey.STATE}, nl = {295, 299, 294}, s = {"L$0", "L$0"}, v = 2)
final class DonateStates$setBoosts$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final DonateStates this$0;

    DonateStates$setBoosts$1(DonateStates donateStates, Continuation<? super DonateStates$setBoosts$1> continuation) {
        super(2, continuation);
        this.this$0 = donateStates;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DonateStates$setBoosts$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DonateStates$setBoosts$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            goto Lbf
        L23:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3d
        L27:
            kotlin.ResultKt.throwOnFailure(r7)
            ru.mrlargha.commonui.elements.donate.presentation.DonateStates r7 = r6.this$0
            ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl r7 = ru.mrlargha.commonui.elements.donate.presentation.DonateStates.access$getRepository$p(r7)
            r1 = r6
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r6.label = r4
            java.lang.Object r7 = r7.getBoost(r1)
            if (r7 != r0) goto L3d
            goto Lbe
        L3d:
            ru.mrlargha.commonui.elements.donate.domain.ResultState r7 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r7
            boolean r1 = r7 instanceof ru.mrlargha.commonui.elements.donate.domain.ResultState.Error
            if (r1 == 0) goto L67
            ru.mrlargha.commonui.elements.donate.presentation.DonateStates r1 = r6.this$0
            kotlinx.coroutines.flow.MutableStateFlow r1 = ru.mrlargha.commonui.elements.donate.presentation.DonateStates.access$get_boostState$p(r1)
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
            if (r6 != r0) goto Lbf
            goto Lbe
        L67:
            boolean r1 = r7 instanceof ru.mrlargha.commonui.elements.donate.domain.ResultState.Success
            if (r1 == 0) goto Lc2
            ru.mrlargha.commonui.elements.donate.presentation.DonateStates r1 = r6.this$0
            kotlinx.coroutines.flow.MutableStateFlow r1 = ru.mrlargha.commonui.elements.donate.presentation.DonateStates.access$get_boostState$p(r1)
            r3 = r7
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Success r3 = (ru.mrlargha.commonui.elements.donate.domain.ResultState.Success) r3
            java.lang.Object r3 = r3.getData()
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.collections.List<ru.mrlargha.commonui.elements.donate.domain.models.DonateBoostModel>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
            java.util.List r3 = (java.util.List) r3
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 10
            int r5 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r5)
            r4.<init>(r5)
            java.util.Collection r4 = (java.util.Collection) r4
            java.util.Iterator r3 = r3.iterator()
        L92:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto La6
            java.lang.Object r5 = r3.next()
            ru.mrlargha.commonui.elements.donate.domain.models.DonateBoostModel r5 = (ru.mrlargha.commonui.elements.donate.domain.models.DonateBoostModel) r5
            ru.mrlargha.commonui.elements.donate.presentation.models.DonateBoostModelUi r5 = ru.mrlargha.commonui.elements.donate.presentation.models.DonateBoostModelUiKt.toUi(r5)
            r4.add(r5)
            goto L92
        La6:
            java.util.List r4 = (java.util.List) r4
            ru.mrlargha.commonui.elements.donate.presentation.UiState$Successful r3 = new ru.mrlargha.commonui.elements.donate.presentation.UiState$Successful
            r3.<init>(r4)
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r2
            java.lang.Object r6 = r1.emit(r3, r4)
            if (r6 != r0) goto Lbf
        Lbe:
            return r0
        Lbf:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        Lc2:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.presentation.DonateStates$setBoosts$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

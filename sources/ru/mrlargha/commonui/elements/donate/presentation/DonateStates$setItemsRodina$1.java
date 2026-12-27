package ru.mrlargha.commonui.elements.donate.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.donate.presentation.DonateStates$setItemsRodina$1", f = "DonateStates.kt", i = {}, l = {165, 166}, m = "invokeSuspend", n = {}, nl = {166, -1}, s = {}, v = 2)
final class DonateStates$setItemsRodina$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final int $categoriesId;
    final boolean $isActionCategory;
    final boolean $isLimitCategory;
    int label;
    final DonateStates this$0;

    DonateStates$setItemsRodina$1(DonateStates donateStates, int i, boolean z, boolean z2, Continuation<? super DonateStates$setItemsRodina$1> continuation) {
        super(2, continuation);
        this.this$0 = donateStates;
        this.$categoriesId = i;
        this.$isActionCategory = z;
        this.$isLimitCategory = z2;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DonateStates$setItemsRodina$1(this.this$0, this.$categoriesId, this.$isActionCategory, this.$isLimitCategory, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DonateStates$setItemsRodina$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 == r2) goto L16
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L16:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5a
        L1a:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L35
        L1e:
            kotlin.ResultKt.throwOnFailure(r8)
            ru.mrlargha.commonui.elements.donate.presentation.DonateStates r8 = r7.this$0
            kotlinx.coroutines.flow.MutableStateFlow r8 = ru.mrlargha.commonui.elements.donate.presentation.DonateStates.access$get_itemsState$p(r8)
            ru.mrlargha.commonui.elements.donate.presentation.UiState$Loading r1 = ru.mrlargha.commonui.elements.donate.presentation.UiState.Loading.INSTANCE
            r4 = r7
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r7.label = r3
            java.lang.Object r8 = r8.emit(r1, r4)
            if (r8 != r0) goto L35
            goto L59
        L35:
            ru.mrlargha.commonui.elements.donate.presentation.DonateStates r8 = r7.this$0
            ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetItemUseCase r8 = ru.mrlargha.commonui.elements.donate.presentation.DonateStates.access$getGetItemsUseCase$p(r8)
            kotlinx.coroutines.flow.StateFlow r8 = r8.getItemList()
            ru.mrlargha.commonui.elements.donate.presentation.DonateStates$setItemsRodina$1$1 r1 = new ru.mrlargha.commonui.elements.donate.presentation.DonateStates$setItemsRodina$1$1
            ru.mrlargha.commonui.elements.donate.presentation.DonateStates r3 = r7.this$0
            int r4 = r7.$categoriesId
            boolean r5 = r7.$isActionCategory
            boolean r6 = r7.$isLimitCategory
            r1.<init>()
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            r3 = r7
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r7.label = r2
            java.lang.Object r7 = r8.collect(r1, r3)
            if (r7 != r0) goto L5a
        L59:
            return r0
        L5a:
            kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.presentation.DonateStates$setItemsRodina$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

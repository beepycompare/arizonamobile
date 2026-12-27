package ru.mrlargha.commonui.elements.donate.presentation;

import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.donate.presentation.DonateStates$setItemsArizona$1", f = "DonateStates.kt", i = {}, l = {137, TsExtractor.TS_STREAM_TYPE_DTS}, m = "invokeSuspend", n = {}, nl = {TsExtractor.TS_STREAM_TYPE_DTS, -1}, s = {}, v = 2)
final class DonateStates$setItemsArizona$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final int $categoriesId;
    final boolean $isActionCategory;
    int label;
    final DonateStates this$0;

    DonateStates$setItemsArizona$1(DonateStates donateStates, boolean z, int i, Continuation<? super DonateStates$setItemsArizona$1> continuation) {
        super(2, continuation);
        this.this$0 = donateStates;
        this.$isActionCategory = z;
        this.$categoriesId = i;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DonateStates$setItemsArizona$1(this.this$0, this.$isActionCategory, this.$categoriesId, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DonateStates$setItemsArizona$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            if (r1 == r2) goto L16
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L16:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L58
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L35
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            ru.mrlargha.commonui.elements.donate.presentation.DonateStates r7 = r6.this$0
            kotlinx.coroutines.flow.MutableStateFlow r7 = ru.mrlargha.commonui.elements.donate.presentation.DonateStates.access$get_itemsState$p(r7)
            ru.mrlargha.commonui.elements.donate.presentation.UiState$Loading r1 = ru.mrlargha.commonui.elements.donate.presentation.UiState.Loading.INSTANCE
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.label = r3
            java.lang.Object r7 = r7.emit(r1, r4)
            if (r7 != r0) goto L35
            goto L57
        L35:
            ru.mrlargha.commonui.elements.donate.presentation.DonateStates r7 = r6.this$0
            ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetItemUseCase r7 = ru.mrlargha.commonui.elements.donate.presentation.DonateStates.access$getGetItemsUseCase$p(r7)
            kotlinx.coroutines.flow.StateFlow r7 = r7.getItemList()
            ru.mrlargha.commonui.elements.donate.presentation.DonateStates$setItemsArizona$1$1 r1 = new ru.mrlargha.commonui.elements.donate.presentation.DonateStates$setItemsArizona$1$1
            ru.mrlargha.commonui.elements.donate.presentation.DonateStates r3 = r6.this$0
            boolean r4 = r6.$isActionCategory
            int r5 = r6.$categoriesId
            r1.<init>()
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r6.label = r2
            java.lang.Object r6 = r7.collect(r1, r3)
            if (r6 != r0) goto L58
        L57:
            return r0
        L58:
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.presentation.DonateStates$setItemsArizona$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

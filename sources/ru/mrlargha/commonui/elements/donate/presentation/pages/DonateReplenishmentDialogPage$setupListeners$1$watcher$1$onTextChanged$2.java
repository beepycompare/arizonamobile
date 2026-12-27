package ru.mrlargha.commonui.elements.donate.presentation.pages;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.donate.presentation.pages.DonateReplenishmentDialogPage$setupListeners$1$watcher$1$onTextChanged$2", f = "DonateReplenishmentDialogPage.kt", i = {2}, l = {97, 99, 102}, m = "invokeSuspend", n = {"bonus"}, nl = {99, 102, 104}, s = {"I$0"}, v = 2)
final class DonateReplenishmentDialogPage$setupListeners$1$watcher$1$onTextChanged$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final long $number;
    int I$0;
    int label;
    final DonateReplenishmentDialogPage this$0;

    DonateReplenishmentDialogPage$setupListeners$1$watcher$1$onTextChanged$2(DonateReplenishmentDialogPage donateReplenishmentDialogPage, long j, Continuation<? super DonateReplenishmentDialogPage$setupListeners$1$watcher$1$onTextChanged$2> continuation) {
        super(2, continuation);
        this.this$0 = donateReplenishmentDialogPage;
        this.$number = j;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DonateReplenishmentDialogPage$setupListeners$1$watcher$1$onTextChanged$2(this.this$0, this.$number, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DonateReplenishmentDialogPage$setupListeners$1$watcher$1$onTextChanged$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L11
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
        L11:
            kotlin.ResultKt.throwOnFailure(r9)
            goto La1
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1e:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L58
        L22:
            kotlin.ResultKt.throwOnFailure(r9)
            ru.mrlargha.commonui.elements.donate.presentation.pages.DonateReplenishmentDialogPage r9 = r8.this$0
            ru.mrlargha.commonui.elements.donate.presentation.models.DonateRateType r9 = ru.mrlargha.commonui.elements.donate.presentation.pages.DonateReplenishmentDialogPage.access$getRateType$p(r9)
            ru.mrlargha.commonui.elements.donate.presentation.models.DonateRateType r1 = ru.mrlargha.commonui.elements.donate.presentation.models.DonateRateType.EXCHANGER_EXP
            if (r9 == r1) goto L80
            ru.mrlargha.commonui.elements.donate.presentation.pages.DonateReplenishmentDialogPage r9 = r8.this$0
            ru.mrlargha.commonui.elements.donate.presentation.models.DonateRateType r9 = ru.mrlargha.commonui.elements.donate.presentation.pages.DonateReplenishmentDialogPage.access$getRateType$p(r9)
            ru.mrlargha.commonui.elements.donate.presentation.models.DonateRateType r1 = ru.mrlargha.commonui.elements.donate.presentation.models.DonateRateType.EXCHANGER_RUB
            if (r9 != r1) goto L3a
            goto L80
        L3a:
            kotlinx.coroutines.MainCoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
            ru.mrlargha.commonui.elements.donate.presentation.pages.DonateReplenishmentDialogPage$setupListeners$1$watcher$1$onTextChanged$2$bonus$1 r1 = new ru.mrlargha.commonui.elements.donate.presentation.pages.DonateReplenishmentDialogPage$setupListeners$1$watcher$1$onTextChanged$2$bonus$1
            ru.mrlargha.commonui.elements.donate.presentation.pages.DonateReplenishmentDialogPage r4 = r8.this$0
            long r5 = r8.$number
            r7 = 0
            r1.<init>(r4, r5, r7)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r4 = r8
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r8.label = r3
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r1, r4)
            if (r9 != r0) goto L58
            goto La0
        L58:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            ru.mrlargha.commonui.elements.donate.presentation.pages.DonateReplenishmentDialogPage r1 = r8.this$0
            kotlinx.coroutines.flow.MutableStateFlow r1 = ru.mrlargha.commonui.elements.donate.presentation.pages.DonateReplenishmentDialogPage.access$getWillReceiveState$p(r1)
            long r3 = r8.$number
            java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r3)
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r9)
            kotlin.Pair r3 = kotlin.TuplesKt.to(r3, r4)
            r4 = r8
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r8.I$0 = r9
            r8.label = r2
            java.lang.Object r8 = r1.emit(r3, r4)
            if (r8 != r0) goto La1
            goto La0
        L80:
            ru.mrlargha.commonui.elements.donate.presentation.pages.DonateReplenishmentDialogPage r9 = r8.this$0
            kotlinx.coroutines.flow.MutableStateFlow r9 = ru.mrlargha.commonui.elements.donate.presentation.pages.DonateReplenishmentDialogPage.access$getWillReceiveState$p(r9)
            long r1 = r8.$number
            java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r1)
            r2 = 0
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = r8
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r8.label = r4
            java.lang.Object r8 = r9.emit(r1, r2)
            if (r8 != r0) goto La1
        La0:
            return r0
        La1:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.presentation.pages.DonateReplenishmentDialogPage$setupListeners$1$watcher$1$onTextChanged$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

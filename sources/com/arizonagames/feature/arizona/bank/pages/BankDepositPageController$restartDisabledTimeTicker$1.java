package com.arizonagames.feature.arizona.bank.pages;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizonagames.feature.arizona.bank.pages.BankDepositPageController$restartDisabledTimeTicker$1", f = "BankDepositPageController.kt", i = {0}, l = {212}, m = "invokeSuspend", n = {"$this$launch"}, nl = {213}, s = {"L$0"}, v = 2)
final class BankDepositPageController$restartDisabledTimeTicker$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Object L$0;
    int label;
    final BankDepositPageController this$0;

    BankDepositPageController$restartDisabledTimeTicker$1(BankDepositPageController bankDepositPageController, Continuation<? super BankDepositPageController$restartDisabledTimeTicker$1> continuation) {
        super(2, continuation);
        this.this$0 = bankDepositPageController;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BankDepositPageController$restartDisabledTimeTicker$1 bankDepositPageController$restartDisabledTimeTicker$1 = new BankDepositPageController$restartDisabledTimeTicker$1(this.this$0, continuation);
        bankDepositPageController$restartDisabledTimeTicker$1.L$0 = obj;
        return bankDepositPageController$restartDisabledTimeTicker$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BankDepositPageController$restartDisabledTimeTicker$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r6.label
            r3 = 1
            if (r2 == 0) goto L1b
            if (r2 != r3) goto L13
            kotlin.ResultKt.throwOnFailure(r7)
            goto L40
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1b:
            kotlin.ResultKt.throwOnFailure(r7)
        L1e:
            boolean r7 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
            if (r7 == 0) goto L5f
            com.arizonagames.feature.arizona.bank.pages.BankDepositPageController r7 = r6.this$0
            com.arizonagames.feature.arizona.bank.BankDepositDisabledTime r2 = com.arizonagames.feature.arizona.bank.pages.BankDepositPageController.access$getDisplayedDisabledTime$p(r7)
            boolean r7 = com.arizonagames.feature.arizona.bank.pages.BankDepositPageController.access$hasAnyActiveTimer(r7, r2)
            if (r7 == 0) goto L5f
            r7 = r6
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r6.L$0 = r0
            r6.label = r3
            r4 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r7)
            if (r7 != r1) goto L40
            return r1
        L40:
            com.arizonagames.feature.arizona.bank.pages.BankDepositPageController r7 = r6.this$0
            com.arizonagames.feature.arizona.bank.BankDepositDisabledTime r2 = com.arizonagames.feature.arizona.bank.pages.BankDepositPageController.access$getDisplayedDisabledTime$p(r7)
            com.arizonagames.feature.arizona.bank.BankDepositDisabledTime r2 = com.arizonagames.feature.arizona.bank.pages.BankDepositPageController.access$tick(r7, r2)
            com.arizonagames.feature.arizona.bank.pages.BankDepositPageController.access$setDisplayedDisabledTime$p(r7, r2)
            com.arizonagames.feature.arizona.bank.pages.BankDepositPageController r7 = r6.this$0
            com.arizonagames.feature.arizona.bank.BankDepositInfo r7 = com.arizonagames.feature.arizona.bank.pages.BankDepositPageController.access$getCurrentDeposit$p(r7)
            if (r7 == 0) goto L1e
            com.arizonagames.feature.arizona.bank.pages.BankDepositPageController r2 = r6.this$0
            com.arizonagames.feature.arizona.bank.BankDepositDisabledTime r4 = com.arizonagames.feature.arizona.bank.pages.BankDepositPageController.access$getDisplayedDisabledTime$p(r2)
            com.arizonagames.feature.arizona.bank.pages.BankDepositPageController.access$renderDepositSummary(r2, r7, r4)
            goto L1e
        L5f:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.bank.pages.BankDepositPageController$restartDisabledTimeTicker$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package com.arizonagames.feature.arizona.bank.pages;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizonagames.feature.arizona.bank.pages.BankLotteryPageController$restartTimer$1", f = "BankLotteryPageController.kt", i = {0}, l = {525}, m = "invokeSuspend", n = {"$this$launch"}, nl = {526}, s = {"L$0"}, v = 2)
final class BankLotteryPageController$restartTimer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Object L$0;
    int label;
    final BankLotteryPageController this$0;

    BankLotteryPageController$restartTimer$1(BankLotteryPageController bankLotteryPageController, Continuation<? super BankLotteryPageController$restartTimer$1> continuation) {
        super(2, continuation);
        this.this$0 = bankLotteryPageController;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BankLotteryPageController$restartTimer$1 bankLotteryPageController$restartTimer$1 = new BankLotteryPageController$restartTimer$1(this.this$0, continuation);
        bankLotteryPageController$restartTimer$1.L$0 = obj;
        return bankLotteryPageController$restartTimer$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BankLotteryPageController$restartTimer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            r3 = 1
            if (r2 == 0) goto L1b
            if (r2 != r3) goto L13
            kotlin.ResultKt.throwOnFailure(r8)
            goto L34
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1b:
            kotlin.ResultKt.throwOnFailure(r8)
        L1e:
            boolean r8 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
            if (r8 == 0) goto L51
            r8 = r7
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r7.L$0 = r0
            r7.label = r3
            r4 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r4, r8)
            if (r8 != r1) goto L34
            return r1
        L34:
            com.arizonagames.feature.arizona.bank.pages.BankLotteryPageController r8 = r7.this$0
            com.arizonagames.feature.arizona.bank.BankLotteryInfo r8 = com.arizonagames.feature.arizona.bank.pages.BankLotteryPageController.access$getCurrentLottery$p(r8)
            if (r8 != 0) goto L3f
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L3f:
            com.arizonagames.feature.arizona.bank.pages.BankLotteryPageController r2 = r7.this$0
            com.arizonagames.feature.arizona.bank.pages.BankLotteryPageController.access$renderDynamic(r2, r8)
            r2 = 2
            r4 = 0
            r5 = 0
            boolean r8 = com.arizonagames.feature.arizona.bank.BankLotteryResultStateKt.hasBankLotteryEnded$default(r8, r5, r2, r4)
            if (r8 == 0) goto L1e
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L51:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.bank.pages.BankLotteryPageController$restartTimer$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

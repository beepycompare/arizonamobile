package com.arizonagames.feature.arizona.bank;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizonagames.feature.arizona.bank.BankScreen$startGiveawayPrizesPollingIfNeeded$1", f = "BankScreen.kt", i = {0, 1, 2, 3, 3}, l = {728, 731, 732, 734}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch", "$this$launch", "prizes"}, nl = {730, 732, 734, 744}, s = {"L$0", "L$0", "L$0", "L$0", "L$1"}, v = 2)
final class BankScreen$startGiveawayPrizesPollingIfNeeded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final long $delayUntilResultsMs;
    final int $requestGeneration;
    private Object L$0;
    Object L$1;
    int label;
    final BankScreen this$0;

    BankScreen$startGiveawayPrizesPollingIfNeeded$1(long j, BankScreen bankScreen, int i, Continuation<? super BankScreen$startGiveawayPrizesPollingIfNeeded$1> continuation) {
        super(2, continuation);
        this.$delayUntilResultsMs = j;
        this.this$0 = bankScreen;
        this.$requestGeneration = i;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BankScreen$startGiveawayPrizesPollingIfNeeded$1 bankScreen$startGiveawayPrizesPollingIfNeeded$1 = new BankScreen$startGiveawayPrizesPollingIfNeeded$1(this.$delayUntilResultsMs, this.this$0, this.$requestGeneration, continuation);
        bankScreen$startGiveawayPrizesPollingIfNeeded$1.L$0 = obj;
        return bankScreen$startGiveawayPrizesPollingIfNeeded$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BankScreen$startGiveawayPrizesPollingIfNeeded$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r12.label
            r3 = 0
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L36
            if (r2 == r7) goto L32
            if (r2 == r6) goto L2e
            if (r2 == r5) goto L2a
            if (r2 != r4) goto L22
            java.lang.Object r2 = r12.L$1
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.throwOnFailure(r13)
            goto L9f
        L22:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L2a:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L78
        L2e:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L68
        L32:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L4f
        L36:
            kotlin.ResultKt.throwOnFailure(r13)
            long r8 = r12.$delayUntilResultsMs
            r10 = 0
            int r13 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r13 <= 0) goto L4f
            r13 = r12
            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
            r12.L$0 = r0
            r12.label = r7
            java.lang.Object r13 = kotlinx.coroutines.DelayKt.delay(r8, r13)
            if (r13 != r1) goto L4f
            goto L9e
        L4f:
            boolean r13 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
            if (r13 == 0) goto La7
            r13 = r12
            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
            r12.L$0 = r0
            r12.L$1 = r3
            r12.label = r6
            r7 = 60000(0xea60, double:2.9644E-319)
            java.lang.Object r13 = kotlinx.coroutines.DelayKt.delay(r7, r13)
            if (r13 != r1) goto L68
            goto L9e
        L68:
            com.arizonagames.feature.arizona.bank.BankScreen r13 = r12.this$0
            r2 = r12
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r12.L$0 = r0
            r12.label = r5
            java.lang.Object r13 = com.arizonagames.feature.arizona.bank.BankScreen.access$loadGiveawayPrizesOrNull(r13, r2)
            if (r13 != r1) goto L78
            goto L9e
        L78:
            java.util.List r13 = (java.util.List) r13
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            com.arizonagames.feature.arizona.bank.BankScreen$startGiveawayPrizesPollingIfNeeded$1$shouldContinue$1 r7 = new com.arizonagames.feature.arizona.bank.BankScreen$startGiveawayPrizesPollingIfNeeded$1$shouldContinue$1
            int r8 = r12.$requestGeneration
            com.arizonagames.feature.arizona.bank.BankScreen r9 = r12.this$0
            r7.<init>(r8, r9, r13, r3)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r8 = r12
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r12.L$0 = r0
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r12.L$1 = r13
            r12.label = r4
            java.lang.Object r13 = kotlinx.coroutines.BuildersKt.withContext(r2, r7, r8)
            if (r13 != r1) goto L9f
        L9e:
            return r1
        L9f:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 != 0) goto L4f
        La7:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.bank.BankScreen$startGiveawayPrizesPollingIfNeeded$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

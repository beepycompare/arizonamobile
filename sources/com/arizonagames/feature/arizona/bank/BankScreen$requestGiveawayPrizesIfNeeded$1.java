package com.arizonagames.feature.arizona.bank;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizonagames.feature.arizona.bank.BankScreen$requestGiveawayPrizesIfNeeded$1", f = "BankScreen.kt", i = {1}, l = {681, 683}, m = "invokeSuspend", n = {"prizes"}, nl = {683, 691}, s = {"L$0"}, v = 2)
final class BankScreen$requestGiveawayPrizesIfNeeded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final int $requestGeneration;
    Object L$0;
    int label;
    final BankScreen this$0;

    BankScreen$requestGiveawayPrizesIfNeeded$1(BankScreen bankScreen, int i, Continuation<? super BankScreen$requestGiveawayPrizesIfNeeded$1> continuation) {
        super(2, continuation);
        this.this$0 = bankScreen;
        this.$requestGeneration = i;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BankScreen$requestGiveawayPrizesIfNeeded$1(this.this$0, this.$requestGeneration, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BankScreen$requestGiveawayPrizesIfNeeded$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r7 = r7.L$0
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L59
        L16:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1e:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L33
        L22:
            kotlin.ResultKt.throwOnFailure(r8)
            com.arizonagames.feature.arizona.bank.BankScreen r8 = r7.this$0
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r7.label = r3
            java.lang.Object r8 = com.arizonagames.feature.arizona.bank.BankScreen.access$loadGiveawayPrizesOrNull(r8, r1)
            if (r8 != r0) goto L33
            goto L58
        L33:
            java.util.List r8 = (java.util.List) r8
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            com.arizonagames.feature.arizona.bank.BankScreen$requestGiveawayPrizesIfNeeded$1$1 r3 = new com.arizonagames.feature.arizona.bank.BankScreen$requestGiveawayPrizesIfNeeded$1$1
            int r4 = r7.$requestGeneration
            com.arizonagames.feature.arizona.bank.BankScreen r5 = r7.this$0
            r6 = 0
            r3.<init>(r4, r5, r8, r6)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = r7
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r7.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r4)
            if (r7 != r0) goto L59
        L58:
            return r0
        L59:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.bank.BankScreen$requestGiveawayPrizesIfNeeded$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "com.arizonagames.feature.arizona.bank.BankScreen$requestGiveawayPrizesIfNeeded$1$1", f = "BankScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final List<BankLotteryRewardInfo> $prizes;
        final int $requestGeneration;
        int label;
        final BankScreen this$0;

        AnonymousClass1(int i, BankScreen bankScreen, List<BankLotteryRewardInfo> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$requestGeneration = i;
            this.this$0 = bankScreen;
            this.$prizes = list;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$requestGeneration, this.this$0, this.$prizes, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            int i;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int i2 = this.$requestGeneration;
            i = this.this$0.openingStateGeneration;
            if (i2 == i) {
                this.this$0.isGiveawayPrizesRequestInFlight = false;
                List<BankLotteryRewardInfo> list = this.$prizes;
                if (list != null) {
                    this.this$0.bindGiveawayPrizes(list);
                }
                this.this$0.startGiveawayPrizesPollingIfNeeded();
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }
}

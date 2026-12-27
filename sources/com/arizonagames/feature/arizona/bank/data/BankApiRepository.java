package com.arizonagames.feature.arizona.bank.data;

import com.arizonagames.feature.arizona.bank.BankAccountHistoryApiItem;
import com.arizonagames.feature.arizona.bank.BankDepositHistoryApiItem;
import com.arizonagames.feature.arizona.bank.BankLotteryRewardInfo;
import com.arizonagames.feature.arizona.bank.BankOrganizationHistoryApiItem;
import com.arizonagames.feature.arizona.bank.data.remote.BankApiService;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086@¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\tJ\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007H\u0086@¢\u0006\u0002\u0010\tJ\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007H\u0086@¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/data/BankApiRepository;", "", "apiService", "Lcom/arizonagames/feature/arizona/bank/data/remote/BankApiService;", "<init>", "(Lcom/arizonagames/feature/arizona/bank/data/remote/BankApiService;)V", "getGiveawayPrizes", "", "Lcom/arizonagames/feature/arizona/bank/BankLotteryRewardInfo;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrencyHistory", "Lcom/arizonagames/feature/arizona/bank/BankCurrencyHistoryPayload;", "getAccountHistory", "Lcom/arizonagames/feature/arizona/bank/BankAccountHistoryApiItem;", "accountNumber", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDepositHistory", "Lcom/arizonagames/feature/arizona/bank/BankDepositHistoryApiItem;", "getOrganizationHistory", "Lcom/arizonagames/feature/arizona/bank/BankOrganizationHistoryApiItem;", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BankApiRepository {
    private final BankApiService apiService;

    public BankApiRepository(BankApiService apiService) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.apiService = apiService;
    }

    public final Object getGiveawayPrizes(Continuation<? super List<BankLotteryRewardInfo>> continuation) {
        return this.apiService.getGiveawayPrizes(continuation);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getCurrencyHistory(kotlin.coroutines.Continuation<? super com.arizonagames.feature.arizona.bank.BankCurrencyHistoryPayload> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.arizonagames.feature.arizona.bank.data.BankApiRepository$getCurrencyHistory$1
            if (r0 == 0) goto L14
            r0 = r5
            com.arizonagames.feature.arizona.bank.data.BankApiRepository$getCurrencyHistory$1 r0 = (com.arizonagames.feature.arizona.bank.data.BankApiRepository$getCurrencyHistory$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.arizonagames.feature.arizona.bank.data.BankApiRepository$getCurrencyHistory$1 r0 = new com.arizonagames.feature.arizona.bank.data.BankApiRepository$getCurrencyHistory$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)
            goto L40
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.arizonagames.feature.arizona.bank.data.remote.BankApiService r4 = r4.apiService
            r0.label = r3
            java.lang.Object r5 = r4.getCurrencyHistory(r0)
            if (r5 != r1) goto L40
            return r1
        L40:
            com.google.gson.JsonElement r5 = (com.google.gson.JsonElement) r5
            com.arizonagames.feature.arizona.bank.BankCurrencyHistoryPayload r4 = com.arizonagames.feature.arizona.bank.data.BankApiRepositoryKt.parseCurrencyHistoryPayload(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.bank.data.BankApiRepository.getCurrencyHistory(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object getAccountHistory(int i, Continuation<? super List<BankAccountHistoryApiItem>> continuation) {
        return BankApiService.getAccountHistory$default(this.apiService, Boxing.boxInt(i), 0, 0, continuation, 6, null);
    }

    public final Object getDepositHistory(Continuation<? super List<BankDepositHistoryApiItem>> continuation) {
        return BankApiService.getDepositHistory$default(this.apiService, 0, 0, continuation, 3, null);
    }

    public final Object getOrganizationHistory(Continuation<? super List<BankOrganizationHistoryApiItem>> continuation) {
        return BankApiService.getOrganizationHistory$default(this.apiService, 0, 0, continuation, 3, null);
    }
}

package com.arizonagames.feature.arizona.bank;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.commonui.utils.MapperKt;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizonagames.feature.arizona.bank.BankScreen$requestCurrencyHistoryIfNeeded$1", f = "BankScreen.kt", i = {0, 0, 1, 1}, l = {641, 644}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$this$launch", "history"}, nl = {640, 662}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 2)
final class BankScreen$requestCurrencyHistoryIfNeeded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final int $requestGeneration;
    private Object L$0;
    Object L$1;
    int label;
    final BankScreen this$0;

    BankScreen$requestCurrencyHistoryIfNeeded$1(BankScreen bankScreen, int i, Continuation<? super BankScreen$requestCurrencyHistoryIfNeeded$1> continuation) {
        super(2, continuation);
        this.this$0 = bankScreen;
        this.$requestGeneration = i;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BankScreen$requestCurrencyHistoryIfNeeded$1 bankScreen$requestCurrencyHistoryIfNeeded$1 = new BankScreen$requestCurrencyHistoryIfNeeded$1(this.this$0, this.$requestGeneration, continuation);
        bankScreen$requestCurrencyHistoryIfNeeded$1.L$0 = obj;
        return bankScreen$requestCurrencyHistoryIfNeeded$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BankScreen$requestCurrencyHistoryIfNeeded$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r8.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L2b
            if (r2 == r4) goto L23
            if (r2 != r3) goto L1b
            java.lang.Object r8 = r8.L$1
            com.arizonagames.feature.arizona.bank.BankCurrencyHistoryPayload r8 = (com.arizonagames.feature.arizona.bank.BankCurrencyHistoryPayload) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L90
        L1b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L23:
            java.lang.Object r2 = r8.L$1
            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L52
            goto L4b
        L2b:
            kotlin.ResultKt.throwOnFailure(r9)
            com.arizonagames.feature.arizona.bank.BankScreen r9 = r8.this$0
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L52
            com.arizonagames.feature.arizona.bank.data.BankApiRepository r9 = com.arizonagames.feature.arizona.bank.BankScreen.access$getBankApiRepository$p(r9)     // Catch: java.lang.Throwable -> L52
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Throwable -> L52
            r8.L$0 = r2     // Catch: java.lang.Throwable -> L52
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Throwable -> L52
            r8.L$1 = r2     // Catch: java.lang.Throwable -> L52
            r8.label = r4     // Catch: java.lang.Throwable -> L52
            java.lang.Object r9 = r9.getCurrencyHistory(r8)     // Catch: java.lang.Throwable -> L52
            if (r9 != r1) goto L4b
            goto L8f
        L4b:
            com.arizonagames.feature.arizona.bank.BankCurrencyHistoryPayload r9 = (com.arizonagames.feature.arizona.bank.BankCurrencyHistoryPayload) r9     // Catch: java.lang.Throwable -> L52
            java.lang.Object r9 = kotlin.Result.m9975constructorimpl(r9)     // Catch: java.lang.Throwable -> L52
            goto L5d
        L52:
            r9 = move-exception
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m9975constructorimpl(r9)
        L5d:
            boolean r2 = kotlin.Result.m9981isFailureimpl(r9)
            r4 = 0
            if (r2 == 0) goto L65
            r9 = r4
        L65:
            com.arizonagames.feature.arizona.bank.BankCurrencyHistoryPayload r9 = (com.arizonagames.feature.arizona.bank.BankCurrencyHistoryPayload) r9
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            com.arizonagames.feature.arizona.bank.BankScreen$requestCurrencyHistoryIfNeeded$1$1 r5 = new com.arizonagames.feature.arizona.bank.BankScreen$requestCurrencyHistoryIfNeeded$1$1
            int r6 = r8.$requestGeneration
            com.arizonagames.feature.arizona.bank.BankScreen r7 = r8.this$0
            r5.<init>(r6, r7, r9, r4)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r4 = r8
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r8.L$0 = r0
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$1 = r9
            r8.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r2, r5, r4)
            if (r8 != r1) goto L90
        L8f:
            return r1
        L90:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.bank.BankScreen$requestCurrencyHistoryIfNeeded$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "com.arizonagames.feature.arizona.bank.BankScreen$requestCurrencyHistoryIfNeeded$1$1", f = "BankScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final BankCurrencyHistoryPayload $history;
        final int $requestGeneration;
        int label;
        final BankScreen this$0;

        AnonymousClass1(int i, BankScreen bankScreen, BankCurrencyHistoryPayload bankCurrencyHistoryPayload, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$requestGeneration = i;
            this.this$0 = bankScreen;
            this.$history = bankCurrencyHistoryPayload;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$requestGeneration, this.this$0, this.$history, continuation);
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
                this.this$0.isCurrencyHistoryRequestInFlight = false;
                if (this.$history != null) {
                    this.this$0.hasRequestedCurrencyHistory = true;
                    BankScreen bankScreen = this.this$0;
                    Gson gson = MapperKt.getGson();
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.add("currencyHistory", MapperKt.getGson().toJsonTree(this.$history.getCurrencies()));
                    Unit unit = Unit.INSTANCE;
                    String json = gson.toJson((JsonElement) jsonObject);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    bankScreen.applyPartialPayload(json);
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }
}

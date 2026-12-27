package com.arizonagames.feature.arizona.bank;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizonagames.feature.arizona.bank.BankScreen", f = "BankScreen.kt", i = {}, l = {753}, m = "loadGiveawayPrizesOrNull", n = {}, nl = {754}, s = {}, v = 2)
final class BankScreen$loadGiveawayPrizesOrNull$1 extends ContinuationImpl {
    int label;
    Object result;
    final BankScreen this$0;

    BankScreen$loadGiveawayPrizesOrNull$1(BankScreen bankScreen, Continuation<? super BankScreen$loadGiveawayPrizesOrNull$1> continuation) {
        super(continuation);
        this.this$0 = bankScreen;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object loadGiveawayPrizesOrNull;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        loadGiveawayPrizesOrNull = this.this$0.loadGiveawayPrizesOrNull(this);
        return loadGiveawayPrizesOrNull;
    }
}

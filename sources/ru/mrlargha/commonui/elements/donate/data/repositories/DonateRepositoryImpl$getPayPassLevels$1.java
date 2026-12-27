package ru.mrlargha.commonui.elements.donate.data.repositories;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl", f = "DonateRepositoryImpl.kt", i = {}, l = {79}, m = "getPayPassLevels", n = {}, nl = {80}, s = {}, v = 2)
final class DonateRepositoryImpl$getPayPassLevels$1 extends ContinuationImpl {
    int label;
    Object result;
    final DonateRepositoryImpl this$0;

    DonateRepositoryImpl$getPayPassLevels$1(DonateRepositoryImpl donateRepositoryImpl, Continuation<? super DonateRepositoryImpl$getPayPassLevels$1> continuation) {
        super(continuation);
        this.this$0 = donateRepositoryImpl;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getPayPassLevels(this);
    }
}

package ru.mrlargha.commonui.elements.donate.domain.usecases;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetCategoriesUseCase", f = "DonateGetCategoriesUseCase.kt", i = {}, l = {10}, m = "invoke", n = {}, nl = {11}, s = {}, v = 2)
final class DonateGetCategoriesUseCase$invoke$1 extends ContinuationImpl {
    int label;
    Object result;
    final DonateGetCategoriesUseCase this$0;

    DonateGetCategoriesUseCase$invoke$1(DonateGetCategoriesUseCase donateGetCategoriesUseCase, Continuation<? super DonateGetCategoriesUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = donateGetCategoriesUseCase;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.invoke(this);
    }
}

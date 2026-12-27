package ru.mrlargha.commonui.elements.donate.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl", f = "DonateRepositoryImpl.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT}, m = "getBoost", n = {}, nl = {ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT}, s = {}, v = 2)
final class DonateRepositoryImpl$getBoost$1 extends ContinuationImpl {
    int label;
    Object result;
    final DonateRepositoryImpl this$0;

    DonateRepositoryImpl$getBoost$1(DonateRepositoryImpl donateRepositoryImpl, Continuation<? super DonateRepositoryImpl$getBoost$1> continuation) {
        super(continuation);
        this.this$0 = donateRepositoryImpl;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getBoost(this);
    }
}

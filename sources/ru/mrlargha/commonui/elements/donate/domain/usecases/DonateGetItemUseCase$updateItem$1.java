package ru.mrlargha.commonui.elements.donate.domain.usecases;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetItemUseCase", f = "DonateGetItemUseCase.kt", i = {0, 0, 1, 1}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF}, m = "updateItem", n = {FishingGameProtocol.CATCH_TYPE_ITEM, "$this$withLock_u24default$iv", FishingGameProtocol.CATCH_TYPE_ITEM, "$this$withLock_u24default$iv"}, nl = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 2)
final class DonateGetItemUseCase$updateItem$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final DonateGetItemUseCase this$0;

    DonateGetItemUseCase$updateItem$1(DonateGetItemUseCase donateGetItemUseCase, Continuation<? super DonateGetItemUseCase$updateItem$1> continuation) {
        super(continuation);
        this.this$0 = donateGetItemUseCase;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.updateItem(null, this);
    }
}

package ru.mrlargha.commonui.elements.donate.presentation.adapters;

import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import ru.mrlargha.commonui.databinding.DonateCategoryItemBinding;
import ru.mrlargha.commonui.elements.hud.presentation.view.TrainSpeedGaugeView;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.donate.presentation.adapters.DonateCategoryAdapter$DonateCategoryViewHolder$setupListeners$1$1$1", f = "DonateCategoryAdapter.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_DTS_UHD}, m = "invokeSuspend", n = {}, nl = {TrainSpeedGaugeView.MAX_SPEED_KMH}, s = {}, v = 2)
final class DonateCategoryAdapter$DonateCategoryViewHolder$setupListeners$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final DonateCategoryItemBinding $this_with;
    int label;

    DonateCategoryAdapter$DonateCategoryViewHolder$setupListeners$1$1$1(DonateCategoryItemBinding donateCategoryItemBinding, Continuation<? super DonateCategoryAdapter$DonateCategoryViewHolder$setupListeners$1$1$1> continuation) {
        super(2, continuation);
        this.$this_with = donateCategoryItemBinding;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DonateCategoryAdapter$DonateCategoryViewHolder$setupListeners$1$1$1(this.$this_with, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DonateCategoryAdapter$DonateCategoryViewHolder$setupListeners$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.$this_with.getRoot().setEnabled(false);
            this.label = 1;
            if (DelayKt.delay(100L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        this.$this_with.getRoot().setEnabled(true);
        return Unit.INSTANCE;
    }
}

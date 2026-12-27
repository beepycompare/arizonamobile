package ru.mrlargha.feature.calendar;

import android.widget.ImageView;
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
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.feature.calendar.databinding.DailyRewardsRewardItemBinding;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.calendar.RewardsAdapter$bindLegacy$1$1", f = "RewardsAdapter.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, nl = {128}, s = {}, v = 2)
final class RewardsAdapter$bindLegacy$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final String $image;
    final DailyRewardsRewardItemBinding $this_apply;
    int label;

    RewardsAdapter$bindLegacy$1$1(DailyRewardsRewardItemBinding dailyRewardsRewardItemBinding, String str, Continuation<? super RewardsAdapter$bindLegacy$1$1> continuation) {
        super(2, continuation);
        this.$this_apply = dailyRewardsRewardItemBinding;
        this.$image = str;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RewardsAdapter$bindLegacy$1$1(this.$this_apply, this.$image, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RewardsAdapter$bindLegacy$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ImageView rewardIc = this.$this_apply.rewardIc;
            Intrinsics.checkNotNullExpressionValue(rewardIc, "rewardIc");
            String str = this.$image;
            this.label = 1;
            if (UtilsKt.setImageFromZipAcync(rewardIc, "items", str + ".webp", this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}

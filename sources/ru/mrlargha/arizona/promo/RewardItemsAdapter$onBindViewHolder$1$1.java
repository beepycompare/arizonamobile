package ru.mrlargha.arizona.promo;

import android.graphics.Bitmap;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.feature.arizona.promo.databinding.RewardItemBinding;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.arizona.promo.RewardItemsAdapter$onBindViewHolder$1$1", f = "RewardItemsAdapter.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, nl = {49}, s = {}, v = 2)
final class RewardItemsAdapter$onBindViewHolder$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final PromoReward $item;
    final RewardItemBinding $this_apply;
    int label;

    RewardItemsAdapter$onBindViewHolder$1$1(PromoReward promoReward, RewardItemBinding rewardItemBinding, Continuation<? super RewardItemsAdapter$onBindViewHolder$1$1> continuation) {
        super(2, continuation);
        this.$item = promoReward;
        this.$this_apply = rewardItemBinding;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RewardItemsAdapter$onBindViewHolder$1$1(this.$item, this.$this_apply, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RewardItemsAdapter$onBindViewHolder$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new RewardItemsAdapter$onBindViewHolder$1$1$bitmap$1(this.$item, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ImageView image = this.$this_apply.image;
            Intrinsics.checkNotNullExpressionValue(image, "image");
            UtilsKt.setImage(image, bitmap);
        }
        return Unit.INSTANCE;
    }
}

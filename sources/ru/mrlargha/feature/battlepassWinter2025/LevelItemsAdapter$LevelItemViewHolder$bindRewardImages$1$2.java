package ru.mrlargha.feature.battlepassWinter2025;

import android.content.Context;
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
import ru.mrlargha.feature.battlepassWinter2025.LevelItemsAdapter;
import ru.mrlargha.feature.battlepassWinter2025.data.AwardItemData;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassLevelItemBinding;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.LevelItemsAdapter$LevelItemViewHolder$bindRewardImages$1$2", f = "LevelItemsAdapter.kt", i = {}, l = {305}, m = "invokeSuspend", n = {}, nl = {308}, s = {}, v = 2)
final class LevelItemsAdapter$LevelItemViewHolder$bindRewardImages$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final AwardItemData $itemUsual;
    final WinterBattlepassLevelItemBinding $this_apply;
    int label;
    final LevelItemsAdapter.LevelItemViewHolder this$0;

    LevelItemsAdapter$LevelItemViewHolder$bindRewardImages$1$2(WinterBattlepassLevelItemBinding winterBattlepassLevelItemBinding, LevelItemsAdapter.LevelItemViewHolder levelItemViewHolder, AwardItemData awardItemData, Continuation<? super LevelItemsAdapter$LevelItemViewHolder$bindRewardImages$1$2> continuation) {
        super(2, continuation);
        this.$this_apply = winterBattlepassLevelItemBinding;
        this.this$0 = levelItemViewHolder;
        this.$itemUsual = awardItemData;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LevelItemsAdapter$LevelItemViewHolder$bindRewardImages$1$2(this.$this_apply, this.this$0, this.$itemUsual, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LevelItemsAdapter$LevelItemViewHolder$bindRewardImages$1$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        WinterBattlepassLevelItemBinding winterBattlepassLevelItemBinding;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new LevelItemsAdapter$LevelItemViewHolder$bindRewardImages$1$2$bitmap$1(this.$itemUsual, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        ImageView itemLevelIcUsually = this.$this_apply.itemLevelIcUsually;
        Intrinsics.checkNotNullExpressionValue(itemLevelIcUsually, "itemLevelIcUsually");
        itemLevelIcUsually.setVisibility(0);
        WinterBattlepassLevelItemBinding winterBattlepassLevelItemBinding2 = this.$this_apply;
        if (bitmap != null) {
            ImageView itemLevelIcUsually2 = winterBattlepassLevelItemBinding2.itemLevelIcUsually;
            Intrinsics.checkNotNullExpressionValue(itemLevelIcUsually2, "itemLevelIcUsually");
            UtilsKt.setImage(itemLevelIcUsually2, bitmap);
        } else {
            ImageView itemLevelIcUsually3 = winterBattlepassLevelItemBinding2.itemLevelIcUsually;
            Intrinsics.checkNotNullExpressionValue(itemLevelIcUsually3, "itemLevelIcUsually");
            winterBattlepassLevelItemBinding = this.this$0.binding;
            Context context = winterBattlepassLevelItemBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            UtilsKt.setNotLoadedImage(itemLevelIcUsually3, context);
        }
        return Unit.INSTANCE;
    }
}

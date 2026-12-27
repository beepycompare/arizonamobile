package ru.mrlargha.feature.battlepassWinter2025;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.feature.battlepassWinter2025.data.AwardItemData;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.LevelItemsAdapter$LevelItemViewHolder$bindRewardImages$1$1$bitmap$1", f = "LevelItemsAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class LevelItemsAdapter$LevelItemViewHolder$bindRewardImages$1$1$bitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final AwardItemData $itemPremium;
    int label;

    LevelItemsAdapter$LevelItemViewHolder$bindRewardImages$1$1$bitmap$1(AwardItemData awardItemData, Continuation<? super LevelItemsAdapter$LevelItemViewHolder$bindRewardImages$1$1$bitmap$1> continuation) {
        super(2, continuation);
        this.$itemPremium = awardItemData;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LevelItemsAdapter$LevelItemViewHolder$bindRewardImages$1$1$bitmap$1(this.$itemPremium, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((LevelItemsAdapter$LevelItemViewHolder$bindRewardImages$1$1$bitmap$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return UtilsKt.getIconFromArchiveWithFormat("battlepass", this.$itemPremium.getSysName());
    }
}

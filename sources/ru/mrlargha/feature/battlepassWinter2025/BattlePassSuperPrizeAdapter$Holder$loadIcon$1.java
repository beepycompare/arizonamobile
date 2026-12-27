package ru.mrlargha.feature.battlepassWinter2025;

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
import ru.mrlargha.feature.battlepassWinter2025.BattlePassSuperPrizeAdapter;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkSuperPrizeItemBinding;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.BattlePassSuperPrizeAdapter$Holder$loadIcon$1", f = "BattlePassSuperPrizeAdapter.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, nl = {99}, s = {}, v = 2)
final class BattlePassSuperPrizeAdapter$Holder$loadIcon$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final int $itemId;
    int label;
    final BattlePassSuperPrizeAdapter.Holder this$0;

    BattlePassSuperPrizeAdapter$Holder$loadIcon$1(int i, BattlePassSuperPrizeAdapter.Holder holder, Continuation<? super BattlePassSuperPrizeAdapter$Holder$loadIcon$1> continuation) {
        super(2, continuation);
        this.$itemId = i;
        this.this$0 = holder;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BattlePassSuperPrizeAdapter$Holder$loadIcon$1(this.$itemId, this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BattlePassSuperPrizeAdapter$Holder$loadIcon$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        WinterBattlepassPinkSuperPrizeItemBinding winterBattlepassPinkSuperPrizeItemBinding;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new BattlePassSuperPrizeAdapter$Holder$loadIcon$1$bitmap$1(this.$itemId, null), this);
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
            winterBattlepassPinkSuperPrizeItemBinding = this.this$0.binding;
            ImageView superPrizeIcon = winterBattlepassPinkSuperPrizeItemBinding.superPrizeIcon;
            Intrinsics.checkNotNullExpressionValue(superPrizeIcon, "superPrizeIcon");
            UtilsKt.setImage(superPrizeIcon, bitmap);
        }
        return Unit.INSTANCE;
    }
}

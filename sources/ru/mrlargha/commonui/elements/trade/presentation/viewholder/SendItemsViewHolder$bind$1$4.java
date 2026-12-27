package ru.mrlargha.commonui.elements.trade.presentation.viewholder;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.media3.extractor.ts.TsExtractor;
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
import ru.mrlargha.commonui.databinding.ItemInventoryBinding;
import ru.mrlargha.commonui.elements.inventory.domain.models.InventoryItem;
import ru.mrlargha.commonui.utils.UtilsKt;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.trade.presentation.viewholder.SendItemsViewHolder$bind$1$4", f = "SendItemsViewHolder.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, nl = {TsExtractor.TS_STREAM_TYPE_HDMV_DTS}, s = {}, v = 2)
final class SendItemsViewHolder$bind$1$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final InventoryItem $itemVal;
    final ItemInventoryBinding $this_with;
    int label;
    final SendItemsViewHolder this$0;

    SendItemsViewHolder$bind$1$4(ItemInventoryBinding itemInventoryBinding, SendItemsViewHolder sendItemsViewHolder, InventoryItem inventoryItem, Continuation<? super SendItemsViewHolder$bind$1$4> continuation) {
        super(2, continuation);
        this.$this_with = itemInventoryBinding;
        this.this$0 = sendItemsViewHolder;
        this.$itemVal = inventoryItem;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SendItemsViewHolder$bind$1$4(this.$this_with, this.this$0, this.$itemVal, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SendItemsViewHolder$bind$1$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        ItemInventoryBinding itemInventoryBinding;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new SendItemsViewHolder$bind$1$4$bitmap$1(this.$itemVal, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        ItemInventoryBinding itemInventoryBinding2 = this.$this_with;
        if (bitmap != null) {
            ImageView ivItemImage = itemInventoryBinding2.ivItemImage;
            Intrinsics.checkNotNullExpressionValue(ivItemImage, "ivItemImage");
            UtilsKt.setImage(ivItemImage, bitmap);
        } else {
            ImageView ivItemImage2 = itemInventoryBinding2.ivItemImage;
            Intrinsics.checkNotNullExpressionValue(ivItemImage2, "ivItemImage");
            itemInventoryBinding = this.this$0.binding;
            Context context = itemInventoryBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            UtilsKt.setNotLoadedImage(ivItemImage2, context);
        }
        return Unit.INSTANCE;
    }
}

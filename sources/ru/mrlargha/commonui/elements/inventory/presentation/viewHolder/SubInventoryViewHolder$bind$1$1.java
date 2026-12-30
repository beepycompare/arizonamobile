package ru.mrlargha.commonui.elements.inventory.presentation.viewHolder;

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
import ru.mrlargha.commonui.databinding.ItemSubInventoryBinding;
import ru.mrlargha.commonui.utils.InventoryIconRequest;
import ru.mrlargha.commonui.utils.UtilsKt;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.inventory.presentation.viewHolder.SubInventoryViewHolder$bind$1$1", f = "SubInventoryViewHolder.kt", i = {}, l = {TsExtractor.TS_SYNC_BYTE}, m = "invokeSuspend", n = {}, nl = {74}, s = {}, v = 2)
final class SubInventoryViewHolder$bind$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final InventoryIconRequest $iconRequest;
    final long $requestGeneration;
    final ItemSubInventoryBinding $this_with;
    int label;
    final SubInventoryViewHolder this$0;

    SubInventoryViewHolder$bind$1$1(long j, SubInventoryViewHolder subInventoryViewHolder, ItemSubInventoryBinding itemSubInventoryBinding, InventoryIconRequest inventoryIconRequest, Continuation<? super SubInventoryViewHolder$bind$1$1> continuation) {
        super(2, continuation);
        this.$requestGeneration = j;
        this.this$0 = subInventoryViewHolder;
        this.$this_with = itemSubInventoryBinding;
        this.$iconRequest = inventoryIconRequest;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubInventoryViewHolder$bind$1$1(this.$requestGeneration, this.this$0, this.$this_with, this.$iconRequest, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SubInventoryViewHolder$bind$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        long j;
        ItemSubInventoryBinding itemSubInventoryBinding;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new SubInventoryViewHolder$bind$1$1$bitmap$1(this.$iconRequest, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        long j2 = this.$requestGeneration;
        j = this.this$0.imageRequestGeneration;
        if (j2 != j) {
            return Unit.INSTANCE;
        }
        ItemSubInventoryBinding itemSubInventoryBinding2 = this.$this_with;
        if (bitmap != null) {
            ImageView ivItemImage = itemSubInventoryBinding2.ivItemImage;
            Intrinsics.checkNotNullExpressionValue(ivItemImage, "ivItemImage");
            UtilsKt.setImage(ivItemImage, bitmap);
        } else {
            ImageView ivItemImage2 = itemSubInventoryBinding2.ivItemImage;
            Intrinsics.checkNotNullExpressionValue(ivItemImage2, "ivItemImage");
            itemSubInventoryBinding = this.this$0.binding;
            Context context = itemSubInventoryBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            UtilsKt.setNotLoadedImage(ivItemImage2, context);
        }
        return Unit.INSTANCE;
    }
}

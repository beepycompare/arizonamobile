package ru.mrlargha.commonui.elements.donate.utils;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionImage;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.donate.utils.DonateAuctionUtilsKt$loadAuctionItemIcon$1", f = "DonateAuctionUtils.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, nl = {106}, s = {}, v = 2)
final class DonateAuctionUtilsKt$loadAuctionItemIcon$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final int $itemId;
    final DonateAuctionImage $key;
    final Function0<Unit> $onMissing;
    final ImageView $this_loadAuctionItemIcon;
    int label;

    DonateAuctionUtilsKt$loadAuctionItemIcon$1(ImageView imageView, DonateAuctionImage donateAuctionImage, Function0<Unit> function0, int i, Continuation<? super DonateAuctionUtilsKt$loadAuctionItemIcon$1> continuation) {
        super(2, continuation);
        this.$this_loadAuctionItemIcon = imageView;
        this.$key = donateAuctionImage;
        this.$onMissing = function0;
        this.$itemId = i;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DonateAuctionUtilsKt$loadAuctionItemIcon$1(this.$this_loadAuctionItemIcon, this.$key, this.$onMissing, this.$itemId, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DonateAuctionUtilsKt$loadAuctionItemIcon$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean isAuctionImageCurrent;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new DonateAuctionUtilsKt$loadAuctionItemIcon$1$bitmap$1(this.$itemId, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        isAuctionImageCurrent = DonateAuctionUtilsKt.isAuctionImageCurrent(this.$this_loadAuctionItemIcon, this.$key);
        if (isAuctionImageCurrent) {
            if (bitmap != null && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
                Picasso.get().cancelRequest(this.$this_loadAuctionItemIcon);
                this.$this_loadAuctionItemIcon.setImageBitmap(bitmap);
            } else {
                this.$onMissing.invoke();
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}

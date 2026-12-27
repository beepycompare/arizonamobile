package com.arizonagames.feature.arizona.newyeargifts;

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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsUiKt$loadNewYearItemIcon$1", f = "NewYearGiftsUi.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, nl = {76}, s = {}, v = 2)
final class NewYearGiftsUiKt$loadNewYearItemIcon$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final Integer $itemId;
    final ImageView $this_loadNewYearItemIcon;
    int label;

    NewYearGiftsUiKt$loadNewYearItemIcon$1(ImageView imageView, Integer num, Continuation<? super NewYearGiftsUiKt$loadNewYearItemIcon$1> continuation) {
        super(2, continuation);
        this.$this_loadNewYearItemIcon = imageView;
        this.$itemId = num;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewYearGiftsUiKt$loadNewYearItemIcon$1(this.$this_loadNewYearItemIcon, this.$itemId, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NewYearGiftsUiKt$loadNewYearItemIcon$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new NewYearGiftsUiKt$loadNewYearItemIcon$1$bitmap$1(this.$itemId, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (Intrinsics.areEqual(this.$this_loadNewYearItemIcon.getTag(), this.$itemId) && bitmap != null) {
            this.$this_loadNewYearItemIcon.setImageBitmap(bitmap);
        }
        return Unit.INSTANCE;
    }
}

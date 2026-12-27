package com.arizonagames.feature.arizona.newyeargifts;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.commonui.utils.UtilsKt;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsUiKt$loadNewYearItemIcon$1$bitmap$1", f = "NewYearGiftsUi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class NewYearGiftsUiKt$loadNewYearItemIcon$1$bitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final Integer $itemId;
    private Object L$0;
    int label;

    NewYearGiftsUiKt$loadNewYearItemIcon$1$bitmap$1(Integer num, Continuation<? super NewYearGiftsUiKt$loadNewYearItemIcon$1$bitmap$1> continuation) {
        super(2, continuation);
        this.$itemId = num;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NewYearGiftsUiKt$loadNewYearItemIcon$1$bitmap$1 newYearGiftsUiKt$loadNewYearItemIcon$1$bitmap$1 = new NewYearGiftsUiKt$loadNewYearItemIcon$1$bitmap$1(this.$itemId, continuation);
        newYearGiftsUiKt$loadNewYearItemIcon$1$bitmap$1.L$0 = obj;
        return newYearGiftsUiKt$loadNewYearItemIcon$1$bitmap$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((NewYearGiftsUiKt$loadNewYearItemIcon$1$bitmap$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object m9987constructorimpl;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Integer num = this.$itemId;
        try {
            Result.Companion companion = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(UtilsKt.getIconFromArchive$default("items", num.intValue(), (String) null, 4, (Object) null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9993isFailureimpl(m9987constructorimpl)) {
            return null;
        }
        return m9987constructorimpl;
    }
}

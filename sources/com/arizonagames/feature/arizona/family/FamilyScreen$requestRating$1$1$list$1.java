package com.arizonagames.feature.arizona.family;

import com.arizonagames.feature.arizona.family.data.RatingItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/arizonagames/feature/arizona/family/data/RatingItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizonagames.feature.arizona.family.FamilyScreen$requestRating$1$1$list$1", f = "FamilyScreen.kt", i = {}, l = {572}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class FamilyScreen$requestRating$1$1$list$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends RatingItem>>, Object> {
    final int $page;
    int label;
    final FamilyScreen this$0;

    FamilyScreen$requestRating$1$1$list$1(FamilyScreen familyScreen, int i, Continuation<? super FamilyScreen$requestRating$1$1$list$1> continuation) {
        super(2, continuation);
        this.this$0 = familyScreen;
        this.$page = i;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FamilyScreen$requestRating$1$1$list$1(this.this$0, this.$page, continuation);
    }

    @Override
    public Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends RatingItem>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<RatingItem>>) continuation);
    }

    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<RatingItem>> continuation) {
        return ((FamilyScreen$requestRating$1$1$list$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        FamilyApi familyApi;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        familyApi = this.this$0.api;
        this.label = 1;
        Object rating = familyApi.getRating(this.$page, this);
        return rating == coroutine_suspended ? coroutine_suspended : rating;
    }
}

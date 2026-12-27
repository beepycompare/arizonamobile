package com.arizonagames.feature.arizona.family;

import android.app.Activity;
import android.widget.TextView;
import com.arizonagames.feature.arizona.family.adapters.RatingAdapter;
import com.arizonagames.feature.arizona.family.data.FamilyData;
import com.arizonagames.feature.arizona.family.data.RatingItem;
import com.arizonagames.feature.arizona.family.databinding.FamilyMainBinding;
import com.arizonagames.feature.arizona.family.databinding.FamilyRatingBinding;
import com.arizonagames.feature.arizona.family.databinding.FamilyTopbarBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizonagames.feature.arizona.family.FamilyScreen$requestRating$1$1", f = "FamilyScreen.kt", i = {0}, l = {571}, m = "invokeSuspend", n = {"requestGeneration"}, nl = {574}, s = {"J$0"}, v = 2)
final class FamilyScreen$requestRating$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final int $page;
    long J$0;
    int label;
    final FamilyScreen this$0;

    FamilyScreen$requestRating$1$1(FamilyScreen familyScreen, int i, Continuation<? super FamilyScreen$requestRating$1$1> continuation) {
        super(2, continuation);
        this.this$0 = familyScreen;
        this.$page = i;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FamilyScreen$requestRating$1$1(this.this$0, this.$page, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FamilyScreen$requestRating$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        long j;
        long j2;
        boolean isCurrentRequest;
        FamilyMainBinding familyMainBinding;
        FamilyMainBinding familyMainBinding2;
        FamilyData familyData;
        RatingAdapter ratingAdapter;
        RatingAdapter ratingAdapter2;
        RatingAdapter ratingAdapter3;
        Activity targetActivity;
        Activity targetActivity2;
        RatingAdapter ratingAdapter4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            j = this.this$0.mapRequestGeneration;
            this.J$0 = j;
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new FamilyScreen$requestRating$1$1$list$1(this.this$0, this.$page, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            j2 = j;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            j2 = this.J$0;
            ResultKt.throwOnFailure(obj);
        }
        List<RatingItem> list = (List) obj;
        isCurrentRequest = this.this$0.isCurrentRequest(j2);
        if (isCurrentRequest) {
            familyMainBinding = this.this$0.binding;
            FamilyRatingBinding familyRatingBinding = familyMainBinding.rating;
            int i2 = this.$page;
            FamilyScreen familyScreen = this.this$0;
            familyRatingBinding.loaderBar.setVisibility(8);
            if (list.isEmpty() && i2 == 1) {
                familyRatingBinding.empty.setVisibility(0);
            } else {
                familyRatingBinding.empty.setVisibility(8);
                familyMainBinding2 = familyScreen.binding;
                FamilyTopbarBinding familyTopbarBinding = familyMainBinding2.topbar;
                familyData = familyScreen.familyData;
                if (familyData != null) {
                    ratingAdapter = familyScreen.ratingAdapter;
                    int top = ratingAdapter.getTop(familyData.getTitle());
                    if (top > 0) {
                        TextView textView = familyTopbarBinding.ratingTop;
                        targetActivity2 = familyScreen.getTargetActivity();
                        textView.setText(targetActivity2.getString(R.string.family_place_value, new Object[]{Boxing.boxInt(top + 1)}));
                    } else if (i2 < 5) {
                        ratingAdapter2 = familyScreen.ratingAdapter;
                        ratingAdapter2.setPage(i2 + 1);
                        ratingAdapter3 = familyScreen.ratingAdapter;
                        familyScreen.requestRating(ratingAdapter3.getPage());
                        TextView textView2 = familyTopbarBinding.ratingTop;
                        targetActivity = familyScreen.getTargetActivity();
                        textView2.setText(targetActivity.getString(R.string.family_place_100_plus));
                    }
                }
            }
            if (!list.isEmpty()) {
                ratingAdapter4 = this.this$0.ratingAdapter;
                ratingAdapter4.addAllItems(list);
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}

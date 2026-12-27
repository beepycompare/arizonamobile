package com.arizonagames.feature.arizona.family;

import android.app.Activity;
import android.widget.TextView;
import com.arizonagames.feature.arizona.family.adapters.CharterMembersAdapter;
import com.arizonagames.feature.arizona.family.data.CharterItem;
import com.arizonagames.feature.arizona.family.data.FamilyData;
import com.arizonagames.feature.arizona.family.databinding.FamilyCharterMembersBinding;
import com.arizonagames.feature.arizona.family.databinding.FamilyMainBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizonagames.feature.arizona.family.FamilyScreen$requestCharterMembers$1$1", f = "FamilyScreen.kt", i = {0}, l = {525}, m = "invokeSuspend", n = {"requestGeneration"}, nl = {528}, s = {"J$0"}, v = 2)
final class FamilyScreen$requestCharterMembers$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final FamilyData $it;
    final int $page;
    long J$0;
    int label;
    final FamilyScreen this$0;

    FamilyScreen$requestCharterMembers$1$1(FamilyScreen familyScreen, FamilyData familyData, int i, Continuation<? super FamilyScreen$requestCharterMembers$1$1> continuation) {
        super(2, continuation);
        this.this$0 = familyScreen;
        this.$it = familyData;
        this.$page = i;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FamilyScreen$requestCharterMembers$1$1(this.this$0, this.$it, this.$page, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FamilyScreen$requestCharterMembers$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        long j;
        long j2;
        boolean isCurrentRequest;
        FamilyMainBinding familyMainBinding;
        CharterMembersAdapter charterMembersAdapter;
        Activity targetActivity;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            j = this.this$0.mapRequestGeneration;
            this.J$0 = j;
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new FamilyScreen$requestCharterMembers$1$1$list$1(this.this$0, this.$it, this.$page, null), this);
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
        List<CharterItem> list = (List) obj;
        isCurrentRequest = this.this$0.isCurrentRequest(j2);
        if (isCurrentRequest) {
            familyMainBinding = this.this$0.binding;
            FamilyCharterMembersBinding familyCharterMembersBinding = familyMainBinding.charterMembers;
            int i2 = this.$page;
            FamilyScreen familyScreen = this.this$0;
            familyCharterMembersBinding.loaderBar.setVisibility(8);
            if (list.isEmpty() && i2 == 1) {
                familyCharterMembersBinding.empty.setVisibility(0);
                TextView textView = familyCharterMembersBinding.empty;
                targetActivity = familyScreen.getTargetActivity();
                textView.setText(targetActivity.getString(R.string.family_empty_list));
            } else {
                familyCharterMembersBinding.empty.setVisibility(8);
            }
            if (!list.isEmpty()) {
                charterMembersAdapter = this.this$0.charterMembersAdapter;
                charterMembersAdapter.addAllItems(list);
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}

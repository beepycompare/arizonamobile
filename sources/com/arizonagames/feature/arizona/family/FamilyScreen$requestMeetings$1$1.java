package com.arizonagames.feature.arizona.family;

import com.arizonagames.feature.arizona.family.adapters.MeetingsAdapter;
import com.arizonagames.feature.arizona.family.adapters.WarsAdapter;
import com.arizonagames.feature.arizona.family.data.CapturesItem;
import com.arizonagames.feature.arizona.family.databinding.FamilyMainBinding;
import com.arizonagames.feature.arizona.family.databinding.FamilyMeetingsBinding;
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
@DebugMetadata(c = "com.arizonagames.feature.arizona.family.FamilyScreen$requestMeetings$1$1", f = "FamilyScreen.kt", i = {}, l = {646}, m = "invokeSuspend", n = {}, nl = {649}, s = {}, v = 2)
final class FamilyScreen$requestMeetings$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final int $familyId;
    final long $requestGeneration;
    int label;
    final FamilyScreen this$0;

    FamilyScreen$requestMeetings$1$1(FamilyScreen familyScreen, long j, int i, Continuation<? super FamilyScreen$requestMeetings$1$1> continuation) {
        super(2, continuation);
        this.this$0 = familyScreen;
        this.$requestGeneration = j;
        this.$familyId = i;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FamilyScreen$requestMeetings$1$1(this.this$0, this.$requestGeneration, this.$familyId, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FamilyScreen$requestMeetings$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean isCurrentRequest;
        FamilyMainBinding familyMainBinding;
        MeetingsAdapter meetingsAdapter;
        WarsAdapter warsAdapter;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new FamilyScreen$requestMeetings$1$1$list$1(this.this$0, this.$familyId, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        List<CapturesItem> list = (List) obj;
        isCurrentRequest = this.this$0.isCurrentRequest(this.$requestGeneration);
        if (isCurrentRequest) {
            familyMainBinding = this.this$0.binding;
            FamilyMeetingsBinding familyMeetingsBinding = familyMainBinding.meetings;
            familyMeetingsBinding.loaderBar.setVisibility(8);
            if (list.isEmpty()) {
                familyMeetingsBinding.empty.setVisibility(0);
            } else {
                familyMeetingsBinding.empty.setVisibility(8);
            }
            meetingsAdapter = this.this$0.meetingsAdapter;
            meetingsAdapter.addAllItems(list);
            warsAdapter = this.this$0.warAdapter;
            warsAdapter.setMeetings(list);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}

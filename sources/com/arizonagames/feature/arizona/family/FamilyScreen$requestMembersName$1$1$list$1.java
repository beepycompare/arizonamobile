package com.arizonagames.feature.arizona.family;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.arizonagames.feature.arizona.family.data.FamilyData;
import com.arizonagames.feature.arizona.family.data.MemberItem;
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
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/arizonagames/feature/arizona/family/data/MemberItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizonagames.feature.arizona.family.FamilyScreen$requestMembersName$1$1$list$1", f = "FamilyScreen.kt", i = {}, l = {TypedValues.PositionType.TYPE_DRAWPATH}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class FamilyScreen$requestMembersName$1$1$list$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends MemberItem>>, Object> {
    final FamilyData $it;
    final String $name;
    int label;
    final FamilyScreen this$0;

    FamilyScreen$requestMembersName$1$1$list$1(FamilyScreen familyScreen, FamilyData familyData, String str, Continuation<? super FamilyScreen$requestMembersName$1$1$list$1> continuation) {
        super(2, continuation);
        this.this$0 = familyScreen;
        this.$it = familyData;
        this.$name = str;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FamilyScreen$requestMembersName$1$1$list$1(this.this$0, this.$it, this.$name, continuation);
    }

    @Override
    public Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends MemberItem>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<MemberItem>>) continuation);
    }

    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<MemberItem>> continuation) {
        return ((FamilyScreen$requestMembersName$1$1$list$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        Object membersName = familyApi.getMembersName(this.$it.getId(), 1, this.$name, this);
        return membersName == coroutine_suspended ? coroutine_suspended : membersName;
    }
}

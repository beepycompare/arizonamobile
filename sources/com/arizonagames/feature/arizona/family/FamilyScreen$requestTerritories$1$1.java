package com.arizonagames.feature.arizona.family;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.arizonagames.feature.arizona.family.adapters.TerritoryAdapter;
import com.arizonagames.feature.arizona.family.data.GangZoneItem;
import com.arizonagames.feature.arizona.family.databinding.FamilyMainBinding;
import com.arizonagames.feature.arizona.family.databinding.FamilyTerritoriesBinding;
import java.util.ArrayList;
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
@DebugMetadata(c = "com.arizonagames.feature.arizona.family.FamilyScreen$requestTerritories$1$1", f = "FamilyScreen.kt", i = {}, l = {TypedValues.MotionType.TYPE_DRAW_PATH}, m = "invokeSuspend", n = {}, nl = {TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_TYPE}, s = {}, v = 2)
final class FamilyScreen$requestTerritories$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final int $familyId;
    final long $requestGeneration;
    int label;
    final FamilyScreen this$0;

    FamilyScreen$requestTerritories$1$1(FamilyScreen familyScreen, long j, int i, Continuation<? super FamilyScreen$requestTerritories$1$1> continuation) {
        super(2, continuation);
        this.this$0 = familyScreen;
        this.$requestGeneration = j;
        this.$familyId = i;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FamilyScreen$requestTerritories$1$1(this.this$0, this.$requestGeneration, this.$familyId, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FamilyScreen$requestTerritories$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean isCurrentRequest;
        FamilyMainBinding familyMainBinding;
        TerritoryAdapter territoryAdapter;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new FamilyScreen$requestTerritories$1$1$contextList$1(this.this$0, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        List list = (List) obj;
        isCurrentRequest = this.this$0.isCurrentRequest(this.$requestGeneration);
        if (isCurrentRequest) {
            int i2 = this.$familyId;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((GangZoneItem) obj2).getFamily_id() == i2) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = arrayList;
            familyMainBinding = this.this$0.binding;
            FamilyTerritoriesBinding familyTerritoriesBinding = familyMainBinding.territories;
            familyTerritoriesBinding.loaderBar.setVisibility(8);
            if (arrayList2.isEmpty()) {
                familyTerritoriesBinding.empty.setVisibility(0);
            } else {
                familyTerritoriesBinding.empty.setVisibility(8);
            }
            if (!arrayList2.isEmpty()) {
                territoryAdapter = this.this$0.territoryAdapter;
                territoryAdapter.addAllItems(arrayList2);
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}

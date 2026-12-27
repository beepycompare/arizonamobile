package ru.mrlargha.feature.battlepassWinter2025;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import ru.mrlargha.feature.battlepassWinter2025.data.AwardItemData;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$updateWildNightAwards$1", f = "Winter2025BattlePass.kt", i = {}, l = {566}, m = "invokeSuspend", n = {}, nl = {575}, s = {}, v = 2)
final class Winter2025BattlePassScreen$updateWildNightAwards$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final long $generation;
    final List<List<Integer>> $statuses;
    int label;
    final Winter2025BattlePassScreen this$0;

    Winter2025BattlePassScreen$updateWildNightAwards$1(long j, Winter2025BattlePassScreen winter2025BattlePassScreen, List<? extends List<Integer>> list, Continuation<? super Winter2025BattlePassScreen$updateWildNightAwards$1> continuation) {
        super(2, continuation);
        this.$generation = j;
        this.this$0 = winter2025BattlePassScreen;
        this.$statuses = list;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Winter2025BattlePassScreen$updateWildNightAwards$1(this.$generation, this.this$0, this.$statuses, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((Winter2025BattlePassScreen$updateWildNightAwards$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object withContext;
        long j;
        Integer num;
        Integer num2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                withContext = BuildersKt.withContext(Dispatchers.getIO(), new Winter2025BattlePassScreen$updateWildNightAwards$1$awards$1(this.this$0, null), this);
                if (withContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
                withContext = obj;
            }
            Pair pair = (Pair) withContext;
            long j2 = this.$generation;
            j = this.this$0.wildNightAwardsGeneration;
            if (j2 != j) {
                return Unit.INSTANCE;
            }
            this.this$0._bpUsualData = (List) pair.getFirst();
            this.this$0._bpPremData = (List) pair.getSecond();
            Winter2025BattlePassScreen winter2025BattlePassScreen = this.this$0;
            List take = CollectionsKt.take(CollectionsKt.zip((Iterable) pair.getFirst(), (Iterable) pair.getSecond()), 90);
            List<List<Integer>> list = this.$statuses;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(take, 10));
            int i2 = 0;
            for (Object obj2 : take) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair2 = (Pair) obj2;
                AwardItemData awardItemData = (AwardItemData) pair2.component1();
                AwardItemData awardItemData2 = (AwardItemData) pair2.component2();
                List list2 = (List) CollectionsKt.getOrNull(list, i2);
                AwardItemData copy$default = AwardItemData.copy$default(awardItemData, 0, null, null, 0, (list2 == null || (num2 = (Integer) CollectionsKt.getOrNull(list2, 0)) == null || num2.intValue() != 0) ? false : true, false, null, 0, 239, null);
                List list3 = (List) CollectionsKt.getOrNull(list, i2);
                arrayList.add(TuplesKt.to(copy$default, AwardItemData.copy$default(awardItemData2, 0, null, null, 0, (list3 == null || (num = (Integer) CollectionsKt.getOrNull(list3, 1)) == null || num.intValue() != 0) ? false : true, false, null, 0, 239, null)));
                i2 = i3;
            }
            winter2025BattlePassScreen.wildNightAwards = arrayList;
            this.this$0.renderWildNightLevels();
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return Unit.INSTANCE;
        }
    }
}

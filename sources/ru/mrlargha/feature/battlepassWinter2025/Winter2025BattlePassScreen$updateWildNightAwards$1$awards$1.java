package ru.mrlargha.feature.battlepassWinter2025;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.feature.battlepassWinter2025.data.AwardItemData;
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lru/mrlargha/feature/battlepassWinter2025/data/AwardItemData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$updateWildNightAwards$1$awards$1", f = "Winter2025BattlePass.kt", i = {1}, l = {568, 571}, m = "invokeSuspend", n = {"usual"}, nl = {567, 570}, s = {"L$0"}, v = 2)
final class Winter2025BattlePassScreen$updateWildNightAwards$1$awards$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends List<? extends AwardItemData>, ? extends List<? extends AwardItemData>>>, Object> {
    Object L$0;
    int label;
    final Winter2025BattlePassScreen this$0;

    Winter2025BattlePassScreen$updateWildNightAwards$1$awards$1(Winter2025BattlePassScreen winter2025BattlePassScreen, Continuation<? super Winter2025BattlePassScreen$updateWildNightAwards$1$awards$1> continuation) {
        super(2, continuation);
        this.this$0 = winter2025BattlePassScreen;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Winter2025BattlePassScreen$updateWildNightAwards$1$awards$1(this.this$0, continuation);
    }

    @Override
    public Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<? extends AwardItemData>, ? extends List<? extends AwardItemData>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<? extends List<AwardItemData>, ? extends List<AwardItemData>>>) continuation);
    }

    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<AwardItemData>, ? extends List<AwardItemData>>> continuation) {
        return ((Winter2025BattlePassScreen$updateWildNightAwards$1$awards$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r6 = r6.L$0
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6c
        L16:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L44
        L22:
            kotlin.ResultKt.throwOnFailure(r7)
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen r7 = r6.this$0
            java.util.List r7 = ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen.access$get_bpUsualData$p(r7)
            java.util.Collection r7 = (java.util.Collection) r7
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen r1 = r6.this$0
            boolean r4 = r7.isEmpty()
            if (r4 == 0) goto L46
            ru.mrlargha.feature.battlepassWinter2025.WinterBattlePassApi r7 = ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen.access$getApi$p(r1)
            r6.label = r3
            java.lang.String r1 = "battlepass_awards_default"
            java.lang.Object r7 = r7.getDefaultBP(r1, r6)
            if (r7 != r0) goto L44
            goto L68
        L44:
            java.util.List r7 = (java.util.List) r7
        L46:
            java.util.List r7 = (java.util.List) r7
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen r1 = r6.this$0
            java.util.List r1 = ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen.access$get_bpPremData$p(r1)
            java.util.Collection r1 = (java.util.Collection) r1
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen r3 = r6.this$0
            boolean r4 = r1.isEmpty()
            if (r4 == 0) goto L70
            ru.mrlargha.feature.battlepassWinter2025.WinterBattlePassApi r1 = ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen.access$getApi$p(r3)
            r6.L$0 = r7
            r6.label = r2
            java.lang.String r2 = "battlepass_awards_gold"
            java.lang.Object r6 = r1.getGoldBP(r2, r6)
            if (r6 != r0) goto L69
        L68:
            return r0
        L69:
            r5 = r7
            r7 = r6
            r6 = r5
        L6c:
            r1 = r7
            java.util.List r1 = (java.util.List) r1
            r7 = r6
        L70:
            java.util.List r1 = (java.util.List) r1
            kotlin.Pair r6 = kotlin.TuplesKt.to(r7, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$updateWildNightAwards$1$awards$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

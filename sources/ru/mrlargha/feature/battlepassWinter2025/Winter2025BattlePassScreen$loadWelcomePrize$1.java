package ru.mrlargha.feature.battlepassWinter2025;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen", f = "Winter2025BattlePass.kt", i = {0, 0, 1, 1}, l = {1760, 1768}, m = "loadWelcomePrize", n = {"view", "name", "view", "name"}, nl = {1763, 1769}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 2)
final class Winter2025BattlePassScreen$loadWelcomePrize$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final Winter2025BattlePassScreen this$0;

    Winter2025BattlePassScreen$loadWelcomePrize$1(Winter2025BattlePassScreen winter2025BattlePassScreen, Continuation<? super Winter2025BattlePassScreen$loadWelcomePrize$1> continuation) {
        super(continuation);
        this.this$0 = winter2025BattlePassScreen;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object loadWelcomePrize;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        loadWelcomePrize = this.this$0.loadWelcomePrize(null, null, this);
        return loadWelcomePrize;
    }
}

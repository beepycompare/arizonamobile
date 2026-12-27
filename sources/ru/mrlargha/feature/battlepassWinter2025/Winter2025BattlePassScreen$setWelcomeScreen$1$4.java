package ru.mrlargha.feature.battlepassWinter2025;

import androidx.compose.material3.ProgressIndicatorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassWelcomeLayoutBinding;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$setWelcomeScreen$1$4", f = "Winter2025BattlePass.kt", i = {}, l = {1749, ProgressIndicatorKt.LinearAnimationDuration, 1751}, m = "invokeSuspend", n = {}, nl = {ProgressIndicatorKt.LinearAnimationDuration, 1751, 1752}, s = {}, v = 2)
final class Winter2025BattlePassScreen$setWelcomeScreen$1$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final WinterBattlepassWelcomeLayoutBinding $this_apply;
    int label;
    final Winter2025BattlePassScreen this$0;

    Winter2025BattlePassScreen$setWelcomeScreen$1$4(Winter2025BattlePassScreen winter2025BattlePassScreen, WinterBattlepassWelcomeLayoutBinding winterBattlepassWelcomeLayoutBinding, Continuation<? super Winter2025BattlePassScreen$setWelcomeScreen$1$4> continuation) {
        super(2, continuation);
        this.this$0 = winter2025BattlePassScreen;
        this.$this_apply = winterBattlepassWelcomeLayoutBinding;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Winter2025BattlePassScreen$setWelcomeScreen$1$4(this.this$0, this.$this_apply, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((Winter2025BattlePassScreen$setWelcomeScreen$1$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            java.lang.String r5 = "imagePrise"
            if (r1 == 0) goto L27
            if (r1 == r4) goto L23
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            kotlin.ResultKt.throwOnFailure(r8)
            goto L75
        L17:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1f:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5c
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L43
        L27:
            kotlin.ResultKt.throwOnFailure(r8)
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen r8 = r7.this$0
            ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassWelcomeLayoutBinding r1 = r7.$this_apply
            ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassRouletteOldPriseItemWelcomeBinding r1 = r1.welcomePrice1
            android.widget.ImageView r1 = r1.imagePrise
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r7.label = r4
            java.lang.String r4 = "welcomePrice1"
            java.lang.Object r8 = ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen.access$loadWelcomePrize(r8, r1, r4, r6)
            if (r8 != r0) goto L43
            goto L74
        L43:
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen r8 = r7.this$0
            ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassWelcomeLayoutBinding r1 = r7.$this_apply
            ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassRouletteOldPriseItemWelcomeBinding r1 = r1.welcomePrice2
            android.widget.ImageView r1 = r1.imagePrise
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            r4 = r7
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r7.label = r3
            java.lang.String r3 = "welcomePrice2"
            java.lang.Object r8 = ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen.access$loadWelcomePrize(r8, r1, r3, r4)
            if (r8 != r0) goto L5c
            goto L74
        L5c:
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen r8 = r7.this$0
            ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassWelcomeLayoutBinding r1 = r7.$this_apply
            ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassRouletteOldPriseItemWelcomeBinding r1 = r1.welcomePrice3
            android.widget.ImageView r1 = r1.imagePrise
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            r3 = r7
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r7.label = r2
            java.lang.String r7 = "welcomePrice3"
            java.lang.Object r7 = ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen.access$loadWelcomePrize(r8, r1, r7, r3)
            if (r7 != r0) goto L75
        L74:
            return r0
        L75:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$setWelcomeScreen$1$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

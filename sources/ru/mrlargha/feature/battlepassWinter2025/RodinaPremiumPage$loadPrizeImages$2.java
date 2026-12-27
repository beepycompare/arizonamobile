package ru.mrlargha.feature.battlepassWinter2025;

import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaPremiumItem;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.RodinaPremiumPage$loadPrizeImages$2", f = "RodinaPremiumPage.kt", i = {0, 0, 0, 0, 0, 0}, l = {255}, m = "invokeSuspend", n = {"$this$forEachIndexed$iv", "item$iv", FishingGameProtocol.CATCH_TYPE_ITEM, "index$iv", FirebaseAnalytics.Param.INDEX, "it"}, nl = {255}, s = {"L$0", "L$3", "L$4", "I$0", "I$1", "I$2"}, v = 2)
final class RodinaPremiumPage$loadPrizeImages$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final List<RodinaPremiumItem> $items;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final RodinaPremiumPage this$0;

    RodinaPremiumPage$loadPrizeImages$2(List<RodinaPremiumItem> list, RodinaPremiumPage rodinaPremiumPage, Continuation<? super RodinaPremiumPage$loadPrizeImages$2> continuation) {
        super(2, continuation);
        this.$items = list;
        this.this$0 = rodinaPremiumPage;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RodinaPremiumPage$loadPrizeImages$2(this.$items, this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RodinaPremiumPage$loadPrizeImages$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 1
            if (r1 == 0) goto L2a
            if (r1 != r2) goto L22
            int r1 = r12.I$0
            java.lang.Object r3 = r12.L$4
            ru.mrlargha.feature.battlepassWinter2025.data.RodinaPremiumItem r3 = (ru.mrlargha.feature.battlepassWinter2025.data.RodinaPremiumItem) r3
            java.lang.Object r3 = r12.L$2
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r4 = r12.L$1
            ru.mrlargha.feature.battlepassWinter2025.RodinaPremiumPage r4 = (ru.mrlargha.feature.battlepassWinter2025.RodinaPremiumPage) r4
            java.lang.Object r5 = r12.L$0
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lac
        L22:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L2a:
            kotlin.ResultKt.throwOnFailure(r13)
            java.util.List<ru.mrlargha.feature.battlepassWinter2025.data.RodinaPremiumItem> r13 = r12.$items
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            ru.mrlargha.feature.battlepassWinter2025.RodinaPremiumPage r1 = r12.this$0
            java.util.List r1 = ru.mrlargha.feature.battlepassWinter2025.RodinaPremiumPage.access$getPrizeImages$p(r1)
            int r1 = r1.size()
            java.util.List r13 = kotlin.collections.CollectionsKt.take(r13, r1)
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            ru.mrlargha.feature.battlepassWinter2025.RodinaPremiumPage r1 = r12.this$0
            java.util.Iterator r3 = r13.iterator()
            r4 = 0
            r5 = r13
        L49:
            boolean r13 = r3.hasNext()
            if (r13 == 0) goto Lb2
            java.lang.Object r13 = r3.next()
            int r6 = r4 + 1
            if (r4 >= 0) goto L5a
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L5a:
            r7 = r13
            ru.mrlargha.feature.battlepassWinter2025.data.RodinaPremiumItem r7 = (ru.mrlargha.feature.battlepassWinter2025.data.RodinaPremiumItem) r7
            java.lang.Integer r8 = r7.getItemId()
            if (r8 == 0) goto Lb0
            r9 = r8
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            if (r9 <= 0) goto L6d
            goto L6e
        L6d:
            r8 = 0
        L6e:
            if (r8 == 0) goto Lb0
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            java.util.List r9 = ru.mrlargha.feature.battlepassWinter2025.RodinaPremiumPage.access$getPrizeImages$p(r1)
            java.lang.Object r9 = r9.get(r4)
            java.lang.String r10 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r10)
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r12.L$0 = r10
            r12.L$1 = r1
            r12.L$2 = r3
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r12.L$3 = r13
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r12.L$4 = r13
            r12.I$0 = r6
            r12.I$1 = r4
            r12.I$2 = r8
            r12.label = r2
            java.lang.Object r13 = ru.mrlargha.feature.battlepassWinter2025.RodinaPremiumPage.access$loadArchiveImage(r1, r9, r8, r12)
            if (r13 != r0) goto Laa
            return r0
        Laa:
            r4 = r1
            r1 = r6
        Lac:
            r11 = r4
            r4 = r1
            r1 = r11
            goto L49
        Lb0:
            r4 = r6
            goto L49
        Lb2:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.RodinaPremiumPage$loadPrizeImages$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

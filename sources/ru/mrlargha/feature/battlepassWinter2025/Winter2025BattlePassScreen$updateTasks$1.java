package ru.mrlargha.feature.battlepassWinter2025;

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
import ru.mrlargha.feature.battlepassWinter2025.data.CommonTaskInfo;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$updateTasks$1", f = "Winter2025BattlePass.kt", i = {2}, l = {1427, 1431, 1435}, m = "invokeSuspend", n = {"commonList"}, nl = {1428, 1432, 1438}, s = {"L$0"}, v = 2)
final class Winter2025BattlePassScreen$updateTasks$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final Winter2025BattlePassScreen this$0;

    Winter2025BattlePassScreen$updateTasks$1(Winter2025BattlePassScreen winter2025BattlePassScreen, Continuation<? super Winter2025BattlePassScreen$updateTasks$1> continuation) {
        super(2, continuation);
        this.this$0 = winter2025BattlePassScreen;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Winter2025BattlePassScreen$updateTasks$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((Winter2025BattlePassScreen$updateTasks$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2a
            if (r1 == r4) goto L26
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            java.lang.Object r6 = r6.L$0
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto Lb1
        L1a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L22:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L74
        L26:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4d
        L2a:
            kotlin.ResultKt.throwOnFailure(r7)
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen r7 = r6.this$0
            java.util.List r7 = ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen.access$get_taskUsualData$p(r7)
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L54
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen r7 = r6.this$0
            ru.mrlargha.feature.battlepassWinter2025.WinterBattlePassApi r7 = ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen.access$getApi$p(r7)
            r1 = r6
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r6.label = r4
            java.lang.String r4 = "battlepass_task_everyday"
            java.lang.Object r7 = r7.getCommonTasks(r4, r1)
            if (r7 != r0) goto L4d
            goto Lb0
        L4d:
            java.util.List r7 = (java.util.List) r7
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen r1 = r6.this$0
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen.access$set_taskUsualData$p(r1, r7)
        L54:
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen r7 = r6.this$0
            java.util.List r7 = ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen.access$get_taskPremData$p(r7)
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L7b
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen r7 = r6.this$0
            ru.mrlargha.feature.battlepassWinter2025.WinterBattlePassApi r7 = ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen.access$getApi$p(r7)
            r1 = r6
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r6.label = r3
            java.lang.String r3 = "battlepass_task_premium"
            java.lang.Object r7 = r7.getPremiumTasks(r3, r1)
            if (r7 != r0) goto L74
            goto Lb0
        L74:
            java.util.List r7 = (java.util.List) r7
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen r1 = r6.this$0
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen.access$set_taskPremData$p(r1, r7)
        L7b:
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen r7 = r6.this$0
            java.util.List r7 = ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen.access$get_taskUsualData$p(r7)
            java.util.Collection r7 = (java.util.Collection) r7
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen r1 = r6.this$0
            java.util.List r1 = ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen.access$get_taskPremData$p(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List r7 = kotlin.collections.CollectionsKt.plus(r7, r1)
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$updateTasks$1$1 r3 = new ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$updateTasks$1$1
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen r4 = r6.this$0
            r5 = 0
            r3.<init>(r4, r7, r5)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r2
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r4)
            if (r6 != r0) goto Lb1
        Lb0:
            return r0
        Lb1:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$updateTasks$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$updateTasks$1$1", f = "Winter2025BattlePass.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final List<CommonTaskInfo> $commonList;
        int label;
        final Winter2025BattlePassScreen this$0;

        AnonymousClass1(Winter2025BattlePassScreen winter2025BattlePassScreen, List<CommonTaskInfo> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = winter2025BattlePassScreen;
            this.$commonList = list;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$commonList, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.updateCommonTaskItems(this.$commonList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

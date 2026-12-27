package ru.mrlargha.feature.battlepassWinter2025;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.feature.battlepassWinter2025.data.CommonTaskInfo;
import ru.mrlargha.feature.battlepassWinter2025.utils.ArizonaMissionsState;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$loadArizonaMissionTable$1", f = "Winter2025BattlePass.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 3}, l = {1468, 1474, 1480, 1484}, m = "invokeSuspend", n = {"missions", "attempt", "missions", "response", "attempt", "missions", "<unused var>", "attempt", "missions"}, nl = {1469, 1476, 1463, 1502}, s = {"L$0", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0"}, v = 2)
final class Winter2025BattlePassScreen$loadArizonaMissionTable$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final String $tableKey;
    final int $token;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final Winter2025BattlePassScreen this$0;

    Winter2025BattlePassScreen$loadArizonaMissionTable$1(Winter2025BattlePassScreen winter2025BattlePassScreen, int i, String str, Continuation<? super Winter2025BattlePassScreen$loadArizonaMissionTable$1> continuation) {
        super(2, continuation);
        this.this$0 = winter2025BattlePassScreen;
        this.$token = i;
        this.$tableKey = str;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Winter2025BattlePassScreen$loadArizonaMissionTable$1(this.this$0, this.$token, this.$tableKey, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((Winter2025BattlePassScreen$loadArizonaMissionTable$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$loadArizonaMissionTable$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$loadArizonaMissionTable$1$2", f = "Winter2025BattlePass.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Ref.ObjectRef<List<CommonTaskInfo>> $missions;
        final int $token;
        int label;
        final Winter2025BattlePassScreen this$0;

        AnonymousClass2(Ref.ObjectRef<List<CommonTaskInfo>> objectRef, Winter2025BattlePassScreen winter2025BattlePassScreen, int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$missions = objectRef;
            this.this$0 = winter2025BattlePassScreen;
            this.$token = i;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$missions, this.this$0, this.$token, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            ArizonaMissionsState arizonaMissionsState;
            ArizonaMissionsState arizonaMissionsState2;
            ArizonaMissionsState arizonaMissionsState3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<CommonTaskInfo> list = this.$missions.element;
            Winter2025BattlePassScreen winter2025BattlePassScreen = this.this$0;
            if (list == null) {
                arizonaMissionsState3 = winter2025BattlePassScreen.arizonaMissionsState;
                if (arizonaMissionsState3.failLoad(this.$token)) {
                    this.this$0.showTasksEmptySafeState();
                }
                return Unit.INSTANCE;
            }
            arizonaMissionsState = winter2025BattlePassScreen.arizonaMissionsState;
            if (arizonaMissionsState.acceptTable(this.$token, list)) {
                this.this$0._taskUsualData = list;
                this.this$0._taskPremData = CollectionsKt.emptyList();
                Winter2025BattlePassScreen winter2025BattlePassScreen2 = this.this$0;
                arizonaMissionsState2 = winter2025BattlePassScreen2.arizonaMissionsState;
                winter2025BattlePassScreen2._usualTasks = arizonaMissionsState2.getProgress();
                this.this$0.publishArizonaMissionsToUi(false);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }
}

package ru.mrlargha.feature.battlepassWinter2025;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardState;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$schedulePolling$1", f = "ArizonaBattlePassLeaderboardController.kt", i = {}, l = {395}, m = "invokeSuspend", n = {}, nl = {396}, s = {}, v = 2)
final class ArizonaBattlePassLeaderboardController$schedulePolling$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final ArizonaBattlePassLeaderboardController this$0;

    ArizonaBattlePassLeaderboardController$schedulePolling$1(ArizonaBattlePassLeaderboardController arizonaBattlePassLeaderboardController, Continuation<? super ArizonaBattlePassLeaderboardController$schedulePolling$1> continuation) {
        super(2, continuation);
        this.this$0 = arizonaBattlePassLeaderboardController;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArizonaBattlePassLeaderboardController$schedulePolling$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ArizonaBattlePassLeaderboardController$schedulePolling$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z2;
        ArizonaLeaderboardState arizonaLeaderboardState;
        ArizonaLeaderboardState arizonaLeaderboardState2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(ArizonaBattlePassLeaderboardController.POLL_DELAY_MILLIS, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        z = this.this$0.opened;
        if (z) {
            z2 = this.this$0.disposed;
            if (!z2) {
                arizonaLeaderboardState = this.this$0.state;
                if (!arizonaLeaderboardState.getFrozen()) {
                    arizonaLeaderboardState2 = this.this$0.state;
                    if (!arizonaLeaderboardState2.getLoading()) {
                        this.this$0.pollJob = null;
                        this.this$0.loadIfReady(true);
                        return Unit.INSTANCE;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}

package com.miami.game.core.settings.game_test;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/miami/game/core/settings/game_test/GameTestVisibilityEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.settings.game_test.GameTestScriptRunner$waitForVisibility$matchedEvent$1", f = "GameTestScriptRunner.kt", i = {}, l = {387}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class GameTestScriptRunner$waitForVisibility$matchedEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GameTestVisibilityEvent>, Object> {
    final CompletableDeferred<GameTestVisibilityEvent> $deferred;
    int label;

    GameTestScriptRunner$waitForVisibility$matchedEvent$1(CompletableDeferred<GameTestVisibilityEvent> completableDeferred, Continuation<? super GameTestScriptRunner$waitForVisibility$matchedEvent$1> continuation) {
        super(2, continuation);
        this.$deferred = completableDeferred;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GameTestScriptRunner$waitForVisibility$matchedEvent$1(this.$deferred, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GameTestVisibilityEvent> continuation) {
        return ((GameTestScriptRunner$waitForVisibility$matchedEvent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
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
        this.label = 1;
        Object await = this.$deferred.await(this);
        return await == coroutine_suspended ? coroutine_suspended : await;
    }
}

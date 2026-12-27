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
import ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardController$LoadResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$startRequest$1$result$1", f = "ArizonaBattlePassLeaderboardController.kt", i = {}, l = {295}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class ArizonaBattlePassLeaderboardController$startRequest$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ArizonaBattlePassLeaderboardController.LoadResult>, Object> {
    final ArizonaBattlePassLeaderboardController.RequestContext $requestContext;
    final ArizonaBattlePassLeaderboardApi $service;
    int label;
    final ArizonaBattlePassLeaderboardController this$0;

    ArizonaBattlePassLeaderboardController$startRequest$1$result$1(ArizonaBattlePassLeaderboardController arizonaBattlePassLeaderboardController, ArizonaBattlePassLeaderboardApi arizonaBattlePassLeaderboardApi, ArizonaBattlePassLeaderboardController.RequestContext requestContext, Continuation<? super ArizonaBattlePassLeaderboardController$startRequest$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = arizonaBattlePassLeaderboardController;
        this.$service = arizonaBattlePassLeaderboardApi;
        this.$requestContext = requestContext;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArizonaBattlePassLeaderboardController$startRequest$1$result$1(this.this$0, this.$service, this.$requestContext, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ArizonaBattlePassLeaderboardController.LoadResult> continuation) {
        return ((ArizonaBattlePassLeaderboardController$startRequest$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object loadPage;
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
        loadPage = this.this$0.loadPage(this.$service, this.$requestContext, this);
        return loadPage == coroutine_suspended ? coroutine_suspended : loadPage;
    }
}

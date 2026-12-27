package ru.mrlargha.feature.battlepassWinter2025;

import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardError;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$startRequest$1", f = "ArizonaBattlePassLeaderboardController.kt", i = {}, l = {294}, m = "invokeSuspend", n = {}, nl = {297}, s = {}, v = 2)
final class ArizonaBattlePassLeaderboardController$startRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final ArizonaBattlePassLeaderboardController.RequestContext $requestContext;
    final ArizonaBattlePassLeaderboardApi $service;
    int label;
    final ArizonaBattlePassLeaderboardController this$0;

    ArizonaBattlePassLeaderboardController$startRequest$1(ArizonaBattlePassLeaderboardController arizonaBattlePassLeaderboardController, ArizonaBattlePassLeaderboardController.RequestContext requestContext, ArizonaBattlePassLeaderboardApi arizonaBattlePassLeaderboardApi, Continuation<? super ArizonaBattlePassLeaderboardController$startRequest$1> continuation) {
        super(2, continuation);
        this.this$0 = arizonaBattlePassLeaderboardController;
        this.$requestContext = requestContext;
        this.$service = arizonaBattlePassLeaderboardApi;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArizonaBattlePassLeaderboardController$startRequest$1(this.this$0, this.$requestContext, this.$service, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ArizonaBattlePassLeaderboardController$startRequest$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        ArizonaBattlePassLeaderboardController.LoadResult failure;
        boolean isCurrent;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new ArizonaBattlePassLeaderboardController$startRequest$1$result$1(this.this$0, this.$service, this.$requestContext, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            failure = (ArizonaBattlePassLeaderboardController.LoadResult) obj;
        } catch (IOException unused) {
            failure = new ArizonaBattlePassLeaderboardController.LoadResult.Failure(ArizonaLeaderboardError.NETWORK);
        } catch (CancellationException unused2) {
            return Unit.INSTANCE;
        } catch (Exception unused3) {
            failure = new ArizonaBattlePassLeaderboardController.LoadResult.Failure(ArizonaLeaderboardError.SERVER);
        }
        isCurrent = this.this$0.isCurrent(this.$requestContext);
        if (isCurrent) {
            this.this$0.requestJob = null;
            if (failure instanceof ArizonaBattlePassLeaderboardController.LoadResult.Success) {
                this.this$0.applySuccess(this.$requestContext, ((ArizonaBattlePassLeaderboardController.LoadResult.Success) failure).getResponse());
            } else if (failure instanceof ArizonaBattlePassLeaderboardController.LoadResult.Failure) {
                this.this$0.applyFailure(((ArizonaBattlePassLeaderboardController.LoadResult.Failure) failure).getError());
            } else {
                throw new NoWhenBranchMatchedException();
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}

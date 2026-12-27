package ru.mrlargha.feature.battlepassWinter2025;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController", f = "ArizonaBattlePassLeaderboardController.kt", i = {0, 0}, l = {TypedValues.AttributesType.TYPE_PIVOT_TARGET}, m = "loadPage", n = {NotificationCompat.CATEGORY_SERVICE, "requestContext"}, nl = {327}, s = {"L$0", "L$1"}, v = 2)
final class ArizonaBattlePassLeaderboardController$loadPage$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final ArizonaBattlePassLeaderboardController this$0;

    ArizonaBattlePassLeaderboardController$loadPage$1(ArizonaBattlePassLeaderboardController arizonaBattlePassLeaderboardController, Continuation<? super ArizonaBattlePassLeaderboardController$loadPage$1> continuation) {
        super(continuation);
        this.this$0 = arizonaBattlePassLeaderboardController;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object loadPage;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        loadPage = this.this$0.loadPage(null, null, this);
        return loadPage;
    }
}

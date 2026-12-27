package com.arizona.launcher;

import com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateSessionState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.commonui.elements.hud.presentation.view.TrainSpeedGaugeView;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.GameUpdateServiceFlow$request$job$1", f = "GameUpdateServiceFlow.kt", i = {}, l = {121, TrainSpeedGaugeView.MAX_SPEED_KMH}, m = "invokeSuspend", n = {}, nl = {124, 165}, s = {}, v = 2)
final class GameUpdateServiceFlow$request$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final boolean $combined;
    final UpdateOperationKind $kind;
    final Function0<Unit> $releaseOperation;
    final long $token;
    int label;
    final GameUpdateServiceFlow this$0;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GameUpdateMirrorRetryReason.values().length];
            try {
                iArr[GameUpdateMirrorRetryReason.METADATA_FAILURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GameUpdateMirrorRetryReason.ARCHIVE_CHECK_BLOCK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    GameUpdateServiceFlow$request$job$1(UpdateOperationKind updateOperationKind, GameUpdateServiceFlow gameUpdateServiceFlow, boolean z, long j, Function0<Unit> function0, Continuation<? super GameUpdateServiceFlow$request$job$1> continuation) {
        super(2, continuation);
        this.$kind = updateOperationKind;
        this.this$0 = gameUpdateServiceFlow;
        this.$combined = z;
        this.$token = j;
        this.$releaseOperation = function0;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GameUpdateServiceFlow$request$job$1(this.$kind, this.this$0, this.$combined, this.$token, this.$releaseOperation, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GameUpdateServiceFlow$request$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.GameUpdateServiceFlow$request$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final boolean invokeSuspend$lambda$0(GameUpdateServiceFlow gameUpdateServiceFlow, boolean z, long j) {
        GameUpdateServiceHost gameUpdateServiceHost;
        gameUpdateServiceHost = gameUpdateServiceFlow.host;
        return gameUpdateServiceHost.isCurrentGameCheckOperation(z, j);
    }

    static final Unit invokeSuspend$lambda$1(GameUpdateServiceFlow gameUpdateServiceFlow, boolean z, String str) {
        ArchiveUpdateSessionState archiveUpdateSessionState;
        GameUpdateServiceHost gameUpdateServiceHost;
        archiveUpdateSessionState = gameUpdateServiceFlow.sessionState;
        archiveUpdateSessionState.beginMetadataEvaluation();
        gameUpdateServiceHost = gameUpdateServiceFlow.host;
        gameUpdateServiceHost.onGameMetadataLoaded(z, str);
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$2(GameUpdateServiceFlow gameUpdateServiceFlow, String str, GameUpdateMirrorRetryReason gameUpdateMirrorRetryReason) {
        GameUpdateServiceHost gameUpdateServiceHost;
        String str2;
        gameUpdateServiceHost = gameUpdateServiceFlow.host;
        int i = WhenMappings.$EnumSwitchMapping$0[gameUpdateMirrorRetryReason.ordinal()];
        if (i == 1) {
            str2 = "game metadata";
        } else if (i != 2) {
            throw new NoWhenBranchMatchedException();
        } else {
            str2 = "archive manifest/index";
        }
        gameUpdateServiceHost.onGameCheckMirrorRetry(str, str2);
        return Unit.INSTANCE;
    }
}

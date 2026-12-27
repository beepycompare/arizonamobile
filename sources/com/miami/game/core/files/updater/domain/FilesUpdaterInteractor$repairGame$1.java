package com.miami.game.core.files.updater.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import ru.mrlargha.commonui.elements.hud.presentation.view.TrainSpeedGaugeView;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.files.updater.domain.FilesUpdaterInteractor", f = "FilesUpdaterInteractor.kt", i = {}, l = {TrainSpeedGaugeView.MAX_SPEED_KMH}, m = "repairGame", n = {}, nl = {141}, s = {}, v = 2)
final class FilesUpdaterInteractor$repairGame$1 extends ContinuationImpl {
    int label;
    Object result;
    final FilesUpdaterInteractor this$0;

    FilesUpdaterInteractor$repairGame$1(FilesUpdaterInteractor filesUpdaterInteractor, Continuation<? super FilesUpdaterInteractor$repairGame$1> continuation) {
        super(continuation);
        this.this$0 = filesUpdaterInteractor;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object repairGame;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        repairGame = this.this$0.repairGame(this);
        return repairGame;
    }
}

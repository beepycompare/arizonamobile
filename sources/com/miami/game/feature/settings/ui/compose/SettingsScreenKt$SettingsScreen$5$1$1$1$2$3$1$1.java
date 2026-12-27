package com.miami.game.feature.settings.ui.compose;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class SettingsScreenKt$SettingsScreen$5$1$1$1$2$3$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final Function1<Function1<? super Boolean, Unit>, Unit> $onViceCityEnable;
    final Function1<Function1<? super Long, Unit>, Unit> $onViceCityInspectBeforeDisable;
    final MutableState<Long> $viceCityDialogSize;
    final MutableState<Boolean> $viceCityEnabled;
    final MutableState<Boolean> $viceCityOperationInProgress;

    SettingsScreenKt$SettingsScreen$5$1$1$1$2$3$1$1(MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Function1<? super Function1<? super Boolean, Unit>, Unit> function1, Function1<? super Function1<? super Long, Unit>, Unit> function12, MutableState<Long> mutableState3) {
        super(0, Intrinsics.Kotlin.class, "handleViceCitySwitchClick", "SettingsScreen$handleViceCitySwitchClick(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$viceCityOperationInProgress = mutableState;
        this.$viceCityEnabled = mutableState2;
        this.$onViceCityEnable = function1;
        this.$onViceCityInspectBeforeDisable = function12;
        this.$viceCityDialogSize = mutableState3;
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final void invoke2() {
        SettingsScreenKt.SettingsScreen$handleViceCitySwitchClick(this.$viceCityOperationInProgress, this.$viceCityEnabled, this.$onViceCityEnable, this.$onViceCityInspectBeforeDisable, this.$viceCityDialogSize);
    }
}

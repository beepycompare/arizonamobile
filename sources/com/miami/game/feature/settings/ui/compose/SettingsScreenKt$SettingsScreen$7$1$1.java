package com.miami.game.feature.settings.ui.compose;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class SettingsScreenKt$SettingsScreen$7$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final Function1<Function1<? super Boolean, Unit>, Unit> $onViceCityDelete;
    final MutableState<Long> $viceCityDialogSize;
    final MutableState<Boolean> $viceCityEnabled;
    final MutableState<Boolean> $viceCityOperationInProgress;

    SettingsScreenKt$SettingsScreen$7$1$1(MutableState<Boolean> mutableState, Function1<? super Function1<? super Boolean, Unit>, Unit> function1, MutableState<Boolean> mutableState2, MutableState<Long> mutableState3) {
        super(0, Intrinsics.Kotlin.class, "handleViceCityDelete", "SettingsScreen$handleViceCityDelete(Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$viceCityOperationInProgress = mutableState;
        this.$onViceCityDelete = function1;
        this.$viceCityEnabled = mutableState2;
        this.$viceCityDialogSize = mutableState3;
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final void invoke2() {
        SettingsScreenKt.SettingsScreen$handleViceCityDelete(this.$viceCityOperationInProgress, this.$onViceCityDelete, this.$viceCityEnabled, this.$viceCityDialogSize);
    }
}

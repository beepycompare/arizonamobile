package com.miami.game.feature.settings.ui.compose;

import androidx.compose.runtime.MutableState;
import com.miami.game.core.settings.GameSeason;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class SettingsScreenKt$SettingsScreen$5$1$1$1$1$1$1 extends FunctionReferenceImpl implements Function1<GameSeason, Unit> {
    final Function2<String, Function1<? super Boolean, Unit>, Unit> $onSeasonSelect;
    final MutableState<GameSeason> $season;
    final MutableState<Boolean> $seasonChangeInProgress;

    SettingsScreenKt$SettingsScreen$5$1$1$1$1$1$1(MutableState<Boolean> mutableState, MutableState<GameSeason> mutableState2, Function2<? super String, ? super Function1<? super Boolean, Unit>, Unit> function2) {
        super(1, Intrinsics.Kotlin.class, "handleSeasonSelect", "SettingsScreen$handleSeasonSelect(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function2;Lcom/miami/game/core/settings/GameSeason;)V", 0);
        this.$seasonChangeInProgress = mutableState;
        this.$season = mutableState2;
        this.$onSeasonSelect = function2;
    }

    @Override
    public Unit invoke(GameSeason gameSeason) {
        invoke2(gameSeason);
        return Unit.INSTANCE;
    }

    public final void invoke2(GameSeason p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        SettingsScreenKt.SettingsScreen$handleSeasonSelect(this.$seasonChangeInProgress, this.$season, this.$onSeasonSelect, p0);
    }
}

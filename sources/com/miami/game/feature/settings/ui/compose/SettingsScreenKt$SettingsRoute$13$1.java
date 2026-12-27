package com.miami.game.feature.settings.ui.compose;

import android.content.SharedPreferences;
import androidx.compose.runtime.MutableState;
import com.miami.game.feature.settings.ui.SettingsComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class SettingsScreenKt$SettingsRoute$13$1 extends FunctionReferenceImpl implements Function3<SharedPreferences, MutableState<Integer>, Integer, Unit> {
    SettingsScreenKt$SettingsRoute$13$1(Object obj) {
        super(3, obj, SettingsComponent.class, "onKeyBoard", "onKeyBoard(Landroid/content/SharedPreferences;Landroidx/compose/runtime/MutableState;I)V", 0);
    }

    @Override
    public Unit invoke(SharedPreferences sharedPreferences, MutableState<Integer> mutableState, Integer num) {
        invoke(sharedPreferences, mutableState, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(SharedPreferences p0, MutableState<Integer> p1, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((SettingsComponent) this.receiver).onKeyBoard(p0, p1, i);
    }
}

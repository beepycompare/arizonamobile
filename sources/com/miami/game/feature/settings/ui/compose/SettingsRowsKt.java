package com.miami.game.feature.settings.ui.compose;

import android.content.SharedPreferences;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.miami.game.core.settings.GameSeason;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ae\u0010\u0000\u001a\u00020\u00012$\u0010\u0002\u001a \u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\nH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u000b\u001ae\u0010\u0010\u001a\u00020\u00012$\u0010\u0002\u001a \u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\nH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u000b\u001ae\u0010\u0012\u001a\u00020\u00012$\u0010\u0002\u001a \u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\nH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u000b\u001aM\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u001a2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u001b\u001ae\u0010\u001c\u001a\u00020\u00012$\u0010\u0002\u001a \u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\nH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u000b¨\u0006\u001d"}, d2 = {"ChatFontSize", "", "onClick", "Lkotlin/Function3;", "Landroid/content/SharedPreferences;", "Landroidx/compose/runtime/MutableState;", "", "currentFont", "prefs", "modifier", "Landroidx/compose/ui/Modifier;", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/MutableState;Landroid/content/SharedPreferences;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "FontsCount", "currentPage", "KeyboardSwitch", "currentState", "SeasonSwitch", "selected", "Lcom/miami/game/core/settings/GameSeason;", "isBusy", "", "onSelect", "Lkotlin/Function1;", "(Lcom/miami/game/core/settings/GameSeason;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "StreamerSwitch", "settings"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class SettingsRowsKt {
    static final Unit ChatFontSize$lambda$1(Function3 function3, MutableState mutableState, SharedPreferences sharedPreferences, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ChatFontSize(function3, mutableState, sharedPreferences, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit FontsCount$lambda$1(Function3 function3, MutableState mutableState, SharedPreferences sharedPreferences, Modifier modifier, int i, int i2, Composer composer, int i3) {
        FontsCount(function3, mutableState, sharedPreferences, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit KeyboardSwitch$lambda$1(Function3 function3, MutableState mutableState, SharedPreferences sharedPreferences, Modifier modifier, int i, int i2, Composer composer, int i3) {
        KeyboardSwitch(function3, mutableState, sharedPreferences, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit SeasonSwitch$lambda$1(GameSeason gameSeason, boolean z, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        SeasonSwitch(gameSeason, z, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit StreamerSwitch$lambda$1(Function3 function3, MutableState mutableState, SharedPreferences sharedPreferences, Modifier modifier, int i, int i2, Composer composer, int i3) {
        StreamerSwitch(function3, mutableState, sharedPreferences, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ChatFontSize(final kotlin.jvm.functions.Function3<? super android.content.SharedPreferences, ? super androidx.compose.runtime.MutableState<java.lang.Integer>, ? super java.lang.Integer, kotlin.Unit> r22, final androidx.compose.runtime.MutableState<java.lang.Integer> r23, final android.content.SharedPreferences r24, androidx.compose.ui.Modifier r25, androidx.compose.runtime.Composer r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 1061
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.feature.settings.ui.compose.SettingsRowsKt.ChatFontSize(kotlin.jvm.functions.Function3, androidx.compose.runtime.MutableState, android.content.SharedPreferences, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final Unit ChatFontSize$lambda$0$1$0$0(Function3 function3, SharedPreferences sharedPreferences, MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function3.invoke(sharedPreferences, mutableState, 0);
        return Unit.INSTANCE;
    }

    public static final Unit ChatFontSize$lambda$0$1$1$0(Function3 function3, SharedPreferences sharedPreferences, MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function3.invoke(sharedPreferences, mutableState, 1);
        return Unit.INSTANCE;
    }

    public static final Unit ChatFontSize$lambda$0$1$2$0(Function3 function3, SharedPreferences sharedPreferences, MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function3.invoke(sharedPreferences, mutableState, 2);
        return Unit.INSTANCE;
    }

    public static final Unit ChatFontSize$lambda$0$1$3$0(Function3 function3, SharedPreferences sharedPreferences, MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function3.invoke(sharedPreferences, mutableState, 3);
        return Unit.INSTANCE;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FontsCount(final kotlin.jvm.functions.Function3<? super android.content.SharedPreferences, ? super androidx.compose.runtime.MutableState<java.lang.Integer>, ? super java.lang.Integer, kotlin.Unit> r22, final androidx.compose.runtime.MutableState<java.lang.Integer> r23, final android.content.SharedPreferences r24, androidx.compose.ui.Modifier r25, androidx.compose.runtime.Composer r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 1061
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.feature.settings.ui.compose.SettingsRowsKt.FontsCount(kotlin.jvm.functions.Function3, androidx.compose.runtime.MutableState, android.content.SharedPreferences, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final Unit FontsCount$lambda$0$1$0$0(Function3 function3, SharedPreferences sharedPreferences, MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function3.invoke(sharedPreferences, mutableState, 0);
        return Unit.INSTANCE;
    }

    public static final Unit FontsCount$lambda$0$1$1$0(Function3 function3, SharedPreferences sharedPreferences, MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function3.invoke(sharedPreferences, mutableState, 1);
        return Unit.INSTANCE;
    }

    public static final Unit FontsCount$lambda$0$1$2$0(Function3 function3, SharedPreferences sharedPreferences, MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function3.invoke(sharedPreferences, mutableState, 2);
        return Unit.INSTANCE;
    }

    public static final Unit FontsCount$lambda$0$1$3$0(Function3 function3, SharedPreferences sharedPreferences, MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function3.invoke(sharedPreferences, mutableState, 3);
        return Unit.INSTANCE;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void KeyboardSwitch(final kotlin.jvm.functions.Function3<? super android.content.SharedPreferences, ? super androidx.compose.runtime.MutableState<java.lang.Integer>, ? super java.lang.Integer, kotlin.Unit> r21, final androidx.compose.runtime.MutableState<java.lang.Integer> r22, final android.content.SharedPreferences r23, androidx.compose.ui.Modifier r24, androidx.compose.runtime.Composer r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 936
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.feature.settings.ui.compose.SettingsRowsKt.KeyboardSwitch(kotlin.jvm.functions.Function3, androidx.compose.runtime.MutableState, android.content.SharedPreferences, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final Unit KeyboardSwitch$lambda$0$1$0$0(Function3 function3, SharedPreferences sharedPreferences, MutableState mutableState) {
        function3.invoke(sharedPreferences, mutableState, 0);
        return Unit.INSTANCE;
    }

    public static final Unit KeyboardSwitch$lambda$0$1$1$0(Function3 function3, SharedPreferences sharedPreferences, MutableState mutableState) {
        function3.invoke(sharedPreferences, mutableState, 1);
        return Unit.INSTANCE;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SeasonSwitch(final com.miami.game.core.settings.GameSeason r21, final boolean r22, final kotlin.jvm.functions.Function1<? super com.miami.game.core.settings.GameSeason, kotlin.Unit> r23, androidx.compose.ui.Modifier r24, androidx.compose.runtime.Composer r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 928
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.feature.settings.ui.compose.SettingsRowsKt.SeasonSwitch(com.miami.game.core.settings.GameSeason, boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final Unit SeasonSwitch$lambda$0$1$0$0(boolean z, Function1 function1) {
        if (!z) {
            function1.invoke(GameSeason.SUMMER);
        }
        return Unit.INSTANCE;
    }

    public static final Unit SeasonSwitch$lambda$0$1$1$0(boolean z, Function1 function1) {
        if (!z) {
            function1.invoke(GameSeason.WINTER);
        }
        return Unit.INSTANCE;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void StreamerSwitch(final kotlin.jvm.functions.Function3<? super android.content.SharedPreferences, ? super androidx.compose.runtime.MutableState<java.lang.Integer>, ? super java.lang.Integer, kotlin.Unit> r21, final androidx.compose.runtime.MutableState<java.lang.Integer> r22, final android.content.SharedPreferences r23, androidx.compose.ui.Modifier r24, androidx.compose.runtime.Composer r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 936
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.feature.settings.ui.compose.SettingsRowsKt.StreamerSwitch(kotlin.jvm.functions.Function3, androidx.compose.runtime.MutableState, android.content.SharedPreferences, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final Unit StreamerSwitch$lambda$0$1$0$0(Function3 function3, SharedPreferences sharedPreferences, MutableState mutableState) {
        function3.invoke(sharedPreferences, mutableState, 0);
        return Unit.INSTANCE;
    }

    public static final Unit StreamerSwitch$lambda$0$1$1$0(Function3 function3, SharedPreferences sharedPreferences, MutableState mutableState) {
        function3.invoke(sharedPreferences, mutableState, 1);
        return Unit.INSTANCE;
    }
}

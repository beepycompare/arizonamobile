package com.miami.game.feature.settings.ui.compose;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.format.Formatter;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.profileinstaller.ProfileVerifier;
import com.miami.game.core.design.system.component.background.Main_backgroundKt;
import com.miami.game.core.design.system.component.button.DialogButtonKt;
import com.miami.game.core.design.system.component.dialog_frame.DialogDescriptionTextKt;
import com.miami.game.core.design.system.component.dialog_frame.DialogFrameKt;
import com.miami.game.core.design.system.component.other.ScrollBarKt;
import com.miami.game.core.settings.ChatFontSizePreferencesKt;
import com.miami.game.core.settings.GameSeason;
import com.miami.game.core.settings.GameSeasonSettings;
import com.miami.game.core.settings.SettingsMenuDefaults;
import com.miami.game.feature.settings.ui.SettingsComponent;
import com.miami.game.feature.settings.ui.model.SettingsUiState;
import com.miami.game.ui.classic.settings.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\f\u001aû\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\u0004\u0012\u00020\u00010\n2-\u0010\u000b\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\n2/\u0010\u0010\u001a+\u0012!\u0012\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00010\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00010\n2-\u0010\u0013\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\n2-\u0010\u0014\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\n2B\u0010\u0015\u001a>\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0018\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\u0016H\u0007b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d¢\u0006\u0002\u0010\u0019\u001aÍ\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052$\u0010\"\u001a \u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010#2$\u0010'\u001a \u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010#2\u001e\u0010(\u001a\u001a\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0%\u0012\u0004\u0012\u00020\u00010\u00162<\u0010)\u001a8\u0012\u0013\u0012\u00110$¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(*\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\f0%¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u00010\u00162-\u0010\u000b\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\n2/\u0010\u0010\u001a+\u0012!\u0012\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00010\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00010\n2-\u0010\u0013\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\n2-\u0010\u0014\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\n2B\u0010\u0015\u001a>\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0018\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\u00162\u001e\u0010,\u001a\u001a\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0%\u0012\u0004\u0012\u00020\u00010\u00162\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052$\u00102\u001a \u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010#2$\u00103\u001a \u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010#2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\n2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\nH\u0001b\f\b?\u0012\b\b@\u0012\u0004\b\u0003\u0010\u0004b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d¢\u0006\u0002\u0010>\u001aK\u0010A\u001a\u00020\u00012\u0006\u0010B\u001a\u00020\u00112\u0006\u0010C\u001a\u00020\f2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d¢\u0006\u0002\u0010F\u001a'\u0010G\u001a\u00020\u00012\u0006\u0010H\u001a\u00020&H\u0001b\u0002\b\u001ab\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d¢\u0006\u0002\u0010I\"\u000e\u0010J\u001a\u00020\u0017X\u0082T¢\u0006\u0002\n\u0000¨\u0006K²\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u0084\u0002"}, d2 = {"SettingsRoute", "", "component", "Lcom/miami/game/feature/settings/ui/SettingsComponent;", "onBackClick", "Lkotlin/Function0;", "onRepairGameSuccess", "onRepairGameError", "onNavigateDownload", "onRepairGameDialog", "Lkotlin/Function1;", "onViceCityEnable", "", "Lkotlin/ParameterName;", "name", "onComplete", "onViceCityInspectBeforeDisable", "", "onResult", "onViceCityKeep", "onViceCityDelete", "onSeasonSelect", "Lkotlin/Function2;", "", "seasonTag", "(Lcom/miami/game/feature/settings/ui/SettingsComponent;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SettingsScreen", "uiState", "Lcom/miami/game/feature/settings/ui/model/SettingsUiState;", "onRepairGame", "onFontSize", "Lkotlin/Function3;", "Landroid/content/SharedPreferences;", "Landroidx/compose/runtime/MutableState;", "", "onPageSize", "onFullScreen", "onShowFPS", "prefs", "value", "onShowChatTime", "onBugsReport", "onShareLogs", "onLongShareLogs", "onPrivacyPolicy", "onTech", "onKeyboard", "onStreamer", "onNotification", "onDebugAutoConnectTestServer", "onDebugAutoRunTestScript", "onImportGameTestScript", "onUseBundledGameTestScript", "onSelectImportedGameTestScript", "onUpdateGameTestScreenshotPullPath", "onDebugScreenshotButton", "onDebugLogShareButton", "onUpdateGameTestScreenshotDeviceDir", "(Lcom/miami/game/feature/settings/ui/model/SettingsUiState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "Landroidx/annotation/VisibleForTesting;", "otherwise", "ViceCityDisableDialog", "sizeBytes", "isProcessing", "onDelete", "onDismiss", "(JZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "BackgroundImage", "backGroundId", "(ILandroidx/compose/runtime/Composer;I)V", "DEFAULT_DEBUG_TEST_SCRIPT_NAME", "settings"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class SettingsScreenKt {
    private static final String DEFAULT_DEBUG_TEST_SCRIPT_NAME = "default_game_test_script.json";

    static final Unit BackgroundImage$lambda$0(int i, int i2, Composer composer, int i3) {
        BackgroundImage(i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    static final Unit SettingsRoute$lambda$28(SettingsComponent settingsComponent, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function2 function2, int i, int i2, Composer composer, int i3) {
        SettingsRoute(settingsComponent, function0, function02, function03, function04, function1, function12, function13, function14, function15, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$27(SettingsUiState settingsUiState, Function0 function0, Function0 function02, Function3 function3, Function3 function32, Function2 function2, Function2 function22, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function2 function23, Function2 function24, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, Function3 function33, Function3 function34, Function0 function08, Function0 function09, Function0 function010, Function0 function011, Function0 function012, Function1 function15, Function1 function16, Function0 function013, Function0 function014, Function1 function17, int i, int i2, int i3, Composer composer, int i4) {
        SettingsScreen(settingsUiState, function0, function02, function3, function32, function2, function22, function1, function12, function13, function14, function23, function24, function03, function04, function05, function06, function07, function33, function34, function08, function09, function010, function011, function012, function15, function16, function013, function014, function17, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), RecomposeScopeImplKt.updateChangedFlags(i3));
        return Unit.INSTANCE;
    }

    static final Unit ViceCityDisableDialog$lambda$1(long j, boolean z, Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        ViceCityDisableDialog(j, z, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SettingsRoute(final com.miami.game.feature.settings.ui.SettingsComponent r43, final kotlin.jvm.functions.Function0<kotlin.Unit> r44, final kotlin.jvm.functions.Function0<kotlin.Unit> r45, final kotlin.jvm.functions.Function0<kotlin.Unit> r46, final kotlin.jvm.functions.Function0<kotlin.Unit> r47, final kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> r48, final kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, kotlin.Unit> r49, final kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit>, kotlin.Unit> r50, final kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, kotlin.Unit> r51, final kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, kotlin.Unit> r52, final kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, kotlin.Unit> r53, androidx.compose.runtime.Composer r54, final int r55, final int r56) {
        /*
            Method dump skipped, instructions count: 2171
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.feature.settings.ui.compose.SettingsScreenKt.SettingsRoute(com.miami.game.feature.settings.ui.SettingsComponent, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final Unit SettingsRoute$lambda$1$0(SettingsComponent settingsComponent, Uri uri) {
        if (uri != null) {
            settingsComponent.onImportGameTestScript(uri);
        }
        return Unit.INSTANCE;
    }

    public static final Unit SettingsRoute$lambda$25$0(ManagedActivityResultLauncher managedActivityResultLauncher) {
        managedActivityResultLauncher.launch(new String[]{"application/json", "text/*"});
        return Unit.INSTANCE;
    }

    public static final void SettingsScreen(final SettingsUiState uiState, final Function0<Unit> onRepairGame, final Function0<Unit> onBackClick, final Function3<? super SharedPreferences, ? super MutableState<Integer>, ? super Integer, Unit> onFontSize, final Function3<? super SharedPreferences, ? super MutableState<Integer>, ? super Integer, Unit> onPageSize, final Function2<? super SharedPreferences, ? super MutableState<Boolean>, Unit> onFullScreen, final Function2<? super SharedPreferences, ? super MutableState<Boolean>, Unit> onShowFPS, final Function1<? super Function1<? super Boolean, Unit>, Unit> onViceCityEnable, final Function1<? super Function1<? super Long, Unit>, Unit> onViceCityInspectBeforeDisable, final Function1<? super Function1<? super Boolean, Unit>, Unit> onViceCityKeep, Function1<? super Function1<? super Boolean, Unit>, Unit> onViceCityDelete, final Function2<? super String, ? super Function1<? super Boolean, Unit>, Unit> onSeasonSelect, final Function2<? super SharedPreferences, ? super MutableState<Boolean>, Unit> onShowChatTime, final Function0<Unit> onBugsReport, final Function0<Unit> onShareLogs, final Function0<Unit> onLongShareLogs, final Function0<Unit> onPrivacyPolicy, final Function0<Unit> onTech, final Function3<? super SharedPreferences, ? super MutableState<Integer>, ? super Integer, Unit> onKeyboard, final Function3<? super SharedPreferences, ? super MutableState<Integer>, ? super Integer, Unit> onStreamer, final Function0<Unit> onNotification, final Function0<Unit> onDebugAutoConnectTestServer, final Function0<Unit> onDebugAutoRunTestScript, final Function0<Unit> onImportGameTestScript, final Function0<Unit> onUseBundledGameTestScript, final Function1<? super String, Unit> onSelectImportedGameTestScript, final Function1<? super String, Unit> onUpdateGameTestScreenshotPullPath, final Function0<Unit> onDebugScreenshotButton, final Function0<Unit> onDebugLogShareButton, final Function1<? super String, Unit> onUpdateGameTestScreenshotDeviceDir, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        Composer composer2;
        Function1<? super Function1<? super Boolean, Unit>, Unit> function1;
        final SharedPreferences sharedPreferences;
        MutableState mutableState;
        String str;
        Function0 function0;
        MutableState mutableStateOf$default;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(onRepairGame, "onRepairGame");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        Intrinsics.checkNotNullParameter(onFontSize, "onFontSize");
        Intrinsics.checkNotNullParameter(onPageSize, "onPageSize");
        Intrinsics.checkNotNullParameter(onFullScreen, "onFullScreen");
        Intrinsics.checkNotNullParameter(onShowFPS, "onShowFPS");
        Intrinsics.checkNotNullParameter(onViceCityEnable, "onViceCityEnable");
        Intrinsics.checkNotNullParameter(onViceCityInspectBeforeDisable, "onViceCityInspectBeforeDisable");
        Intrinsics.checkNotNullParameter(onViceCityKeep, "onViceCityKeep");
        Intrinsics.checkNotNullParameter(onViceCityDelete, "onViceCityDelete");
        Intrinsics.checkNotNullParameter(onSeasonSelect, "onSeasonSelect");
        Intrinsics.checkNotNullParameter(onShowChatTime, "onShowChatTime");
        Intrinsics.checkNotNullParameter(onBugsReport, "onBugsReport");
        Intrinsics.checkNotNullParameter(onShareLogs, "onShareLogs");
        Intrinsics.checkNotNullParameter(onLongShareLogs, "onLongShareLogs");
        Intrinsics.checkNotNullParameter(onPrivacyPolicy, "onPrivacyPolicy");
        Intrinsics.checkNotNullParameter(onTech, "onTech");
        Intrinsics.checkNotNullParameter(onKeyboard, "onKeyboard");
        Intrinsics.checkNotNullParameter(onStreamer, "onStreamer");
        Intrinsics.checkNotNullParameter(onNotification, "onNotification");
        Intrinsics.checkNotNullParameter(onDebugAutoConnectTestServer, "onDebugAutoConnectTestServer");
        Intrinsics.checkNotNullParameter(onDebugAutoRunTestScript, "onDebugAutoRunTestScript");
        Intrinsics.checkNotNullParameter(onImportGameTestScript, "onImportGameTestScript");
        Intrinsics.checkNotNullParameter(onUseBundledGameTestScript, "onUseBundledGameTestScript");
        Intrinsics.checkNotNullParameter(onSelectImportedGameTestScript, "onSelectImportedGameTestScript");
        Intrinsics.checkNotNullParameter(onUpdateGameTestScreenshotPullPath, "onUpdateGameTestScreenshotPullPath");
        Intrinsics.checkNotNullParameter(onDebugScreenshotButton, "onDebugScreenshotButton");
        Intrinsics.checkNotNullParameter(onDebugLogShareButton, "onDebugLogShareButton");
        Intrinsics.checkNotNullParameter(onUpdateGameTestScreenshotDeviceDir, "onUpdateGameTestScreenshotDeviceDir");
        Composer startRestartGroup = composer.startRestartGroup(2145393780);
        ComposerKt.sourceInformation(startRestartGroup, "C(SettingsScreen)N(uiState,onRepairGame,onBackClick,onFontSize,onPageSize,onFullScreen,onShowFPS,onViceCityEnable,onViceCityInspectBeforeDisable,onViceCityKeep,onViceCityDelete,onSeasonSelect,onShowChatTime,onBugsReport,onShareLogs,onLongShareLogs,onPrivacyPolicy,onTech,onKeyboard,onStreamer,onNotification,onDebugAutoConnectTestServer,onDebugAutoRunTestScript,onImportGameTestScript,onUseBundledGameTestScript,onSelectImportedGameTestScript,onUpdateGameTestScreenshotPullPath,onDebugScreenshotButton,onDebugLogShareButton,onUpdateGameTestScreenshotDeviceDir)179@8214L7,180@8238L60,184@8326L137,188@8484L156,192@8661L136,196@8818L132,200@8975L140,204@9138L139,208@9297L131,212@9456L218,220@9692L67,221@9790L54,222@9878L34,223@9942L40,224@10021L34,225@10090L59,227@10179L588,227@10155L612,242@10829L111,242@10773L167,337@13612L282,516@22669L246,347@13914L8733,331@13445L9471:SettingsScreen.kt#1gr92h");
        if ((i & 6) == 0) {
            i4 = i | (startRestartGroup.changed(uiState) ? 4 : 2);
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= startRestartGroup.changedInstance(onRepairGame) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i4 |= startRestartGroup.changedInstance(onBackClick) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= startRestartGroup.changedInstance(onFontSize) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= startRestartGroup.changedInstance(onPageSize) ? 16384 : 8192;
        }
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i4 |= startRestartGroup.changedInstance(onFullScreen) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= startRestartGroup.changedInstance(onShowFPS) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= startRestartGroup.changedInstance(onViceCityEnable) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= startRestartGroup.changedInstance(onViceCityInspectBeforeDisable) ? 67108864 : GroupFlagsKt.HasAuxSlotFlag;
        }
        if ((i & 805306368) == 0) {
            i4 |= startRestartGroup.changedInstance(onViceCityKeep) ? 536870912 : 268435456;
        }
        int i7 = i4;
        if ((i2 & 6) == 0) {
            i5 = i2 | (startRestartGroup.changedInstance(onViceCityDelete) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= startRestartGroup.changedInstance(onSeasonSelect) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= startRestartGroup.changedInstance(onShowChatTime) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= startRestartGroup.changedInstance(onBugsReport) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= startRestartGroup.changedInstance(onShareLogs) ? 16384 : 8192;
        }
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i5 |= startRestartGroup.changedInstance(onLongShareLogs) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= startRestartGroup.changedInstance(onPrivacyPolicy) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= startRestartGroup.changedInstance(onTech) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= startRestartGroup.changedInstance(onKeyboard) ? 67108864 : GroupFlagsKt.HasAuxSlotFlag;
        }
        if ((i2 & 805306368) == 0) {
            i5 |= startRestartGroup.changedInstance(onStreamer) ? 536870912 : 268435456;
        }
        int i8 = i5;
        if ((i3 & 6) == 0) {
            i6 = i3 | (startRestartGroup.changedInstance(onNotification) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= startRestartGroup.changedInstance(onDebugAutoConnectTestServer) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= startRestartGroup.changedInstance(onDebugAutoRunTestScript) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i6 |= startRestartGroup.changedInstance(onImportGameTestScript) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i6 |= startRestartGroup.changedInstance(onUseBundledGameTestScript) ? 16384 : 8192;
        }
        if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i6 |= startRestartGroup.changedInstance(onSelectImportedGameTestScript) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i6 |= startRestartGroup.changedInstance(onUpdateGameTestScreenshotPullPath) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i6 |= startRestartGroup.changedInstance(onDebugScreenshotButton) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i6 |= startRestartGroup.changedInstance(onDebugLogShareButton) ? 67108864 : GroupFlagsKt.HasAuxSlotFlag;
        }
        if ((i3 & 805306368) == 0) {
            i6 |= startRestartGroup.changedInstance(onUpdateGameTestScreenshotDeviceDir) ? 536870912 : 268435456;
        }
        if (!startRestartGroup.shouldExecute(((i7 & 306783379) == 306783378 && (306783379 & i8) == 306783378 && (i6 & 306783379) == 306783378) ? false : true, i7 & 1)) {
            composer2 = startRestartGroup;
            function1 = onViceCityDelete;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2145393780, i7, i8, "com.miami.game.feature.settings.ui.compose.SettingsScreen (SettingsScreen.kt:178)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context = (Context) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 139171312, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = SettingsMenuDefaults.prefs(context);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            SharedPreferences sharedPreferences2 = (SharedPreferences) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 139174205, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.Companion.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(sharedPreferences2.getBoolean(SettingsMenuDefaults.KEY_FULL_SCREEN, true)), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            MutableState mutableState2 = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 139179280, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.Companion.getEmpty()) {
                sharedPreferences = sharedPreferences2;
                rememberedValue3 = SnapshotIntStateKt.mutableIntStateOf(ChatFontSizePreferencesKt.getChatFontSizeIndex$default(sharedPreferences2, SettingsMenuDefaults.KEY_CHAT_FONT_SIZE, 1, false, 4, null));
                startRestartGroup.updateRememberedValue(rememberedValue3);
            } else {
                sharedPreferences = sharedPreferences2;
            }
            final MutableIntState mutableIntState = (MutableIntState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 139184924, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.Companion.getEmpty()) {
                rememberedValue4 = SnapshotIntStateKt.mutableIntStateOf(sharedPreferences.getInt(SettingsMenuDefaults.KEY_CHAT_COUNTS, 2));
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            final MutableIntState mutableIntState2 = (MutableIntState) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 139189944, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (rememberedValue5 == Composer.Companion.getEmpty()) {
                rememberedValue5 = SnapshotIntStateKt.mutableIntStateOf(sharedPreferences.getInt(SettingsMenuDefaults.KEY_GAME_MODE, 0));
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            final MutableIntState mutableIntState3 = (MutableIntState) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 139194976, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (rememberedValue6 == Composer.Companion.getEmpty()) {
                rememberedValue6 = SnapshotIntStateKt.mutableIntStateOf(sharedPreferences.getInt(SettingsMenuDefaults.KEY_KEYBOARD_TYPE, 0));
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            final MutableIntState mutableIntState4 = (MutableIntState) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 139200191, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            if (rememberedValue7 == Composer.Companion.getEmpty()) {
                rememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(sharedPreferences.getBoolean(SettingsMenuDefaults.KEY_TIME_IN_CHAT, false)), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue7);
            }
            final MutableState mutableState3 = (MutableState) rememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 139205271, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue8 = startRestartGroup.rememberedValue();
            if (rememberedValue8 == Composer.Companion.getEmpty()) {
                rememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(sharedPreferences.getBoolean(SettingsMenuDefaults.KEY_SHOW_FPS, false)), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue8);
            }
            final MutableState mutableState4 = (MutableState) rememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 139210446, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue9 = startRestartGroup.rememberedValue();
            if (rememberedValue9 == Composer.Companion.getEmpty()) {
                rememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(sharedPreferences.getBoolean(SettingsMenuDefaults.KEY_VICE_CITY_ENABLED, false)), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue9);
            }
            final MutableState mutableState5 = (MutableState) rememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 139217847, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue10 = startRestartGroup.rememberedValue();
            if (rememberedValue10 == Composer.Companion.getEmpty()) {
                rememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(GameSeasonSettings.INSTANCE.activeSeason(sharedPreferences), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue10);
            }
            final MutableState mutableState6 = (MutableState) rememberedValue10;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 139220970, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue11 = startRestartGroup.rememberedValue();
            if (rememberedValue11 == Composer.Companion.getEmpty()) {
                rememberedValue11 = Boolean.valueOf(GameSeasonSettings.INSTANCE.isSwitchVisible(sharedPreferences));
                startRestartGroup.updateRememberedValue(rememberedValue11);
            }
            final boolean booleanValue = ((Boolean) rememberedValue11).booleanValue();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 139223766, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue12 = startRestartGroup.rememberedValue();
            if (rememberedValue12 == Composer.Companion.getEmpty()) {
                rememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue12);
            }
            final MutableState mutableState7 = (MutableState) rememberedValue12;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 139225820, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue13 = startRestartGroup.rememberedValue();
            if (rememberedValue13 == Composer.Companion.getEmpty()) {
                rememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue13);
            }
            final MutableState mutableState8 = (MutableState) rememberedValue13;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 139228342, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue14 = startRestartGroup.rememberedValue();
            if (rememberedValue14 == Composer.Companion.getEmpty()) {
                mutableState = mutableState2;
                rememberedValue14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue14);
            } else {
                mutableState = mutableState2;
            }
            final MutableState mutableState9 = (MutableState) rememberedValue14;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 139230575, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue15 = startRestartGroup.rememberedValue();
            if (rememberedValue15 == Composer.Companion.getEmpty()) {
                mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(mutableStateOf$default);
                rememberedValue15 = mutableStateOf$default;
            }
            final MutableState mutableState10 = (MutableState) rememberedValue15;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 139233952, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(sharedPreferences);
            Object rememberedValue16 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue16 == Composer.Companion.getEmpty()) {
                rememberedValue16 = new Function1() {
                    @Override
                    public final Object invoke(Object obj) {
                        DisposableEffectResult SettingsScreen$lambda$15$0;
                        SettingsScreen$lambda$15$0 = SettingsScreenKt.SettingsScreen$lambda$15$0(sharedPreferences, mutableState5, (DisposableEffectScope) obj);
                        return SettingsScreen$lambda$15$0;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue16);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.DisposableEffect(sharedPreferences, (Function1) rememberedValue16, startRestartGroup, 0);
            boolean z = mutableState8.getValue() != null;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 139254275, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue17 = startRestartGroup.rememberedValue();
            if (rememberedValue17 == Composer.Companion.getEmpty()) {
                rememberedValue17 = new Function0() {
                    @Override
                    public final Object invoke() {
                        Unit SettingsScreen$lambda$16$0;
                        SettingsScreen$lambda$16$0 = SettingsScreenKt.SettingsScreen$lambda$16$0(MutableState.this, mutableState8);
                        return SettingsScreen$lambda$16$0;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue17);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SharedPreferences sharedPreferences3 = sharedPreferences;
            BackHandlerKt.BackHandler(z, (Function0) rememberedValue17, startRestartGroup, 48, 0);
            final MutableState mutableState11 = mutableState;
            ScaffoldKt.m2850ScaffoldTvnljyQ(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(153373240, true, new Function2() {
                @Override
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.SettingsScreen$lambda$22(SettingsUiState.this, onRepairGame, onBackClick, onBugsReport, onTech, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1107434887, true, new Function2() {
                @Override
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.SettingsScreen$lambda$23(Function0.this, onShareLogs, onPrivacyPolicy, onLongShareLogs, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), null, null, 0, Color.Companion.m5383getTransparent0d7_KjU(), 0L, null, ComposableLambdaKt.rememberComposableLambda(-439842365, true, new Function3() {
                @Override
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.SettingsScreen$lambda$24(SettingsUiState.this, onImportGameTestScript, onUseBundledGameTestScript, onSelectImportedGameTestScript, onUpdateGameTestScreenshotPullPath, onDebugScreenshotButton, onDebugLogShareButton, onUpdateGameTestScreenshotDeviceDir, onFontSize, mutableIntState, sharedPreferences3, onPageSize, mutableIntState2, onStreamer, mutableIntState3, onKeyboard, mutableIntState4, booleanValue, mutableState6, mutableState7, onSeasonSelect, mutableState11, onFullScreen, mutableState3, onShowChatTime, onNotification, mutableState4, onShowFPS, mutableState10, mutableState5, onViceCityEnable, onViceCityInspectBeforeDisable, mutableState9, mutableState8, onDebugAutoConnectTestServer, onDebugAutoRunTestScript, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 806879670, 440);
            composer2 = startRestartGroup;
            final ModsInstructionsActions modsInstructionsActions = (ModsInstructionsActions) mutableState10.getValue();
            if (modsInstructionsActions != null) {
                composer2.startReplaceGroup(33954763);
                ComposerKt.sourceInformation(composer2, "*528@23069L106,538@23411L40,526@22978L484");
                boolean isArizona = uiState.isArizona();
                final Function0<Unit> onDebugMode = modsInstructionsActions.getOnDebugMode();
                if (onDebugMode != null) {
                    composer2.startReplaceGroup(-1901362709);
                    ComposerKt.sourceInformation(composer2, "*533@23261L110");
                    str = "CC(remember):SettingsScreen.kt#9igjgp";
                    ComposerKt.sourceInformationMarkerStart(composer2, 900606205, str);
                    boolean changed = composer2.changed(onDebugMode);
                    Object rememberedValue18 = composer2.rememberedValue();
                    if (changed || rememberedValue18 == Composer.Companion.getEmpty()) {
                        rememberedValue18 = new Function0() {
                            @Override
                            public final Object invoke() {
                                Unit SettingsScreen$lambda$25$0$0$0;
                                SettingsScreen$lambda$25$0$0$0 = SettingsScreenKt.SettingsScreen$lambda$25$0$0$0(MutableState.this, onDebugMode);
                                return SettingsScreen$lambda$25$0$0$0;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue18);
                    }
                    function0 = rememberedValue18;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-1901362710);
                    composer2.endReplaceGroup();
                    str = "CC(remember):SettingsScreen.kt#9igjgp";
                    function0 = null;
                }
                ComposerKt.sourceInformationMarkerStart(composer2, -61339296, str);
                boolean changedInstance2 = composer2.changedInstance(modsInstructionsActions);
                Object rememberedValue19 = composer2.rememberedValue();
                if (changedInstance2 || rememberedValue19 == Composer.Companion.getEmpty()) {
                    rememberedValue19 = new Function0() {
                        @Override
                        public final Object invoke() {
                            Unit SettingsScreen$lambda$25$1$0;
                            SettingsScreen$lambda$25$1$0 = SettingsScreenKt.SettingsScreen$lambda$25$1$0(MutableState.this, modsInstructionsActions);
                            return SettingsScreen$lambda$25$1$0;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue19);
                }
                Function0 function02 = (Function0) rememberedValue19;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, -61328418, str);
                Object rememberedValue20 = composer2.rememberedValue();
                if (rememberedValue20 == Composer.Companion.getEmpty()) {
                    rememberedValue20 = new Function0() {
                        @Override
                        public final Object invoke() {
                            Unit SettingsScreen$lambda$25$2$0;
                            SettingsScreen$lambda$25$2$0 = SettingsScreenKt.SettingsScreen$lambda$25$2$0(MutableState.this);
                            return SettingsScreen$lambda$25$2$0;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue20);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ModsInstructionsDialogKt.ModsInstructionsDialog(isArizona, function02, (Function0) rememberedValue20, function0, composer2, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
                composer2 = composer2;
                Unit unit = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            } else {
                composer2.startReplaceGroup(33954762);
                composer2.endReplaceGroup();
                str = "CC(remember):SettingsScreen.kt#9igjgp";
            }
            Long l = (Long) mutableState8.getValue();
            if (l != null) {
                composer2.startReplaceGroup(34492830);
                ComposerKt.sourceInformation(composer2, "*546@23660L22,547@23708L143,543@23522L340");
                long longValue = l.longValue();
                boolean booleanValue2 = ((Boolean) mutableState9.getValue()).booleanValue();
                ComposerKt.sourceInformationMarkerStart(composer2, 1564488622, str);
                boolean z2 = (i8 & 14) == 4;
                SettingsScreenKt$SettingsScreen$7$1$1 rememberedValue21 = composer2.rememberedValue();
                if (z2 || rememberedValue21 == Composer.Companion.getEmpty()) {
                    function1 = onViceCityDelete;
                    rememberedValue21 = new SettingsScreenKt$SettingsScreen$7$1$1(mutableState9, function1, mutableState5, mutableState8);
                    composer2.updateRememberedValue(rememberedValue21);
                } else {
                    function1 = onViceCityDelete;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Function0 function03 = (Function0) ((KFunction) rememberedValue21);
                ComposerKt.sourceInformationMarkerStart(composer2, 1564490279, str);
                Object rememberedValue22 = composer2.rememberedValue();
                if (rememberedValue22 == Composer.Companion.getEmpty()) {
                    rememberedValue22 = new Function0() {
                        @Override
                        public final Object invoke() {
                            Unit SettingsScreen$lambda$26$1$0;
                            SettingsScreen$lambda$26$1$0 = SettingsScreenKt.SettingsScreen$lambda$26$1$0(MutableState.this, mutableState8);
                            return SettingsScreen$lambda$26$1$0;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue22);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Composer composer3 = composer2;
                ViceCityDisableDialog(longValue, booleanValue2, function03, (Function0) rememberedValue22, composer3, 3072);
                composer2 = composer3;
                Unit unit3 = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            } else {
                composer2.startReplaceGroup(34492829);
                composer2.endReplaceGroup();
                function1 = onViceCityDelete;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            final Function1<? super Function1<? super Boolean, Unit>, Unit> function12 = function1;
            endRestartGroup.updateScope(new Function2() {
                @Override
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.SettingsScreen$lambda$27(SettingsUiState.this, onRepairGame, onBackClick, onFontSize, onPageSize, onFullScreen, onShowFPS, onViceCityEnable, onViceCityInspectBeforeDisable, onViceCityKeep, function12, onSeasonSelect, onShowChatTime, onBugsReport, onShareLogs, onLongShareLogs, onPrivacyPolicy, onTech, onKeyboard, onStreamer, onNotification, onDebugAutoConnectTestServer, onDebugAutoRunTestScript, onImportGameTestScript, onUseBundledGameTestScript, onSelectImportedGameTestScript, onUpdateGameTestScreenshotPullPath, onDebugScreenshotButton, onDebugLogShareButton, onUpdateGameTestScreenshotDeviceDir, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final DisposableEffectResult SettingsScreen$lambda$15$0(final SharedPreferences sharedPreferences, final MutableState mutableState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() {
            @Override
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences2, String str) {
                SettingsScreenKt.SettingsScreen$lambda$15$0$0(MutableState.this, sharedPreferences2, str);
            }
        };
        sharedPreferences.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        return new DisposableEffectResult() {
            @Override
            public void dispose() {
                sharedPreferences.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            }
        };
    }

    public static final void SettingsScreen$lambda$15$0$0(MutableState mutableState, SharedPreferences sharedPreferences, String str) {
        if (str != null && str.hashCode() == -896581183 && str.equals(SettingsMenuDefaults.KEY_VICE_CITY_ENABLED)) {
            mutableState.setValue(Boolean.valueOf(sharedPreferences.getBoolean(SettingsMenuDefaults.KEY_VICE_CITY_ENABLED, false)));
        }
    }

    public static final Unit SettingsScreen$lambda$16$0(MutableState mutableState, MutableState mutableState2) {
        if (!((Boolean) mutableState.getValue()).booleanValue()) {
            mutableState2.setValue(null);
        }
        return Unit.INSTANCE;
    }

    public static final void SettingsScreen$handleViceCitySwitchClick(final MutableState<Boolean> mutableState, final MutableState<Boolean> mutableState2, Function1<? super Function1<? super Boolean, Unit>, Unit> function1, Function1<? super Function1<? super Long, Unit>, Unit> function12, final MutableState<Long> mutableState3) {
        if (mutableState.getValue().booleanValue()) {
            return;
        }
        if (!mutableState2.getValue().booleanValue()) {
            mutableState.setValue(true);
            function1.invoke(new Function1() {
                @Override
                public final Object invoke(Object obj) {
                    return SettingsScreenKt.SettingsScreen$handleViceCitySwitchClick$lambda$17(MutableState.this, mutableState2, ((Boolean) obj).booleanValue());
                }
            });
            return;
        }
        mutableState.setValue(true);
        function12.invoke(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return SettingsScreenKt.SettingsScreen$handleViceCitySwitchClick$lambda$18(MutableState.this, mutableState2, mutableState3, (Long) obj);
            }
        });
    }

    static final Unit SettingsScreen$handleViceCitySwitchClick$lambda$17(MutableState mutableState, MutableState mutableState2, boolean z) {
        mutableState.setValue(false);
        if (z) {
            mutableState2.setValue(true);
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$handleViceCitySwitchClick$lambda$18(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, Long l) {
        if (l == null) {
            mutableState.setValue(false);
        } else if (l.longValue() == 0) {
            mutableState.setValue(false);
            mutableState2.setValue(false);
        } else if (l.longValue() > 0) {
            mutableState.setValue(false);
            mutableState3.setValue(l);
        } else {
            mutableState.setValue(false);
        }
        return Unit.INSTANCE;
    }

    public static final void SettingsScreen$handleSeasonSelect(final MutableState<Boolean> mutableState, final MutableState<GameSeason> mutableState2, Function2<? super String, ? super Function1<? super Boolean, Unit>, Unit> function2, final GameSeason gameSeason) {
        if (mutableState.getValue().booleanValue() || gameSeason == mutableState2.getValue()) {
            return;
        }
        mutableState.setValue(true);
        function2.invoke(gameSeason.getTag(), new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return SettingsScreenKt.SettingsScreen$handleSeasonSelect$lambda$19(MutableState.this, mutableState2, gameSeason, ((Boolean) obj).booleanValue());
            }
        });
    }

    static final Unit SettingsScreen$handleSeasonSelect$lambda$19(MutableState mutableState, MutableState mutableState2, GameSeason gameSeason, boolean z) {
        mutableState.setValue(false);
        if (z) {
            mutableState2.setValue(gameSeason);
        }
        return Unit.INSTANCE;
    }

    private static final void SettingsScreen$handleViceCityKeep(final MutableState<Boolean> mutableState, Function1<? super Function1<? super Boolean, Unit>, Unit> function1, final MutableState<Boolean> mutableState2, final MutableState<Long> mutableState3) {
        if (mutableState.getValue().booleanValue()) {
            return;
        }
        mutableState.setValue(true);
        function1.invoke(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return SettingsScreenKt.SettingsScreen$handleViceCityKeep$lambda$20(MutableState.this, mutableState2, mutableState3, ((Boolean) obj).booleanValue());
            }
        });
    }

    static final Unit SettingsScreen$handleViceCityKeep$lambda$20(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, boolean z) {
        mutableState.setValue(false);
        if (z) {
            mutableState2.setValue(false);
        }
        mutableState3.setValue(null);
        return Unit.INSTANCE;
    }

    public static final void SettingsScreen$handleViceCityDelete(final MutableState<Boolean> mutableState, Function1<? super Function1<? super Boolean, Unit>, Unit> function1, final MutableState<Boolean> mutableState2, final MutableState<Long> mutableState3) {
        if (mutableState.getValue().booleanValue()) {
            return;
        }
        mutableState.setValue(true);
        function1.invoke(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return SettingsScreenKt.SettingsScreen$handleViceCityDelete$lambda$21(MutableState.this, mutableState2, mutableState3, ((Boolean) obj).booleanValue());
            }
        });
    }

    static final Unit SettingsScreen$handleViceCityDelete$lambda$21(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, boolean z) {
        mutableState.setValue(false);
        if (z) {
            mutableState2.setValue(false);
        }
        mutableState3.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$22(SettingsUiState settingsUiState, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C338@13626L258:SettingsScreen.kt#1gr92h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(153373240, i, -1, "com.miami.game.feature.settings.ui.compose.SettingsScreen.<anonymous> (SettingsScreen.kt:338)");
            }
            SettingsTopBarKt.SettingsTopBar(settingsUiState, Modifier.Companion, function0, function02, function03, function04, composer, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$24(final SettingsUiState settingsUiState, Function0 function0, Function0 function02, Function1 function1, Function1 function12, Function0 function03, Function0 function04, Function1 function13, Function3 function3, MutableIntState mutableIntState, final SharedPreferences sharedPreferences, Function3 function32, MutableIntState mutableIntState2, Function3 function33, MutableIntState mutableIntState3, Function3 function34, MutableIntState mutableIntState4, boolean z, MutableState mutableState, MutableState mutableState2, Function2 function2, final MutableState mutableState3, final Function2 function22, final MutableState mutableState4, final Function2 function23, Function0 function05, final MutableState mutableState5, final Function2 function24, final MutableState mutableState6, final MutableState mutableState7, final Function1 function14, final Function1 function15, final MutableState mutableState8, final MutableState mutableState9, Function0 function06, Function0 function07, PaddingValues padding, Composer composer, int i) {
        String debugImportedTestScriptName;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)349@13940L189,357@14143L8494:SettingsScreen.kt#1gr92h");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-439842365, i, -1, "com.miami.game.feature.settings.ui.compose.SettingsScreen.<anonymous> (SettingsScreen.kt:349)");
            }
            Main_backgroundKt.BackgroundImage(settingsUiState.getBackGroundId(), true, settingsUiState.getImageBitmap(), settingsUiState.getFile(), settingsUiState.getVersion(), composer, 48);
            Modifier m288backgroundbw27NRU$default = BackgroundKt.m288backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), ColorKt.Color(1711276032), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getSpaceBetween(), Alignment.Companion.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m288backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m4467constructorimpl = Updater.m4467constructorimpl(composer);
            Updater.m4475setimpl(m4467constructorimpl, columnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.m4475setimpl(m4467constructorimpl, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.m4475setimpl(m4467constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.m4473reconcileimpl(m4467constructorimpl, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.m4475setimpl(m4467constructorimpl, materializeModifier, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -560023728, "C365@14443L21,366@14481L8142:SettingsScreen.kt#1gr92h");
            ScrollState rememberScrollState = ScrollKt.rememberScrollState(0, composer, 0, 1);
            Modifier clipToBounds = ClipKt.clipToBounds(PaddingKt.m1053paddingqDBjuR0(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), Dp.m8160constructorimpl(80.0f), Dp.m8160constructorimpl(68.0f), Dp.m8160constructorimpl(8.0f), Dp.m8160constructorimpl(68.0f)));
            Alignment center = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, clipToBounds);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer m4467constructorimpl2 = Updater.m4467constructorimpl(composer);
            Updater.m4475setimpl(m4467constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.m4475setimpl(m4467constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.m4475setimpl(m4467constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.m4473reconcileimpl(m4467constructorimpl2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.m4475setimpl(m4467constructorimpl2, materializeModifier2, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 876501408, "C381@15054L36,378@14929L7676:SettingsScreen.kt#1gr92h");
            Modifier verticalScroll$default = ScrollKt.verticalScroll$default(ScrollBarKt.fadingTopBottomEdgesSimplified$default(ScrollBarKt.m9847verticalColumnScrollbarosbwsH8(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), rememberScrollState, 0.0f, false, 0.0f, 0.0f, composer, 6, 30), rememberScrollState, 0.0f, 0.0f, 6, null), rememberScrollState, false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.m742spacedBy0680j_4(Dp.m8160constructorimpl(8.0f)), Alignment.Companion.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, verticalScroll$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer m4467constructorimpl3 = Updater.m4467constructorimpl(composer);
            Updater.m4475setimpl(m4467constructorimpl3, columnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.m4475setimpl(m4467constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.m4475setimpl(m4467constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.m4473reconcileimpl(m4467constructorimpl3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.m4475setimpl(m4467constructorimpl3, materializeModifier3, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1453964300, "C387@15345L40,388@15410L1451,420@16886L2834,511@22542L41:SettingsScreen.kt#1gr92h");
            SpacerKt.Spacer(SizeKt.m1103height3ABfNKs(Modifier.Companion, Dp.m8160constructorimpl(8.0f)), composer, 6);
            Modifier width = IntrinsicKt.width(Modifier.Companion, IntrinsicSize.Max);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.m742spacedBy0680j_4(Dp.m8160constructorimpl(-Dp.m8160constructorimpl(12.0f))), Alignment.Companion.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, width);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer m4467constructorimpl4 = Updater.m4467constructorimpl(composer);
            Updater.m4475setimpl(m4467constructorimpl4, columnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.m4475setimpl(m4467constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.m4475setimpl(m4467constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.m4473reconcileimpl(m4467constructorimpl4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.m4475setimpl(m4467constructorimpl4, materializeModifier4, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1402177632, "C392@15643L177,397@15849L175,402@16053L179,407@16261L183:SettingsScreen.kt#1gr92h");
            SettingsRowsKt.ChatFontSize(function3, mutableIntState, sharedPreferences, null, composer, 48, 8);
            SettingsRowsKt.FontsCount(function32, mutableIntState2, sharedPreferences, null, composer, 48, 8);
            SettingsRowsKt.StreamerSwitch(function33, mutableIntState3, sharedPreferences, null, composer, 48, 8);
            SettingsRowsKt.KeyboardSwitch(function34, mutableIntState4, sharedPreferences, null, composer, 48, 8);
            if (settingsUiState.isArizona() && z) {
                composer.startReplaceGroup(1403019467);
                ComposerKt.sourceInformation(composer, "416@16750L20,413@16553L252");
                GameSeason gameSeason = (GameSeason) mutableState.getValue();
                boolean booleanValue = ((Boolean) mutableState2.getValue()).booleanValue();
                ComposerKt.sourceInformationMarkerStart(composer, -1478754865, "CC(remember):SettingsScreen.kt#9igjgp");
                boolean changed = composer.changed(function2);
                SettingsScreenKt$SettingsScreen$5$1$1$1$1$1$1 rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                    rememberedValue = new SettingsScreenKt$SettingsScreen$5$1$1$1$1$1$1(mutableState2, mutableState, function2);
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                SettingsRowsKt.SeasonSwitch(gameSeason, booleanValue, (Function1) ((KFunction) rememberedValue), null, composer, 0, 8);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1403323143);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.m742spacedBy0680j_4(Dp.m8160constructorimpl(8.0f)), Alignment.Companion.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer, Modifier.Companion);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor5);
            } else {
                composer.useNode();
            }
            Composer m4467constructorimpl5 = Updater.m4467constructorimpl(composer);
            Updater.m4475setimpl(m4467constructorimpl5, columnMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.m4475setimpl(m4467constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.m4475setimpl(m4467constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.m4473reconcileimpl(m4467constructorimpl5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.m4475setimpl(m4467constructorimpl5, materializeModifier5, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1308952446, "C421@16973L2106,462@19179L38,463@19249L445,461@19108L586:SettingsScreen.kt#1gr92h");
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.m742spacedBy0680j_4(Dp.m8160constructorimpl(12.0f)), Alignment.Companion.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer, Modifier.Companion);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor6);
            } else {
                composer.useNode();
            }
            Composer m4467constructorimpl6 = Updater.m4467constructorimpl(composer);
            Updater.m4475setimpl(m4467constructorimpl6, rowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.m4475setimpl(m4467constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.m4475setimpl(m4467constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.m4473reconcileimpl(m4467constructorimpl6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.m4475setimpl(m4467constructorimpl6, materializeModifier6, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1496084672, "C424@17126L1002,443@18161L888:SettingsScreen.kt#1gr92h");
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.m742spacedBy0680j_4(Dp.m8160constructorimpl(8.0f)), Alignment.Companion.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int hashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap7 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier7 = ComposedModifierKt.materializeModifier(composer, Modifier.Companion);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor7);
            } else {
                composer.useNode();
            }
            Composer m4467constructorimpl7 = Updater.m4467constructorimpl(composer);
            Updater.m4475setimpl(m4467constructorimpl7, columnMeasurePolicy5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.m4475setimpl(m4467constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.m4475setimpl(m4467constructorimpl7, Integer.valueOf(hashCode7), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.m4473reconcileimpl(m4467constructorimpl7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.m4475setimpl(m4467constructorimpl7, materializeModifier7, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 902240175, "C431@17541L124,428@17348L355,438@17935L121,435@17740L354:SettingsScreen.kt#1gr92h");
            boolean booleanValue2 = ((Boolean) mutableState3.getValue()).booleanValue();
            ComposerKt.sourceInformationMarkerStart(composer, -1772005242, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changed2 = composer.changed(function22) | composer.changedInstance(sharedPreferences);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.Companion.getEmpty()) {
                rememberedValue2 = new Function0() {
                    @Override
                    public final Object invoke() {
                        Unit SettingsScreen$lambda$24$0$0$0$1$0$0$0$0;
                        SettingsScreen$lambda$24$0$0$0$1$0$0$0$0 = SettingsScreenKt.SettingsScreen$lambda$24$0$0$0$1$0$0$0$0(Function2.this, sharedPreferences, mutableState3);
                        return SettingsScreen$lambda$24$0$0$0$1$0$0$0$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SwitchButtonKt.SwitchButton("ПОЛНЫЙ ЭКРАН", (Function0) rememberedValue2, booleanValue2, composer, 6);
            boolean booleanValue3 = ((Boolean) mutableState4.getValue()).booleanValue();
            ComposerKt.sourceInformationMarkerStart(composer, -1771992637, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changed3 = composer.changed(function23) | composer.changedInstance(sharedPreferences);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed3 || rememberedValue3 == Composer.Companion.getEmpty()) {
                rememberedValue3 = new Function0() {
                    @Override
                    public final Object invoke() {
                        Unit SettingsScreen$lambda$24$0$0$0$1$0$0$1$0;
                        SettingsScreen$lambda$24$0$0$0$1$0$0$1$0 = SettingsScreenKt.SettingsScreen$lambda$24$0$0$0$1$0$0$1$0(Function2.this, sharedPreferences, mutableState4);
                        return SettingsScreen$lambda$24$0$0$0$1$0$0$1$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SwitchButtonKt.SwitchButton("ДАТА И ВРЕМЯ В ЧАТЕ", (Function0) rememberedValue3, booleanValue3, composer, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.m742spacedBy0680j_4(Dp.m8160constructorimpl(8.0f)), Alignment.Companion.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int hashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap8 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier8 = ComposedModifierKt.materializeModifier(composer, Modifier.Companion);
            Function0<ComposeUiNode> constructor8 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor8);
            } else {
                composer.useNode();
            }
            Composer m4467constructorimpl8 = Updater.m4467constructorimpl(composer);
            Updater.m4475setimpl(m4467constructorimpl8, columnMeasurePolicy6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.m4475setimpl(m4467constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.m4475setimpl(m4467constructorimpl8, Integer.valueOf(hashCode8), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.m4473reconcileimpl(m4467constructorimpl8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.m4475setimpl(m4467constructorimpl8, materializeModifier8, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -751359912, "C447@18383L257,455@18864L113,452@18677L338:SettingsScreen.kt#1gr92h");
            SwitchButtonKt.SwitchButton("УВЕДОМЛЕНИЯ", function05, settingsUiState.getSettingState().getNotifications(), composer, 6);
            boolean booleanValue4 = ((Boolean) mutableState5.getValue()).booleanValue();
            ComposerKt.sourceInformationMarkerStart(composer, -439864540, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean changed4 = composer.changed(function24) | composer.changedInstance(sharedPreferences);
            Object rememberedValue4 = composer.rememberedValue();
            if (changed4 || rememberedValue4 == Composer.Companion.getEmpty()) {
                rememberedValue4 = new Function0() {
                    @Override
                    public final Object invoke() {
                        Unit SettingsScreen$lambda$24$0$0$0$1$0$1$0$0;
                        SettingsScreen$lambda$24$0$0$0$1$0$1$0$0 = SettingsScreenKt.SettingsScreen$lambda$24$0$0$0$1$0$1$0$0(Function2.this, sharedPreferences, mutableState5);
                        return SettingsScreen$lambda$24$0$0$0$1$0$1$0$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SwitchButtonKt.SwitchButton("ОТОБРАЖАТЬ FPS", (Function0) rememberedValue4, booleanValue4, composer, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 735028842, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.Companion.getEmpty()) {
                rememberedValue5 = new Function1() {
                    @Override
                    public final Object invoke(Object obj) {
                        Unit SettingsScreen$lambda$24$0$0$0$1$1$0;
                        SettingsScreen$lambda$24$0$0$0$1$1$0 = SettingsScreenKt.SettingsScreen$lambda$24$0$0$0$1$1$0(MutableState.this, (ModsInstructionsActions) obj);
                        return SettingsScreen$lambda$24$0$0$0$1$1$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ModsSettingsKt.ModsSettings((Function1) rememberedValue5, false, ComposableLambdaKt.rememberComposableLambda(878967009, true, new Function2() {
                @Override
                public final Object invoke(Object obj, Object obj2) {
                    Unit SettingsScreen$lambda$24$0$0$0$1$2;
                    SettingsScreen$lambda$24$0$0$0$1$2 = SettingsScreenKt.SettingsScreen$lambda$24$0$0$0$1$2(SettingsUiState.this, mutableState7, function14, function15, mutableState8, mutableState9, (Composer) obj, ((Integer) obj2).intValue());
                    return SettingsScreen$lambda$24$0$0$0$1$2;
                }
            }, composer, 54), composer, 390, 2);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (!settingsUiState.isDebug()) {
                composer.startReplaceGroup(1460854545);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1458210834);
                ComposerKt.sourceInformation(composer, "474@19796L704,493@20981L1510");
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.m742spacedBy0680j_4(Dp.m8160constructorimpl(8.0f)), Alignment.Companion.getStart(), composer, 6);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int hashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap9 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier9 = ComposedModifierKt.materializeModifier(composer, Modifier.Companion);
                Function0<ComposeUiNode> constructor9 = ComposeUiNode.Companion.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor9);
                } else {
                    composer.useNode();
                }
                Composer m4467constructorimpl9 = Updater.m4467constructorimpl(composer);
                Updater.m4475setimpl(m4467constructorimpl9, columnMeasurePolicy7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.m4475setimpl(m4467constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.m4475setimpl(m4467constructorimpl9, Integer.valueOf(hashCode9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.m4473reconcileimpl(m4467constructorimpl9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.m4475setimpl(m4467constructorimpl9, materializeModifier9, ComposeUiNode.Companion.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 664774972, "C475@19887L281,480@20201L269:SettingsScreen.kt#1gr92h");
                SwitchButtonKt.SwitchButton("AUTO CONNECT TEST SERVER", function06, settingsUiState.getSettingState().getDebugAutoConnectTestServer(), composer, 6);
                SwitchButtonKt.SwitchButton("AUTO RUN TEST SCRIPT", function07, settingsUiState.getSettingState().getDebugAutoRunTestScript(), composer, 6);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                String str = "default_game_test_script.json";
                if (settingsUiState.getSettingState().getDebugUseImportedTestScript() && (debugImportedTestScriptName = settingsUiState.getSettingState().getDebugImportedTestScriptName()) != null) {
                    if (StringsKt.isBlank(debugImportedTestScriptName)) {
                        debugImportedTestScriptName = null;
                    }
                    if (debugImportedTestScriptName != null) {
                        str = debugImportedTestScriptName;
                    }
                }
                DebugGameTestScriptCardKt.DebugGameTestScriptCard(str, settingsUiState.getSettingState().getDebugUseImportedTestScript(), settingsUiState.getSettingState().getDebugImportedTestScripts(), settingsUiState.getSettingState().getDebugActiveImportedTestScriptFileName(), settingsUiState.getSettingState().getDebugGameTestScreenshotPullPath(), settingsUiState.getSettingState().getDebugGameTestScreenshotButtonEnabled(), settingsUiState.getSettingState().getDebugGameTestLogShareButtonEnabled(), settingsUiState.getSettingState().getDebugGameTestScreenshotDeviceDir(), function0, function02, function1, function12, function03, function04, function13, composer, 0, 0);
                composer.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.m1103height3ABfNKs(Modifier.Companion, Dp.m8160constructorimpl(20.0f)), composer, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit SettingsScreen$lambda$24$0$0$0$1$0$0$0$0(Function2 function2, SharedPreferences sharedPreferences, MutableState mutableState) {
        function2.invoke(sharedPreferences, mutableState);
        return Unit.INSTANCE;
    }

    public static final Unit SettingsScreen$lambda$24$0$0$0$1$0$0$1$0(Function2 function2, SharedPreferences sharedPreferences, MutableState mutableState) {
        function2.invoke(sharedPreferences, mutableState);
        return Unit.INSTANCE;
    }

    public static final Unit SettingsScreen$lambda$24$0$0$0$1$0$1$0$0(Function2 function2, SharedPreferences sharedPreferences, MutableState mutableState) {
        function2.invoke(sharedPreferences, mutableState);
        return Unit.INSTANCE;
    }

    public static final Unit SettingsScreen$lambda$24$0$0$0$1$1$0(MutableState mutableState, ModsInstructionsActions it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    public static final Unit SettingsScreen$lambda$24$0$0$0$1$2(SettingsUiState settingsUiState, MutableState mutableState, Function1 function1, Function1 function12, MutableState mutableState2, MutableState mutableState3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:SettingsScreen.kt#1gr92h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(878967009, i, -1, "com.miami.game.feature.settings.ui.compose.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:464)");
            }
            if (settingsUiState.isArizona()) {
                composer.startReplaceGroup(-1109335485);
                ComposerKt.sourceInformation(composer, "466@19398L41,468@19564L27,465@19344L286");
                String stringResource = StringResources_androidKt.stringResource(R.string.enable_vice_city, composer, 0);
                boolean booleanValue = ((Boolean) mutableState.getValue()).booleanValue();
                ComposerKt.sourceInformationMarkerStart(composer, -1421251556, "CC(remember):SettingsScreen.kt#9igjgp");
                boolean changed = composer.changed(function1) | composer.changed(function12);
                SettingsScreenKt$SettingsScreen$5$1$1$1$2$3$1$1 rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                    rememberedValue = new SettingsScreenKt$SettingsScreen$5$1$1$1$2$3$1$1(mutableState2, mutableState, function1, function12, mutableState3);
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                SwitchButtonKt.SwitchButton(stringResource, (Function0) ((KFunction) rememberedValue), booleanValue, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1109026911);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$23(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C517@22683L222:SettingsScreen.kt#1gr92h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1107434887, i, -1, "com.miami.game.feature.settings.ui.compose.SettingsScreen.<anonymous> (SettingsScreen.kt:517)");
            }
            SettingsBottomBarKt.SettingsBottomBar(function0, function02, function03, function04, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit SettingsScreen$lambda$25$1$0(MutableState mutableState, ModsInstructionsActions modsInstructionsActions) {
        mutableState.setValue(null);
        modsInstructionsActions.getOnConfigure().invoke();
        return Unit.INSTANCE;
    }

    public static final Unit SettingsScreen$lambda$25$0$0$0(MutableState mutableState, Function0 function0) {
        mutableState.setValue(null);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit SettingsScreen$lambda$25$2$0(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    public static final Unit SettingsScreen$lambda$26$1$0(MutableState mutableState, MutableState mutableState2) {
        if (!((Boolean) mutableState.getValue()).booleanValue()) {
            mutableState2.setValue(null);
        }
        return Unit.INSTANCE;
    }

    private static final void ViceCityDisableDialog(final long j, final boolean z, final Function0<Unit> function0, final Function0<Unit> function02, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-2050358300);
        ComposerKt.sourceInformation(startRestartGroup, "C(ViceCityDisableDialog)N(sizeBytes,isProcessing,onDelete,onDismiss)563@24055L7,567@24118L871,565@24068L921:SettingsScreen.kt#1gr92h");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(function02) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2050358300, i2, -1, "com.miami.game.feature.settings.ui.compose.ViceCityDisableDialog (SettingsScreen.kt:562)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Context context = (Context) consume;
            DialogFrameKt.DialogFrame(null, function02, null, ComposableLambdaKt.rememberComposableLambda(464816347, true, new Function2() {
                @Override
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.ViceCityDisableDialog$lambda$0(context, j, function02, z, function0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, ((i2 >> 6) & 112) | 3072, 5);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() {
                @Override
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.ViceCityDisableDialog$lambda$1(j, z, function0, function02, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit ViceCityDisableDialog$lambda$0(Context context, long j, Function0 function0, boolean z, Function0 function02, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C569@24170L147,568@24128L200,574@24337L646:SettingsScreen.kt#1gr92h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(464816347, i, -1, "com.miami.game.feature.settings.ui.compose.ViceCityDisableDialog.<anonymous> (SettingsScreen.kt:568)");
            }
            int i2 = R.string.vice_city_disable_description;
            String formatFileSize = Formatter.formatFileSize(context, j);
            Intrinsics.checkNotNullExpressionValue(formatFileSize, "formatFileSize(...)");
            DialogDescriptionTextKt.DialogDescriptionText(StringResources_androidKt.stringResource(i2, new Object[]{formatFileSize}, composer, 0), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, Modifier.Companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m4467constructorimpl = Updater.m4467constructorimpl(composer);
            Updater.m4475setimpl(m4467constructorimpl, rowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.m4475setimpl(m4467constructorimpl, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.m4475setimpl(m4467constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.m4473reconcileimpl(m4467constructorimpl, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.m4475setimpl(m4467constructorimpl, materializeModifier, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1406095166, "C575@24355L266,582@24634L339:SettingsScreen.kt#1gr92h");
            DialogButtonKt.DialogButtonNo(function0, ComposableSingletons$SettingsScreenKt.INSTANCE.m9905getLambda$1336153321$settings(), composer, 48);
            DialogButtonKt.DialogButtonYes(function02, !z, ComposableSingletons$SettingsScreenKt.INSTANCE.m9904getLambda$1302805746$settings(), composer, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void BackgroundImage(final int i, Composer composer, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(-1060762892);
        ComposerKt.sourceInformation(startRestartGroup, "C(BackgroundImage)N(backGroundId)600@25127L56,598@25059L208:SettingsScreen.kt#1gr92h");
        if ((i2 & 6) == 0) {
            i3 = (startRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (!startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1060762892, i3, -1, "com.miami.game.feature.settings.ui.compose.BackgroundImage (SettingsScreen.kt:597)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(i, startRestartGroup, i3 & 14), (String) null, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, startRestartGroup, Painter.$stable | 25008, 104);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() {
                @Override
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.BackgroundImage$lambda$0(i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final SettingsUiState SettingsRoute$lambda$0(State<SettingsUiState> state) {
        return state.getValue();
    }
}

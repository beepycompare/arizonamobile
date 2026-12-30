package com.miami.game.feature.settings.ui.compose;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.widget.Toast;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.miami.game.core.settings.R;
import com.miami.game.core.settings.mods.ModsPreferences;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aP\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\tH\u0001b\u0002\b\tb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\n¨\u0006\u000e²\u0006\n\u0010\u000f\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0006X\u008a\u008e\u0002"}, d2 = {"ModsSettings", "", "onShowModsInstructions", "Lkotlin/Function1;", "Lcom/miami/game/feature/settings/ui/compose/ModsInstructionsActions;", "debugModeAvailable", "", "adjacentSetting", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "settings", "busy", "enabled", "source", "", "pickerInitialUri", "Landroid/net/Uri;", "pickerCancelled"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class ModsSettingsKt {
    static final Unit ModsSettings$lambda$22(Function1 function1, boolean z, Function2 function2, int i, int i2, Composer composer, int i3) {
        ModsSettings(function1, z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ModsSettings(final kotlin.jvm.functions.Function1<? super com.miami.game.feature.settings.ui.compose.ModsInstructionsActions, kotlin.Unit> r49, boolean r50, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r51, androidx.compose.runtime.Composer r52, final int r53, final int r54) {
        /*
            Method dump skipped, instructions count: 1546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.feature.settings.ui.compose.ModsSettingsKt.ModsSettings(kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final boolean ModsSettings$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void ModsSettings$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final void ModsSettings$change(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, Context context, Function0<Unit> function0) {
        if (ModsSettings$lambda$1(mutableState)) {
            return;
        }
        ModsSettings$lambda$2(mutableState, true);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ModsSettingsKt$ModsSettings$change$1(context, function0, mutableState, null), 3, null);
    }

    private static final boolean ModsSettings$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void ModsSettings$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String ModsSettings$lambda$8(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    public static final DisposableEffectResult ModsSettings$lambda$10$0(final SharedPreferences sharedPreferences, final MutableState mutableState, final MutableState mutableState2, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() {
            @Override
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences2, String str) {
                ModsSettingsKt.ModsSettings$lambda$10$0$0(MutableState.this, mutableState2, sharedPreferences2, str);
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

    public static final void ModsSettings$lambda$10$0$0(MutableState mutableState, MutableState mutableState2, SharedPreferences sharedPreferences, String str) {
        ModsSettings$lambda$6(mutableState, sharedPreferences.getBoolean(ModsPreferences.ENABLED, false));
        mutableState2.setValue(sharedPreferences.getString(ModsPreferences.SOURCE, null));
    }

    public static final MutableState ModsSettings$lambda$11$0() {
        MutableState mutableStateOf$default;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        return mutableStateOf$default;
    }

    public static final Uri ModsSettings$lambda$12(MutableState<Uri> mutableState) {
        return mutableState.getValue();
    }

    public static final MutableState ModsSettings$lambda$14$0() {
        MutableState mutableStateOf$default;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        return mutableStateOf$default;
    }

    public static final boolean ModsSettings$lambda$15(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void ModsSettings$lambda$16(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final Unit ModsSettings$lambda$17$0(final Context context, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, final Uri uri) {
        if (uri != null) {
            ModsSettings$change(coroutineScope, mutableState, context, new Function0() {
                @Override
                public final Object invoke() {
                    Unit ModsSettings$lambda$17$0$0;
                    ModsSettings$lambda$17$0$0 = ModsSettingsKt.ModsSettings$lambda$17$0$0(context, uri);
                    return ModsSettings$lambda$17$0$0;
                }
            });
        } else {
            ModsSettings$lambda$16(mutableState2, true);
        }
        return Unit.INSTANCE;
    }

    public static final Unit ModsSettings$lambda$17$0$0(Context context, Uri uri) {
        ModsPreferences.INSTANCE.selectFolder(context, uri);
        ModsPreferences.INSTANCE.setEnabled(context, true);
        return Unit.INSTANCE;
    }

    private static final void ModsSettings$selectFolder(ManagedActivityResultLauncher<Uri, Uri> managedActivityResultLauncher, Context context, MutableState<Uri> mutableState, Uri uri) {
        mutableState.setValue(uri);
        try {
            managedActivityResultLauncher.launch(uri);
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(context, R.string.mods_folder_failed, 1).show();
        }
    }

    public static final void ModsSettings$showInstructions(Function1<? super ModsInstructionsActions, Unit> function1, boolean z, final ManagedActivityResultLauncher<Uri, Uri> managedActivityResultLauncher, final Context context, final MutableState<Uri> mutableState, final CoroutineScope coroutineScope, final MutableState<Boolean> mutableState2, final Uri uri) {
        function1.invoke(new ModsInstructionsActions(new Function0() {
            @Override
            public final Object invoke() {
                return ModsSettingsKt.ModsSettings$showInstructions$lambda$18(uri, managedActivityResultLauncher, context, mutableState);
            }
        }, z ? new Function0() {
            @Override
            public final Object invoke() {
                return ModsSettingsKt.ModsSettings$showInstructions$lambda$19(context, coroutineScope, mutableState2);
            }
        } : null));
    }

    static final Unit ModsSettings$showInstructions$lambda$18(Uri uri, ManagedActivityResultLauncher managedActivityResultLauncher, Context context, MutableState mutableState) {
        ModsSettings$selectFolder(managedActivityResultLauncher, context, mutableState, uri);
        return Unit.INSTANCE;
    }

    static final Unit ModsSettings$showInstructions$lambda$19(final Context context, CoroutineScope coroutineScope, MutableState mutableState) {
        ModsSettings$change(coroutineScope, mutableState, context, new Function0() {
            @Override
            public final Object invoke() {
                Unit ModsSettings$showInstructions$lambda$19$0;
                ModsSettings$showInstructions$lambda$19$0 = ModsSettingsKt.ModsSettings$showInstructions$lambda$19$0(context);
                return ModsSettings$showInstructions$lambda$19$0;
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit ModsSettings$showInstructions$lambda$19$0(Context context) {
        ModsPreferences.INSTANCE.selectFolder(context, null);
        ModsPreferences.INSTANCE.setEnabled(context, true);
        return Unit.INSTANCE;
    }

    public static final Unit ModsSettings$lambda$21$0$0$0(SharedPreferences sharedPreferences, MutableState mutableState, MutableState mutableState2, final Context context, CoroutineScope coroutineScope, Function1 function1, boolean z, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState3) {
        if (!ModsSettings$lambda$1(mutableState)) {
            if (ModsSettings$lambda$5(mutableState2)) {
                ModsSettings$change(coroutineScope, mutableState, context, new Function0() {
                    @Override
                    public final Object invoke() {
                        Unit ModsSettings$lambda$21$0$0$0$0;
                        ModsSettings$lambda$21$0$0$0$0 = ModsSettingsKt.ModsSettings$lambda$21$0$0$0$0(context);
                        return ModsSettings$lambda$21$0$0$0$0;
                    }
                });
            } else {
                String string = sharedPreferences.getString(ModsPreferences.SOURCE, null);
                ModsSettings$showInstructions(function1, z, managedActivityResultLauncher, context, mutableState3, coroutineScope, mutableState, string != null ? Uri.parse(string) : null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit ModsSettings$lambda$21$0$0$0$0(Context context) {
        ModsPreferences.INSTANCE.setEnabled(context, false);
        return Unit.INSTANCE;
    }
}

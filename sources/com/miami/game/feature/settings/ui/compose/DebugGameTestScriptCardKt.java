package com.miami.game.feature.settings.ui.compose;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.RendererCapabilities;
import com.miami.game.core.design.system.component.scaling_button.ScalingButtonKt;
import com.miami.game.core.settings.game_test.GameTestSavedScript;
import com.miami.game.ui.theme.TypeKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aÛ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0012H\u0007b\u0002\b\u0018b\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b¢\u0006\u0002\u0010\u0017\u001a?\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\b\b\u0002\u0010\u001f\u001a\u00020 H\u0003b\u0002\b\u0018b\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b¢\u0006\u0002\u0010!¨\u0006\"²\u0006\n\u0010#\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2 = {"DebugGameTestScriptCard", "", "activeScriptName", "", "isImported", "", "importedScripts", "", "Lcom/miami/game/core/settings/game_test/GameTestSavedScript;", "activeImportedScriptFileName", "screenshotPullPath", "screenshotButtonEnabled", "logShareButtonEnabled", "screenshotDeviceDir", "onImportGameTestScript", "Lkotlin/Function0;", "onUseBundledGameTestScript", "onSelectImportedGameTestScript", "Lkotlin/Function1;", "onUpdateScreenshotPullPath", "onToggleScreenshotButton", "onToggleLogShareButton", "onUpdateScreenshotDeviceDir", "(Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "DebugGameTestScriptButton", "text", "onClick", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "settings", "isPullPathDialogVisible", "isDeviceDirDialogVisible", "isScriptListDialogVisible", "pullPathDraft", "deviceDirDraft"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class DebugGameTestScriptCardKt {
    static final Unit DebugGameTestScriptButton$lambda$1(String str, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        DebugGameTestScriptButton(str, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit DebugGameTestScriptCard$lambda$27(String str, boolean z, List list, String str2, String str3, boolean z2, boolean z3, String str4, Function0 function0, Function0 function02, Function1 function1, Function1 function12, Function0 function03, Function0 function04, Function1 function13, int i, int i2, Composer composer, int i3) {
        DebugGameTestScriptCard(str, z, list, str2, str3, z2, z3, str4, function0, function02, function1, function12, function03, function04, function13, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DebugGameTestScriptCard(final java.lang.String r66, final boolean r67, final java.util.List<com.miami.game.core.settings.game_test.GameTestSavedScript> r68, final java.lang.String r69, final java.lang.String r70, boolean r71, boolean r72, final java.lang.String r73, final kotlin.jvm.functions.Function0<kotlin.Unit> r74, final kotlin.jvm.functions.Function0<kotlin.Unit> r75, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r76, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r77, kotlin.jvm.functions.Function0<kotlin.Unit> r78, kotlin.jvm.functions.Function0<kotlin.Unit> r79, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r80, androidx.compose.runtime.Composer r81, final int r82, final int r83) {
        /*
            Method dump skipped, instructions count: 2529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.feature.settings.ui.compose.DebugGameTestScriptCardKt.DebugGameTestScriptCard(java.lang.String, boolean, java.util.List, java.lang.String, java.lang.String, boolean, boolean, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final boolean DebugGameTestScriptCard$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void DebugGameTestScriptCard$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean DebugGameTestScriptCard$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void DebugGameTestScriptCard$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean DebugGameTestScriptCard$lambda$7(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void DebugGameTestScriptCard$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String DebugGameTestScriptCard$lambda$10(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String DebugGameTestScriptCard$lambda$13(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    public static final Unit DebugGameTestScriptCard$lambda$15$2$0(MutableState mutableState) {
        DebugGameTestScriptCard$lambda$8(mutableState, true);
        return Unit.INSTANCE;
    }

    public static final Unit DebugGameTestScriptCard$lambda$15$3$0(String str, MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue(str);
        DebugGameTestScriptCard$lambda$2(mutableState2, true);
        return Unit.INSTANCE;
    }

    public static final Unit DebugGameTestScriptCard$lambda$15$4$0(String str, MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue(str);
        DebugGameTestScriptCard$lambda$5(mutableState2, true);
        return Unit.INSTANCE;
    }

    public static final Unit DebugGameTestScriptCard$lambda$16$0(MutableState mutableState) {
        DebugGameTestScriptCard$lambda$2(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit DebugGameTestScriptCard$lambda$19(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C171@6678L22,169@6580L336:DebugGameTestScriptCard.kt#1gr92h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(680635880, i, -1, "com.miami.game.feature.settings.ui.compose.DebugGameTestScriptCard.<anonymous> (DebugGameTestScriptCard.kt:169)");
            }
            String DebugGameTestScriptCard$lambda$10 = DebugGameTestScriptCard$lambda$10(mutableState);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1256055422, "CC(remember):DebugGameTestScriptCard.kt#9igjgp");
            boolean changed = composer.changed(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new Function1() {
                    @Override
                    public final Object invoke(Object obj) {
                        Unit DebugGameTestScriptCard$lambda$19$0$0;
                        DebugGameTestScriptCard$lambda$19$0$0 = DebugGameTestScriptCardKt.DebugGameTestScriptCard$lambda$19$0$0(MutableState.this, (String) obj);
                        return DebugGameTestScriptCard$lambda$19$0$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(DebugGameTestScriptCard$lambda$10, (Function1<? super String, Unit>) rememberedValue, fillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$DebugGameTestScriptCardKt.INSTANCE.m9896getLambda$1963712254$settings(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573248, 12582912, 0, 8257464);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit DebugGameTestScriptCard$lambda$19$0$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit DebugGameTestScriptCard$lambda$17(final Function1 function1, final MutableState mutableState, final MutableState mutableState2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C181@7020L145,180@6978L265:DebugGameTestScriptCard.kt#1gr92h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1059270621, i, -1, "com.miami.game.feature.settings.ui.compose.DebugGameTestScriptCard.<anonymous> (DebugGameTestScriptCard.kt:180)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -51815564, "CC(remember):DebugGameTestScriptCard.kt#9igjgp");
            boolean changed = composer.changed(function1) | composer.changed(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new Function0() {
                    @Override
                    public final Object invoke() {
                        Unit DebugGameTestScriptCard$lambda$17$0$0;
                        DebugGameTestScriptCard$lambda$17$0$0 = DebugGameTestScriptCardKt.DebugGameTestScriptCard$lambda$17$0$0(Function1.this, mutableState, mutableState2);
                        return DebugGameTestScriptCard$lambda$17$0$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$DebugGameTestScriptCardKt.INSTANCE.m9894getLambda$1804383392$settings(), composer, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit DebugGameTestScriptCard$lambda$17$0$0(Function1 function1, MutableState mutableState, MutableState mutableState2) {
        function1.invoke(DebugGameTestScriptCard$lambda$10(mutableState));
        DebugGameTestScriptCard$lambda$2(mutableState2, false);
        return Unit.INSTANCE;
    }

    static final Unit DebugGameTestScriptCard$lambda$18(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C191@7347L35,190@7305L157:DebugGameTestScriptCard.kt#1gr92h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2081294939, i, -1, "com.miami.game.feature.settings.ui.compose.DebugGameTestScriptCard.<anonymous> (DebugGameTestScriptCard.kt:190)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1330325512, "CC(remember):DebugGameTestScriptCard.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new Function0() {
                    @Override
                    public final Object invoke() {
                        Unit DebugGameTestScriptCard$lambda$18$0$0;
                        DebugGameTestScriptCard$lambda$18$0$0 = DebugGameTestScriptCardKt.DebugGameTestScriptCard$lambda$18$0$0(MutableState.this);
                        return DebugGameTestScriptCard$lambda$18$0$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$DebugGameTestScriptCardKt.INSTANCE.getLambda$1468559586$settings(), composer, 805306374, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit DebugGameTestScriptCard$lambda$18$0$0(MutableState mutableState) {
        DebugGameTestScriptCard$lambda$2(mutableState, false);
        return Unit.INSTANCE;
    }

    public static final Unit DebugGameTestScriptCard$lambda$20$0(MutableState mutableState) {
        DebugGameTestScriptCard$lambda$5(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit DebugGameTestScriptCard$lambda$23(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C210@7880L871:DebugGameTestScriptCard.kt#1gr92h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1104394513, i, -1, "com.miami.game.feature.settings.ui.compose.DebugGameTestScriptCard.<anonymous> (DebugGameTestScriptCard.kt:210)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.m742spacedBy0680j_4(Dp.m8160constructorimpl(8.0f)), Alignment.Companion.getStart(), composer, 6);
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
            Updater.m4475setimpl(m4467constructorimpl, columnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.m4475setimpl(m4467constructorimpl, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.m4475setimpl(m4467constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.m4473reconcileimpl(m4467constructorimpl, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.m4475setimpl(m4467constructorimpl, materializeModifier, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1507062012, "C216@8250L10,217@8307L13,213@7997L345,221@8470L23,219@8363L370:DebugGameTestScriptCard.kt#1gr92h");
            TextKt.m3157TextNvy7gAk("Empty value keeps the default app sandbox folder. Relative paths are saved inside app external files.", null, Color.m5347copywmQWz5c$default(Color.Companion.m5385getWhite0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, null), null, TypeKt.m9936dpToSp8Feqmps(Dp.m8160constructorimpl(12.0f), composer, 6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 390, 0, 131050);
            String DebugGameTestScriptCard$lambda$13 = DebugGameTestScriptCard$lambda$13(mutableState);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -505560002, "CC(remember):DebugGameTestScriptCard.kt#9igjgp");
            boolean changed = composer.changed(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new Function1() {
                    @Override
                    public final Object invoke(Object obj) {
                        Unit DebugGameTestScriptCard$lambda$23$0$0$0;
                        DebugGameTestScriptCard$lambda$23$0$0$0 = DebugGameTestScriptCardKt.DebugGameTestScriptCard$lambda$23$0$0$0(MutableState.this, (String) obj);
                        return DebugGameTestScriptCard$lambda$23$0$0$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(DebugGameTestScriptCard$lambda$13, (Function1<? super String, Unit>) rememberedValue, fillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$DebugGameTestScriptCardKt.INSTANCE.m9897getLambda$335067231$settings(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573248, 12582912, 0, 8257464);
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

    public static final Unit DebugGameTestScriptCard$lambda$23$0$0$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit DebugGameTestScriptCard$lambda$21(final Function1 function1, final MutableState mutableState, final MutableState mutableState2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C232@8855L148,231@8813L268:DebugGameTestScriptCard.kt#1gr92h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-203474804, i, -1, "com.miami.game.feature.settings.ui.compose.DebugGameTestScriptCard.<anonymous> (DebugGameTestScriptCard.kt:231)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 2029211040, "CC(remember):DebugGameTestScriptCard.kt#9igjgp");
            boolean changed = composer.changed(function1) | composer.changed(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new Function0() {
                    @Override
                    public final Object invoke() {
                        Unit DebugGameTestScriptCard$lambda$21$0$0;
                        DebugGameTestScriptCard$lambda$21$0$0 = DebugGameTestScriptCardKt.DebugGameTestScriptCard$lambda$21$0$0(Function1.this, mutableState, mutableState2);
                        return DebugGameTestScriptCard$lambda$21$0$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$DebugGameTestScriptCardKt.INSTANCE.getLambda$1002690697$settings(), composer, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit DebugGameTestScriptCard$lambda$21$0$0(Function1 function1, MutableState mutableState, MutableState mutableState2) {
        function1.invoke(DebugGameTestScriptCard$lambda$13(mutableState));
        DebugGameTestScriptCard$lambda$5(mutableState2, false);
        return Unit.INSTANCE;
    }

    static final Unit DebugGameTestScriptCard$lambda$22(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C242@9185L36,241@9143L158:DebugGameTestScriptCard.kt#1gr92h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1178666382, i, -1, "com.miami.game.feature.settings.ui.compose.DebugGameTestScriptCard.<anonymous> (DebugGameTestScriptCard.kt:241)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1172971086, "CC(remember):DebugGameTestScriptCard.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new Function0() {
                    @Override
                    public final Object invoke() {
                        Unit DebugGameTestScriptCard$lambda$22$0$0;
                        DebugGameTestScriptCard$lambda$22$0$0 = DebugGameTestScriptCardKt.DebugGameTestScriptCard$lambda$22$0$0(MutableState.this);
                        return DebugGameTestScriptCard$lambda$22$0$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$DebugGameTestScriptCardKt.INSTANCE.m9895getLambda$1910135413$settings(), composer, 805306374, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit DebugGameTestScriptCard$lambda$22$0$0(MutableState mutableState) {
        DebugGameTestScriptCard$lambda$5(mutableState, false);
        return Unit.INSTANCE;
    }

    public static final Unit DebugGameTestScriptCard$lambda$24$0(MutableState mutableState) {
        DebugGameTestScriptCard$lambda$8(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit DebugGameTestScriptCard$lambda$26(final boolean z, final Function0 function0, final List list, final String str, final Function1 function1, MutableState mutableState, Composer composer, int i) {
        final MutableState mutableState2;
        ComposerKt.sourceInformation(composer, "C261@9713L2419:DebugGameTestScriptCard.kt#1gr92h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2019364112, i, -1, "com.miami.game.feature.settings.ui.compose.DebugGameTestScriptCard.<anonymous> (DebugGameTestScriptCard.kt:261)");
            }
            Arrangement.HorizontalOrVertical m742spacedBy0680j_4 = Arrangement.INSTANCE.m742spacedBy0680j_4(Dp.m8160constructorimpl(8.0f));
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m742spacedBy0680j_4, Alignment.Companion.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 670313321, "C267@10043L146,265@9886L385:DebugGameTestScriptCard.kt#1gr92h");
            String str2 = z ? "PROJECT SCRIPT" : "ACTIVE - PROJECT SCRIPT";
            ComposerKt.sourceInformationMarkerStart(composer, -255468712, "CC(remember):DebugGameTestScriptCard.kt#9igjgp");
            boolean changed = composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                mutableState2 = mutableState;
                rememberedValue = new Function0() {
                    @Override
                    public final Object invoke() {
                        Unit DebugGameTestScriptCard$lambda$26$0$0$0;
                        DebugGameTestScriptCard$lambda$26$0$0$0 = DebugGameTestScriptCardKt.DebugGameTestScriptCard$lambda$26$0$0$0(Function0.this, mutableState2);
                        return DebugGameTestScriptCard$lambda$26$0$0$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            } else {
                mutableState2 = mutableState;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            DebugGameTestScriptButton(str2, (Function0) rememberedValue, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), composer, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
            if (list.isEmpty()) {
                composer.startReplaceGroup(670713375);
                ComposerKt.sourceInformation(composer, "277@10566L10,278@10627L13,274@10349L317");
                TextKt.m3157TextNvy7gAk("No saved imported scripts yet. Use IMPORT FILE first.", null, Color.m5347copywmQWz5c$default(Color.Companion.m5385getWhite0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, null), null, TypeKt.m9936dpToSp8Feqmps(Dp.m8160constructorimpl(13.0f), composer, 6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 390, 0, 131050);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(671089808);
                ComposerKt.sourceInformation(composer, "286@10988L1104,281@10720L1372");
                Modifier m1105heightInVpY3zN4$default = SizeKt.m1105heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), 0.0f, Dp.m8160constructorimpl(260.0f), 1, null);
                Arrangement.HorizontalOrVertical m742spacedBy0680j_42 = Arrangement.INSTANCE.m742spacedBy0680j_4(Dp.m8160constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer, -255437514, "CC(remember):DebugGameTestScriptCard.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(list) | composer.changed(z) | composer.changed(str) | composer.changed(function1);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.Companion.getEmpty()) {
                    final MutableState mutableState3 = mutableState2;
                    Function1 function12 = new Function1() {
                        @Override
                        public final Object invoke(Object obj) {
                            Unit DebugGameTestScriptCard$lambda$26$0$1$0;
                            DebugGameTestScriptCard$lambda$26$0$1$0 = DebugGameTestScriptCardKt.DebugGameTestScriptCard$lambda$26$0$1$0(list, z, str, function1, mutableState3, (LazyListScope) obj);
                            return DebugGameTestScriptCard$lambda$26$0$1$0;
                        }
                    };
                    composer.updateRememberedValue(function12);
                    rememberedValue2 = function12;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LazyDslKt.LazyColumn(m1105heightInVpY3zN4$default, null, null, false, m742spacedBy0680j_42, null, null, false, null, (Function1) rememberedValue2, composer, 24582, 494);
                composer.endReplaceGroup();
            }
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

    public static final Unit DebugGameTestScriptCard$lambda$26$0$0$0(Function0 function0, MutableState mutableState) {
        function0.invoke();
        DebugGameTestScriptCard$lambda$8(mutableState, false);
        return Unit.INSTANCE;
    }

    public static final Unit DebugGameTestScriptCard$lambda$26$0$1$0(final List list, final boolean z, final String str, final Function1 function1, final MutableState mutableState, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final Function1 function12 = new Function1() {
            @Override
            public final Object invoke(Object obj) {
                Object DebugGameTestScriptCard$lambda$26$0$1$0$0;
                DebugGameTestScriptCard$lambda$26$0$1$0$0 = DebugGameTestScriptCardKt.DebugGameTestScriptCard$lambda$26$0$1$0$0((GameTestSavedScript) obj);
                return DebugGameTestScriptCard$lambda$26$0$1$0$0;
            }
        };
        final DebugGameTestScriptCardKt$DebugGameTestScriptCard$lambda$26$0$1$0$$inlined$items$default$1 debugGameTestScriptCardKt$DebugGameTestScriptCard$lambda$26$0$1$0$$inlined$items$default$1 = new Function1() {
            @Override
            public final Void invoke(GameTestSavedScript gameTestSavedScript) {
                return null;
            }

            @Override
            public Object invoke(Object obj) {
                return invoke((GameTestSavedScript) obj);
            }
        };
        LazyColumn.items(list.size(), new Function1<Integer, Object>() {
            @Override
            public Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }
        }, new Function1<Integer, Object>() {
            @Override
            public Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() {
            @Override
            public Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final GameTestSavedScript gameTestSavedScript = (GameTestSavedScript) list.get(i);
                composer.startReplaceGroup(-1433544240);
                ComposerKt.sourceInformation(composer, "CN(script)*299@11729L201,293@11375L661:DebugGameTestScriptCard.kt#1gr92h");
                String displayName = (z && Intrinsics.areEqual(str, gameTestSavedScript.getFileName())) ? "ACTIVE - " + gameTestSavedScript.getDisplayName() : gameTestSavedScript.getDisplayName();
                ComposerKt.sourceInformationMarkerStart(composer, 1754887504, "CC(remember):DebugGameTestScriptCard.kt#9igjgp");
                boolean changed = composer.changed(function1) | composer.changedInstance(gameTestSavedScript);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                    final Function1 function13 = function1;
                    final MutableState mutableState2 = mutableState;
                    rememberedValue = (Function0) new Function0<Unit>() {
                        @Override
                        public Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        public final void invoke2() {
                            function13.invoke(gameTestSavedScript.getFileName());
                            DebugGameTestScriptCardKt.DebugGameTestScriptCard$lambda$8(mutableState2, false);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                DebugGameTestScriptCardKt.DebugGameTestScriptButton(displayName, rememberedValue, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), composer, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    public static final Object DebugGameTestScriptCard$lambda$26$0$1$0$0(GameTestSavedScript script) {
        Intrinsics.checkNotNullParameter(script, "script");
        return script.getFileName();
    }

    static final Unit DebugGameTestScriptCard$lambda$25(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C313@12268L37,312@12226L158:DebugGameTestScriptCard.kt#1gr92h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1945092243, i, -1, "com.miami.game.feature.settings.ui.compose.DebugGameTestScriptCard.<anonymous> (DebugGameTestScriptCard.kt:312)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -922869806, "CC(remember):DebugGameTestScriptCard.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new Function0() {
                    @Override
                    public final Object invoke() {
                        Unit DebugGameTestScriptCard$lambda$25$0$0;
                        DebugGameTestScriptCard$lambda$25$0$0 = DebugGameTestScriptCardKt.DebugGameTestScriptCard$lambda$25$0$0(MutableState.this);
                        return DebugGameTestScriptCard$lambda$25$0$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$DebugGameTestScriptCardKt.INSTANCE.m9899getLambda$738926742$settings(), composer, 805306374, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit DebugGameTestScriptCard$lambda$25$0$0(MutableState mutableState) {
        DebugGameTestScriptCard$lambda$8(mutableState, false);
        return Unit.INSTANCE;
    }

    public static final void DebugGameTestScriptButton(final String str, Function0<Unit> function0, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function02;
        final Modifier modifier2;
        Composer startRestartGroup = composer.startRestartGroup(-1270247305);
        ComposerKt.sourceInformation(startRestartGroup, "C(DebugGameTestScriptButton)N(text,onClick,modifier)329@12658L1131,329@12604L1185:DebugGameTestScriptCard.kt#1gr92h");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        } else if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            function02 = function0;
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            Modifier modifier3 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1270247305, i3, -1, "com.miami.game.feature.settings.ui.compose.DebugGameTestScriptButton (DebugGameTestScriptCard.kt:328)");
            }
            int i5 = i3 >> 3;
            function02 = function0;
            ScalingButtonKt.ScalingButton(function02, modifier3, ComposableLambdaKt.rememberComposableLambda(-1077844372, true, new Function3() {
                @Override
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return DebugGameTestScriptCardKt.DebugGameTestScriptButton$lambda$0(str, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, (i5 & 14) | RendererCapabilities.DECODER_SUPPORT_MASK | (i5 & 112), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            final Function0<Unit> function03 = function02;
            endRestartGroup.updateScope(new Function2() {
                @Override
                public final Object invoke(Object obj, Object obj2) {
                    return DebugGameTestScriptCardKt.DebugGameTestScriptButton$lambda$1(str, function03, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit DebugGameTestScriptButton$lambda$0(String str, BoxScope ScalingButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ScalingButton, "$this$ScalingButton");
        ComposerKt.sourceInformation(composer, "C330@12668L1115:DebugGameTestScriptCard.kt#1gr92h");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1077844372, i, -1, "com.miami.game.feature.settings.ui.compose.DebugGameTestScriptButton.<anonymous> (DebugGameTestScriptCard.kt:330)");
            }
            Modifier m1051paddingVpY3zN4 = PaddingKt.m1051paddingVpY3zN4(BorderKt.m301borderziNgDLE(BackgroundKt.m287backgroundbw27NRU(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), ColorKt.Color(2568298285L), RoundedCornerShapeKt.m1380RoundedCornerShape0680j_4(Dp.m8160constructorimpl(8.0f))), Dp.m8160constructorimpl(1.0f), Brush.Companion.m5297linearGradientmHitzGk$default(Brush.Companion, CollectionsKt.listOf((Object[]) new Color[]{Color.m5338boximpl(Color.m5347copywmQWz5c$default(Color.Companion.m5385getWhite0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m5338boximpl(Color.m5347copywmQWz5c$default(Color.Companion.m5385getWhite0d7_KjU(), 0.04f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m5338boximpl(Color.m5347copywmQWz5c$default(Color.Companion.m5374getBlack0d7_KjU(), 0.25f, 0.0f, 0.0f, 0.0f, 14, null))}), 0L, 0L, 0, 14, (Object) null), RoundedCornerShapeKt.m1380RoundedCornerShape0680j_4(Dp.m8160constructorimpl(8.0f))), Dp.m8160constructorimpl(16.0f), Dp.m8160constructorimpl(14.0f));
            Alignment center = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1051paddingVpY3zN4);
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
            Updater.m4475setimpl(m4467constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.m4475setimpl(m4467constructorimpl, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.m4475setimpl(m4467constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.m4473reconcileimpl(m4467constructorimpl, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.m4475setimpl(m4467constructorimpl, materializeModifier, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -972985017, "C354@13617L10,355@13666L13,351@13507L266:DebugGameTestScriptCard.kt#1gr92h");
            TextKt.m3157TextNvy7gAk(str, null, Color.Companion.m5385getWhite0d7_KjU(), null, TypeKt.m9936dpToSp8Feqmps(Dp.m8160constructorimpl(14.0f), composer, 6), null, null, null, 0L, null, null, 0L, TextOverflow.Companion.m8096getEllipsisgIe3tQ8(), false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, RendererCapabilities.DECODER_SUPPORT_MASK, 24960, 110570);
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
}

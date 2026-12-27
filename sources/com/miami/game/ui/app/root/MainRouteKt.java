package com.miami.game.ui.app.root;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.media3.exoplayer.RendererCapabilities;
import com.arkivanov.decompose.Child;
import com.arkivanov.decompose.extensions.compose.stack.ChildrenKt;
import com.arkivanov.decompose.extensions.compose.stack.animation.StackAnimation;
import com.miami.game.core.app.root.nav.main.MainComponent;
import com.miami.game.feature.download.dialog.ui.common.CommonDialogComponent;
import com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent;
import com.miami.game.feature.download.screen.ui.DownloadScreenComponent;
import com.miami.game.feature.home.ui.HomeComponent;
import com.miami.game.feature.notifications.presentation.NotificationsComponent;
import com.miami.game.feature.select.server.ui.SelectServerComponent;
import com.miami.game.feature.settings.ui.SettingsComponent;
import com.miami.game.ui.classic.dialogs.ClassicDialogsRoutesKt;
import com.miami.game.ui.classic.download.screen.ClassicDownloadScreenRouteKt;
import com.miami.game.ui.classic.home.ClassicHomeRouteKt;
import com.miami.game.ui.classic.notifications.ClassicNotificationsRouteKt;
import com.miami.game.ui.classic.select.server.ClassicSelectServerRouteKt;
import com.miami.game.ui.classic.settings.ClassicSettingsRouteKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a©\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032-\u0010\u0004\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u00052/\u0010\n\u001a+\u0012!\u0012\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00010\u00052-\u0010\r\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u00052-\u0010\u000e\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u00052B\u0010\u000f\u001a>\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0012\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u0010H\u0007b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u0002\u0010\u0013\u001a³\u0002\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032-\u0010\u0004\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u00052/\u0010\n\u001a+\u0012!\u0012\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00010\u00052-\u0010\r\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u00052-\u0010\u000e\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u00052B\u0010\u000f\u001a>\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0012\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u00102\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0003b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u0002\u0010\u001b¨\u0006\u001c"}, d2 = {"MainRoute", "", "component", "Lcom/miami/game/core/app/root/nav/main/MainComponent;", "onViceCityEnable", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "onComplete", "onViceCityInspectBeforeDisable", "", "onResult", "onViceCityKeep", "onViceCityDelete", "onSeasonSelect", "Lkotlin/Function2;", "", "seasonTag", "(Lcom/miami/game/core/app/root/nav/main/MainComponent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "Children", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/miami/game/core/app/root/nav/main/MainComponent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app-root"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class MainRouteKt {
    static final Unit Children$lambda$1(MainComponent mainComponent, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function2 function2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        Children(mainComponent, function1, function12, function13, function14, function2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit MainRoute$lambda$0(MainComponent mainComponent, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function2 function2, int i, Composer composer, int i2) {
        MainRoute(mainComponent, function1, function12, function13, function14, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MainRoute(final MainComponent component, final Function1<? super Function1<? super Boolean, Unit>, Unit> onViceCityEnable, final Function1<? super Function1<? super Long, Unit>, Unit> onViceCityInspectBeforeDisable, final Function1<? super Function1<? super Boolean, Unit>, Unit> onViceCityKeep, final Function1<? super Function1<? super Boolean, Unit>, Unit> onViceCityDelete, final Function2<? super String, ? super Function1<? super Boolean, Unit>, Unit> onSeasonSelect, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(onViceCityEnable, "onViceCityEnable");
        Intrinsics.checkNotNullParameter(onViceCityInspectBeforeDisable, "onViceCityInspectBeforeDisable");
        Intrinsics.checkNotNullParameter(onViceCityKeep, "onViceCityKeep");
        Intrinsics.checkNotNullParameter(onViceCityDelete, "onViceCityDelete");
        Intrinsics.checkNotNullParameter(onSeasonSelect, "onSeasonSelect");
        Composer startRestartGroup = composer.startRestartGroup(1706077043);
        ComposerKt.sourceInformation(startRestartGroup, "C(MainRoute)N(component,onViceCityEnable,onViceCityInspectBeforeDisable,onViceCityKeep,onViceCityDelete,onSeasonSelect)30@1578L291:MainRoute.kt#bpdw87");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(component) : startRestartGroup.changedInstance(component) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onViceCityEnable) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changedInstance(onViceCityInspectBeforeDisable) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(onViceCityKeep) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(onViceCityDelete) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(onSeasonSelect) ? 131072 : 65536;
        }
        if (!startRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1706077043, i2, -1, "com.miami.game.ui.app.root.MainRoute (MainRoute.kt:29)");
            }
            Children(component, onViceCityEnable, onViceCityInspectBeforeDisable, onViceCityKeep, onViceCityDelete, onSeasonSelect, null, startRestartGroup, MainComponent.$stable | (i2 & 14) | (i2 & 112) | (i2 & 896) | (i2 & 7168) | (57344 & i2) | (i2 & 458752), 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() {
                @Override
                public final Object invoke(Object obj, Object obj2) {
                    return MainRouteKt.MainRoute$lambda$0(MainComponent.this, onViceCityEnable, onViceCityInspectBeforeDisable, onViceCityKeep, onViceCityDelete, onSeasonSelect, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void Children(final com.miami.game.core.app.root.nav.main.MainComponent r18, final kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, kotlin.Unit> r19, final kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit>, kotlin.Unit> r20, final kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, kotlin.Unit> r21, final kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, kotlin.Unit> r22, final kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, kotlin.Unit> r23, androidx.compose.ui.Modifier r24, androidx.compose.runtime.Composer r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.ui.app.root.MainRouteKt.Children(com.miami.game.core.app.root.nav.main.MainComponent, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit Children$lambda$0(final MainComponent mainComponent, final Function1 function1, final Function1 function12, final Function1 function13, final Function1 function14, final Function2 function2, PaddingValues it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)58@2526L2509,54@2405L2630,115@5172L2196,111@5045L2323:MainRoute.kt#bpdw87");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1122872946, i, -1, "com.miami.game.ui.app.root.Children.<anonymous> (MainRoute.kt:54)");
            }
            ChildrenKt.Children(mainComponent.getStack(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), (StackAnimation) null, ComposableLambdaKt.rememberComposableLambda(-1670601839, true, new Function3() {
                @Override
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Children$lambda$0$0;
                    Children$lambda$0$0 = MainRouteKt.Children$lambda$0$0(MainComponent.this, function1, function12, function13, function14, function2, (Child.Created) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Children$lambda$0$0;
                }
            }, composer, 54), composer, 3120, 4);
            ChildrenKt.Children(mainComponent.getStackDialog(), SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), (StackAnimation) null, ComposableLambdaKt.rememberComposableLambda(-272493702, true, new Function3() {
                @Override
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Children$lambda$0$1;
                    Children$lambda$0$1 = MainRouteKt.Children$lambda$0$1(MainComponent.this, (Child.Created) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Children$lambda$0$1;
                }
            }, composer, 54), composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit Children$lambda$0$0(MainComponent mainComponent, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function2 function2, Child.Created it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it):MainRoute.kt#bpdw87");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1670601839, i, -1, "com.miami.game.ui.app.root.Children.<anonymous>.<anonymous> (MainRoute.kt:59)");
        }
        MainComponent.Child child = (MainComponent.Child) it.getInstance();
        if (child instanceof MainComponent.Child.Home) {
            composer.startReplaceGroup(1181777235);
            ComposerKt.sourceInformation(composer, "63@2758L29,64@2839L34,65@2926L35,66@3011L32,67@3096L35,68@3188L44,69@3283L39,61@2642L702");
            HomeComponent component = ((MainComponent.Child.Home) child).getComponent();
            ComposerKt.sourceInformationMarkerStart(composer, 869408878, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$1$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new MainRouteKt$Children$1$1$1$1(mainComponent);
                composer.updateRememberedValue(rememberedValue);
            }
            KFunction kFunction = (KFunction) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 869411475, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$1$2$1 rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.Companion.getEmpty()) {
                rememberedValue2 = new MainRouteKt$Children$1$1$2$1(mainComponent);
                composer.updateRememberedValue(rememberedValue2);
            }
            KFunction kFunction2 = (KFunction) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 869414260, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$1$3$1 rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.Companion.getEmpty()) {
                rememberedValue3 = new MainRouteKt$Children$1$1$3$1(mainComponent);
                composer.updateRememberedValue(rememberedValue3);
            }
            KFunction kFunction3 = (KFunction) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 869416977, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance4 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$1$4$1 rememberedValue4 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.Companion.getEmpty()) {
                rememberedValue4 = new MainRouteKt$Children$1$1$4$1(mainComponent);
                composer.updateRememberedValue(rememberedValue4);
            }
            KFunction kFunction4 = (KFunction) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 869419700, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance5 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$1$5$1 rememberedValue5 = composer.rememberedValue();
            if (changedInstance5 || rememberedValue5 == Composer.Companion.getEmpty()) {
                rememberedValue5 = new MainRouteKt$Children$1$1$5$1(mainComponent);
                composer.updateRememberedValue(rememberedValue5);
            }
            KFunction kFunction5 = (KFunction) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 869422653, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance6 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$1$6$1 rememberedValue6 = composer.rememberedValue();
            if (changedInstance6 || rememberedValue6 == Composer.Companion.getEmpty()) {
                rememberedValue6 = new MainRouteKt$Children$1$1$6$1(mainComponent);
                composer.updateRememberedValue(rememberedValue6);
            }
            KFunction kFunction6 = (KFunction) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 869425688, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance7 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$1$7$1 rememberedValue7 = composer.rememberedValue();
            if (changedInstance7 || rememberedValue7 == Composer.Companion.getEmpty()) {
                rememberedValue7 = new MainRouteKt$Children$1$1$7$1(mainComponent);
                composer.updateRememberedValue(rememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ClassicHomeRouteKt.ClassicHomeRoute(component, (Function0) kFunction, (Function0) kFunction2, (Function0) kFunction6, (Function1) kFunction3, (Function0) kFunction5, (Function2) kFunction4, (Function0) ((KFunction) rememberedValue7), composer, HomeComponent.$stable);
            composer.endReplaceGroup();
        } else if (child instanceof MainComponent.Child.SelectServer) {
            composer.startReplaceGroup(1182553196);
            ComposerKt.sourceInformation(composer, "76@3559L25,74@3441L165");
            SelectServerComponent component2 = ((MainComponent.Child.SelectServer) child).getComponent();
            ComposerKt.sourceInformationMarkerStart(composer, 869434506, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance8 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$1$8$1 rememberedValue8 = composer.rememberedValue();
            if (changedInstance8 || rememberedValue8 == Composer.Companion.getEmpty()) {
                rememberedValue8 = new MainRouteKt$Children$1$1$8$1(mainComponent);
                composer.updateRememberedValue(rememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ClassicSelectServerRouteKt.ClassicSelectServerRoute((Function0) ((KFunction) rememberedValue8), component2, composer, SelectServerComponent.$stable << 3);
            composer.endReplaceGroup();
        } else if (child instanceof MainComponent.Child.Settings) {
            composer.startReplaceGroup(1182829747);
            ComposerKt.sourceInformation(composer, "83@3812L23,84@3882L35,85@3965L44,86@4055L42,87@4144L37,81@3699L830");
            SettingsComponent component3 = ((MainComponent.Child.Settings) child).getComponent();
            ComposerKt.sourceInformationMarkerStart(composer, 869442600, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance9 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$1$9$1 rememberedValue9 = composer.rememberedValue();
            if (changedInstance9 || rememberedValue9 == Composer.Companion.getEmpty()) {
                rememberedValue9 = new MainRouteKt$Children$1$1$9$1(mainComponent);
                composer.updateRememberedValue(rememberedValue9);
            }
            KFunction kFunction7 = (KFunction) rememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 869444852, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance10 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$1$10$1 rememberedValue10 = composer.rememberedValue();
            if (changedInstance10 || rememberedValue10 == Composer.Companion.getEmpty()) {
                rememberedValue10 = new MainRouteKt$Children$1$1$10$1(mainComponent);
                composer.updateRememberedValue(rememberedValue10);
            }
            KFunction kFunction8 = (KFunction) rememberedValue10;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 869447517, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance11 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$1$11$1 rememberedValue11 = composer.rememberedValue();
            if (changedInstance11 || rememberedValue11 == Composer.Companion.getEmpty()) {
                rememberedValue11 = new MainRouteKt$Children$1$1$11$1(mainComponent);
                composer.updateRememberedValue(rememberedValue11);
            }
            KFunction kFunction9 = (KFunction) rememberedValue11;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 869450395, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance12 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$1$12$1 rememberedValue12 = composer.rememberedValue();
            if (changedInstance12 || rememberedValue12 == Composer.Companion.getEmpty()) {
                rememberedValue12 = new MainRouteKt$Children$1$1$12$1(mainComponent);
                composer.updateRememberedValue(rememberedValue12);
            }
            KFunction kFunction10 = (KFunction) rememberedValue12;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 869453238, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance13 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$1$13$1 rememberedValue13 = composer.rememberedValue();
            if (changedInstance13 || rememberedValue13 == Composer.Companion.getEmpty()) {
                rememberedValue13 = new MainRouteKt$Children$1$1$13$1(mainComponent);
                composer.updateRememberedValue(rememberedValue13);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ClassicSettingsRouteKt.ClassicSettingsRoute(component3, (Function0) kFunction7, (Function0) kFunction9, (Function0) kFunction10, (Function0) kFunction8, (Function1) ((KFunction) rememberedValue13), function1, function12, function13, function14, function2, composer, SettingsComponent.$stable, 0);
            composer.endReplaceGroup();
        } else if (child instanceof MainComponent.Child.DownloadScreen) {
            composer.startReplaceGroup(1183708163);
            ComposerKt.sourceInformation(composer, "97@4628L102");
            ClassicDownloadScreenRouteKt.ClassicDownloadScreenRoute(((MainComponent.Child.DownloadScreen) child).getComponent(), composer, DownloadScreenComponent.$stable);
            composer.endReplaceGroup();
        } else if (!(child instanceof MainComponent.Child.Notification)) {
            composer.startReplaceGroup(869404358);
            composer.endReplaceGroup();
            throw new NoWhenBranchMatchedException();
        } else {
            composer.startReplaceGroup(1183928139);
            ComposerKt.sourceInformation(composer, "105@4946L25,103@4827L166");
            NotificationsComponent component4 = ((MainComponent.Child.Notification) child).getComponent();
            ComposerKt.sourceInformationMarkerStart(composer, 869478890, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance14 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$1$14$1 rememberedValue14 = composer.rememberedValue();
            if (changedInstance14 || rememberedValue14 == Composer.Companion.getEmpty()) {
                rememberedValue14 = new MainRouteKt$Children$1$1$14$1(mainComponent);
                composer.updateRememberedValue(rememberedValue14);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ClassicNotificationsRouteKt.ClassicNotificationsRoute((Function0) ((KFunction) rememberedValue14), component4, composer, NotificationsComponent.$stable << 3);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit Children$lambda$0$1(MainComponent mainComponent, Child.Created it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it):MainRoute.kt#bpdw87");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-272493702, i, -1, "com.miami.game.ui.app.root.Children.<anonymous>.<anonymous> (MainRoute.kt:116)");
        }
        MainComponent.DialogChild dialogChild = (MainComponent.DialogChild) it.getInstance();
        if (Intrinsics.areEqual(dialogChild, MainComponent.DialogChild.EMPTY.INSTANCE)) {
            composer.startReplaceGroup(-371589035);
            composer.endReplaceGroup();
        } else if (dialogChild instanceof MainComponent.DialogChild.DownloadCache) {
            composer.startReplaceGroup(-371498112);
            ComposerKt.sourceInformation(composer, "123@5491L29,124@5573L35,121@5375L256");
            CommonDialogComponent component = ((MainComponent.DialogChild.DownloadCache) dialogChild).getComponent();
            ComposerKt.sourceInformationMarkerStart(composer, 126567671, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$2$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new MainRouteKt$Children$1$2$1$1(mainComponent);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0 function0 = (Function0) ((KFunction) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, 126570301, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$2$2$1 rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.Companion.getEmpty()) {
                rememberedValue2 = new MainRouteKt$Children$1$2$2$1(mainComponent);
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ClassicDialogsRoutesKt.ClassicSetupDialogRoute(component, function0, (Function0) ((KFunction) rememberedValue2), composer, CommonDialogComponent.$stable);
            composer.endReplaceGroup();
        } else if (dialogChild instanceof MainComponent.DialogChild.RepairGameError) {
            composer.startReplaceGroup(-371140341);
            ComposerKt.sourceInformation(composer, "130@5862L29,131@5929L29,128@5736L245");
            CommonDialogComponent component2 = ((MainComponent.DialogChild.RepairGameError) dialogChild).getComponent();
            ComposerKt.sourceInformationMarkerStart(composer, 126579543, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$2$3$1 rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.Companion.getEmpty()) {
                rememberedValue3 = new MainRouteKt$Children$1$2$3$1(mainComponent);
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0 function02 = (Function0) ((KFunction) rememberedValue3);
            ComposerKt.sourceInformationMarkerStart(composer, 126581687, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance4 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$2$4$1 rememberedValue4 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.Companion.getEmpty()) {
                rememberedValue4 = new MainRouteKt$Children$1$2$4$1(mainComponent);
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ClassicDialogsRoutesKt.ClassicRepairGameErrorDialogRoute(component2, function02, (Function0) ((KFunction) rememberedValue4), composer, CommonDialogComponent.$stable);
            composer.endReplaceGroup();
        } else if (dialogChild instanceof MainComponent.DialogChild.RepairGameSuccess) {
            composer.startReplaceGroup(-370791095);
            ComposerKt.sourceInformation(composer, "137@6216L29,138@6283L29,135@6088L247");
            CommonDialogComponent component3 = ((MainComponent.DialogChild.RepairGameSuccess) dialogChild).getComponent();
            ComposerKt.sourceInformationMarkerStart(composer, 126590871, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance5 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$2$5$1 rememberedValue5 = composer.rememberedValue();
            if (changedInstance5 || rememberedValue5 == Composer.Companion.getEmpty()) {
                rememberedValue5 = new MainRouteKt$Children$1$2$5$1(mainComponent);
                composer.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0 function03 = (Function0) ((KFunction) rememberedValue5);
            ComposerKt.sourceInformationMarkerStart(composer, 126593015, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance6 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$2$6$1 rememberedValue6 = composer.rememberedValue();
            if (changedInstance6 || rememberedValue6 == Composer.Companion.getEmpty()) {
                rememberedValue6 = new MainRouteKt$Children$1$2$6$1(mainComponent);
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ClassicDialogsRoutesKt.ClassicRepairGameSuccessDialogRoute(component3, function03, (Function0) ((KFunction) rememberedValue6), composer, CommonDialogComponent.$stable);
            composer.endReplaceGroup();
        } else if (dialogChild instanceof MainComponent.DialogChild.ErrorNoNetwork) {
            composer.startReplaceGroup(-370444329);
            ComposerKt.sourceInformation(composer, "144@6564L2,145@6602L16,142@6439L201");
            ErrorDialogComponent component4 = ((MainComponent.DialogChild.ErrorNoNetwork) dialogChild).getComponent();
            ComposerKt.sourceInformationMarkerStart(composer, 126601980, "CC(remember):MainRoute.kt#9igjgp");
            Object rememberedValue7 = composer.rememberedValue();
            if (rememberedValue7 == Composer.Companion.getEmpty()) {
                rememberedValue7 = new Function0() {
                    @Override
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            Function0 function04 = (Function0) rememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 126603210, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance7 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$2$8$1 rememberedValue8 = composer.rememberedValue();
            if (changedInstance7 || rememberedValue8 == Composer.Companion.getEmpty()) {
                rememberedValue8 = new MainRouteKt$Children$1$2$8$1(mainComponent);
                composer.updateRememberedValue(rememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ClassicDialogsRoutesKt.ClassicNoNetworkErrorDialogRoute(component4, function04, (Function0) ((KFunction) rememberedValue8), composer, ErrorDialogComponent.$stable | 48);
            composer.endReplaceGroup();
        } else if (dialogChild instanceof MainComponent.DialogChild.RepairGameDialog) {
            composer.startReplaceGroup(-370136251);
            ComposerKt.sourceInformation(composer, "152@6868L29,153@6935L35,154@7006L2,150@6747L283");
            ErrorDialogComponent component5 = ((MainComponent.DialogChild.RepairGameDialog) dialogChild).getComponent();
            ComposerKt.sourceInformationMarkerStart(composer, 126611735, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance8 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$2$9$1 rememberedValue9 = composer.rememberedValue();
            if (changedInstance8 || rememberedValue9 == Composer.Companion.getEmpty()) {
                rememberedValue9 = new MainRouteKt$Children$1$2$9$1(mainComponent);
                composer.updateRememberedValue(rememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0 function05 = (Function0) ((KFunction) rememberedValue9);
            ComposerKt.sourceInformationMarkerStart(composer, 126613885, "CC(remember):MainRoute.kt#9igjgp");
            boolean changedInstance9 = composer.changedInstance(mainComponent);
            MainRouteKt$Children$1$2$10$1 rememberedValue10 = composer.rememberedValue();
            if (changedInstance9 || rememberedValue10 == Composer.Companion.getEmpty()) {
                rememberedValue10 = new MainRouteKt$Children$1$2$10$1(mainComponent);
                composer.updateRememberedValue(rememberedValue10);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0 function06 = (Function0) ((KFunction) rememberedValue10);
            ComposerKt.sourceInformationMarkerStart(composer, 126616124, "CC(remember):MainRoute.kt#9igjgp");
            Object rememberedValue11 = composer.rememberedValue();
            if (rememberedValue11 == Composer.Companion.getEmpty()) {
                rememberedValue11 = new Function0() {
                    @Override
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue11);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ClassicDialogsRoutesKt.ClassicRepairGameDialogRoute(component5, function05, function06, (Function0) rememberedValue11, composer, ErrorDialogComponent.$stable | 3072);
            composer.endReplaceGroup();
        } else if (!(dialogChild instanceof MainComponent.DialogChild.ErrorActivity)) {
            composer.startReplaceGroup(126560054);
            composer.endReplaceGroup();
            throw new NoWhenBranchMatchedException();
        } else {
            composer.startReplaceGroup(-369755168);
            ComposerKt.sourceInformation(composer, "161@7262L3,162@7301L3,159@7134L192");
            ErrorDialogComponent component6 = ((MainComponent.DialogChild.ErrorActivity) dialogChild).getComponent();
            ComposerKt.sourceInformationMarkerStart(composer, 126624317, "CC(remember):MainRoute.kt#9igjgp");
            Object rememberedValue12 = composer.rememberedValue();
            if (rememberedValue12 == Composer.Companion.getEmpty()) {
                rememberedValue12 = new Function0() {
                    @Override
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue12);
            }
            Function0 function07 = (Function0) rememberedValue12;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 126625565, "CC(remember):MainRoute.kt#9igjgp");
            Object rememberedValue13 = composer.rememberedValue();
            if (rememberedValue13 == Composer.Companion.getEmpty()) {
                rememberedValue13 = new Function0() {
                    @Override
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue13);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ClassicDialogsRoutesKt.ClassicErrorDialogFromActivityRoute(component6, function07, (Function0) rememberedValue13, composer, ErrorDialogComponent.$stable | 432, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}

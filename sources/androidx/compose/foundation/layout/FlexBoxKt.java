package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.FlexWrap;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Density;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
@Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a@\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u001c\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\t¢\u0006\u0002\b\nH\u0087\b¢\u0006\u0002\u0010\u000b\u001a\u001b\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0001¢\u0006\u0002\u0010\u0010\u001aF\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u00122\u001d\u0010\u0019\u001a\u0019\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u001a¢\u0006\u0002\b\nH\u0082\b\u001ae\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u001c\u001a\u00020\u00122\u001d\u0010\u0019\u001a\u0019\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u001a¢\u0006\u0002\b\n2\u001d\u0010\u001d\u001a\u0019\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u001a¢\u0006\u0002\b\nH\u0082\b\u001aR\u0010\"\u001a\u00020\u0001\"\u0004\b\u0000\u0010#*\u0012\u0012\u0004\u0012\u0002H#0$j\b\u0012\u0004\u0012\u0002H#`%2\u0006\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00122\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u0002H#\u0012\u0004\u0012\u00020\u00010\u0007H\u0082\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0003\u001aR\u0010)\u001a\u00020\u0012\"\u0004\b\u0000\u0010#*\u0012\u0012\u0004\u0012\u0002H#0$j\b\u0012\u0004\u0012\u0002H#`%2\u0006\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00122\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u0002H#\u0012\u0004\u0012\u00020\u00120\u0007H\u0082\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0003\"\u0014\u0010\u001e\u001a\u00020\u001fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006+"}, d2 = {"FlexBox", "", "modifier", "Landroidx/compose/ui/Modifier;", "config", "Landroidx/compose/foundation/layout/FlexBoxConfig;", FirebaseAnalytics.Param.CONTENT, "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/FlexBoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/FlexBoxConfig;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "flexMultiContentMeasurePolicy", "Landroidx/compose/ui/layout/MeasurePolicy;", "flexBoxConfigState", "Landroidx/compose/runtime/State;", "(Landroidx/compose/runtime/State;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;", "intrinsicMainAxisSize", "", "flexBoxConfig", "Landroidx/compose/foundation/layout/ResolvedFlexBoxConfig;", "measurables", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "crossAxisAvailable", "mainAxisSize", "Lkotlin/Function2;", "intrinsicCrossAxisSize", "mainAxisAvailable", "crossAxisSize", "DefaultDensity", "Landroidx/compose/ui/unit/Density;", "getDefaultDensity", "()Landroidx/compose/ui/unit/Density;", "fastForEachUntil", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "fromIndex", "toIndex", "action", "fastSumBy", "selector", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FlexBoxKt {
    private static final Density DefaultDensity = new Density() {
        private final float density = 1.0f;
        private final float fontScale = 1.0f;

        @Override
        public float getDensity() {
            return this.density;
        }

        @Override
        public float getFontScale() {
            return this.fontScale;
        }
    };

    public static final void FlexBox(Modifier modifier, FlexBoxConfig flexBoxConfig, Function3<? super FlexBoxScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, int i, int i2) {
        ComposerKt.sourceInformationMarkerStart(composer, -2044607503, "CC(FlexBox)N(modifier,config,content)138@7604L28,142@7752L65,139@7637L187:FlexBox.kt#2w3rfo");
        if ((i2 & 1) != 0) {
            modifier = Modifier.Companion;
        }
        if ((i2 & 2) != 0) {
            flexBoxConfig = FlexBoxConfig.Companion;
        }
        int i3 = i >> 3;
        MeasurePolicy flexMultiContentMeasurePolicy = flexMultiContentMeasurePolicy(SnapshotStateKt.rememberUpdatedState(flexBoxConfig, composer, i3 & 14), composer, 0);
        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, modifier);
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
        Updater.m4475setimpl(m4467constructorimpl, flexMultiContentMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.m4475setimpl(m4467constructorimpl, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Updater.m4475setimpl(m4467constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
        Updater.m4473reconcileimpl(m4467constructorimpl, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
        Updater.m4475setimpl(m4467constructorimpl, materializeModifier, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -1802593205, "C141@7715L9:FlexBox.kt#2w3rfo");
        function3.invoke(FlexBoxScopeInstance.INSTANCE, composer, Integer.valueOf((i3 & 112) | 6));
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
    }

    public static final MeasurePolicy flexMultiContentMeasurePolicy(State<? extends FlexBoxConfig> state, Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 958632450, "C(flexMultiContentMeasurePolicy)N(flexBoxConfigState)157@8149L106:FlexBox.kt#2w3rfo");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(958632450, i, -1, "androidx.compose.foundation.layout.flexMultiContentMeasurePolicy (FlexBox.kt:156)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 2122786732, "CC(remember):FlexBox.kt#9igjgp");
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(state)) || (i & 6) == 4;
        Object rememberedValue = composer.rememberedValue();
        if (z || rememberedValue == Composer.Companion.getEmpty()) {
            rememberedValue = new FlexBoxMeasurePolicy(state);
            composer.updateRememberedValue(rememberedValue);
        }
        FlexBoxMeasurePolicy flexBoxMeasurePolicy = (FlexBoxMeasurePolicy) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return flexBoxMeasurePolicy;
    }

    private static final int intrinsicMainAxisSize(ResolvedFlexBoxConfig resolvedFlexBoxConfig, List<? extends IntrinsicMeasurable> list, int i, Function2<? super IntrinsicMeasurable, ? super Integer, Integer> function2) {
        if (list.isEmpty()) {
            return 0;
        }
        int mainAxisGap = resolvedFlexBoxConfig.mainAxisGap();
        int m1081getWrap7ziDAWk$foundation_layout = resolvedFlexBoxConfig.m1081getWrap7ziDAWk$foundation_layout();
        FlexWrap.Companion companion = FlexWrap.Companion;
        if (!FlexWrap.m886equalsimpl0(m1081getWrap7ziDAWk$foundation_layout, FlexWrap.m884constructorimpl(1))) {
            int m1081getWrap7ziDAWk$foundation_layout2 = resolvedFlexBoxConfig.m1081getWrap7ziDAWk$foundation_layout();
            FlexWrap.Companion companion2 = FlexWrap.Companion;
            if (!FlexWrap.m886equalsimpl0(m1081getWrap7ziDAWk$foundation_layout2, FlexWrap.m884constructorimpl(2))) {
                int size = list.size();
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    i2 += function2.invoke(list.get(i3), Integer.valueOf(i)).intValue();
                }
                return i2 + (RangesKt.coerceAtLeast(list.size() - 1, 0) * mainAxisGap);
            }
        }
        int size2 = list.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size2; i5++) {
            i4 = Math.max(i4, function2.invoke(list.get(i5), Integer.valueOf(i)).intValue());
        }
        return i4;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final int intrinsicCrossAxisSize(androidx.compose.foundation.layout.ResolvedFlexBoxConfig r11, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r12, int r13, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.IntrinsicMeasurable, ? super java.lang.Integer, java.lang.Integer> r14, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.IntrinsicMeasurable, ? super java.lang.Integer, java.lang.Integer> r15) {
        /*
            boolean r0 = r12.isEmpty()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r11.mainAxisGap()
            int r2 = r11.crossAxisGap()
            r3 = r12
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            r4 = r1
            r5 = r4
            r6 = r5
        L1a:
            if (r1 >= r3) goto L78
            java.lang.Object r7 = r12.get(r1)
            androidx.compose.ui.layout.IntrinsicMeasurable r7 = (androidx.compose.ui.layout.IntrinsicMeasurable) r7
            r8 = 2147483647(0x7fffffff, float:NaN)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object r8 = r14.invoke(r7, r8)
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            java.lang.Object r7 = r15.invoke(r7, r9)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            int r9 = r11.m1081getWrap7ziDAWk$foundation_layout()
            androidx.compose.foundation.layout.FlexWrap$Companion r10 = androidx.compose.foundation.layout.FlexWrap.Companion
            r10 = 1
            int r10 = androidx.compose.foundation.layout.FlexWrap.m884constructorimpl(r10)
            boolean r9 = androidx.compose.foundation.layout.FlexWrap.m886equalsimpl0(r9, r10)
            if (r9 != 0) goto L63
            int r9 = r11.m1081getWrap7ziDAWk$foundation_layout()
            androidx.compose.foundation.layout.FlexWrap$Companion r10 = androidx.compose.foundation.layout.FlexWrap.Companion
            r10 = 2
            int r10 = androidx.compose.foundation.layout.FlexWrap.m884constructorimpl(r10)
            boolean r9 = androidx.compose.foundation.layout.FlexWrap.m886equalsimpl0(r9, r10)
            if (r9 == 0) goto L6f
        L63:
            if (r6 == 0) goto L6f
            int r9 = r6 + r8
            if (r9 <= r13) goto L6f
            int r5 = r5 + r2
            int r4 = r4 + r5
            int r8 = r8 + r0
            r5 = r7
            r6 = r8
            goto L75
        L6f:
            int r8 = r8 + r0
            int r6 = r6 + r8
            int r5 = java.lang.Math.max(r5, r7)
        L75:
            int r1 = r1 + 1
            goto L1a
        L78:
            int r4 = r4 + r5
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlexBoxKt.intrinsicCrossAxisSize(androidx.compose.foundation.layout.ResolvedFlexBoxConfig, java.util.List, int, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2):int");
    }

    public static final Density getDefaultDensity() {
        return DefaultDensity;
    }

    private static final <T> void fastForEachUntil(ArrayList<T> arrayList, int i, int i2, Function1<? super T, Unit> function1) {
        if (i < 0 || i > arrayList.size()) {
            throw new IndexOutOfBoundsException("fromIndex (" + i + ") is out of bounds [0, " + arrayList.size() + AbstractJsonLexerKt.END_LIST);
        }
        if (i2 < 0 || i2 > arrayList.size()) {
            throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is out of bounds [0, " + arrayList.size() + AbstractJsonLexerKt.END_LIST);
        }
        while (i < i2) {
            function1.invoke(arrayList.get(i));
            i++;
        }
    }

    private static final <T> int fastSumBy(ArrayList<T> arrayList, int i, int i2, Function1<? super T, Integer> function1) {
        if (i < 0 || i > arrayList.size()) {
            throw new IndexOutOfBoundsException("fromIndex (" + i + ") is out of bounds [0, " + arrayList.size() + AbstractJsonLexerKt.END_LIST);
        }
        if (i2 < 0 || i2 > arrayList.size()) {
            throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is out of bounds [0, " + arrayList.size() + AbstractJsonLexerKt.END_LIST);
        }
        int i3 = 0;
        while (i < i2) {
            i3 += function1.invoke(arrayList.get(i)).intValue();
            i++;
        }
        return i3;
    }
}

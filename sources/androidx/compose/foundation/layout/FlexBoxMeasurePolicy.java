package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.FlexAlignContent;
import androidx.compose.foundation.layout.FlexAlignItems;
import androidx.compose.foundation.layout.FlexAlignSelf;
import androidx.compose.foundation.layout.FlexWrap;
import androidx.compose.runtime.State;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\t\u001a\u00020\n*\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J9\u0010\u0013\u001a\u00020\n*\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019Jl\u0010\u001a\u001a\u00020\u001b*\u00020\u001c2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u001ej\b\u0012\u0004\u0012\u00020\u001f` 2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\"0\u001ej\b\u0012\u0004\u0012\u00020\"` 2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J+\u0010)\u001a\u00020\"*\u00020\u000b2\u0006\u0010*\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b+\u0010,J\u001b\u0010-\u001a\u00020\u0017*\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b.\u0010/Jt\u00100\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u001ej\b\u0012\u0004\u0012\u00020\u001f` 2\u0006\u0010\u0014\u001a\u00020\b2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\"0\u001ej\b\u0012\u0004\u0012\u00020\"` 2\u0006\u0010\u000f\u001a\u00020\u00152\u0006\u0010(\u001a\u00020&2\u0006\u00101\u001a\u00020&2\u0006\u00102\u001a\u00020\u00172\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u001b04H\u0082\b¢\u0006\u0004\b5\u00106JW\u00107\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u001f2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\"0\u001ej\b\u0012\u0004\u0012\u00020\"` 2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u00109\u001a\u00020&2\u0006\u00102\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00152\u0006\u0010:\u001a\u00020&H\u0002¢\u0006\u0004\b;\u0010<JP\u0010=\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u00172\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\"0\u001ej\b\u0012\u0004\u0012\u00020\"` 2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010>\u001a\u00020&2\u0006\u0010?\u001a\u00020&2\u0006\u0010@\u001a\u00020&2\u0006\u0010A\u001a\u00020&H\u0002JG\u0010B\u001a\u00020&2\u0006\u0010\u0014\u001a\u00020\b2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u001ej\b\u0012\u0004\u0012\u00020\u001f` 2\u0006\u0010\u000f\u001a\u00020\u00152\u0006\u0010C\u001a\u00020&2\u0006\u00101\u001a\u00020&H\u0002¢\u0006\u0004\bD\u0010EJ_\u0010F\u001a\u00020&2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u001ej\b\u0012\u0004\u0012\u00020\u001f` 2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\"0\u001ej\b\u0012\u0004\u0012\u00020\"` 2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010C\u001a\u00020&2\u0006\u00102\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0015H\u0002¢\u0006\u0004\bG\u0010HJ@\u0010I\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010J\u001a\u00020&2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u001ej\b\u0012\u0004\u0012\u00020\u001f` 2\u0006\u0010C\u001a\u00020&2\u0006\u00101\u001a\u00020&H\u0002J$\u0010K\u001a\u00020&*\u0012\u0012\u0004\u0012\u00020\u001f0\u001ej\b\u0012\u0004\u0012\u00020\u001f` 2\u0006\u0010L\u001a\u00020\u0017H\u0002JH\u0010M\u001a\u00020\u001b2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\"0\u001ej\b\u0012\u0004\u0012\u00020\"` 2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010A\u001a\u00020&2\u0006\u00108\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020&2\u0006\u0010N\u001a\u00020\u0017H\u0002J?\u0010O\u001a\u00020&2\u0006\u0010P\u001a\u00020\"2\u0006\u0010Q\u001a\u00020&2\u0006\u0010R\u001a\u00020&2\u0006\u0010S\u001a\u00020&2\u0006\u0010T\u001a\u00020&2\u0006\u0010U\u001a\u00020VH\u0002¢\u0006\u0004\bW\u0010XJ\u0018\u0010Y\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010#\u001a\u00020$H\u0002J8\u0010Z\u001a\u00020\u001b2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\"0\u001ej\b\u0012\u0004\u0012\u00020\"` 2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u00108\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020&H\u0002J0\u0010[\u001a\u00020&2\u0006\u0010\\\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010T\u001a\u00020&2\u0006\u0010]\u001a\u00020\u00172\u0006\u0010:\u001a\u00020&H\u0002J\"\u0010^\u001a\u00020&*\u00020_2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020`0\r2\u0006\u0010a\u001a\u00020&H\u0016J\"\u0010b\u001a\u00020&*\u00020_2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020`0\r2\u0006\u0010c\u001a\u00020&H\u0016J\"\u0010d\u001a\u00020&*\u00020_2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020`0\r2\u0006\u0010a\u001a\u00020&H\u0016J\"\u0010e\u001a\u00020&*\u00020_2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020`0\r2\u0006\u0010c\u001a\u00020&H\u0016J'\u0010f\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010g\u001a\u00020h2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002¢\u0006\u0004\bi\u0010jR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006k"}, d2 = {"Landroidx/compose/foundation/layout/FlexBoxMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "flexBoxConfigState", "Landroidx/compose/runtime/State;", "Landroidx/compose/foundation/layout/FlexBoxConfig;", "<init>", "(Landroidx/compose/runtime/State;)V", "resolvedFlexBoxConfig", "Landroidx/compose/foundation/layout/ResolvedFlexBoxConfig;", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "measureFlexBox", "flexBoxConfig", "Landroidx/compose/foundation/layout/OrientationIndependentConstraints;", "isHorizontal", "", "measureFlexBox-w1Onq5I", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/foundation/layout/ResolvedFlexBoxConfig;Ljava/util/List;JZ)Landroidx/compose/ui/layout/MeasureResult;", "placeFlexItems", "", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "lines", "Ljava/util/ArrayList;", "Landroidx/compose/foundation/layout/FlexLine;", "Lkotlin/collections/ArrayList;", "items", "Landroidx/compose/foundation/layout/ResolvedFlexItemInfo;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutWidth", "", "layoutHeight", "mainAxisGap", "createFlexItem", "measurable", "createFlexItem-XsoA538", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;ZJ)Landroidx/compose/foundation/layout/ResolvedFlexItemInfo;", "needUpfrontCrossAxisCalculation", "needUpfrontCrossAxisCalculation-RMq0m1M", "(Landroidx/compose/foundation/layout/ResolvedFlexBoxConfig;J)Z", "buildFlexLines", "crossAxisGap", "needsUpfrontCrossAxisCalculation", "updateTotalCrossSize", "Lkotlin/Function1;", "buildFlexLines-JlE-8fw", "(Landroidx/compose/foundation/layout/ResolvedFlexBoxConfig;Ljava/util/ArrayList;JIIZLkotlin/jvm/functions/Function1;)Ljava/util/ArrayList;", "processFlexLine", FishingGameProtocol.RESULT_LINE, "currentLineHypotheticalMainAxisSize", "remainingCrossAxisSize", "processFlexLine-7gjidqw", "(Landroidx/compose/foundation/layout/FlexLine;Ljava/util/ArrayList;Landroidx/compose/foundation/layout/ResolvedFlexBoxConfig;IZJI)V", "resolveFlexibleLengths", "startIndex", "endIndex", "hypotheticalLineSize", "containerMainAxisSize", "applyAlignContentStretch", "totalLinesCrossSize", "applyAlignContentStretch-WWvErGg", "(Landroidx/compose/foundation/layout/ResolvedFlexBoxConfig;Ljava/util/ArrayList;JII)I", "measureFlexItems", "measureFlexItems-HjG58DU", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Landroidx/compose/foundation/layout/ResolvedFlexBoxConfig;IZJ)I", "calculateLineCrossPositions", "totalCrossAxisSpace", "totalCrossAxisSize", "isReverse", "positionItemsOnMainAxis", "isMainAxisReverse", "calculateItemCrossPosition", "flexConfig", "itemBaseline", "lineMaxAboveBaseline", "itemCrossAxisSize", "lineCrossAxisSize", "containerAlignItems", "Landroidx/compose/foundation/layout/FlexAlignItems;", "calculateItemCrossPosition-sT6f14c", "(Landroidx/compose/foundation/layout/ResolvedFlexItemInfo;IIIII)I", "isMainAxisReversedForLayout", "calculateLineCrossAxisSize", "measureItem", FishingGameProtocol.CATCH_TYPE_ITEM, "shouldStretch", "minIntrinsicWidth", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "height", "minIntrinsicHeight", "width", "maxIntrinsicWidth", "maxIntrinsicHeight", "resolveFlexBoxConfig", "density", "Landroidx/compose/ui/unit/Density;", "resolveFlexBoxConfig-3p2s80s", "(Landroidx/compose/foundation/layout/FlexBoxConfig;Landroidx/compose/ui/unit/Density;J)Landroidx/compose/foundation/layout/ResolvedFlexBoxConfig;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class FlexBoxMeasurePolicy implements MeasurePolicy {
    private final State<FlexBoxConfig> flexBoxConfigState;
    private final ResolvedFlexBoxConfig resolvedFlexBoxConfig = new ResolvedFlexBoxConfig();

    public FlexBoxMeasurePolicy(State<? extends FlexBoxConfig> state) {
        this.flexBoxConfigState = state;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.compose.ui.layout.MeasureResult mo41measure3p2s80s(androidx.compose.ui.layout.MeasureScope r9, java.util.List<? extends androidx.compose.ui.layout.Measurable> r10, long r11) {
        /*
            r8 = this;
            boolean r0 = r10.isEmpty()
            if (r0 == 0) goto L1c
            int r2 = androidx.compose.ui.unit.Constraints.m8115getMinWidthimpl(r11)
            int r3 = androidx.compose.ui.unit.Constraints.m8114getMinHeightimpl(r11)
            androidx.compose.foundation.layout.FlexBoxMeasurePolicy$$ExternalSyntheticLambda0 r5 = new androidx.compose.foundation.layout.FlexBoxMeasurePolicy$$ExternalSyntheticLambda0
            r5.<init>()
            r6 = 4
            r7 = 0
            r4 = 0
            r1 = r9
            androidx.compose.ui.layout.MeasureResult r8 = androidx.compose.ui.layout.MeasureScope.layout$default(r1, r2, r3, r4, r5, r6, r7)
            return r8
        L1c:
            r1 = r9
            androidx.compose.runtime.State<androidx.compose.foundation.layout.FlexBoxConfig> r9 = r8.flexBoxConfigState
            java.lang.Object r9 = r9.getValue()
            androidx.compose.foundation.layout.FlexBoxConfig r9 = (androidx.compose.foundation.layout.FlexBoxConfig) r9
            r0 = r1
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            androidx.compose.foundation.layout.ResolvedFlexBoxConfig r2 = r8.m855resolveFlexBoxConfig3p2s80s(r9, r0, r11)
            int r9 = r2.m1078getDirectionT4wFHC8$foundation_layout()
            androidx.compose.foundation.layout.FlexDirection$Companion r0 = androidx.compose.foundation.layout.FlexDirection.Companion
            r0 = 0
            int r3 = androidx.compose.foundation.layout.FlexDirection.m860constructorimpl(r0)
            boolean r9 = androidx.compose.foundation.layout.FlexDirection.m862equalsimpl0(r9, r3)
            r3 = 2
            if (r9 != 0) goto L52
            int r9 = r2.m1078getDirectionT4wFHC8$foundation_layout()
            androidx.compose.foundation.layout.FlexDirection$Companion r4 = androidx.compose.foundation.layout.FlexDirection.Companion
            int r4 = androidx.compose.foundation.layout.FlexDirection.m860constructorimpl(r3)
            boolean r9 = androidx.compose.foundation.layout.FlexDirection.m862equalsimpl0(r9, r4)
            if (r9 == 0) goto L4f
            goto L52
        L4f:
            androidx.compose.foundation.layout.LayoutOrientation r9 = androidx.compose.foundation.layout.LayoutOrientation.Vertical
            goto L54
        L52:
            androidx.compose.foundation.layout.LayoutOrientation r9 = androidx.compose.foundation.layout.LayoutOrientation.Horizontal
        L54:
            long r4 = androidx.compose.foundation.layout.OrientationIndependentConstraints.m1019constructorimpl(r11, r9)
            int r9 = r2.m1078getDirectionT4wFHC8$foundation_layout()
            androidx.compose.foundation.layout.FlexDirection$Companion r11 = androidx.compose.foundation.layout.FlexDirection.Companion
            int r11 = androidx.compose.foundation.layout.FlexDirection.m860constructorimpl(r0)
            boolean r9 = androidx.compose.foundation.layout.FlexDirection.m862equalsimpl0(r9, r11)
            if (r9 != 0) goto L78
            int r9 = r2.m1078getDirectionT4wFHC8$foundation_layout()
            androidx.compose.foundation.layout.FlexDirection$Companion r11 = androidx.compose.foundation.layout.FlexDirection.Companion
            int r11 = androidx.compose.foundation.layout.FlexDirection.m860constructorimpl(r3)
            boolean r9 = androidx.compose.foundation.layout.FlexDirection.m862equalsimpl0(r9, r11)
            if (r9 == 0) goto L79
        L78:
            r0 = 1
        L79:
            r3 = r10
            r6 = r0
            r0 = r8
            androidx.compose.ui.layout.MeasureResult r8 = r0.m851measureFlexBoxw1Onq5I(r1, r2, r3, r4, r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlexBoxMeasurePolicy.mo41measure3p2s80s(androidx.compose.ui.layout.MeasureScope, java.util.List, long):androidx.compose.ui.layout.MeasureResult");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final androidx.compose.ui.layout.MeasureResult m851measureFlexBoxw1Onq5I(final androidx.compose.ui.layout.MeasureScope r25, final androidx.compose.foundation.layout.ResolvedFlexBoxConfig r26, java.util.List<? extends androidx.compose.ui.layout.Measurable> r27, long r28, final boolean r30) {
        /*
            Method dump skipped, instructions count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlexBoxMeasurePolicy.m851measureFlexBoxw1Onq5I(androidx.compose.ui.layout.MeasureScope, androidx.compose.foundation.layout.ResolvedFlexBoxConfig, java.util.List, long, boolean):androidx.compose.ui.layout.MeasureResult");
    }

    static final Unit measureFlexBox_w1Onq5I$lambda$4(FlexBoxMeasurePolicy flexBoxMeasurePolicy, ArrayList arrayList, ArrayList arrayList2, MeasureScope measureScope, ResolvedFlexBoxConfig resolvedFlexBoxConfig, int i, int i2, int i3, boolean z, Placeable.PlacementScope placementScope) {
        flexBoxMeasurePolicy.placeFlexItems(placementScope, arrayList, arrayList2, measureScope.getLayoutDirection(), resolvedFlexBoxConfig, i, i2, i3, z);
        return Unit.INSTANCE;
    }

    private final void placeFlexItems(Placeable.PlacementScope placementScope, ArrayList<FlexLine> arrayList, ArrayList<ResolvedFlexItemInfo> arrayList2, LayoutDirection layoutDirection, ResolvedFlexBoxConfig resolvedFlexBoxConfig, int i, int i2, int i3, boolean z) {
        int crossPosition;
        int mainPosition;
        ArrayList<FlexLine> arrayList3 = arrayList;
        int size = arrayList3.size();
        for (int i4 = 0; i4 < size; i4++) {
            FlexLine flexLine = arrayList3.get(i4);
            positionItemsOnMainAxis(arrayList2, resolvedFlexBoxConfig, z ? i : i2, flexLine, i3, isMainAxisReversedForLayout(resolvedFlexBoxConfig, layoutDirection));
            int startIndex = flexLine.getStartIndex();
            int endIndex = flexLine.getEndIndex();
            if (startIndex < 0 || startIndex > arrayList2.size()) {
                throw new IndexOutOfBoundsException("fromIndex (" + startIndex + ") is out of bounds [0, " + arrayList2.size() + AbstractJsonLexerKt.END_LIST);
            }
            if (endIndex < 0 || endIndex > arrayList2.size()) {
                throw new IndexOutOfBoundsException("toIndex (" + endIndex + ") is out of bounds [0, " + arrayList2.size() + AbstractJsonLexerKt.END_LIST);
            }
            while (startIndex < endIndex) {
                ResolvedFlexItemInfo resolvedFlexItemInfo = arrayList2.get(startIndex);
                if (z) {
                    crossPosition = resolvedFlexItemInfo.getMainPosition();
                } else {
                    crossPosition = resolvedFlexItemInfo.getCrossPosition();
                }
                int i5 = crossPosition;
                if (z) {
                    mainPosition = resolvedFlexItemInfo.getCrossPosition();
                } else {
                    mainPosition = resolvedFlexItemInfo.getMainPosition();
                }
                int i6 = mainPosition;
                Placeable placeable = resolvedFlexItemInfo.getPlaceable();
                if (placeable != null) {
                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable, i5, i6, 0.0f, 4, null);
                }
                startIndex++;
            }
        }
    }

    private final ResolvedFlexItemInfo m850createFlexItemXsoA538(MeasureScope measureScope, Measurable measurable, boolean z, long j) {
        int maxContentSize$foundation_layout;
        Object parentData = measurable.getParentData();
        FlexBoxChildDataNode flexBoxChildDataNode = parentData instanceof FlexBoxChildDataNode ? (FlexBoxChildDataNode) parentData : null;
        ResolvedFlexItemInfo resolvedFlexItemInfo = new ResolvedFlexItemInfo();
        if (flexBoxChildDataNode != null) {
            resolvedFlexItemInfo.m1092prepareRMq0m1M(measureScope, j);
            flexBoxChildDataNode.getConfig().configure(resolvedFlexItemInfo);
        }
        resolvedFlexItemInfo.setMeasurable(measurable);
        int minMainAxisSize$foundation_layout = resolvedFlexItemInfo.getMinMainAxisSize$foundation_layout(z);
        if (FlexBasis.m830isDpimpl$foundation_layout(resolvedFlexItemInfo.m1091getBasisdlZNVs$foundation_layout())) {
            maxContentSize$foundation_layout = measureScope.mo428roundToPx0680j_4(Dp.m8160constructorimpl(FlexBasis.m827getValueimpl$foundation_layout(resolvedFlexItemInfo.m1091getBasisdlZNVs$foundation_layout())));
        } else if (!FlexBasis.m831isPercentimpl$foundation_layout(resolvedFlexItemInfo.m1091getBasisdlZNVs$foundation_layout())) {
            maxContentSize$foundation_layout = FlexBasis.m829isAutoimpl$foundation_layout(resolvedFlexItemInfo.m1091getBasisdlZNVs$foundation_layout()) ? resolvedFlexItemInfo.getMaxContentSize$foundation_layout(z) : resolvedFlexItemInfo.getMaxContentSize$foundation_layout(z);
        } else if (Constraints.m8113getMaxWidthimpl(j) == Integer.MAX_VALUE || Float.isNaN(FlexBasis.m827getValueimpl$foundation_layout(resolvedFlexItemInfo.m1091getBasisdlZNVs$foundation_layout()))) {
            maxContentSize$foundation_layout = resolvedFlexItemInfo.getMaxContentSize$foundation_layout(z);
        } else {
            maxContentSize$foundation_layout = (int) (Constraints.m8113getMaxWidthimpl(j) * FlexBasis.m827getValueimpl$foundation_layout(resolvedFlexItemInfo.m1091getBasisdlZNVs$foundation_layout()));
        }
        resolvedFlexItemInfo.setFlexBaseSize(maxContentSize$foundation_layout);
        if (maxContentSize$foundation_layout >= minMainAxisSize$foundation_layout) {
            minMainAxisSize$foundation_layout = maxContentSize$foundation_layout;
        }
        resolvedFlexItemInfo.setHypotheticalMainSize(minMainAxisSize$foundation_layout);
        resolvedFlexItemInfo.setTargetMainSize(resolvedFlexItemInfo.getHypotheticalMainSize());
        return resolvedFlexItemInfo;
    }

    private final boolean m853needUpfrontCrossAxisCalculationRMq0m1M(ResolvedFlexBoxConfig resolvedFlexBoxConfig, long j) {
        int m1076getAlignItems20X20zU$foundation_layout = resolvedFlexBoxConfig.m1076getAlignItems20X20zU$foundation_layout();
        FlexAlignItems.Companion companion = FlexAlignItems.Companion;
        if (!FlexAlignItems.m801equalsimpl0(m1076getAlignItems20X20zU$foundation_layout, FlexAlignItems.m799constructorimpl(3))) {
            int m1076getAlignItems20X20zU$foundation_layout2 = resolvedFlexBoxConfig.m1076getAlignItems20X20zU$foundation_layout();
            FlexAlignItems.Companion companion2 = FlexAlignItems.Companion;
            if (!FlexAlignItems.m801equalsimpl0(m1076getAlignItems20X20zU$foundation_layout2, FlexAlignItems.m799constructorimpl(4))) {
                int m1081getWrap7ziDAWk$foundation_layout = resolvedFlexBoxConfig.m1081getWrap7ziDAWk$foundation_layout();
                FlexWrap.Companion companion3 = FlexWrap.Companion;
                if (!FlexWrap.m886equalsimpl0(m1081getWrap7ziDAWk$foundation_layout, FlexWrap.m884constructorimpl(1))) {
                    int m1081getWrap7ziDAWk$foundation_layout2 = resolvedFlexBoxConfig.m1081getWrap7ziDAWk$foundation_layout();
                    FlexWrap.Companion companion4 = FlexWrap.Companion;
                    if (!FlexWrap.m886equalsimpl0(m1081getWrap7ziDAWk$foundation_layout2, FlexWrap.m884constructorimpl(2))) {
                        return false;
                    }
                }
                int m1075getAlignContentd9B3MrI$foundation_layout = resolvedFlexBoxConfig.m1075getAlignContentd9B3MrI$foundation_layout();
                FlexAlignContent.Companion companion5 = FlexAlignContent.Companion;
                if (!FlexAlignContent.m788equalsimpl0(m1075getAlignContentd9B3MrI$foundation_layout, FlexAlignContent.m786constructorimpl(3)) || Constraints.m8112getMaxHeightimpl(j) == Integer.MAX_VALUE) {
                    return false;
                }
            }
        }
        return true;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.ArrayList<androidx.compose.foundation.layout.FlexLine> m848buildFlexLinesJlE8fw(androidx.compose.foundation.layout.ResolvedFlexBoxConfig r18, java.util.ArrayList<androidx.compose.foundation.layout.ResolvedFlexItemInfo> r19, long r20, int r22, int r23, boolean r24, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r25) {
        /*
            r17 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 8
            r0.<init>(r1)
            androidx.compose.foundation.layout.FlexLine r1 = new androidx.compose.foundation.layout.FlexLine
            r1.<init>()
            int r2 = androidx.compose.ui.unit.Constraints.m8112getMaxHeightimpl(r20)
            r3 = r19
            java.util.List r3 = (java.util.List) r3
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
            r7 = r1
            r14 = r2
            r1 = r5
            r2 = r1
            r6 = r2
            r8 = r6
            r15 = r8
        L23:
            if (r1 >= r4) goto La8
            java.lang.Object r9 = r3.get(r1)
            r16 = r9
            androidx.compose.foundation.layout.ResolvedFlexItemInfo r16 = (androidx.compose.foundation.layout.ResolvedFlexItemInfo) r16
            int r9 = r18.m1081getWrap7ziDAWk$foundation_layout()
            androidx.compose.foundation.layout.FlexWrap$Companion r10 = androidx.compose.foundation.layout.FlexWrap.Companion
            r10 = 1
            int r10 = androidx.compose.foundation.layout.FlexWrap.m884constructorimpl(r10)
            boolean r9 = androidx.compose.foundation.layout.FlexWrap.m886equalsimpl0(r9, r10)
            if (r9 != 0) goto L4f
            int r9 = r18.m1081getWrap7ziDAWk$foundation_layout()
            androidx.compose.foundation.layout.FlexWrap$Companion r10 = androidx.compose.foundation.layout.FlexWrap.Companion
            r10 = 2
            int r10 = androidx.compose.foundation.layout.FlexWrap.m884constructorimpl(r10)
            boolean r9 = androidx.compose.foundation.layout.FlexWrap.m886equalsimpl0(r9, r10)
            if (r9 == 0) goto L9d
        L4f:
            if (r1 <= r2) goto L9d
            int r9 = r16.getHypotheticalMainSize()
            int r9 = r9 + r6
            int r10 = androidx.compose.ui.unit.Constraints.m8113getMaxWidthimpl(r20)
            if (r9 <= r10) goto L9d
            r7.setStartIndex(r2)
            r7.setEndIndex(r1)
            int r10 = r6 - r22
            r6 = r17
            r9 = r18
            r12 = r20
            r11 = r24
            r2 = r8
            r8 = r19
            r6.m854processFlexLine7gjidqw(r7, r8, r9, r10, r11, r12, r14)
            int r6 = r7.getCrossAxisSize()
            int r15 = r15 + r6
            r7.setCrossStart(r2)
            int r6 = r7.getCrossAxisSize()
            int r6 = r6 + r23
            int r8 = r2 + r6
            int r2 = r7.getCrossAxisSize()
            int r2 = r2 + r23
            int r14 = r14 - r2
            if (r14 >= 0) goto L8c
            r14 = r5
        L8c:
            r0.add(r7)
            androidx.compose.foundation.layout.FlexLine r2 = new androidx.compose.foundation.layout.FlexLine
            r2.<init>()
            int r6 = r16.getHypotheticalMainSize()
            int r6 = r6 + r22
            r7 = r2
            r2 = r1
            goto La4
        L9d:
            int r9 = r16.getHypotheticalMainSize()
            int r9 = r9 + r22
            int r6 = r6 + r9
        La4:
            int r1 = r1 + 1
            goto L23
        La8:
            int r1 = r19.size()
            if (r2 >= r1) goto Ld3
            r7.setStartIndex(r2)
            int r1 = r19.size()
            r7.setEndIndex(r1)
            int r10 = r6 - r22
            r6 = r17
            r9 = r18
            r12 = r20
            r11 = r24
            r2 = r8
            r8 = r19
            r6.m854processFlexLine7gjidqw(r7, r8, r9, r10, r11, r12, r14)
            int r1 = r7.getCrossAxisSize()
            int r15 = r15 + r1
            r7.setCrossStart(r2)
            r0.add(r7)
        Ld3:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r15)
            r2 = r25
            r2.invoke(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlexBoxMeasurePolicy.m848buildFlexLinesJlE8fw(androidx.compose.foundation.layout.ResolvedFlexBoxConfig, java.util.ArrayList, long, int, int, boolean, kotlin.jvm.functions.Function1):java.util.ArrayList");
    }

    private final int resolveFlexibleLengths(boolean z, ArrayList<ResolvedFlexItemInfo> arrayList, ResolvedFlexBoxConfig resolvedFlexBoxConfig, int i, int i2, int i3, int i4) {
        int i5;
        boolean z2;
        ArrayList<ResolvedFlexItemInfo> arrayList2 = arrayList;
        int i6 = i;
        int i7 = i4;
        int i8 = i2 - i6;
        int mainAxisGap = i8 > 0 ? (i8 - 1) * resolvedFlexBoxConfig.mainAxisGap() : 0;
        if (i7 == Integer.MAX_VALUE) {
            if (i6 < 0 || i6 > arrayList2.size()) {
                throw new IndexOutOfBoundsException("fromIndex (" + i6 + ") is out of bounds [0, " + arrayList2.size() + AbstractJsonLexerKt.END_LIST);
            }
            if (i2 < 0 || i2 > arrayList2.size()) {
                throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is out of bounds [0, " + arrayList2.size() + AbstractJsonLexerKt.END_LIST);
            }
            while (i6 < i2) {
                ResolvedFlexItemInfo resolvedFlexItemInfo = arrayList2.get(i6);
                resolvedFlexItemInfo.setTargetMainSize(resolvedFlexItemInfo.getHypotheticalMainSize());
                mainAxisGap += resolvedFlexItemInfo.getTargetMainSize();
                i6++;
            }
            return mainAxisGap;
        }
        boolean z3 = i3 < i7;
        if (i6 < 0 || i6 > arrayList2.size()) {
            throw new IndexOutOfBoundsException("fromIndex (" + i6 + ") is out of bounds [0, " + arrayList.size() + AbstractJsonLexerKt.END_LIST);
        }
        if (i2 < 0 || i2 > arrayList2.size()) {
            throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is out of bounds [0, " + arrayList.size() + AbstractJsonLexerKt.END_LIST);
        }
        int i9 = 0;
        int i10 = 0;
        float f = 0.0f;
        float f2 = 0.0f;
        int i11 = 0;
        float f3 = 0.0f;
        for (int i12 = i6; i12 < i2; i12++) {
            ResolvedFlexItemInfo resolvedFlexItemInfo2 = arrayList2.get(i12);
            float grow$foundation_layout = z3 ? resolvedFlexItemInfo2.getGrow$foundation_layout() : resolvedFlexItemInfo2.getShrink$foundation_layout();
            if (grow$foundation_layout == 0.0f || (!z3 && resolvedFlexItemInfo2.getFlexBaseSize() < resolvedFlexItemInfo2.getHypotheticalMainSize())) {
                resolvedFlexItemInfo2.setTargetMainSize(resolvedFlexItemInfo2.getHypotheticalMainSize());
                resolvedFlexItemInfo2.setFrozen(true);
                i9 += resolvedFlexItemInfo2.getTargetMainSize();
            } else {
                resolvedFlexItemInfo2.setFrozen(false);
                i11++;
                i10 += resolvedFlexItemInfo2.getFlexBaseSize();
                f += grow$foundation_layout;
                if (z3) {
                    f2 += resolvedFlexItemInfo2.getGrow$foundation_layout();
                } else {
                    f3 += resolvedFlexItemInfo2.getShrink$foundation_layout() * resolvedFlexItemInfo2.getFlexBaseSize();
                }
            }
        }
        int i13 = 0;
        float f4 = ((i7 - mainAxisGap) - i9) - i10;
        float f5 = 1.0f;
        if (z3) {
            float f6 = i7 - ((mainAxisGap + i9) + i10);
            if (f < 1.0f) {
                float f7 = f4 * f;
                if (Math.abs(f7) < Math.abs(f6)) {
                    f6 = f7;
                }
            }
            if (i6 < 0 || i6 > arrayList2.size()) {
                throw new IndexOutOfBoundsException("fromIndex (" + i6 + ") is out of bounds [0, " + arrayList2.size() + AbstractJsonLexerKt.END_LIST);
            }
            if (i2 < 0 || i2 > arrayList2.size()) {
                throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is out of bounds [0, " + arrayList2.size() + AbstractJsonLexerKt.END_LIST);
            }
            while (i6 < i2) {
                ResolvedFlexItemInfo resolvedFlexItemInfo3 = arrayList2.get(i6);
                if (!resolvedFlexItemInfo3.isFrozen()) {
                    int round = Math.round((f2 > 0.0f ? resolvedFlexItemInfo3.getGrow$foundation_layout() / f2 : 0.0f) * f6);
                    f6 -= round;
                    f2 -= resolvedFlexItemInfo3.getGrow$foundation_layout();
                    resolvedFlexItemInfo3.setTargetMainSize(resolvedFlexItemInfo3.getFlexBaseSize() + round);
                    i13 += resolvedFlexItemInfo3.getTargetMainSize();
                }
                i6++;
            }
        } else {
            int i14 = 0;
            int i15 = 0;
            boolean z4 = true;
            while (z4 && i14 < i8) {
                i14++;
                if (i11 == 0) {
                    i13 = 0;
                    break;
                }
                float f8 = i7 - ((mainAxisGap + i9) + i10);
                if (f < f5) {
                    float f9 = f4 * f;
                    if (Math.abs(f9) < Math.abs(f8)) {
                        f8 = f9;
                    }
                }
                float abs = Math.abs(f8);
                if (i6 < 0 || i6 > arrayList2.size()) {
                    throw new IndexOutOfBoundsException("fromIndex (" + i6 + ") is out of bounds [0, " + arrayList.size() + AbstractJsonLexerKt.END_LIST);
                }
                if (i2 < 0 || i2 > arrayList2.size()) {
                    throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is out of bounds [0, " + arrayList.size() + AbstractJsonLexerKt.END_LIST);
                }
                int i16 = i6;
                float f10 = abs;
                float f11 = f3;
                z4 = false;
                i15 = 0;
                while (i16 < i2) {
                    ResolvedFlexItemInfo resolvedFlexItemInfo4 = arrayList2.get(i16);
                    if (resolvedFlexItemInfo4.isFrozen()) {
                        i5 = i8;
                        z2 = true;
                    } else {
                        float shrink$foundation_layout = resolvedFlexItemInfo4.getShrink$foundation_layout() * resolvedFlexItemInfo4.getFlexBaseSize();
                        int round2 = Math.round((f11 > 0.0f ? shrink$foundation_layout / f11 : 0.0f) * f10);
                        int flexBaseSize = resolvedFlexItemInfo4.getFlexBaseSize() - round2;
                        i5 = i8;
                        float f12 = f10;
                        int minMainAxisSize$foundation_layout = resolvedFlexItemInfo4.getMinMainAxisSize$foundation_layout(z);
                        if (flexBaseSize < minMainAxisSize$foundation_layout) {
                            z2 = true;
                            resolvedFlexItemInfo4.setFrozen(true);
                            f11 -= shrink$foundation_layout;
                            resolvedFlexItemInfo4.setTargetMainSize(minMainAxisSize$foundation_layout);
                            i11--;
                            i9 += minMainAxisSize$foundation_layout;
                            i10 -= resolvedFlexItemInfo4.getFlexBaseSize();
                            f3 -= shrink$foundation_layout;
                            f -= resolvedFlexItemInfo4.getShrink$foundation_layout();
                            f10 = f12 - (resolvedFlexItemInfo4.getFlexBaseSize() - minMainAxisSize$foundation_layout);
                            z4 = true;
                        } else {
                            z2 = true;
                            f10 = f12 - round2;
                            f11 -= shrink$foundation_layout;
                            resolvedFlexItemInfo4.setTargetMainSize(flexBaseSize);
                            i15 += resolvedFlexItemInfo4.getTargetMainSize();
                        }
                    }
                    i16++;
                    arrayList2 = arrayList;
                    i8 = i5;
                }
                arrayList2 = arrayList;
                i7 = i4;
                f5 = 1.0f;
            }
            i13 = i15;
        }
        return mainAxisGap + i9 + i13;
    }

    private final int m847applyAlignContentStretchWWvErGg(ResolvedFlexBoxConfig resolvedFlexBoxConfig, ArrayList<FlexLine> arrayList, long j, int i, int i2) {
        int m1075getAlignContentd9B3MrI$foundation_layout = resolvedFlexBoxConfig.m1075getAlignContentd9B3MrI$foundation_layout();
        FlexAlignContent.Companion companion = FlexAlignContent.Companion;
        if (FlexAlignContent.m788equalsimpl0(m1075getAlignContentd9B3MrI$foundation_layout, FlexAlignContent.m786constructorimpl(3)) && Constraints.m8114getMinHeightimpl(j) != Integer.MAX_VALUE && !arrayList.isEmpty() && arrayList.size() != 1) {
            int size = (arrayList.size() - 1) * i2;
            int m8114getMinHeightimpl = Constraints.m8114getMinHeightimpl(j);
            if (i + size < m8114getMinHeightimpl) {
                int i3 = (m8114getMinHeightimpl - i) - size;
                if (i3 < 0) {
                    i3 = 0;
                }
                int size2 = i3 / arrayList.size();
                ArrayList<FlexLine> arrayList2 = arrayList;
                int size3 = arrayList2.size();
                int i4 = 0;
                for (int i5 = 0; i5 < size3; i5++) {
                    FlexLine flexLine = arrayList2.get(i5);
                    flexLine.setCrossStart(i4);
                    flexLine.setCrossAxisSize(flexLine.getCrossAxisSize() + size2);
                    i4 += flexLine.getCrossAxisSize() + i2;
                    i += size2;
                }
            }
        }
        return i;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void calculateLineCrossPositions(androidx.compose.foundation.layout.ResolvedFlexBoxConfig r5, int r6, java.util.ArrayList<androidx.compose.foundation.layout.FlexLine> r7, int r8, int r9) {
        /*
            r4 = this;
            boolean r4 = r7.isEmpty()
            if (r4 != 0) goto Le6
            int r4 = r7.size()
            r0 = 1
            if (r4 != r0) goto Lf
            goto Le6
        Lf:
            int r4 = r7.size()
            int r4 = r4 - r0
            int r4 = r4 * r9
            int r6 = r6 - r8
            int r6 = r6 - r4
            int r4 = r5.m1075getAlignContentd9B3MrI$foundation_layout()
            androidx.compose.foundation.layout.FlexAlignContent$Companion r8 = androidx.compose.foundation.layout.FlexAlignContent.Companion
            r8 = 5
            int r1 = androidx.compose.foundation.layout.FlexAlignContent.m786constructorimpl(r8)
            boolean r1 = androidx.compose.foundation.layout.FlexAlignContent.m788equalsimpl0(r4, r1)
            r2 = 0
            if (r1 == 0) goto L30
            int r4 = r7.size()
            int r4 = r6 / r4
            goto L46
        L30:
            androidx.compose.foundation.layout.FlexAlignContent$Companion r1 = androidx.compose.foundation.layout.FlexAlignContent.Companion
            r1 = 4
            int r1 = androidx.compose.foundation.layout.FlexAlignContent.m786constructorimpl(r1)
            boolean r4 = androidx.compose.foundation.layout.FlexAlignContent.m788equalsimpl0(r4, r1)
            if (r4 == 0) goto L45
            int r4 = r7.size()
            int r4 = r4 - r0
            int r4 = r6 / r4
            goto L46
        L45:
            r4 = r2
        L46:
            int r1 = r5.m1075getAlignContentd9B3MrI$foundation_layout()
            androidx.compose.foundation.layout.FlexAlignContent$Companion r3 = androidx.compose.foundation.layout.FlexAlignContent.Companion
            int r0 = androidx.compose.foundation.layout.FlexAlignContent.m786constructorimpl(r0)
            boolean r0 = androidx.compose.foundation.layout.FlexAlignContent.m788equalsimpl0(r1, r0)
            r3 = 2
            if (r0 == 0) goto L69
            int r8 = r5.m1081getWrap7ziDAWk$foundation_layout()
            androidx.compose.foundation.layout.FlexWrap$Companion r0 = androidx.compose.foundation.layout.FlexWrap.Companion
            int r0 = androidx.compose.foundation.layout.FlexWrap.m884constructorimpl(r3)
            boolean r8 = androidx.compose.foundation.layout.FlexWrap.m886equalsimpl0(r8, r0)
            if (r8 == 0) goto L97
        L67:
            r6 = r2
            goto L97
        L69:
            androidx.compose.foundation.layout.FlexAlignContent$Companion r0 = androidx.compose.foundation.layout.FlexAlignContent.Companion
            int r0 = androidx.compose.foundation.layout.FlexAlignContent.m786constructorimpl(r3)
            boolean r0 = androidx.compose.foundation.layout.FlexAlignContent.m788equalsimpl0(r1, r0)
            if (r0 == 0) goto L78
            int r6 = r6 / 2
            goto L97
        L78:
            androidx.compose.foundation.layout.FlexAlignContent$Companion r0 = androidx.compose.foundation.layout.FlexAlignContent.Companion
            int r8 = androidx.compose.foundation.layout.FlexAlignContent.m786constructorimpl(r8)
            boolean r8 = androidx.compose.foundation.layout.FlexAlignContent.m788equalsimpl0(r1, r8)
            if (r8 == 0) goto L87
            int r6 = r4 / 2
            goto L97
        L87:
            int r8 = r5.m1081getWrap7ziDAWk$foundation_layout()
            androidx.compose.foundation.layout.FlexWrap$Companion r0 = androidx.compose.foundation.layout.FlexWrap.Companion
            int r0 = androidx.compose.foundation.layout.FlexWrap.m884constructorimpl(r3)
            boolean r8 = androidx.compose.foundation.layout.FlexWrap.m886equalsimpl0(r8, r0)
            if (r8 == 0) goto L67
        L97:
            int r5 = r5.m1081getWrap7ziDAWk$foundation_layout()
            androidx.compose.foundation.layout.FlexWrap$Companion r8 = androidx.compose.foundation.layout.FlexWrap.Companion
            int r8 = androidx.compose.foundation.layout.FlexWrap.m884constructorimpl(r3)
            boolean r5 = androidx.compose.foundation.layout.FlexWrap.m886equalsimpl0(r5, r8)
            if (r5 == 0) goto Lb5
            r5 = r7
            java.util.Collection r5 = (java.util.Collection) r5
            kotlin.ranges.IntRange r5 = kotlin.collections.CollectionsKt.getIndices(r5)
            kotlin.ranges.IntProgression r5 = (kotlin.ranges.IntProgression) r5
            kotlin.ranges.IntProgression r5 = kotlin.ranges.RangesKt.reversed(r5)
            goto Lbe
        Lb5:
            r5 = r7
            java.util.Collection r5 = (java.util.Collection) r5
            kotlin.ranges.IntRange r5 = kotlin.collections.CollectionsKt.getIndices(r5)
            kotlin.ranges.IntProgression r5 = (kotlin.ranges.IntProgression) r5
        Lbe:
            int r8 = r5.getFirst()
            int r0 = r5.getLast()
            int r5 = r5.getStep()
            if (r5 <= 0) goto Lce
            if (r8 <= r0) goto Ld2
        Lce:
            if (r5 >= 0) goto Le6
            if (r0 > r8) goto Le6
        Ld2:
            java.lang.Object r1 = r7.get(r8)
            androidx.compose.foundation.layout.FlexLine r1 = (androidx.compose.foundation.layout.FlexLine) r1
            r1.setCrossStart(r6)
            int r1 = r1.getCrossAxisSize()
            int r1 = r1 + r4
            int r1 = r1 + r9
            int r6 = r6 + r1
            if (r8 == r0) goto Le6
            int r8 = r8 + r5
            goto Ld2
        Le6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlexBoxMeasurePolicy.calculateLineCrossPositions(androidx.compose.foundation.layout.ResolvedFlexBoxConfig, int, java.util.ArrayList, int, int):void");
    }

    private final int totalCrossAxisSize(ArrayList<FlexLine> arrayList, boolean z) {
        if (arrayList.isEmpty()) {
            return 0;
        }
        int lastIndex = z ? 0 : CollectionsKt.getLastIndex(arrayList);
        return arrayList.get(lastIndex).getCrossStart() + arrayList.get(lastIndex).getCrossAxisSize();
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void positionItemsOnMainAxis(java.util.ArrayList<androidx.compose.foundation.layout.ResolvedFlexItemInfo> r14, androidx.compose.foundation.layout.ResolvedFlexBoxConfig r15, int r16, androidx.compose.foundation.layout.FlexLine r17, int r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlexBoxMeasurePolicy.positionItemsOnMainAxis(java.util.ArrayList, androidx.compose.foundation.layout.ResolvedFlexBoxConfig, int, androidx.compose.foundation.layout.FlexLine, int, boolean):void");
    }

    private final int m849calculateItemCrossPositionsT6f14c(ResolvedFlexItemInfo resolvedFlexItemInfo, int i, int i2, int i3, int i4, int i5) {
        int m811constructorimpl;
        int m1090getAlignSelf_ov7Qcc$foundation_layout = resolvedFlexItemInfo.m1090getAlignSelf_ov7Qcc$foundation_layout();
        FlexAlignSelf.Companion companion = FlexAlignSelf.Companion;
        if (!FlexAlignSelf.m813equalsimpl0(m1090getAlignSelf_ov7Qcc$foundation_layout, FlexAlignSelf.m811constructorimpl(0))) {
            m811constructorimpl = resolvedFlexItemInfo.m1090getAlignSelf_ov7Qcc$foundation_layout();
        } else {
            FlexAlignItems.Companion companion2 = FlexAlignItems.Companion;
            if (!FlexAlignItems.m801equalsimpl0(i5, FlexAlignItems.m799constructorimpl(0))) {
                FlexAlignItems.Companion companion3 = FlexAlignItems.Companion;
                if (!FlexAlignItems.m801equalsimpl0(i5, FlexAlignItems.m799constructorimpl(1))) {
                    FlexAlignItems.Companion companion4 = FlexAlignItems.Companion;
                    if (!FlexAlignItems.m801equalsimpl0(i5, FlexAlignItems.m799constructorimpl(2))) {
                        FlexAlignItems.Companion companion5 = FlexAlignItems.Companion;
                        if (!FlexAlignItems.m801equalsimpl0(i5, FlexAlignItems.m799constructorimpl(3))) {
                            FlexAlignItems.Companion companion6 = FlexAlignItems.Companion;
                            if (!FlexAlignItems.m801equalsimpl0(i5, FlexAlignItems.m799constructorimpl(4))) {
                                FlexAlignSelf.Companion companion7 = FlexAlignSelf.Companion;
                                m811constructorimpl = FlexAlignSelf.m811constructorimpl(1);
                            } else {
                                FlexAlignSelf.Companion companion8 = FlexAlignSelf.Companion;
                                m811constructorimpl = FlexAlignSelf.m811constructorimpl(5);
                            }
                        } else {
                            FlexAlignSelf.Companion companion9 = FlexAlignSelf.Companion;
                            m811constructorimpl = FlexAlignSelf.m811constructorimpl(4);
                        }
                    } else {
                        FlexAlignSelf.Companion companion10 = FlexAlignSelf.Companion;
                        m811constructorimpl = FlexAlignSelf.m811constructorimpl(3);
                    }
                } else {
                    FlexAlignSelf.Companion companion11 = FlexAlignSelf.Companion;
                    m811constructorimpl = FlexAlignSelf.m811constructorimpl(2);
                }
            } else {
                FlexAlignSelf.Companion companion12 = FlexAlignSelf.Companion;
                m811constructorimpl = FlexAlignSelf.m811constructorimpl(1);
            }
        }
        FlexAlignSelf.Companion companion13 = FlexAlignSelf.Companion;
        if (FlexAlignSelf.m813equalsimpl0(m811constructorimpl, FlexAlignSelf.m811constructorimpl(1))) {
            return 0;
        }
        FlexAlignSelf.Companion companion14 = FlexAlignSelf.Companion;
        if (FlexAlignSelf.m813equalsimpl0(m811constructorimpl, FlexAlignSelf.m811constructorimpl(2))) {
            return i4 - i3;
        }
        FlexAlignSelf.Companion companion15 = FlexAlignSelf.Companion;
        if (FlexAlignSelf.m813equalsimpl0(m811constructorimpl, FlexAlignSelf.m811constructorimpl(3))) {
            return (i4 - i3) / 2;
        }
        FlexAlignSelf.Companion companion16 = FlexAlignSelf.Companion;
        if (FlexAlignSelf.m813equalsimpl0(m811constructorimpl, FlexAlignSelf.m811constructorimpl(4))) {
            return 0;
        }
        FlexAlignSelf.Companion companion17 = FlexAlignSelf.Companion;
        if (!FlexAlignSelf.m813equalsimpl0(m811constructorimpl, FlexAlignSelf.m811constructorimpl(5)) || i == Integer.MIN_VALUE) {
            return 0;
        }
        return i2 - i;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean isMainAxisReversedForLayout(androidx.compose.foundation.layout.ResolvedFlexBoxConfig r6, androidx.compose.ui.unit.LayoutDirection r7) {
        /*
            r5 = this;
            int r5 = r6.m1078getDirectionT4wFHC8$foundation_layout()
            androidx.compose.foundation.layout.FlexDirection$Companion r0 = androidx.compose.foundation.layout.FlexDirection.Companion
            r0 = 2
            int r1 = androidx.compose.foundation.layout.FlexDirection.m860constructorimpl(r0)
            boolean r5 = androidx.compose.foundation.layout.FlexDirection.m862equalsimpl0(r5, r1)
            r1 = 1
            r2 = 0
            if (r5 != 0) goto L27
            int r5 = r6.m1078getDirectionT4wFHC8$foundation_layout()
            androidx.compose.foundation.layout.FlexDirection$Companion r3 = androidx.compose.foundation.layout.FlexDirection.Companion
            r3 = 3
            int r3 = androidx.compose.foundation.layout.FlexDirection.m860constructorimpl(r3)
            boolean r5 = androidx.compose.foundation.layout.FlexDirection.m862equalsimpl0(r5, r3)
            if (r5 == 0) goto L25
            goto L27
        L25:
            r5 = r2
            goto L28
        L27:
            r5 = r1
        L28:
            int r3 = r6.m1078getDirectionT4wFHC8$foundation_layout()
            androidx.compose.foundation.layout.FlexDirection$Companion r4 = androidx.compose.foundation.layout.FlexDirection.Companion
            int r4 = androidx.compose.foundation.layout.FlexDirection.m860constructorimpl(r2)
            boolean r3 = androidx.compose.foundation.layout.FlexDirection.m862equalsimpl0(r3, r4)
            if (r3 != 0) goto L4a
            int r6 = r6.m1078getDirectionT4wFHC8$foundation_layout()
            androidx.compose.foundation.layout.FlexDirection$Companion r3 = androidx.compose.foundation.layout.FlexDirection.Companion
            int r0 = androidx.compose.foundation.layout.FlexDirection.m860constructorimpl(r0)
            boolean r6 = androidx.compose.foundation.layout.FlexDirection.m862equalsimpl0(r6, r0)
            if (r6 == 0) goto L49
            goto L4a
        L49:
            return r5
        L4a:
            androidx.compose.ui.unit.LayoutDirection r6 = androidx.compose.ui.unit.LayoutDirection.Rtl
            if (r7 != r6) goto L52
            if (r5 != 0) goto L51
            return r1
        L51:
            return r2
        L52:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlexBoxMeasurePolicy.isMainAxisReversedForLayout(androidx.compose.foundation.layout.ResolvedFlexBoxConfig, androidx.compose.ui.unit.LayoutDirection):boolean");
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r13, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r14, int r15) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlexBoxMeasurePolicy.minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope, java.util.List, int):int");
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r13, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r14, int r15) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlexBoxMeasurePolicy.minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope, java.util.List, int):int");
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r13, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r14, int r15) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlexBoxMeasurePolicy.maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope, java.util.List, int):int");
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r13, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r14, int r15) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlexBoxMeasurePolicy.maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope, java.util.List, int):int");
    }

    private final ResolvedFlexBoxConfig m855resolveFlexBoxConfig3p2s80s(FlexBoxConfig flexBoxConfig, Density density, long j) {
        this.resolvedFlexBoxConfig.m1082prepare0kLqBqw(density, j);
        flexBoxConfig.configure(this.resolvedFlexBoxConfig);
        return this.resolvedFlexBoxConfig;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void m854processFlexLine7gjidqw(androidx.compose.foundation.layout.FlexLine r11, java.util.ArrayList<androidx.compose.foundation.layout.ResolvedFlexItemInfo> r12, androidx.compose.foundation.layout.ResolvedFlexBoxConfig r13, int r14, boolean r15, long r16, int r18) {
        /*
            r10 = this;
            int r0 = r13.m1078getDirectionT4wFHC8$foundation_layout()
            androidx.compose.foundation.layout.FlexDirection$Companion r1 = androidx.compose.foundation.layout.FlexDirection.Companion
            r1 = 0
            int r2 = androidx.compose.foundation.layout.FlexDirection.m860constructorimpl(r1)
            boolean r0 = androidx.compose.foundation.layout.FlexDirection.m862equalsimpl0(r0, r2)
            if (r0 != 0) goto L22
            int r0 = r13.m1078getDirectionT4wFHC8$foundation_layout()
            androidx.compose.foundation.layout.FlexDirection$Companion r2 = androidx.compose.foundation.layout.FlexDirection.Companion
            r2 = 2
            int r2 = androidx.compose.foundation.layout.FlexDirection.m860constructorimpl(r2)
            boolean r0 = androidx.compose.foundation.layout.FlexDirection.m862equalsimpl0(r0, r2)
            if (r0 == 0) goto L23
        L22:
            r1 = 1
        L23:
            r3 = r1
            int r6 = r11.getStartIndex()
            int r7 = r11.getEndIndex()
            int r9 = androidx.compose.ui.unit.Constraints.m8113getMaxWidthimpl(r16)
            r2 = r10
            r4 = r12
            r5 = r13
            r8 = r14
            int r14 = r2.resolveFlexibleLengths(r3, r4, r5, r6, r7, r8, r9)
            r11.setMainAxisSize(r14)
            if (r15 == 0) goto L42
            r14 = r18
            r10.calculateLineCrossAxisSize(r12, r13, r11, r14)
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlexBoxMeasurePolicy.m854processFlexLine7gjidqw(androidx.compose.foundation.layout.FlexLine, java.util.ArrayList, androidx.compose.foundation.layout.ResolvedFlexBoxConfig, int, boolean, long, int):void");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int m852measureFlexItemsHjG58DU(java.util.ArrayList<androidx.compose.foundation.layout.FlexLine> r17, java.util.ArrayList<androidx.compose.foundation.layout.ResolvedFlexItemInfo> r18, androidx.compose.foundation.layout.ResolvedFlexBoxConfig r19, int r20, boolean r21, long r22) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlexBoxMeasurePolicy.m852measureFlexItemsHjG58DU(java.util.ArrayList, java.util.ArrayList, androidx.compose.foundation.layout.ResolvedFlexBoxConfig, int, boolean, long):int");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void calculateLineCrossAxisSize(java.util.ArrayList<androidx.compose.foundation.layout.ResolvedFlexItemInfo> r17, androidx.compose.foundation.layout.ResolvedFlexBoxConfig r18, androidx.compose.foundation.layout.FlexLine r19, int r20) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlexBoxMeasurePolicy.calculateLineCrossAxisSize(java.util.ArrayList, androidx.compose.foundation.layout.ResolvedFlexBoxConfig, androidx.compose.foundation.layout.FlexLine, int):void");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int measureItem(androidx.compose.foundation.layout.ResolvedFlexItemInfo r3, androidx.compose.foundation.layout.ResolvedFlexBoxConfig r4, int r5, boolean r6, int r7) {
        /*
            r2 = this;
            int r2 = r4.m1078getDirectionT4wFHC8$foundation_layout()
            androidx.compose.foundation.layout.FlexDirection$Companion r0 = androidx.compose.foundation.layout.FlexDirection.Companion
            r0 = 0
            int r1 = androidx.compose.foundation.layout.FlexDirection.m860constructorimpl(r0)
            boolean r2 = androidx.compose.foundation.layout.FlexDirection.m862equalsimpl0(r2, r1)
            if (r2 != 0) goto L25
            int r2 = r4.m1078getDirectionT4wFHC8$foundation_layout()
            androidx.compose.foundation.layout.FlexDirection$Companion r4 = androidx.compose.foundation.layout.FlexDirection.Companion
            r4 = 2
            int r4 = androidx.compose.foundation.layout.FlexDirection.m860constructorimpl(r4)
            boolean r2 = androidx.compose.foundation.layout.FlexDirection.m862equalsimpl0(r2, r4)
            if (r2 == 0) goto L23
            goto L25
        L23:
            r2 = r0
            goto L26
        L25:
            r2 = 1
        L26:
            if (r6 == 0) goto L47
            if (r5 <= 0) goto L47
            androidx.compose.ui.unit.Constraints$Companion r4 = androidx.compose.ui.unit.Constraints.Companion
            if (r2 == 0) goto L33
            int r6 = r3.getTargetMainSize()
            goto L38
        L33:
            if (r5 <= r7) goto L37
            r6 = r7
            goto L38
        L37:
            r6 = r5
        L38:
            if (r2 == 0) goto L3e
            if (r5 <= r7) goto L42
            r5 = r7
            goto L42
        L3e:
            int r5 = r3.getTargetMainSize()
        L42:
            long r4 = r4.m8123fixedJhjzzOo(r6, r5)
            goto L66
        L47:
            if (r2 == 0) goto L58
            androidx.compose.ui.unit.Constraints$Companion r4 = androidx.compose.ui.unit.Constraints.Companion
            int r5 = r3.getTargetMainSize()
            int r6 = r3.getTargetMainSize()
            long r4 = r4.m8122fitPrioritizingWidthZbe2FdA(r5, r6, r0, r7)
            goto L66
        L58:
            androidx.compose.ui.unit.Constraints$Companion r4 = androidx.compose.ui.unit.Constraints.Companion
            int r5 = r3.getTargetMainSize()
            int r6 = r3.getTargetMainSize()
            long r4 = r4.m8121fitPrioritizingHeightZbe2FdA(r0, r7, r5, r6)
        L66:
            androidx.compose.ui.layout.Measurable r6 = r3.getMeasurable()
            if (r6 == 0) goto L71
            androidx.compose.ui.layout.Placeable r4 = r6.mo6818measureBRTryo0(r4)
            goto L72
        L71:
            r4 = 0
        L72:
            r3.setPlaceable(r4)
            if (r2 == 0) goto L82
            androidx.compose.ui.layout.Placeable r4 = r3.getPlaceable()
            if (r4 == 0) goto L8d
            int r4 = r4.getHeight()
            goto L8e
        L82:
            androidx.compose.ui.layout.Placeable r4 = r3.getPlaceable()
            if (r4 == 0) goto L8d
            int r4 = r4.getWidth()
            goto L8e
        L8d:
            r4 = r0
        L8e:
            r3.setCrossAxisSize(r4)
            if (r2 == 0) goto L9e
            androidx.compose.ui.layout.Placeable r2 = r3.getPlaceable()
            if (r2 == 0) goto La8
            int r0 = r2.getWidth()
            goto La8
        L9e:
            androidx.compose.ui.layout.Placeable r2 = r3.getPlaceable()
            if (r2 == 0) goto La8
            int r0 = r2.getHeight()
        La8:
            r3.setMainAxisSize(r0)
            int r2 = r3.getCrossAxisSize()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlexBoxMeasurePolicy.measureItem(androidx.compose.foundation.layout.ResolvedFlexItemInfo, androidx.compose.foundation.layout.ResolvedFlexBoxConfig, int, boolean, int):int");
    }
}

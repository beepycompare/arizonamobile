package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ#\u0010 \u001a\u00020!*\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001cH\u0016¢\u0006\u0004\b&\u0010'J\u001c\u0010(\u001a\u00020)*\u00020*2\u0006\u0010#\u001a\u00020+2\u0006\u0010,\u001a\u00020)H\u0016J\u001c\u0010-\u001a\u00020)*\u00020*2\u0006\u0010#\u001a\u00020+2\u0006\u0010.\u001a\u00020)H\u0016J\u001c\u0010/\u001a\u00020)*\u00020*2\u0006\u0010#\u001a\u00020+2\u0006\u0010,\u001a\u00020)H\u0016J\u001c\u00100\u001a\u00020)*\u00020*2\u0006\u0010#\u001a\u00020+2\u0006\u0010.\u001a\u00020)H\u0016R\u001c\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0006\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u000fR\u001c\u0010\u0007\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u00020\u001c*\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u00061"}, d2 = {"Landroidx/compose/foundation/layout/SizeNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "minWidth", "Landroidx/compose/ui/unit/Dp;", "minHeight", "maxWidth", "maxHeight", "enforceIncoming", "", "<init>", "(FFFFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getMinWidth-D9Ej5fM", "()F", "setMinWidth-0680j_4", "(F)V", "F", "getMinHeight-D9Ej5fM", "setMinHeight-0680j_4", "getMaxWidth-D9Ej5fM", "setMaxWidth-0680j_4", "getMaxHeight-D9Ej5fM", "setMaxHeight-0680j_4", "getEnforceIncoming", "()Z", "setEnforceIncoming", "(Z)V", "targetConstraints", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/unit/Density;", "getTargetConstraints-OenEA2s", "(Landroidx/compose/ui/unit/Density;)J", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicWidth", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "height", "minIntrinsicHeight", "width", "maxIntrinsicWidth", "maxIntrinsicHeight", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class SizeNode extends Modifier.Node implements LayoutModifierNode {
    private boolean enforceIncoming;
    private float maxHeight;
    private float maxWidth;
    private float minHeight;
    private float minWidth;

    public SizeNode(float f, float f2, float f3, float f4, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, z);
    }

    private SizeNode(float f, float f2, float f3, float f4, boolean z) {
        this.minWidth = f;
        this.minHeight = f2;
        this.maxWidth = f3;
        this.maxHeight = f4;
        this.enforceIncoming = z;
    }

    public SizeNode(float f, float f2, float f3, float f4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Dp.Companion.m8180getUnspecifiedD9Ej5fM() : f, (i & 2) != 0 ? Dp.Companion.m8180getUnspecifiedD9Ej5fM() : f2, (i & 4) != 0 ? Dp.Companion.m8180getUnspecifiedD9Ej5fM() : f3, (i & 8) != 0 ? Dp.Companion.m8180getUnspecifiedD9Ej5fM() : f4, z, null);
    }

    public final float m1129getMinWidthD9Ej5fM() {
        return this.minWidth;
    }

    public final void m1133setMinWidth0680j_4(float f) {
        this.minWidth = f;
    }

    public final float m1128getMinHeightD9Ej5fM() {
        return this.minHeight;
    }

    public final void m1132setMinHeight0680j_4(float f) {
        this.minHeight = f;
    }

    public final float m1127getMaxWidthD9Ej5fM() {
        return this.maxWidth;
    }

    public final void m1131setMaxWidth0680j_4(float f) {
        this.maxWidth = f;
    }

    public final float m1126getMaxHeightD9Ej5fM() {
        return this.maxHeight;
    }

    public final void m1130setMaxHeight0680j_4(float f) {
        this.maxHeight = f;
    }

    public final boolean getEnforceIncoming() {
        return this.enforceIncoming;
    }

    public final void setEnforceIncoming(boolean z) {
        this.enforceIncoming = z;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final long m1125getTargetConstraintsOenEA2s(androidx.compose.ui.unit.Density r7) {
        /*
            r6 = this;
            float r0 = r6.maxWidth
            boolean r0 = java.lang.Float.isNaN(r0)
            r1 = 2147483647(0x7fffffff, float:NaN)
            r2 = 0
            if (r0 != 0) goto L16
            float r0 = r6.maxWidth
            int r0 = r7.mo428roundToPx0680j_4(r0)
            if (r0 >= 0) goto L17
            r0 = r2
            goto L17
        L16:
            r0 = r1
        L17:
            float r3 = r6.maxHeight
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L29
            float r3 = r6.maxHeight
            int r3 = r7.mo428roundToPx0680j_4(r3)
            if (r3 >= 0) goto L2a
            r3 = r2
            goto L2a
        L29:
            r3 = r1
        L2a:
            float r4 = r6.minWidth
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 != 0) goto L41
            float r4 = r6.minWidth
            int r4 = r7.mo428roundToPx0680j_4(r4)
            if (r4 >= 0) goto L3b
            r4 = r2
        L3b:
            if (r4 <= r0) goto L3e
            r4 = r0
        L3e:
            if (r4 == r1) goto L41
            goto L42
        L41:
            r4 = r2
        L42:
            float r5 = r6.minHeight
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L59
            float r6 = r6.minHeight
            int r6 = r7.mo428roundToPx0680j_4(r6)
            if (r6 >= 0) goto L53
            r6 = r2
        L53:
            if (r6 <= r3) goto L56
            r6 = r3
        L56:
            if (r6 == r1) goto L59
            r2 = r6
        L59:
            long r6 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r4, r0, r2, r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.SizeNode.m1125getTargetConstraintsOenEA2s(androidx.compose.ui.unit.Density):long");
    }

    @Override
    public MeasureResult mo69measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int m8115getMinWidthimpl;
        int m8113getMaxWidthimpl;
        int m8114getMinHeightimpl;
        int m8112getMaxHeightimpl;
        long Constraints;
        long m1125getTargetConstraintsOenEA2s = m1125getTargetConstraintsOenEA2s(measureScope);
        if (this.enforceIncoming) {
            Constraints = ConstraintsKt.m8128constrainN9IONVI(j, m1125getTargetConstraintsOenEA2s);
        } else {
            if (!Float.isNaN(this.minWidth)) {
                m8115getMinWidthimpl = Constraints.m8115getMinWidthimpl(m1125getTargetConstraintsOenEA2s);
            } else {
                m8115getMinWidthimpl = Constraints.m8115getMinWidthimpl(j);
                int m8113getMaxWidthimpl2 = Constraints.m8113getMaxWidthimpl(m1125getTargetConstraintsOenEA2s);
                if (m8115getMinWidthimpl > m8113getMaxWidthimpl2) {
                    m8115getMinWidthimpl = m8113getMaxWidthimpl2;
                }
            }
            if (!Float.isNaN(this.maxWidth)) {
                m8113getMaxWidthimpl = Constraints.m8113getMaxWidthimpl(m1125getTargetConstraintsOenEA2s);
            } else {
                m8113getMaxWidthimpl = Constraints.m8113getMaxWidthimpl(j);
                int m8115getMinWidthimpl2 = Constraints.m8115getMinWidthimpl(m1125getTargetConstraintsOenEA2s);
                if (m8113getMaxWidthimpl < m8115getMinWidthimpl2) {
                    m8113getMaxWidthimpl = m8115getMinWidthimpl2;
                }
            }
            if (!Float.isNaN(this.minHeight)) {
                m8114getMinHeightimpl = Constraints.m8114getMinHeightimpl(m1125getTargetConstraintsOenEA2s);
            } else {
                m8114getMinHeightimpl = Constraints.m8114getMinHeightimpl(j);
                int m8112getMaxHeightimpl2 = Constraints.m8112getMaxHeightimpl(m1125getTargetConstraintsOenEA2s);
                if (m8114getMinHeightimpl > m8112getMaxHeightimpl2) {
                    m8114getMinHeightimpl = m8112getMaxHeightimpl2;
                }
            }
            if (!Float.isNaN(this.maxHeight)) {
                m8112getMaxHeightimpl = Constraints.m8112getMaxHeightimpl(m1125getTargetConstraintsOenEA2s);
            } else {
                m8112getMaxHeightimpl = Constraints.m8112getMaxHeightimpl(j);
                int m8114getMinHeightimpl2 = Constraints.m8114getMinHeightimpl(m1125getTargetConstraintsOenEA2s);
                if (m8112getMaxHeightimpl < m8114getMinHeightimpl2) {
                    m8112getMaxHeightimpl = m8114getMinHeightimpl2;
                }
            }
            Constraints = ConstraintsKt.Constraints(m8115getMinWidthimpl, m8113getMaxWidthimpl, m8114getMinHeightimpl, m8112getMaxHeightimpl);
        }
        final Placeable mo6818measureBRTryo0 = measurable.mo6818measureBRTryo0(Constraints);
        return MeasureScope.layout$default(measureScope, mo6818measureBRTryo0.getWidth(), mo6818measureBRTryo0.getHeight(), null, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return SizeNode.measure_3p2s80s$lambda$1(Placeable.this, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    static final Unit measure_3p2s80s$lambda$1(Placeable placeable, Placeable.PlacementScope placementScope) {
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    @Override
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long m1125getTargetConstraintsOenEA2s = m1125getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        if (Constraints.m8111getHasFixedWidthimpl(m1125getTargetConstraintsOenEA2s)) {
            return Constraints.m8113getMaxWidthimpl(m1125getTargetConstraintsOenEA2s);
        }
        if (!this.enforceIncoming) {
            i = ConstraintsKt.m8129constrainHeightK40F9xA(m1125getTargetConstraintsOenEA2s, i);
        }
        return ConstraintsKt.m8130constrainWidthK40F9xA(m1125getTargetConstraintsOenEA2s, intrinsicMeasurable.minIntrinsicWidth(i));
    }

    @Override
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long m1125getTargetConstraintsOenEA2s = m1125getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        if (Constraints.m8110getHasFixedHeightimpl(m1125getTargetConstraintsOenEA2s)) {
            return Constraints.m8112getMaxHeightimpl(m1125getTargetConstraintsOenEA2s);
        }
        if (!this.enforceIncoming) {
            i = ConstraintsKt.m8130constrainWidthK40F9xA(m1125getTargetConstraintsOenEA2s, i);
        }
        return ConstraintsKt.m8129constrainHeightK40F9xA(m1125getTargetConstraintsOenEA2s, intrinsicMeasurable.minIntrinsicHeight(i));
    }

    @Override
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long m1125getTargetConstraintsOenEA2s = m1125getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        if (Constraints.m8111getHasFixedWidthimpl(m1125getTargetConstraintsOenEA2s)) {
            return Constraints.m8113getMaxWidthimpl(m1125getTargetConstraintsOenEA2s);
        }
        if (!this.enforceIncoming) {
            i = ConstraintsKt.m8129constrainHeightK40F9xA(m1125getTargetConstraintsOenEA2s, i);
        }
        return ConstraintsKt.m8130constrainWidthK40F9xA(m1125getTargetConstraintsOenEA2s, intrinsicMeasurable.maxIntrinsicWidth(i));
    }

    @Override
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long m1125getTargetConstraintsOenEA2s = m1125getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        if (Constraints.m8110getHasFixedHeightimpl(m1125getTargetConstraintsOenEA2s)) {
            return Constraints.m8112getMaxHeightimpl(m1125getTargetConstraintsOenEA2s);
        }
        if (!this.enforceIncoming) {
            i = ConstraintsKt.m8130constrainWidthK40F9xA(m1125getTargetConstraintsOenEA2s, i);
        }
        return ConstraintsKt.m8129constrainHeightK40F9xA(m1125getTargetConstraintsOenEA2s, intrinsicMeasurable.maxIntrinsicHeight(i));
    }
}

package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class BoxKt$EmptyBoxMeasurePolicy$1 implements MeasurePolicy {
    public static final BoxKt$EmptyBoxMeasurePolicy$1 INSTANCE = new BoxKt$EmptyBoxMeasurePolicy$1();

    BoxKt$EmptyBoxMeasurePolicy$1() {
    }

    @Override
    public final MeasureResult mo41measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j) {
        return MeasureScope.layout$default(measureScope, Constraints.m8115getMinWidthimpl(j), Constraints.m8114getMinHeightimpl(j), null, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                Unit unit;
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 4, null);
    }
}

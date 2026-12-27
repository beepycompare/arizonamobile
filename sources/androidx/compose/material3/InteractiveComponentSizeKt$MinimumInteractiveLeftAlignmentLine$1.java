package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.math.MathKt;
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
class InteractiveComponentSizeKt$MinimumInteractiveLeftAlignmentLine$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {
    public static final InteractiveComponentSizeKt$MinimumInteractiveLeftAlignmentLine$1 INSTANCE = new InteractiveComponentSizeKt$MinimumInteractiveLeftAlignmentLine$1();

    InteractiveComponentSizeKt$MinimumInteractiveLeftAlignmentLine$1() {
        super(2, MathKt.class, "min", "min(II)I", 1);
    }

    public final Integer invoke(int i, int i2) {
        return Integer.valueOf(Math.min(i, i2));
    }

    @Override
    public Integer invoke(Integer num, Integer num2) {
        return invoke(num.intValue(), num2.intValue());
    }
}

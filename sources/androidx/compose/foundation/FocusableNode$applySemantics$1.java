package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class FocusableNode$applySemantics$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    FocusableNode$applySemantics$1(Object obj) {
        super(0, obj, FocusableNode.class, "requestFocus", "requestFocus()Z", 0);
    }

    @Override
    public final Boolean invoke() {
        return Boolean.valueOf(((FocusableNode) this.receiver).requestFocus());
    }
}

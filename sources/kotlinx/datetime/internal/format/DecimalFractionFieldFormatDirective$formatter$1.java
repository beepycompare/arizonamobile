package kotlinx.datetime.internal.format;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.datetime.internal.DecimalFraction;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
class DecimalFractionFieldFormatDirective$formatter$1<Target> extends FunctionReferenceImpl implements Function1<Target, DecimalFraction> {
    DecimalFractionFieldFormatDirective$formatter$1(Object obj) {
        super(1, obj, Accessor.class, "getterNotNull", "getterNotNull(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    @Override
    public DecimalFraction invoke(Object obj) {
        return invoke2((DecimalFractionFieldFormatDirective$formatter$1<Target>) obj);
    }

    @Override
    public final DecimalFraction invoke2(Target target) {
        return (DecimalFraction) ((Accessor) this.receiver).getterNotNull(target);
    }
}

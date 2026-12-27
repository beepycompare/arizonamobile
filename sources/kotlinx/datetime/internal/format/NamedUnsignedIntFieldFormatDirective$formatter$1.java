package kotlinx.datetime.internal.format;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
class NamedUnsignedIntFieldFormatDirective$formatter$1<Target> extends FunctionReferenceImpl implements Function1<Target, String> {
    NamedUnsignedIntFieldFormatDirective$formatter$1(Object obj) {
        super(1, obj, NamedUnsignedIntFieldFormatDirective.class, "getStringValue", "getStringValue(Ljava/lang/Object;)Ljava/lang/String;", 0);
    }

    @Override
    public String invoke(Object obj) {
        return invoke2((NamedUnsignedIntFieldFormatDirective$formatter$1<Target>) obj);
    }

    @Override
    public final String invoke2(Target target) {
        String stringValue;
        stringValue = ((NamedUnsignedIntFieldFormatDirective) this.receiver).getStringValue(target);
        return stringValue;
    }
}

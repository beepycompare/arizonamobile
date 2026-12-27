package kotlinx.datetime.format;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.Accessor;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
class TimeZoneIdDirective$formatter$1 extends FunctionReferenceImpl implements Function1<DateTimeComponentsContents, String> {
    TimeZoneIdDirective$formatter$1(Object obj) {
        super(1, obj, Accessor.class, "getterNotNull", "getterNotNull(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    @Override
    public final String invoke(DateTimeComponentsContents p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return (String) ((Accessor) this.receiver).getterNotNull(p0);
    }
}

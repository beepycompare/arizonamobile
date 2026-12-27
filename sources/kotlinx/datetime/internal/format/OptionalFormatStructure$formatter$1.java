package kotlinx.datetime.internal.format;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
class OptionalFormatStructure$formatter$1<T> extends FunctionReferenceImpl implements Function1<T, Boolean> {
    OptionalFormatStructure$formatter$1(Object obj) {
        super(1, obj, Predicate.class, "test", "test(Ljava/lang/Object;)Z", 0);
    }

    @Override
    public final Boolean invoke(T t) {
        return Boolean.valueOf(((Predicate) this.receiver).test(t));
    }

    @Override
    public Boolean invoke(Object obj) {
        return invoke((OptionalFormatStructure$formatter$1<T>) obj);
    }
}

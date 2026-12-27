package kotlinx.datetime.internal.format;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public class OptionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1<E, T> extends FunctionReferenceImpl implements Function1<T, E> {
    public OptionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1(Object obj) {
        super(1, obj, Accessor.class, "getter", "getter(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    @Override
    public final E invoke(T t) {
        return (E) ((Accessor) this.receiver).getter(t);
    }
}

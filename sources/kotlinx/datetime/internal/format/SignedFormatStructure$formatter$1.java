package kotlinx.datetime.internal.format;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
class SignedFormatStructure$formatter$1<T> extends FunctionReferenceImpl implements Function1<T, Boolean> {
    final SignedFormatStructure<T> this$0;

    SignedFormatStructure$formatter$1(SignedFormatStructure<? super T> signedFormatStructure) {
        super(1, Intrinsics.Kotlin.class, "checkIfAllNegative", "formatter$checkIfAllNegative(Lkotlinx/datetime/internal/format/SignedFormatStructure;Ljava/lang/Object;)Z", 0);
        this.this$0 = signedFormatStructure;
    }

    @Override
    public final Boolean invoke(T t) {
        boolean formatter$checkIfAllNegative;
        formatter$checkIfAllNegative = SignedFormatStructure.formatter$checkIfAllNegative(this.this$0, t);
        return Boolean.valueOf(formatter$checkIfAllNegative);
    }

    @Override
    public Boolean invoke(Object obj) {
        return invoke((SignedFormatStructure$formatter$1<T>) obj);
    }
}

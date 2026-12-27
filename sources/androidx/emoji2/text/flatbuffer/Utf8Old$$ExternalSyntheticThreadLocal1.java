package androidx.emoji2.text.flatbuffer;

import java.util.function.Supplier;
public final class Utf8Old$$ExternalSyntheticThreadLocal1 extends ThreadLocal {
    public final Supplier initialValueSupplier;

    @Override
    protected Object initialValue() {
        return this.initialValueSupplier.get();
    }
}

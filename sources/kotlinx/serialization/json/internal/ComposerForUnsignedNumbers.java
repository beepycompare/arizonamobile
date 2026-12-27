package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UByte$$ExternalSyntheticBackportN;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0010\u0005\n\u0002\u0010\n\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0019\bF\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096\u0080\u0004J\u0012\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\fH\u0096\u0080\u0004J\u0012\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\rH\u0096\u0080\u0004J\u0012\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000eH\u0096\u0080\u0004R\u000f\u0010\u0004\u001a\u00020\u0005X\u0082\u0084\b¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lkotlinx/serialization/json/internal/ComposerForUnsignedNumbers;", "Lkotlinx/serialization/json/internal/Composer;", "writer", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "forceQuoting", "", "<init>", "(Lkotlinx/serialization/json/internal/InternalJsonWriter;Z)V", "print", "", "v", "", "", "", "", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ComposerForUnsignedNumbers extends Composer {
    private final boolean forceQuoting;

    public ComposerForUnsignedNumbers(InternalJsonWriter writer, boolean z) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.forceQuoting = z;
    }

    @Override
    public void print(int i) {
        String mNm;
        String m10057m2;
        boolean z = this.forceQuoting;
        int m10088constructorimpl = UInt.m10088constructorimpl(i);
        if (z) {
            m10057m2 = UByte$$ExternalSyntheticBackportN.mNm(m10088constructorimpl, 10);
            printQuoted(m10057m2);
            return;
        }
        mNm = UByte$$ExternalSyntheticBackportN.mNm(m10088constructorimpl, 10);
        print(mNm);
    }

    @Override
    public void print(long j) {
        String m;
        String m2;
        boolean z = this.forceQuoting;
        long m10167constructorimpl = ULong.m10167constructorimpl(j);
        if (z) {
            m2 = UByte$$ExternalSyntheticBackportN.m(m10167constructorimpl, 10);
            printQuoted(m2);
            return;
        }
        m = UByte$$ExternalSyntheticBackportN.m(m10167constructorimpl, 10);
        print(m);
    }

    @Override
    public void print(byte b) {
        boolean z = this.forceQuoting;
        String m10049toStringimpl = UByte.m10049toStringimpl(UByte.m10005constructorimpl(b));
        if (z) {
            printQuoted(m10049toStringimpl);
        } else {
            print(m10049toStringimpl);
        }
    }

    @Override
    public void print(short s) {
        boolean z = this.forceQuoting;
        String m10318toStringimpl = UShort.m10318toStringimpl(UShort.m10274constructorimpl(s));
        if (z) {
            printQuoted(m10318toStringimpl);
        } else {
            print(m10318toStringimpl);
        }
    }
}

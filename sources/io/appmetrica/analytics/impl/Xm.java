package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
public final class Xm extends MessageNano {
    public static volatile Xm[] b;
    public long f850a;

    public Xm() {
        a();
    }

    public static Xm[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (b == null) {
                    b = new Xm[0];
                }
            }
        }
        return b;
    }

    public final Xm a() {
        this.f850a = 18000000L;
        this.cachedSize = -1;
        return this;
    }

    @Override
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeInt64Size(1, this.f850a) + super.computeSerializedSize();
    }

    @Override
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeInt64(1, this.f850a);
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override
    public final Xm mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                break;
            } else if (readTag != 8) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                    break;
                }
            } else {
                this.f850a = codedInputByteBufferNano.readInt64();
            }
        }
        return this;
    }

    public static Xm b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new Xm().mergeFrom(codedInputByteBufferNano);
    }

    public static Xm a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (Xm) MessageNano.mergeFrom(new Xm(), bArr);
    }
}

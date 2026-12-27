package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
public final class C0417m6 extends MessageNano {
    public static volatile C0417m6[] b;
    public String f1097a;

    public C0417m6() {
        a();
    }

    public static C0417m6[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (b == null) {
                    b = new C0417m6[0];
                }
            }
        }
        return b;
    }

    public final C0417m6 a() {
        this.f1097a = "";
        this.cachedSize = -1;
        return this;
    }

    @Override
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeStringSize(1, this.f1097a) + super.computeSerializedSize();
    }

    @Override
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeString(1, this.f1097a);
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override
    public final C0417m6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                break;
            } else if (readTag != 10) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                    break;
                }
            } else {
                this.f1097a = codedInputByteBufferNano.readString();
            }
        }
        return this;
    }

    public static C0417m6 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0417m6().mergeFrom(codedInputByteBufferNano);
    }

    public static C0417m6 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0417m6) MessageNano.mergeFrom(new C0417m6(), bArr);
    }
}

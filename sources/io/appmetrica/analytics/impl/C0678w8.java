package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
public final class C0678w8 extends MessageNano {
    public static volatile C0678w8[] b;
    public C0704x8 f1265a;

    public C0678w8() {
        a();
    }

    public static C0678w8[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (b == null) {
                    b = new C0678w8[0];
                }
            }
        }
        return b;
    }

    public final C0678w8 a() {
        this.f1265a = null;
        this.cachedSize = -1;
        return this;
    }

    @Override
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0704x8 c0704x8 = this.f1265a;
        return c0704x8 != null ? CodedOutputByteBufferNano.computeMessageSize(1, c0704x8) + computeSerializedSize : computeSerializedSize;
    }

    @Override
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C0704x8 c0704x8 = this.f1265a;
        if (c0704x8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0704x8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override
    public final C0678w8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                break;
            } else if (readTag != 10) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                    break;
                }
            } else {
                if (this.f1265a == null) {
                    this.f1265a = new C0704x8();
                }
                codedInputByteBufferNano.readMessage(this.f1265a);
            }
        }
        return this;
    }

    public static C0678w8 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0678w8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0678w8 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0678w8) MessageNano.mergeFrom(new C0678w8(), bArr);
    }
}

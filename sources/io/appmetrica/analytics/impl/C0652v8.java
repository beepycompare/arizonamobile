package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;
public final class C0652v8 extends MessageNano {
    public static volatile C0652v8[] c;
    public byte[] f1252a;
    public C0756z8 b;

    public C0652v8() {
        a();
    }

    public static C0652v8[] b() {
        if (c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (c == null) {
                    c = new C0652v8[0];
                }
            }
        }
        return c;
    }

    public final C0652v8 a() {
        this.f1252a = WireFormatNano.EMPTY_BYTES;
        this.b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if (!Arrays.equals(this.f1252a, WireFormatNano.EMPTY_BYTES)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f1252a);
        }
        C0756z8 c0756z8 = this.b;
        return c0756z8 != null ? CodedOutputByteBufferNano.computeMessageSize(2, c0756z8) + computeSerializedSize : computeSerializedSize;
    }

    @Override
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!Arrays.equals(this.f1252a, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(1, this.f1252a);
        }
        C0756z8 c0756z8 = this.b;
        if (c0756z8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c0756z8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override
    public final C0652v8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                break;
            } else if (readTag == 10) {
                this.f1252a = codedInputByteBufferNano.readBytes();
            } else if (readTag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                    break;
                }
            } else {
                if (this.b == null) {
                    this.b = new C0756z8();
                }
                codedInputByteBufferNano.readMessage(this.b);
            }
        }
        return this;
    }

    public static C0652v8 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0652v8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0652v8 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0652v8) MessageNano.mergeFrom(new C0652v8(), bArr);
    }
}

package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
public final class C0704x8 extends MessageNano {
    public static volatile C0704x8[] e;
    public G8 f1281a;
    public I8 b;
    public C0756z8 c;
    public F8 d;

    public C0704x8() {
        a();
    }

    public static C0704x8[] b() {
        if (e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (e == null) {
                    e = new C0704x8[0];
                }
            }
        }
        return e;
    }

    public final C0704x8 a() {
        this.f1281a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.cachedSize = -1;
        return this;
    }

    @Override
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        G8 g8 = this.f1281a;
        if (g8 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, g8);
        }
        I8 i8 = this.b;
        if (i8 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, i8);
        }
        C0756z8 c0756z8 = this.c;
        if (c0756z8 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, c0756z8);
        }
        F8 f8 = this.d;
        return f8 != null ? CodedOutputByteBufferNano.computeMessageSize(4, f8) + computeSerializedSize : computeSerializedSize;
    }

    @Override
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        G8 g8 = this.f1281a;
        if (g8 != null) {
            codedOutputByteBufferNano.writeMessage(1, g8);
        }
        I8 i8 = this.b;
        if (i8 != null) {
            codedOutputByteBufferNano.writeMessage(2, i8);
        }
        C0756z8 c0756z8 = this.c;
        if (c0756z8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c0756z8);
        }
        F8 f8 = this.d;
        if (f8 != null) {
            codedOutputByteBufferNano.writeMessage(4, f8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override
    public final C0704x8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                break;
            } else if (readTag == 10) {
                if (this.f1281a == null) {
                    this.f1281a = new G8();
                }
                codedInputByteBufferNano.readMessage(this.f1281a);
            } else if (readTag == 18) {
                if (this.b == null) {
                    this.b = new I8();
                }
                codedInputByteBufferNano.readMessage(this.b);
            } else if (readTag == 26) {
                if (this.c == null) {
                    this.c = new C0756z8();
                }
                codedInputByteBufferNano.readMessage(this.c);
            } else if (readTag != 34) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                    break;
                }
            } else {
                if (this.d == null) {
                    this.d = new F8();
                }
                codedInputByteBufferNano.readMessage(this.d);
            }
        }
        return this;
    }

    public static C0704x8 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0704x8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0704x8 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0704x8) MessageNano.mergeFrom(new C0704x8(), bArr);
    }
}

package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
public final class C0314i6 extends MessageNano {
    public static volatile C0314i6[] d;
    public C0288h6 f1036a;
    public String b;
    public int c;

    public C0314i6() {
        a();
    }

    public static C0314i6[] b() {
        if (d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (d == null) {
                    d = new C0314i6[0];
                }
            }
        }
        return d;
    }

    public final C0314i6 a() {
        this.f1036a = null;
        this.b = "";
        this.c = -1;
        this.cachedSize = -1;
        return this;
    }

    @Override
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0288h6 c0288h6 = this.f1036a;
        if (c0288h6 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0288h6);
        }
        if (!this.b.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.b);
        }
        int i = this.c;
        return i != -1 ? CodedOutputByteBufferNano.computeInt32Size(3, i) + computeSerializedSize : computeSerializedSize;
    }

    @Override
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C0288h6 c0288h6 = this.f1036a;
        if (c0288h6 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0288h6);
        }
        if (!this.b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.b);
        }
        int i = this.c;
        if (i != -1) {
            codedOutputByteBufferNano.writeInt32(3, i);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override
    public final C0314i6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                break;
            } else if (readTag == 10) {
                if (this.f1036a == null) {
                    this.f1036a = new C0288h6();
                }
                codedInputByteBufferNano.readMessage(this.f1036a);
            } else if (readTag == 18) {
                this.b = codedInputByteBufferNano.readString();
            } else if (readTag != 24) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                    break;
                }
            } else {
                int readInt32 = codedInputByteBufferNano.readInt32();
                if (readInt32 == -1 || readInt32 == 0 || readInt32 == 1) {
                    this.c = readInt32;
                }
            }
        }
        return this;
    }

    public static C0314i6 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0314i6().mergeFrom(codedInputByteBufferNano);
    }

    public static C0314i6 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0314i6) MessageNano.mergeFrom(new C0314i6(), bArr);
    }
}

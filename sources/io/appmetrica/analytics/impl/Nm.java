package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
public final class Nm extends MessageNano {
    public static volatile Nm[] b;
    public String f697a;

    public Nm() {
        a();
    }

    public static Nm[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (b == null) {
                    b = new Nm[0];
                }
            }
        }
        return b;
    }

    public final Nm a() {
        this.f697a = "";
        this.cachedSize = -1;
        return this;
    }

    @Override
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        return !this.f697a.equals("") ? CodedOutputByteBufferNano.computeStringSize(1, this.f697a) + computeSerializedSize : computeSerializedSize;
    }

    @Override
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f697a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f697a);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override
    public final Nm mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                break;
            } else if (readTag != 10) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                    break;
                }
            } else {
                this.f697a = codedInputByteBufferNano.readString();
            }
        }
        return this;
    }

    public static Nm b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new Nm().mergeFrom(codedInputByteBufferNano);
    }

    public static Nm a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (Nm) MessageNano.mergeFrom(new Nm(), bArr);
    }
}

package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
public final class C0249fj extends MessageNano {
    public static volatile C0249fj[] d;
    public boolean f986a;
    public C0223ej b;
    public C0198dj c;

    public C0249fj() {
        a();
    }

    public static C0249fj[] b() {
        if (d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (d == null) {
                    d = new C0249fj[0];
                }
            }
        }
        return d;
    }

    public final C0249fj a() {
        this.f986a = false;
        this.b = null;
        this.c = null;
        this.cachedSize = -1;
        return this;
    }

    @Override
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        boolean z = this.f986a;
        if (z) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(1, z);
        }
        C0223ej c0223ej = this.b;
        if (c0223ej != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c0223ej);
        }
        C0198dj c0198dj = this.c;
        return c0198dj != null ? CodedOutputByteBufferNano.computeMessageSize(3, c0198dj) + computeSerializedSize : computeSerializedSize;
    }

    @Override
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        boolean z = this.f986a;
        if (z) {
            codedOutputByteBufferNano.writeBool(1, z);
        }
        C0223ej c0223ej = this.b;
        if (c0223ej != null) {
            codedOutputByteBufferNano.writeMessage(2, c0223ej);
        }
        C0198dj c0198dj = this.c;
        if (c0198dj != null) {
            codedOutputByteBufferNano.writeMessage(3, c0198dj);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override
    public final C0249fj mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                break;
            } else if (readTag == 8) {
                this.f986a = codedInputByteBufferNano.readBool();
            } else if (readTag == 18) {
                if (this.b == null) {
                    this.b = new C0223ej();
                }
                codedInputByteBufferNano.readMessage(this.b);
            } else if (readTag != 26) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                    break;
                }
            } else {
                if (this.c == null) {
                    this.c = new C0198dj();
                }
                codedInputByteBufferNano.readMessage(this.c);
            }
        }
        return this;
    }

    public static C0249fj b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0249fj().mergeFrom(codedInputByteBufferNano);
    }

    public static C0249fj a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0249fj) MessageNano.mergeFrom(new C0249fj(), bArr);
    }
}

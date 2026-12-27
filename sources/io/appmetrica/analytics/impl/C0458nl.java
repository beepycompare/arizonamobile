package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
public final class C0458nl extends MessageNano {
    public static volatile C0458nl[] b;
    public C0484ol[] f1124a;

    public C0458nl() {
        a();
    }

    public static C0458nl[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (b == null) {
                    b = new C0458nl[0];
                }
            }
        }
        return b;
    }

    public final C0458nl a() {
        this.f1124a = C0484ol.b();
        this.cachedSize = -1;
        return this;
    }

    @Override
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0484ol[] c0484olArr = this.f1124a;
        if (c0484olArr != null && c0484olArr.length > 0) {
            int i = 0;
            while (true) {
                C0484ol[] c0484olArr2 = this.f1124a;
                if (i >= c0484olArr2.length) {
                    break;
                }
                C0484ol c0484ol = c0484olArr2[i];
                if (c0484ol != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c0484ol) + computeSerializedSize;
                }
                i++;
            }
        }
        return computeSerializedSize;
    }

    @Override
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C0484ol[] c0484olArr = this.f1124a;
        if (c0484olArr != null && c0484olArr.length > 0) {
            int i = 0;
            while (true) {
                C0484ol[] c0484olArr2 = this.f1124a;
                if (i >= c0484olArr2.length) {
                    break;
                }
                C0484ol c0484ol = c0484olArr2[i];
                if (c0484ol != null) {
                    codedOutputByteBufferNano.writeMessage(1, c0484ol);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override
    public final C0458nl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                break;
            } else if (readTag != 10) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                    break;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C0484ol[] c0484olArr = this.f1124a;
                int length = c0484olArr == null ? 0 : c0484olArr.length;
                int i = repeatedFieldArrayLength + length;
                C0484ol[] c0484olArr2 = new C0484ol[i];
                if (length != 0) {
                    System.arraycopy(c0484olArr, 0, c0484olArr2, 0, length);
                }
                while (length < i - 1) {
                    C0484ol c0484ol = new C0484ol();
                    c0484olArr2[length] = c0484ol;
                    codedInputByteBufferNano.readMessage(c0484ol);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0484ol c0484ol2 = new C0484ol();
                c0484olArr2[length] = c0484ol2;
                codedInputByteBufferNano.readMessage(c0484ol2);
                this.f1124a = c0484olArr2;
            }
        }
        return this;
    }

    public static C0458nl b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0458nl().mergeFrom(codedInputByteBufferNano);
    }

    public static C0458nl a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0458nl) MessageNano.mergeFrom(new C0458nl(), bArr);
    }
}

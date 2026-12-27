package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
public final class C0239f9 extends MessageNano {
    public static volatile C0239f9[] b;
    public C0213e9[] f984a;

    public C0239f9() {
        a();
    }

    public static C0239f9[] b() {
        if (b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (b == null) {
                    b = new C0239f9[0];
                }
            }
        }
        return b;
    }

    public final C0239f9 a() {
        this.f984a = C0213e9.b();
        this.cachedSize = -1;
        return this;
    }

    @Override
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0213e9[] c0213e9Arr = this.f984a;
        if (c0213e9Arr != null && c0213e9Arr.length > 0) {
            int i = 0;
            while (true) {
                C0213e9[] c0213e9Arr2 = this.f984a;
                if (i >= c0213e9Arr2.length) {
                    break;
                }
                C0213e9 c0213e9 = c0213e9Arr2[i];
                if (c0213e9 != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c0213e9) + computeSerializedSize;
                }
                i++;
            }
        }
        return computeSerializedSize;
    }

    @Override
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C0213e9[] c0213e9Arr = this.f984a;
        if (c0213e9Arr != null && c0213e9Arr.length > 0) {
            int i = 0;
            while (true) {
                C0213e9[] c0213e9Arr2 = this.f984a;
                if (i >= c0213e9Arr2.length) {
                    break;
                }
                C0213e9 c0213e9 = c0213e9Arr2[i];
                if (c0213e9 != null) {
                    codedOutputByteBufferNano.writeMessage(1, c0213e9);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override
    public final C0239f9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                C0213e9[] c0213e9Arr = this.f984a;
                int length = c0213e9Arr == null ? 0 : c0213e9Arr.length;
                int i = repeatedFieldArrayLength + length;
                C0213e9[] c0213e9Arr2 = new C0213e9[i];
                if (length != 0) {
                    System.arraycopy(c0213e9Arr, 0, c0213e9Arr2, 0, length);
                }
                while (length < i - 1) {
                    C0213e9 c0213e9 = new C0213e9();
                    c0213e9Arr2[length] = c0213e9;
                    codedInputByteBufferNano.readMessage(c0213e9);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0213e9 c0213e92 = new C0213e9();
                c0213e9Arr2[length] = c0213e92;
                codedInputByteBufferNano.readMessage(c0213e92);
                this.f984a = c0213e9Arr2;
            }
        }
        return this;
    }

    public static C0239f9 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0239f9().mergeFrom(codedInputByteBufferNano);
    }

    public static C0239f9 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0239f9) MessageNano.mergeFrom(new C0239f9(), bArr);
    }
}

package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
public final class F8 extends MessageNano {
    public static volatile F8[] c;
    public C0652v8 f548a;
    public C0652v8[] b;

    public F8() {
        a();
    }

    public static F8[] b() {
        if (c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (c == null) {
                    c = new F8[0];
                }
            }
        }
        return c;
    }

    public final F8 a() {
        this.f548a = null;
        this.b = C0652v8.b();
        this.cachedSize = -1;
        return this;
    }

    @Override
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0652v8 c0652v8 = this.f548a;
        if (c0652v8 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0652v8);
        }
        C0652v8[] c0652v8Arr = this.b;
        if (c0652v8Arr != null && c0652v8Arr.length > 0) {
            int i = 0;
            while (true) {
                C0652v8[] c0652v8Arr2 = this.b;
                if (i >= c0652v8Arr2.length) {
                    break;
                }
                C0652v8 c0652v82 = c0652v8Arr2[i];
                if (c0652v82 != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(2, c0652v82) + computeSerializedSize;
                }
                i++;
            }
        }
        return computeSerializedSize;
    }

    @Override
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C0652v8 c0652v8 = this.f548a;
        if (c0652v8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0652v8);
        }
        C0652v8[] c0652v8Arr = this.b;
        if (c0652v8Arr != null && c0652v8Arr.length > 0) {
            int i = 0;
            while (true) {
                C0652v8[] c0652v8Arr2 = this.b;
                if (i >= c0652v8Arr2.length) {
                    break;
                }
                C0652v8 c0652v82 = c0652v8Arr2[i];
                if (c0652v82 != null) {
                    codedOutputByteBufferNano.writeMessage(2, c0652v82);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override
    public final F8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                break;
            } else if (readTag == 10) {
                if (this.f548a == null) {
                    this.f548a = new C0652v8();
                }
                codedInputByteBufferNano.readMessage(this.f548a);
            } else if (readTag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                    break;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C0652v8[] c0652v8Arr = this.b;
                int length = c0652v8Arr == null ? 0 : c0652v8Arr.length;
                int i = repeatedFieldArrayLength + length;
                C0652v8[] c0652v8Arr2 = new C0652v8[i];
                if (length != 0) {
                    System.arraycopy(c0652v8Arr, 0, c0652v8Arr2, 0, length);
                }
                while (length < i - 1) {
                    C0652v8 c0652v8 = new C0652v8();
                    c0652v8Arr2[length] = c0652v8;
                    codedInputByteBufferNano.readMessage(c0652v8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0652v8 c0652v82 = new C0652v8();
                c0652v8Arr2[length] = c0652v82;
                codedInputByteBufferNano.readMessage(c0652v82);
                this.b = c0652v8Arr2;
            }
        }
        return this;
    }

    public static F8 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new F8().mergeFrom(codedInputByteBufferNano);
    }

    public static F8 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (F8) MessageNano.mergeFrom(new F8(), bArr);
    }
}

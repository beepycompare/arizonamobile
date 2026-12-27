package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
public final class C0288h6 extends MessageNano {
    public static volatile C0288h6[] d;
    public C0521q6 f1015a;
    public C0521q6[] b;
    public String c;

    public C0288h6() {
        a();
    }

    public static C0288h6[] b() {
        if (d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (d == null) {
                    d = new C0288h6[0];
                }
            }
        }
        return d;
    }

    public final C0288h6 a() {
        this.f1015a = null;
        this.b = C0521q6.b();
        this.c = "";
        this.cachedSize = -1;
        return this;
    }

    @Override
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0521q6 c0521q6 = this.f1015a;
        if (c0521q6 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0521q6);
        }
        C0521q6[] c0521q6Arr = this.b;
        if (c0521q6Arr != null && c0521q6Arr.length > 0) {
            int i = 0;
            while (true) {
                C0521q6[] c0521q6Arr2 = this.b;
                if (i >= c0521q6Arr2.length) {
                    break;
                }
                C0521q6 c0521q62 = c0521q6Arr2[i];
                if (c0521q62 != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c0521q62);
                }
                i++;
            }
        }
        return !this.c.equals("") ? CodedOutputByteBufferNano.computeStringSize(3, this.c) + computeSerializedSize : computeSerializedSize;
    }

    @Override
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C0521q6 c0521q6 = this.f1015a;
        if (c0521q6 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0521q6);
        }
        C0521q6[] c0521q6Arr = this.b;
        if (c0521q6Arr != null && c0521q6Arr.length > 0) {
            int i = 0;
            while (true) {
                C0521q6[] c0521q6Arr2 = this.b;
                if (i >= c0521q6Arr2.length) {
                    break;
                }
                C0521q6 c0521q62 = c0521q6Arr2[i];
                if (c0521q62 != null) {
                    codedOutputByteBufferNano.writeMessage(2, c0521q62);
                }
                i++;
            }
        }
        if (!this.c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.c);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override
    public final C0288h6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                break;
            } else if (readTag == 10) {
                if (this.f1015a == null) {
                    this.f1015a = new C0521q6();
                }
                codedInputByteBufferNano.readMessage(this.f1015a);
            } else if (readTag == 18) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C0521q6[] c0521q6Arr = this.b;
                int length = c0521q6Arr == null ? 0 : c0521q6Arr.length;
                int i = repeatedFieldArrayLength + length;
                C0521q6[] c0521q6Arr2 = new C0521q6[i];
                if (length != 0) {
                    System.arraycopy(c0521q6Arr, 0, c0521q6Arr2, 0, length);
                }
                while (length < i - 1) {
                    C0521q6 c0521q6 = new C0521q6();
                    c0521q6Arr2[length] = c0521q6;
                    codedInputByteBufferNano.readMessage(c0521q6);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0521q6 c0521q62 = new C0521q6();
                c0521q6Arr2[length] = c0521q62;
                codedInputByteBufferNano.readMessage(c0521q62);
                this.b = c0521q6Arr2;
            } else if (readTag != 26) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                    break;
                }
            } else {
                this.c = codedInputByteBufferNano.readString();
            }
        }
        return this;
    }

    public static C0288h6 b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C0288h6().mergeFrom(codedInputByteBufferNano);
    }

    public static C0288h6 a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C0288h6) MessageNano.mergeFrom(new C0288h6(), bArr);
    }
}

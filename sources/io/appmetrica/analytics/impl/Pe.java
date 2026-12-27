package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class Pe implements InterfaceC0626u8 {
    public final Te f724a;
    public final A3 b;
    public final Va c;
    public final C0375kg d;

    public Pe() {
        this(new Te(), new A3(), new Va(100), new C0375kg());
    }

    @Override
    public final List<Xi> fromModel(Oe oe) {
        Xi xi;
        N8 n8 = new N8();
        n8.f687a = oe.f708a;
        n8.f = new C8();
        Qe qe = oe.b;
        A8 a8 = new A8();
        a8.f461a = StringUtils.getUTF8Bytes(qe.f739a);
        C0513po a2 = this.c.a(qe.b);
        a8.b = StringUtils.getUTF8Bytes((String) a2.f1160a);
        a8.e = qe.c.size();
        Map<String, String> map = qe.d;
        if (map != null) {
            xi = this.f724a.fromModel(map);
            a8.c = (E8) xi.f846a;
        } else {
            xi = null;
        }
        n8.f.f498a = a8;
        int i = 0;
        char c = 1;
        C0518q3 c0518q3 = new C0518q3(C0518q3.b(a2, xi));
        List list = qe.c;
        ArrayList arrayList = new ArrayList();
        this.d.getClass();
        int computeInt32Size = n8.f687a != new N8().f687a ? CodedOutputByteBufferNano.computeInt32Size(1, n8.f687a) : 0;
        M8 m8 = n8.b;
        if (m8 != null) {
            computeInt32Size += CodedOutputByteBufferNano.computeMessageSize(2, m8);
        }
        K8 k8 = n8.c;
        if (k8 != null) {
            computeInt32Size += CodedOutputByteBufferNano.computeMessageSize(3, k8);
        }
        L8 l8 = n8.d;
        int i2 = 4;
        if (l8 != null) {
            computeInt32Size += CodedOutputByteBufferNano.computeMessageSize(4, l8);
        }
        C0678w8 c0678w8 = n8.e;
        if (c0678w8 != null) {
            computeInt32Size += CodedOutputByteBufferNano.computeMessageSize(5, c0678w8);
        }
        C8 c8 = n8.f;
        if (c8 != null) {
            computeInt32Size += CodedOutputByteBufferNano.computeMessageSize(6, c8);
        }
        ArrayList arrayList2 = new ArrayList();
        N8 n82 = new N8();
        n82.f687a = n8.f687a;
        C8 c82 = new C8();
        n82.f = c82;
        c82.f498a = new A8();
        A8 a82 = n82.f.f498a;
        A8 a83 = n8.f.f498a;
        a82.b = a83.b;
        a82.f461a = a83.f461a;
        a82.e = a83.e;
        a82.c = a83.c;
        C0518q3 c0518q32 = c0518q3;
        int i3 = 0;
        int i4 = computeInt32Size;
        while (i3 < list.size()) {
            char c2 = c;
            B8 b8 = new B8();
            b8.f478a = i3;
            int i5 = i;
            Xi fromModel = this.b.fromModel((B3) list.get(i3));
            b8.b = (C0704x8) fromModel.f846a;
            fromModel.b.getBytesTruncated();
            Xi xi2 = new Xi(b8, fromModel);
            this.d.getClass();
            int computeTagSize = CodedOutputByteBufferNano.computeTagSize(i2);
            int computeMessageSizeNoTag = CodedOutputByteBufferNano.computeMessageSizeNoTag((B8) xi2.f846a);
            int computeRawVarint32Size = computeTagSize + computeMessageSizeNoTag + ((computeMessageSizeNoTag & (-128)) == 0 ? i5 : CodedOutputByteBufferNano.computeRawVarint32Size(computeMessageSizeNoTag));
            if (arrayList2.size() != 0 && i4 + computeRawVarint32Size > 204800) {
                n82.f.f498a.d = (B8[]) arrayList2.toArray(new B8[arrayList2.size()]);
                ArrayList arrayList3 = new ArrayList();
                arrayList.add(new Xi(n82, c0518q32));
                N8 n83 = new N8();
                n83.f687a = n8.f687a;
                C8 c83 = new C8();
                n83.f = c83;
                c83.f498a = new A8();
                A8 a84 = n83.f.f498a;
                A8 a85 = n8.f.f498a;
                a84.b = a85.b;
                a84.f461a = a85.f461a;
                a84.e = a85.e;
                a84.c = a85.c;
                c0518q32 = c0518q3;
                i4 = computeInt32Size;
                n82 = n83;
                arrayList2 = arrayList3;
            }
            arrayList2.add((B8) xi2.f846a);
            InterfaceC0543r3[] interfaceC0543r3Arr = new InterfaceC0543r3[2];
            interfaceC0543r3Arr[i5] = c0518q32;
            interfaceC0543r3Arr[c2] = xi2.b;
            c0518q32 = new C0518q3(C0518q3.b(interfaceC0543r3Arr));
            i4 += computeRawVarint32Size;
            i3++;
            c = c2;
            i = i5;
            i2 = 4;
        }
        n82.f.f498a.d = (B8[]) arrayList2.toArray(new B8[arrayList2.size()]);
        arrayList.add(new Xi(n82, c0518q32));
        return arrayList;
    }

    @Override
    public final Object toModel(Object obj) {
        List list = (List) obj;
        throw new UnsupportedOperationException();
    }

    public Pe(Te te, A3 a3, Va va, C0375kg c0375kg) {
        this.f724a = te;
        this.b = a3;
        this.c = va;
        this.d = c0375kg;
    }

    public final Oe a(List<Xi> list) {
        throw new UnsupportedOperationException();
    }
}

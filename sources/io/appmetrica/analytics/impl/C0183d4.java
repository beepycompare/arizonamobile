package io.appmetrica.analytics.impl;

import android.util.Base64;
import android.util.Pair;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.HashMap;
public final class C0183d4 extends C0236f6 {
    public HashMap q;
    public C0771zn r;
    public C0693wn s;
    public C0693wn t;
    public C0492p3 u;
    public C0771zn v;

    public C0183d4(PublicLogger publicLogger) {
        this("", "", 0, 0, publicLogger);
    }

    public static C0236f6 b(String str, String str2) {
        C0236f6 c0236f6 = new C0236f6("", 0);
        Db db = Db.EVENT_TYPE_UNDEFINED;
        c0236f6.d = 5376;
        c0236f6.a(str, str2);
        return c0236f6;
    }

    public static C0236f6 n() {
        C0236f6 c0236f6 = new C0236f6("", 0);
        Db db = Db.EVENT_TYPE_UNDEFINED;
        c0236f6.d = 5632;
        return c0236f6;
    }

    public static C0236f6 o() {
        C0236f6 c0236f6 = new C0236f6("", 0);
        Db db = Db.EVENT_TYPE_UNDEFINED;
        c0236f6.d = 40961;
        return c0236f6;
    }

    public final void a(String str, String str2, EnumC0157c4 enumC0157c4) {
        boolean equalsNullSafety = StringUtils.equalsNullSafety(str, str2);
        HashMap hashMap = this.q;
        if (!equalsNullSafety) {
            hashMap.put(enumC0157c4, Integer.valueOf(StringUtils.getUTF8Bytes(str).length - StringUtils.getUTF8Bytes(str2).length));
        } else {
            hashMap.remove(enumC0157c4);
        }
        int i = 0;
        for (Integer num : this.q.values()) {
            i += num.intValue();
        }
        this.g = i;
    }

    @Override
    public final void c(String str) {
        C0771zn c0771zn = this.v;
        c0771zn.getClass();
        this.h = c0771zn.a(str);
    }

    public final String d(String str) {
        C0771zn c0771zn = this.r;
        c0771zn.getClass();
        String a2 = c0771zn.a(str);
        a(str, a2, EnumC0157c4.NAME);
        return a2;
    }

    public final String e(String str) {
        C0693wn c0693wn = this.s;
        c0693wn.getClass();
        String a2 = c0693wn.a(str);
        a(str, a2, EnumC0157c4.VALUE);
        return a2;
    }

    public final C0183d4 f(String str) {
        C0693wn c0693wn = this.t;
        c0693wn.getClass();
        String a2 = c0693wn.a(str);
        a(str, a2, EnumC0157c4.VALUE);
        this.b = a2;
        return this;
    }

    public final HashMap<EnumC0157c4, Integer> p() {
        return this.q;
    }

    @Override
    public final void setName(String str) {
        this.f979a = d(str);
    }

    @Override
    public final void setValue(String str) {
        this.b = e(str);
    }

    @Override
    public final void setValueBytes(byte[] bArr) {
        a(bArr);
    }

    public C0183d4(String str, int i, PublicLogger publicLogger) {
        this("", str, i, publicLogger);
    }

    public C0183d4(String str, String str2, int i, PublicLogger publicLogger) {
        this(str, str2, i, 0, publicLogger);
    }

    public C0183d4(int i, PublicLogger publicLogger, long j) {
        this("", "", i, publicLogger);
        b(j);
    }

    public C0183d4(byte[] bArr, String str, int i, PublicLogger publicLogger) {
        this.q = new HashMap();
        a(publicLogger);
        a(bArr);
        this.f979a = d(str);
        setType(i);
    }

    public final C0183d4 a(HashMap<EnumC0157c4, Integer> hashMap) {
        this.q = hashMap;
        return this;
    }

    public final void a(PublicLogger publicLogger) {
        this.r = new C0771zn(1000, "event name", publicLogger);
        this.s = new C0693wn(245760, "event value", publicLogger);
        this.t = new C0693wn(1024000, "event extended value", publicLogger);
        this.u = new C0492p3(245760, "event value bytes", publicLogger);
        this.v = new C0771zn(200, "user profile id", publicLogger);
    }

    public final void a(byte[] bArr) {
        C0492p3 c0492p3 = this.u;
        c0492p3.getClass();
        byte[] a2 = c0492p3.a(bArr);
        EnumC0157c4 enumC0157c4 = EnumC0157c4.VALUE;
        int length = bArr.length;
        int length2 = a2.length;
        HashMap hashMap = this.q;
        if (length != length2) {
            hashMap.put(enumC0157c4, Integer.valueOf(bArr.length - a2.length));
        } else {
            hashMap.remove(enumC0157c4);
        }
        int i = 0;
        for (Integer num : this.q.values()) {
            i += num.intValue();
        }
        this.g = i;
        super.setValueBytes(a2);
    }

    public static C0236f6 a(Lo lo) {
        C0236f6 o = o();
        o.setValue(new String(Base64.encode(MessageNano.toByteArray(lo), 0)));
        return o;
    }

    public static C0183d4 a(PublicLogger publicLogger, C0352jj c0352jj) {
        int i;
        C0183d4 c0183d4 = new C0183d4(publicLogger);
        Db db = Db.EVENT_TYPE_UNDEFINED;
        c0183d4.d = 40976;
        C0301hj c0301hj = new C0301hj();
        c0301hj.b = c0352jj.f1056a.currency.getCurrencyCode().getBytes();
        c0301hj.f = c0352jj.f1056a.priceMicros;
        c0301hj.c = StringUtils.stringToBytesForProtobuf(new C0771zn(200, "revenue productID", c0352jj.e).a(c0352jj.f1056a.productID));
        c0301hj.f1023a = ((Integer) WrapUtils.getOrDefault(c0352jj.f1056a.quantity, 1)).intValue();
        C0693wn c0693wn = c0352jj.b;
        String str = c0352jj.f1056a.payload;
        c0693wn.getClass();
        c0301hj.d = StringUtils.stringToBytesForProtobuf(c0693wn.a(str));
        if (Oo.a(c0352jj.f1056a.receipt)) {
            C0172cj c0172cj = new C0172cj();
            String str2 = (String) c0352jj.c.a(c0352jj.f1056a.receipt.data);
            i = !StringUtils.equalsNullSafety(c0352jj.f1056a.receipt.data, str2) ? c0352jj.f1056a.receipt.data.length() : 0;
            c0172cj.f934a = StringUtils.stringToBytesForProtobuf(str2);
            c0172cj.b = StringUtils.stringToBytesForProtobuf((String) c0352jj.d.a(c0352jj.f1056a.receipt.signature));
            c0301hj.e = c0172cj;
        } else {
            i = 0;
        }
        Pair pair = new Pair(MessageNano.toByteArray(c0301hj), Integer.valueOf(i));
        c0183d4.b = c0183d4.e(new String(Base64.encode((byte[]) pair.first, 0)));
        c0183d4.g = ((Integer) pair.second).intValue();
        return c0183d4;
    }

    public C0183d4(byte[] bArr, String str, int i, PublicLogger publicLogger, long j) {
        this(bArr, str, i, publicLogger);
        b(j);
    }

    public C0183d4(String str, String str2, int i, int i2, PublicLogger publicLogger) {
        this.q = new HashMap();
        a(publicLogger);
        this.b = e(str);
        this.f979a = d(str2);
        setType(i);
        setCustomType(i2);
    }

    public static C0183d4 a(PublicLogger publicLogger, F f) {
        C0183d4 c0183d4 = new C0183d4(publicLogger);
        Db db = Db.EVENT_TYPE_UNDEFINED;
        c0183d4.d = 40977;
        kotlin.Pair a2 = f.a();
        c0183d4.b = c0183d4.e(new String(Base64.encode((byte[]) a2.getFirst(), 0)));
        c0183d4.g = ((Integer) a2.getSecond()).intValue();
        return c0183d4;
    }
}

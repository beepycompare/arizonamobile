package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
public final class F {
    public final AdRevenue f542a;
    public final boolean b;
    public final InterfaceC0617u c;
    public final C0771zn d;
    public final C0693wn e;

    public F(AdRevenue adRevenue, boolean z, Gn gn, PublicLogger publicLogger) {
        this.f542a = adRevenue;
        this.b = z;
        this.c = gn;
        this.d = new C0771zn(100, "ad revenue strings", publicLogger);
        this.e = new C0693wn(30720, "ad revenue payload", publicLogger);
    }

    public final Pair a() {
        Map linkedHashMap;
        C0565s c0565s = new C0565s();
        int i = 0;
        for (Pair pair : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(this.f542a.adNetwork, new C0721y(c0565s)), TuplesKt.to(this.f542a.adPlacementId, new C0747z(c0565s)), TuplesKt.to(this.f542a.adPlacementName, new A(c0565s)), TuplesKt.to(this.f542a.adUnitId, new B(c0565s)), TuplesKt.to(this.f542a.adUnitName, new C(c0565s)), TuplesKt.to(this.f542a.precision, new D(c0565s)), TuplesKt.to(this.f542a.currency.getCurrencyCode(), new E(c0565s))})) {
            String str = (String) pair.getFirst();
            C0771zn c0771zn = this.d;
            c0771zn.getClass();
            String a2 = c0771zn.a(str);
            byte[] stringToBytesForProtobuf = StringUtils.stringToBytesForProtobuf(str);
            byte[] stringToBytesForProtobuf2 = StringUtils.stringToBytesForProtobuf(a2);
            ((Function1) pair.getSecond()).invoke(stringToBytesForProtobuf2);
            i += stringToBytesForProtobuf.length - stringToBytesForProtobuf2.length;
        }
        Integer num = (Integer) G.f561a.get(this.f542a.adType);
        c0565s.d = num != null ? num.intValue() : 0;
        r rVar = new r();
        BigDecimal bigDecimal = this.f542a.adRevenue;
        BigInteger bigInteger = P7.f721a;
        int i2 = -bigDecimal.scale();
        BigInteger unscaledValue = bigDecimal.unscaledValue();
        while (true) {
            if (unscaledValue.compareTo(P7.f721a) <= 0 && unscaledValue.compareTo(P7.b) >= 0) {
                break;
            }
            unscaledValue = unscaledValue.divide(BigInteger.TEN);
            i2++;
        }
        Pair pair2 = TuplesKt.to(Long.valueOf(unscaledValue.longValue()), Integer.valueOf(i2));
        long longValue = ((Number) pair2.getFirst()).longValue();
        int intValue = ((Number) pair2.getSecond()).intValue();
        rVar.f1179a = longValue;
        rVar.b = intValue;
        c0565s.b = rVar;
        Map<String, String> map = this.f542a.payload;
        InterfaceC0617u interfaceC0617u = this.c;
        if (map == null || (linkedHashMap = MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        String b = Ib.b(interfaceC0617u.a(linkedHashMap));
        C0693wn c0693wn = this.e;
        c0693wn.getClass();
        byte[] stringToBytesForProtobuf3 = StringUtils.stringToBytesForProtobuf(c0693wn.a(b));
        c0565s.k = stringToBytesForProtobuf3;
        int length = (StringUtils.stringToBytesForProtobuf(b).length - stringToBytesForProtobuf3.length) + i;
        if (this.b) {
            EnumC0591t[] enumC0591tArr = EnumC0591t.f1211a;
            c0565s.f1195a = "autocollected".getBytes(Charsets.UTF_8);
        }
        return TuplesKt.to(MessageNano.toByteArray(c0565s), Integer.valueOf(length));
    }
}

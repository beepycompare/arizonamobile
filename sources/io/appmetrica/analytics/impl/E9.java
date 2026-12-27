package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
public final class E9 {
    public final C0685wf f529a;
    public final ap b;
    public final C0665vl c;
    public final C0160c7 d;
    public final C0136b9 e;
    public final C0432ml f;
    public final C0385l0 g;
    public final C0494p5 h;
    public final TimeProvider i;
    public final int j;
    public long k;
    public int l;

    public E9(C0685wf c0685wf, ap apVar, C0665vl c0665vl, C0160c7 c0160c7, C0385l0 c0385l0, C0136b9 c0136b9, C0432ml c0432ml, int i, C0494p5 c0494p5, SystemTimeProvider systemTimeProvider) {
        this.f529a = c0685wf;
        this.b = apVar;
        this.c = c0665vl;
        this.d = c0160c7;
        this.g = c0385l0;
        this.e = c0136b9;
        this.f = c0432ml;
        this.j = i;
        this.i = systemTimeProvider;
        this.h = c0494p5;
        this.k = c0685wf.i();
        this.l = c0685wf.h();
    }

    public final void a(C0236f6 c0236f6, C0743yl c0743yl) {
        long optLong;
        Map map = c0236f6.p;
        C0432ml c0432ml = this.f;
        c0432ml.getClass();
        map.putAll(new HashMap(c0432ml.b));
        c0236f6.c(this.f529a.j());
        c0236f6.o = Integer.valueOf(this.b.b());
        C0359k0 a2 = this.g.a();
        C0136b9 c0136b9 = this.e;
        c0136b9.getClass();
        Db a3 = Db.a(c0236f6.d);
        C0160c7 c0160c7 = this.d;
        S8 a4 = ((InterfaceC0110a9) c0136b9.b.a(a3)).a(c0236f6);
        int i = c0236f6.d;
        ap apVar = this.b;
        C0729y7 c0729y7 = new C0729y7(c0160c7.d, c0743yl, i, apVar, a4, (Eh) c0160c7.e.k.a(), a2);
        Long valueOf = Long.valueOf(c0743yl.f1304a);
        Al al = c0743yl.d;
        Long valueOf2 = Long.valueOf(c0743yl.b);
        Db a5 = Db.a(c0729y7.h.d);
        long j = 0;
        if (!Q9.g.contains(Db.a(i))) {
            synchronized (apVar) {
                JSONObject a6 = apVar.f898a.a();
                optLong = a6.optLong("global_number", 0L);
                apVar.f898a.a(a6.put("global_number", optLong + 1));
            }
            j = optLong;
        }
        ContentValues fromModel = c0160c7.i.fromModel(new C0651v7(valueOf, al, valueOf2, a5, Long.valueOf(j), Long.valueOf(c0743yl.c), c0729y7.a()));
        c0160c7.j.b.submit(fromModel, Eo.f538a.contains(Integer.valueOf(fromModel.getAsInteger(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY).intValue())));
        this.h.f1146a.h();
    }
}

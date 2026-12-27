package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.Location;
import android.net.ConnectivityManager;
import io.appmetrica.analytics.coreapi.internal.system.NetworkType;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;
public final class C0729y7 {
    public final Context f1293a;
    public final int b;
    public final ap c;
    public final S8 d;
    public final C0359k0 e;
    public final C0188d9 f;
    public final B7 g;
    public final C0236f6 h;

    public C0729y7(Context context, C0743yl c0743yl, int i, ap apVar, S8 s8, C0359k0 c0359k0, C0188d9 c0188d9, B7 b7) {
        this.f1293a = context;
        this.b = i;
        this.c = apVar;
        this.d = s8;
        this.e = c0359k0;
        this.f = c0188d9;
        this.g = b7;
        this.h = s8.f765a;
    }

    public static String b() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Pn C = Na.I.C();
        C0703x7 c0703x7 = new C0703x7(objectRef);
        synchronized (C) {
            C.b.a(c0703x7);
        }
        return (String) objectRef.element;
    }

    public final C0625u7 a() {
        long optLong;
        mp mpVar;
        Integer valueOf = Integer.valueOf(this.h.e);
        String name = this.h.getName();
        String value = this.h.getValue();
        ap apVar = this.c;
        int i = this.b;
        synchronized (apVar) {
            JSONObject a2 = apVar.f898a.a();
            JSONObject optJSONObject = a2.optJSONObject("numbers_of_type");
            if (optJSONObject == null) {
                optJSONObject = new JSONObject();
            }
            optLong = optJSONObject.optLong(String.valueOf(i));
            optJSONObject.put(String.valueOf(i), 1 + optLong);
            apVar.f898a.a(a2.put("numbers_of_type", optJSONObject));
        }
        Long valueOf2 = Long.valueOf(optLong);
        B7 b7 = this.g;
        b7.getClass();
        InterfaceC0423mc m = Na.I.m();
        Location userLocation = m.getUserLocation();
        if (userLocation != null) {
            int i2 = mp.b;
            Location location = new Location(userLocation);
            String provider = location.getProvider();
            location.setProvider("");
            mpVar = new mp(location, provider);
        } else {
            Location systemLocation = m.getSystemLocation();
            mpVar = systemLocation != null ? new mp(new Location(systemLocation), "") : null;
        }
        boolean z = b7.f474a.d;
        Double valueOf3 = mpVar != null ? Double.valueOf(mpVar.getLatitude()) : null;
        Double valueOf4 = mpVar != null ? Double.valueOf(mpVar.getLongitude()) : null;
        Long valueOf5 = mpVar != null ? Long.valueOf(mpVar.getTime()) : null;
        Integer valueOf6 = mpVar != null ? Integer.valueOf((int) mpVar.getAccuracy()) : null;
        Integer valueOf7 = mpVar != null ? Integer.valueOf((int) mpVar.getBearing()) : null;
        Integer valueOf8 = mpVar != null ? Integer.valueOf((int) mpVar.getSpeed()) : null;
        C0755z7 c0755z7 = new C0755z7(Boolean.valueOf(z), valueOf4, valueOf3, mpVar != null ? Integer.valueOf((int) mpVar.getAltitude()) : null, valueOf7, valueOf6, valueOf8, valueOf5, mpVar != null ? mpVar.getProvider() : null, mpVar != null ? mpVar.f1106a : null);
        String str = this.h.c;
        C0359k0 c0359k0 = this.e;
        String str2 = c0359k0.f1063a;
        Long valueOf9 = Long.valueOf(c0359k0.b);
        Integer valueOf10 = Integer.valueOf(this.h.g);
        Context context = this.f1293a;
        C0194df c0194df = AbstractC0297hf.f1019a;
        Integer valueOf11 = Integer.valueOf(((Integer) AbstractC0297hf.c.a((NetworkType) SystemServiceUtils.accessSystemServiceSafelyOrDefault((ConnectivityManager) context.getSystemService("connectivity"), "getting connection type", "ConnectivityManager", NetworkType.UNDEFINED, new C0271gf()))).intValue());
        String b = b();
        EnumC0162c9 enumC0162c9 = this.d.b;
        C0236f6 c0236f6 = this.h;
        return new C0625u7(valueOf, name, value, valueOf2, c0755z7, str, str2, valueOf9, valueOf10, valueOf11, b, enumC0162c9, c0236f6.h, c0236f6.k, c0236f6.l, c0236f6.n, c0236f6.o, this.f.fromModel(c0236f6.p));
    }

    public C0729y7(Context context, C0743yl c0743yl, int i, ap apVar, S8 s8, Eh eh, C0359k0 c0359k0) {
        this(context, c0743yl, i, apVar, s8, c0359k0, new C0188d9(), new B7(eh));
    }
}

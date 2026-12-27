package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.io.Base64Utils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import io.appmetrica.analytics.profile.UserProfile;
import io.appmetrica.analytics.profile.UserProfileUpdate;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import org.json.JSONObject;
public abstract class V2 implements InterfaceC0241fb {
    public static final HashSet n = new HashSet(Arrays.asList(1, 13));
    public static final T2 o = new T2();
    protected final Context f809a;
    protected final Zh b;
    protected final PublicLogger c;
    protected final C0642uo d;
    protected final Ug e;
    protected final N6 f;
    public final C0230f0 g;
    protected final Qi h;
    public Qb i;
    public final InterfaceC0195dg j;
    public final C0292ha k;
    public final C0374kf l;
    public final Gn m;

    public V2(Context context, Qi qi, Zh zh, C0292ha c0292ha, J6 j6, C0642uo c0642uo, Ug ug, N6 n6, C0230f0 c0230f0, C0374kf c0374kf) {
        Context applicationContext = context.getApplicationContext();
        this.f809a = applicationContext;
        this.h = qi;
        this.b = zh;
        this.k = c0292ha;
        this.d = c0642uo;
        this.e = ug;
        this.f = n6;
        this.g = c0230f0;
        this.l = c0374kf;
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(zh.b().getApiKey());
        this.c = orCreatePublicLogger;
        if (AbstractC0388l3.a(zh.b().isLogEnabled())) {
            orCreatePublicLogger.setEnabled(true);
        }
        this.j = j6;
        this.m = new Gn(applicationContext);
    }

    public void a(String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str);
        PublicLogger publicLogger = this.c;
        if (isEmpty) {
            publicLogger.warning("Invalid Error Environment (key,value) pair: (%s,%s).", str, str2);
            return;
        }
        publicLogger.info("Put error environment pair <%s, %s>", str, str2);
        Zh zh = this.b;
        synchronized (zh) {
            W8 w8 = zh.c;
            w8.b.b(w8.f829a, str, str2);
        }
    }

    public final void b(Map<String, String> map) {
        if (Oo.a((Map) map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            a(entry.getKey(), entry.getValue());
        }
    }

    public final void c(String str) {
        if (this.b.f()) {
            return;
        }
        this.h.d.c();
        Qb qb = this.i;
        qb.f737a.removeCallbacks(qb.c, qb.b.b.b.getApiKey());
        this.b.e = true;
        Qi qi = this.h;
        PublicLogger publicLogger = this.c;
        Set set = Q9.f735a;
        Db db = Db.EVENT_TYPE_UNDEFINED;
        C0183d4 c0183d4 = new C0183d4("", str, 3, 0, publicLogger);
        Zh zh = this.b;
        qi.getClass();
        qi.a(Qi.a(c0183d4, zh), zh, 1, (Map) null);
    }

    @Override
    public final void clearAppEnvironment() {
        String str;
        this.c.info("Clear app environment", new Object[0]);
        Qi qi = this.h;
        Zh zh = this.b;
        qi.getClass();
        C0236f6 n2 = C0183d4.n();
        C0169cg c0169cg = new C0169cg(zh.f857a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(zh.b);
        W8 w8 = zh.c;
        synchronized (zh) {
            str = zh.f;
        }
        qi.a(new Ph(n2, false, 1, null, new Zh(c0169cg, counterConfiguration, w8, str)));
    }

    public final void d(String str) {
        this.h.d.b();
        Qb qb = this.i;
        Qb.a(qb.f737a, qb.b, qb.c);
        Qi qi = this.h;
        PublicLogger publicLogger = this.c;
        Set set = Q9.f735a;
        Db db = Db.EVENT_TYPE_UNDEFINED;
        C0183d4 c0183d4 = new C0183d4("", str, 6400, 0, publicLogger);
        Zh zh = this.b;
        qi.getClass();
        qi.a(Qi.a(c0183d4, zh), zh, 1, (Map) null);
        this.b.e = false;
    }

    @Override
    public final IPluginReporter getPluginExtension() {
        return this;
    }

    public String j() {
        return "[BaseReporter]";
    }

    public void k() {
        String str;
        Qf qf;
        Qi qi = this.h;
        Zh zh = this.b;
        qi.getClass();
        Uf uf = zh.d;
        synchronized (zh) {
            str = zh.f;
        }
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(zh.b.getApiKey());
        Set set = Q9.f735a;
        JSONObject jSONObject = new JSONObject();
        if (uf != null && (qf = uf.f800a) != null) {
            try {
                jSONObject.put("preloadInfo", qf.c());
            } catch (Throwable unused) {
            }
        }
        String jSONObject2 = jSONObject.toString();
        Db db = Db.EVENT_TYPE_UNDEFINED;
        C0183d4 c0183d4 = new C0183d4(jSONObject2, "", 6144, 0, orCreatePublicLogger);
        c0183d4.c(str);
        qi.a(Qi.a(c0183d4, zh), zh, 1, (Map) null);
    }

    @Override
    public final void pauseSession() {
        this.c.info("Pause session", new Object[0]);
        c(null);
    }

    @Override
    public final void putAppEnvironmentValue(String str, String str2) {
        String str3;
        boolean isEmpty = TextUtils.isEmpty(str);
        PublicLogger publicLogger = this.c;
        if (isEmpty) {
            publicLogger.warning("Invalid App Environment (key,value) pair: (%s,%s).", str, str2);
            return;
        }
        publicLogger.info("Put app environment: <%s, %s>", str, str2);
        Qi qi = this.h;
        Zh zh = this.b;
        qi.getClass();
        C0236f6 b = C0183d4.b(str, str2);
        C0169cg c0169cg = new C0169cg(zh.f857a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(zh.b);
        W8 w8 = zh.c;
        synchronized (zh) {
            str3 = zh.f;
        }
        qi.a(new Ph(b, false, 1, null, new Zh(c0169cg, counterConfiguration, w8, str3)));
    }

    @Override
    public final void reportAdRevenue(AdRevenue adRevenue) {
        reportAdRevenue(adRevenue, false);
    }

    @Override
    public final void reportAnr(Map<Thread, StackTraceElement[]> map) {
        StackTraceElement[] stackTraceElementArr;
        C0256g0 c0256g0 = new C0256g0(new C0282h0(this, map));
        Ia ia = new Ia();
        J6 j6 = C0570s4.l().f1199a;
        Thread a2 = c0256g0.a();
        Map map2 = null;
        try {
            stackTraceElementArr = c0256g0.b();
            if (stackTraceElementArr == null) {
                try {
                    stackTraceElementArr = a2.getStackTrace();
                } catch (SecurityException unused) {
                }
            }
        } catch (SecurityException unused2) {
            stackTraceElementArr = null;
        }
        Zn zn = (Zn) ia.apply(a2, stackTraceElementArr);
        ArrayList arrayList = new ArrayList();
        TreeMap treeMap = new TreeMap(new C0228eo());
        try {
            map2 = c0256g0.c();
        } catch (SecurityException unused3) {
        }
        if (map2 != null) {
            treeMap.putAll(map2);
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            Thread thread = (Thread) entry.getKey();
            if (thread != a2 && thread != null) {
                arrayList.add((Zn) ia.apply(thread, (StackTraceElement[]) entry.getValue()));
            }
        }
        a(new X(zn, arrayList, j6.a()));
    }

    @Override
    public final void reportECommerce(ECommerceEvent eCommerceEvent) {
        String str;
        this.c.info("E-commerce event received: " + eCommerceEvent.getPublicDescription(), new Object[0]);
        Qi qi = this.h;
        Zh zh = this.b;
        qi.getClass();
        for (Xi xi : eCommerceEvent.toProto()) {
            C0183d4 c0183d4 = new C0183d4(LoggerStorage.getOrCreatePublicLogger(zh.b.getApiKey()));
            Db db = Db.EVENT_TYPE_UNDEFINED;
            c0183d4.d = 41000;
            c0183d4.b = c0183d4.e(Base64Utils.compressBase64(MessageNano.toByteArray((MessageNano) xi.f846a)));
            c0183d4.g = xi.b.getBytesTruncated();
            C0169cg c0169cg = new C0169cg(zh.f857a);
            CounterConfiguration counterConfiguration = new CounterConfiguration(zh.b);
            W8 w8 = zh.c;
            synchronized (zh) {
                str = zh.f;
            }
            qi.a(new Ph(c0183d4, false, 1, null, new Zh(c0169cg, counterConfiguration, w8, str)));
        }
    }

    @Override
    public final void reportError(String str, Throwable th) {
        Tg tg = new Tg(str, a(th));
        Qi qi = this.h;
        byte[] byteArray = MessageNano.toByteArray(this.e.fromModel(tg));
        PublicLogger publicLogger = this.c;
        Set set = Q9.f735a;
        Db db = Db.EVENT_TYPE_UNDEFINED;
        C0183d4 c0183d4 = new C0183d4(byteArray, str, 5892, publicLogger);
        Zh zh = this.b;
        qi.getClass();
        qi.a(Qi.a(c0183d4, zh), zh, 1, (Map) null);
        this.c.info("Error received: %s", WrapUtils.wrapToTag(str));
    }

    @Override
    public final void reportEvent(String str) {
        this.c.info("Event received: " + WrapUtils.wrapToTag(str), new Object[0]);
        Qi qi = this.h;
        PublicLogger publicLogger = this.c;
        Set set = Q9.f735a;
        Db db = Db.EVENT_TYPE_UNDEFINED;
        C0183d4 c0183d4 = new C0183d4("", str, 1, 0, publicLogger);
        Zh zh = this.b;
        qi.getClass();
        qi.a(Qi.a(c0183d4, zh), zh, 1, (Map) null);
    }

    @Override
    public final void reportRevenue(Revenue revenue) {
        String str;
        C0326ij c0326ij = U2.f792a;
        c0326ij.getClass();
        To a2 = c0326ij.a(revenue);
        if (a2.f789a) {
            Qi qi = this.h;
            C0352jj c0352jj = new C0352jj(revenue, this.c);
            Zh zh = this.b;
            qi.getClass();
            C0183d4 a3 = C0183d4.a(LoggerStorage.getOrCreatePublicLogger(zh.b.getApiKey()), c0352jj);
            C0169cg c0169cg = new C0169cg(zh.f857a);
            CounterConfiguration counterConfiguration = new CounterConfiguration(zh.b);
            W8 w8 = zh.c;
            synchronized (zh) {
                str = zh.f;
            }
            qi.a(new Ph(a3, false, 1, null, new Zh(c0169cg, counterConfiguration, w8, str)));
            this.c.info("Revenue received for productID: " + WrapUtils.wrapToTag(revenue.productID) + " of quantity: " + WrapUtils.wrapToTag(revenue.quantity) + " with price (in micros): " + revenue.priceMicros + " " + revenue.currency, new Object[0]);
            return;
        }
        this.c.warning("Passed revenue is not valid. Reason: " + a2.b, new Object[0]);
    }

    @Override
    public final void reportUnhandledException(Throwable th) {
        C0616to a2 = AbstractC0694wo.a(th, new X(null, null, this.j.a()), null, (String) this.k.b.a(), (Boolean) this.k.c.a());
        Qi qi = this.h;
        qi.a(qi.a(a2, this.b));
        this.c.info("Unhandled exception received: " + a2, new Object[0]);
    }

    @Override
    public final void reportUserProfile(UserProfile userProfile) {
        To a2;
        String str;
        Go go = new Go(Go.c);
        for (UserProfileUpdate<? extends Ho> userProfileUpdate : userProfile.getUserProfileUpdates()) {
            Ho userProfileUpdatePatcher = userProfileUpdate.getUserProfileUpdatePatcher();
            userProfileUpdatePatcher.a(this.c);
            userProfileUpdatePatcher.a(go);
        }
        Lo lo = new Lo();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < go.f575a.size(); i++) {
            SparseArray sparseArray = go.f575a;
            for (Io io2 : ((HashMap) sparseArray.get(sparseArray.keyAt(i))).values()) {
                arrayList.add(io2);
            }
        }
        lo.f660a = (Io[]) arrayList.toArray(new Io[arrayList.size()]);
        if (o.a(lo).f789a) {
            Qi qi = this.h;
            Zh zh = this.b;
            qi.getClass();
            C0236f6 a3 = C0183d4.a(lo);
            C0169cg c0169cg = new C0169cg(zh.f857a);
            CounterConfiguration counterConfiguration = new CounterConfiguration(zh.b);
            W8 w8 = zh.c;
            synchronized (zh) {
                str = zh.f;
            }
            qi.a(new Ph(a3, false, 1, null, new Zh(c0169cg, counterConfiguration, w8, str)));
            this.c.info("User profile received", new Object[0]);
            return;
        }
        this.c.warning("UserInfo wasn't sent because " + a2.b, new Object[0]);
    }

    @Override
    public final void resumeSession() {
        d(null);
        this.c.info("Resume session", new Object[0]);
    }

    @Override
    public final void sendEventsBuffer() {
        this.c.info("Send event buffer", new Object[0]);
        Qi qi = this.h;
        Db db = Db.EVENT_TYPE_UNDEFINED;
        PublicLogger publicLogger = this.c;
        Set set = Q9.f735a;
        C0183d4 c0183d4 = new C0183d4("", "", 256, 0, publicLogger);
        Zh zh = this.b;
        qi.getClass();
        qi.a(Qi.a(c0183d4, zh), zh, 1, (Map) null);
    }

    @Override
    public final void setDataSendingEnabled(boolean z) {
        this.b.b.setDataSendingEnabled(z);
        this.c.info("Updated data sending enabled: %s", Boolean.valueOf(z));
    }

    @Override
    public final void setSessionExtra(String str, byte[] bArr) {
        Qi qi = this.h;
        PublicLogger publicLogger = this.c;
        Set set = Q9.f735a;
        Db db = Db.EVENT_TYPE_UNDEFINED;
        C0183d4 c0183d4 = new C0183d4("", (String) null, 8193, 0, publicLogger);
        if (bArr == null) {
            bArr = new byte[0];
        }
        c0183d4.p = Collections.singletonMap(str, bArr);
        Zh zh = this.b;
        qi.getClass();
        qi.a(Qi.a(c0183d4, zh), zh, 1, (Map) null);
    }

    @Override
    public final void setUserProfileID(String str) {
        String str2;
        Qi qi = this.h;
        Zh zh = this.b;
        qi.getClass();
        C0183d4 c0183d4 = new C0183d4(LoggerStorage.getOrCreatePublicLogger(zh.b.getApiKey()));
        Db db = Db.EVENT_TYPE_UNDEFINED;
        c0183d4.d = 40962;
        c0183d4.c(str);
        c0183d4.b = c0183d4.e(str);
        C0169cg c0169cg = new C0169cg(zh.f857a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(zh.b);
        W8 w8 = zh.c;
        synchronized (zh) {
            str2 = zh.f;
        }
        qi.a(new Ph(c0183d4, false, 1, null, new Zh(c0169cg, counterConfiguration, w8, str2)));
        this.c.info("Set user profile ID: " + WrapUtils.wrapToTag(str), new Object[0]);
    }

    @Override
    public final void reportAdRevenue(AdRevenue adRevenue, boolean z) {
        String str;
        Qi qi = this.h;
        F f = new F(adRevenue, z, this.m, this.c);
        Zh zh = this.b;
        qi.getClass();
        C0183d4 a2 = C0183d4.a(LoggerStorage.getOrCreatePublicLogger(zh.b.getApiKey()), f);
        C0169cg c0169cg = new C0169cg(zh.f857a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(zh.b);
        W8 w8 = zh.c;
        synchronized (zh) {
            str = zh.f;
        }
        qi.a(new Ph(a2, false, 1, null, new Zh(c0169cg, counterConfiguration, w8, str)));
        this.c.info("AdRevenue Received: AdRevenue{adRevenue=" + adRevenue.adRevenue + ", currency='" + WrapUtils.wrapToTag(adRevenue.currency.getCurrencyCode()) + "', adType=" + WrapUtils.wrapToTag(adRevenue.adType) + ", adNetwork='" + WrapUtils.wrapToTag(adRevenue.adNetwork) + "', adUnitId='" + WrapUtils.wrapToTag(adRevenue.adUnitId) + "', adUnitName='" + WrapUtils.wrapToTag(adRevenue.adUnitName) + "', adPlacementId='" + WrapUtils.wrapToTag(adRevenue.adPlacementId) + "', adPlacementName='" + WrapUtils.wrapToTag(adRevenue.adPlacementName) + "', precision='" + WrapUtils.wrapToTag(adRevenue.precision) + "', payload=" + Ib.b(adRevenue.payload) + ", autoCollected=" + z + "}", new Object[0]);
    }

    @Override
    public final void b(String str, String str2) {
        this.c.info("Event received: " + WrapUtils.wrapToTag(str) + ". With value: " + WrapUtils.wrapToTag(str2), new Object[0]);
        Qi qi = this.h;
        PublicLogger publicLogger = this.c;
        Set set = Q9.f735a;
        Db db = Db.EVENT_TYPE_UNDEFINED;
        C0183d4 c0183d4 = new C0183d4(str2, str, 1, 0, publicLogger);
        c0183d4.l = G9.JS;
        Zh zh = this.b;
        qi.getClass();
        qi.a(Qi.a(c0183d4, zh), zh, 1, (Map) null);
    }

    public final void a(Map<String, String> map) {
        if (Oo.a((Map) map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            putAppEnvironmentValue(entry.getKey(), entry.getValue());
        }
    }

    @Override
    public final void reportEvent(String str, String str2) {
        this.c.info("Event received: " + WrapUtils.wrapToTag(str) + ". With value: " + WrapUtils.wrapToTag(str2), new Object[0]);
        Qi qi = this.h;
        PublicLogger publicLogger = this.c;
        Set set = Q9.f735a;
        Db db = Db.EVENT_TYPE_UNDEFINED;
        C0183d4 c0183d4 = new C0183d4(str2, str, 1, 0, publicLogger);
        Zh zh = this.b;
        qi.getClass();
        qi.a(Qi.a(c0183d4, zh), zh, 1, (Map) null);
    }

    @Override
    public final void reportError(String str, String str2) {
        reportError(str, str2, (Throwable) null);
    }

    public final C0616to a(Throwable th) {
        Throwable th2;
        StackTraceElement[] stackTraceElementArr;
        if (th == null) {
            stackTraceElementArr = null;
            th2 = null;
        } else if (th instanceof C0103a2) {
            stackTraceElementArr = th.getStackTrace();
            th2 = null;
        } else {
            th2 = th;
            stackTraceElementArr = null;
        }
        return AbstractC0694wo.a(th2, new X(null, null, this.j.a()), stackTraceElementArr != null ? Arrays.asList(stackTraceElementArr) : null, (String) this.k.b.a(), (Boolean) this.k.c.a());
    }

    @Override
    public final void reportError(String str, String str2, Throwable th) {
        M6 m6 = new M6(new Tg(str2, a(th)), str);
        Qi qi = this.h;
        byte[] byteArray = MessageNano.toByteArray(this.f.fromModel(m6));
        PublicLogger publicLogger = this.c;
        Set set = Q9.f735a;
        Db db = Db.EVENT_TYPE_UNDEFINED;
        C0183d4 c0183d4 = new C0183d4(byteArray, str2, 5896, publicLogger);
        Zh zh = this.b;
        qi.getClass();
        qi.a(Qi.a(c0183d4, zh), zh, 1, (Map) null);
        this.c.info("Error received: id: %s, message: %s", WrapUtils.wrapToTag(str), WrapUtils.wrapToTag(str2));
    }

    @Override
    public final void b(String str) {
        Qi qi = this.h;
        C0236f6 a2 = C0236f6.a(str);
        Zh zh = this.b;
        qi.getClass();
        qi.a(Qi.a(a2, zh), zh, 1, (Map) null);
    }

    @Override
    public final void reportUnhandledException(PluginErrorDetails pluginErrorDetails) {
        C0616to a2 = this.l.a(pluginErrorDetails);
        Qi qi = this.h;
        C0357jo c0357jo = a2.f1228a;
        String str = c0357jo != null ? (String) WrapUtils.getOrDefault(c0357jo.f1063a, "") : "";
        byte[] byteArray = MessageNano.toByteArray(this.d.fromModel(a2));
        PublicLogger publicLogger = this.c;
        Set set = Q9.f735a;
        Db db = Db.EVENT_TYPE_UNDEFINED;
        C0183d4 c0183d4 = new C0183d4(byteArray, str, 5891, publicLogger);
        Zh zh = this.b;
        qi.getClass();
        qi.a(Qi.a(c0183d4, zh), zh, 1, (Map) null);
        this.c.info("Crash from plugin received: %s", WrapUtils.wrapToTag(pluginErrorDetails.getMessage()));
    }

    @Override
    public final boolean b() {
        return this.b.f();
    }

    @Override
    public final void reportEvent(String str, Map<String, Object> map) {
        Qi qi = this.h;
        PublicLogger publicLogger = this.c;
        Set set = Q9.f735a;
        Db db = Db.EVENT_TYPE_UNDEFINED;
        qi.a(new C0183d4("", str, 1, 0, publicLogger), this.b, 1, map);
        this.c.info("Event received: " + WrapUtils.wrapToTag(str) + ". With value: " + WrapUtils.wrapToTag(map == null ? null : map.toString()), new Object[0]);
    }

    @Override
    public final void a(C0616to c0616to) {
        pauseSession();
        Qi qi = this.h;
        Ph a2 = qi.a(c0616to, this.b);
        Zh zh = a2.e;
        InterfaceC0562rm interfaceC0562rm = qi.e;
        if (interfaceC0562rm != null) {
            zh.b.setUuid(((C0537qm) interfaceC0562rm).g());
        } else {
            zh.getClass();
        }
        qi.c.b(a2);
        this.c.info("Unhandled exception received: " + c0616to, new Object[0]);
    }

    @Override
    public final void reportError(PluginErrorDetails pluginErrorDetails, String str) {
        C0616to c0616to;
        C0374kf c0374kf = this.l;
        if (pluginErrorDetails != null) {
            c0616to = c0374kf.a(pluginErrorDetails);
        } else {
            c0374kf.getClass();
            c0616to = null;
        }
        Tg tg = new Tg(str, c0616to);
        Qi qi = this.h;
        byte[] byteArray = MessageNano.toByteArray(this.e.fromModel(tg));
        PublicLogger publicLogger = this.c;
        Set set = Q9.f735a;
        Db db = Db.EVENT_TYPE_UNDEFINED;
        C0183d4 c0183d4 = new C0183d4(byteArray, str, 5896, publicLogger);
        Zh zh = this.b;
        qi.getClass();
        qi.a(Qi.a(c0183d4, zh), zh, 1, (Map) null);
        this.c.info("Error from plugin received: %s", WrapUtils.wrapToTag(str));
    }

    @Override
    public final void reportEvent(ModuleEvent moduleEvent) {
        G9 g9;
        if (n.contains(Integer.valueOf(moduleEvent.getType()))) {
            return;
        }
        PublicLogger publicLogger = this.c;
        Set set = Q9.f735a;
        String value = moduleEvent.getValue();
        String name = moduleEvent.getName();
        Db db = Db.EVENT_TYPE_UNDEFINED;
        C0183d4 c0183d4 = new C0183d4(value, name, 8192, moduleEvent.getType(), publicLogger);
        int i = Y8.f861a[moduleEvent.getCategory().ordinal()];
        if (i == 1) {
            g9 = G9.NATIVE;
        } else if (i != 2) {
            throw new NoWhenBranchMatchedException();
        } else {
            g9 = G9.SYSTEM;
        }
        c0183d4.l = g9;
        c0183d4.c = Ib.b(moduleEvent.getEnvironment());
        if (moduleEvent.getExtras() != null) {
            c0183d4.p = moduleEvent.getExtras();
        }
        this.h.a(c0183d4, this.b, moduleEvent.getServiceDataReporterType(), moduleEvent.getAttributes());
    }

    @Override
    public final void a(X x) {
        C0204e0 c0204e0 = new C0204e0(x, (String) this.k.b.a(), (Boolean) this.k.c.a());
        Qi qi = this.h;
        byte[] byteArray = MessageNano.toByteArray(this.g.fromModel(c0204e0));
        PublicLogger publicLogger = this.c;
        Set set = Q9.f735a;
        Db db = Db.EVENT_TYPE_UNDEFINED;
        C0183d4 c0183d4 = new C0183d4(byteArray, "", 5968, publicLogger);
        Zh zh = this.b;
        qi.getClass();
        qi.a(Qi.a(c0183d4, zh), zh, 1, (Map) null);
        PublicLogger publicLogger2 = this.c;
        StringBuilder sb = new StringBuilder("ANR was reported ");
        Zn zn = x.f840a;
        publicLogger2.info(sb.append(zn != null ? "Thread[name=" + zn.f882a + ",tid={" + zn.c + ", priority=" + zn.b + ", group=" + zn.d + "}] at " + CollectionsKt.joinToString$default(zn.f, "\n", null, null, 0, null, null, 62, null) : null).toString(), new Object[0]);
    }

    @Override
    public final void reportError(String str, String str2, PluginErrorDetails pluginErrorDetails) {
        C0616to c0616to;
        C0374kf c0374kf = this.l;
        if (pluginErrorDetails != null) {
            c0616to = c0374kf.a(pluginErrorDetails);
        } else {
            c0374kf.getClass();
            c0616to = null;
        }
        M6 m6 = new M6(new Tg(str2, c0616to), str);
        Qi qi = this.h;
        byte[] byteArray = MessageNano.toByteArray(this.f.fromModel(m6));
        PublicLogger publicLogger = this.c;
        Set set = Q9.f735a;
        Db db = Db.EVENT_TYPE_UNDEFINED;
        C0183d4 c0183d4 = new C0183d4(byteArray, str2, 5896, publicLogger);
        Zh zh = this.b;
        qi.getClass();
        qi.a(Qi.a(c0183d4, zh), zh, 1, (Map) null);
        this.c.info("Error with identifier: %s from plugin received: %s", str, WrapUtils.wrapToTag(str2));
    }
}

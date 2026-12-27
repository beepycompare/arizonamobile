package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.db.DatabaseScript;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.modulesapi.internal.common.TableDescription;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServicesDatabase;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.metadata.internal.metadata.jvm.deserialization.JvmProtoBufUtil;
public final class C0122al {
    public final C0547r7 f898a;
    public C0496p7 b;
    public C0233f3 c;
    public C0259g3 d;
    public Ub e;
    public Vb f;
    public Un g;
    public Vn h;
    public final LinkedHashMap i = new LinkedHashMap();
    public final LinkedHashMap j = new LinkedHashMap();
    public final LinkedHashMap k = new LinkedHashMap();

    public C0122al(File file) {
        this.f898a = new C0547r7(file);
    }

    public final IBinaryDataHelper a(Context context) {
        C0233f3 c0233f3 = this.c;
        if (c0233f3 == null) {
            C0233f3 c0233f32 = new C0233f3(new Vl(f(context)), "binary_data");
            this.c = c0233f32;
            return c0233f32;
        }
        return c0233f3;
    }

    public final synchronized IBinaryDataHelper b(Context context) {
        C0259g3 c0259g3;
        c0259g3 = this.d;
        if (c0259g3 == null) {
            c0259g3 = new C0259g3(a(context));
            this.d = c0259g3;
        }
        return c0259g3;
    }

    public final synchronized IBinaryDataHelper c(Context context) {
        return a(context);
    }

    public final synchronized InterfaceC0344jb d(Context context) {
        Vb vb;
        vb = this.f;
        if (vb == null) {
            Ub ub = this.e;
            if (ub == null) {
                ub = new Ub("preferences", new Vl(f(context)), Na.I.d.e());
                this.e = ub;
            }
            vb = new Vb(ub);
            this.f = vb;
        }
        return vb;
    }

    public final synchronized InterfaceC0344jb e(Context context) {
        Ub ub;
        ub = this.e;
        if (ub == null) {
            ub = new Ub("preferences", new Vl(f(context)), Na.I.d.e());
            this.e = ub;
        }
        return ub;
    }

    public final synchronized C0496p7 f(Context context) {
        C0496p7 c0496p7;
        c0496p7 = this.b;
        if (c0496p7 == null) {
            C0547r7 c0547r7 = this.f898a;
            String a2 = new C0522q7(c0547r7.f1186a, c0547r7.b, true).a(context, new Hk());
            C0186d7 c0186d7 = M5.c;
            c0186d7.getClass();
            HashMap hashMap = new HashMap();
            hashMap.put("preferences", J5.f613a);
            hashMap.put("binary_data", H5.f579a);
            hashMap.put("temp_cache", Yn.f870a);
            for (ModuleServicesDatabase moduleServicesDatabase : Na.I.p().a()) {
                for (TableDescription tableDescription : moduleServicesDatabase.getTables()) {
                    hashMap.put(tableDescription.getTableName(), tableDescription.getColumnNames());
                }
            }
            In in = c0186d7.c;
            C0444n7 c0444n7 = c0186d7.f947a;
            C0392l7 c0392l7 = c0444n7.e;
            C0418m7 c0418m7 = c0444n7.f;
            Sa sa = new Sa(false);
            sa.a(114, new Ik());
            for (ModuleServicesDatabase moduleServicesDatabase2 : Na.I.p().a()) {
                for (TableDescription tableDescription2 : moduleServicesDatabase2.getTables()) {
                    for (Map.Entry<Integer, DatabaseScript> entry : tableDescription2.getDatabaseProviderUpgradeScript().entrySet()) {
                        sa.a(entry.getKey(), entry.getValue());
                    }
                }
            }
            Ln ln = new Ln("service database", hashMap);
            in.getClass();
            c0496p7 = new C0496p7(context, a2, new Jn(c0392l7, c0418m7, sa, ln), PublicLogger.getAnonymousInstance());
            this.b = c0496p7;
        }
        return c0496p7;
    }

    public final synchronized C0496p7 c(Context context, C0261g5 c0261g5) {
        Object obj;
        String str = new X4(c0261g5).f843a;
        LinkedHashMap linkedHashMap = this.i;
        obj = linkedHashMap.get(str);
        if (obj == null) {
            C0547r7 c0547r7 = this.f898a;
            String a2 = new C0522q7(c0547r7.f1186a, c0547r7.b, false).a(context, new X4(c0261g5));
            C0186d7 c0186d7 = M5.c;
            c0186d7.getClass();
            String str2 = c0261g5.b;
            if (str2 == null) {
                str2 = JvmProtoBufUtil.DEFAULT_MODULE_NAME;
            }
            String format = String.format("component-%s", str2);
            In in = c0186d7.c;
            C0444n7 c0444n7 = c0186d7.f947a;
            C0237f7 c0237f7 = c0444n7.f1118a;
            C0263g7 c0263g7 = c0444n7.b;
            Sa sa = new Sa(false);
            sa.a(112, new C0106a5());
            Ln ln = new Ln(format, c0186d7.b.f667a);
            in.getClass();
            obj = new C0496p7(context, a2, new Jn(c0237f7, c0263g7, sa, ln), PublicLogger.getAnonymousInstance());
            linkedHashMap.put(str, obj);
        }
        return (C0496p7) obj;
    }

    public final synchronized IBinaryDataHelper a(Context context, C0261g5 c0261g5) {
        Object obj;
        String str = new X4(c0261g5).f843a;
        LinkedHashMap linkedHashMap = this.k;
        obj = linkedHashMap.get(str);
        if (obj == null) {
            obj = new C0233f3(new Vl(c(context, c0261g5)), "binary_data");
            linkedHashMap.put(str, obj);
        }
        return (IBinaryDataHelper) obj;
    }

    public final synchronized InterfaceC0344jb b(Context context, C0261g5 c0261g5) {
        Object obj;
        String str = new X4(c0261g5).f843a;
        LinkedHashMap linkedHashMap = this.j;
        obj = linkedHashMap.get(str);
        if (obj == null) {
            obj = new Ub("preferences", new Vl(c(context, c0261g5)), Na.I.d.e());
            linkedHashMap.put(str, obj);
        }
        return (InterfaceC0344jb) obj;
    }
}

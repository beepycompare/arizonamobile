package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
public final class C0654va {
    public static volatile C0654va c;
    public final Context f1254a;
    public final HashMap b = new HashMap();

    public C0654va(Context context) {
        this.f1254a = context;
    }

    public static final C0654va a(Context context) {
        if (c == null) {
            synchronized (Reflection.getOrCreateKotlinClass(C0654va.class)) {
                if (c == null) {
                    c = new C0654va(context);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        C0654va c0654va = c;
        if (c0654va == null) {
            Intrinsics.throwUninitializedPropertyAccessException("INSTANCE");
            return null;
        }
        return c0654va;
    }

    public final synchronized R9 b(String str) {
        Object obj;
        HashMap hashMap = this.b;
        obj = hashMap.get(str);
        if (obj == null) {
            obj = new R9(this.f1254a, str);
            hashMap.put(str, obj);
        }
        return (R9) obj;
    }

    public final synchronized void a(String str) {
        this.b.remove(str);
    }
}

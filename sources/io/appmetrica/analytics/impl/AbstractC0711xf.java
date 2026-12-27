package io.appmetrica.analytics.impl;

import java.util.List;
import java.util.Set;
import org.json.JSONArray;
public abstract class AbstractC0711xf implements Zl {
    public static final String c = "xf";
    public final InterfaceC0344jb f1286a;
    public final String b;

    public AbstractC0711xf(InterfaceC0344jb interfaceC0344jb) {
        this(interfaceC0344jb, null);
    }

    public abstract int a(String str, int i);

    public abstract long a(String str, long j);

    public final <T extends AbstractC0711xf> T a(String str, float f) {
        synchronized (this) {
            this.f1286a.a(str, f);
        }
        return this;
    }

    public abstract String a(String str, String str2);

    public abstract boolean a(String str, boolean z);

    public abstract Zl b(String str, int i);

    public abstract Zl b(String str, long j);

    public abstract Zl b(String str, String str2);

    public abstract Zl b(String str, boolean z);

    public abstract boolean b(String str);

    public final long c(String str, long j) {
        return this.f1286a.getLong(str, j);
    }

    public final C0737yf d(String str) {
        return new C0737yf(str, this.b);
    }

    public abstract Zl e(String str);

    public final <T extends AbstractC0711xf> T f(String str) {
        synchronized (this) {
            this.f1286a.remove(str);
        }
        return this;
    }

    @Override
    public void flushAsync() {
        this.f1286a.flushAsync();
    }

    public AbstractC0711xf(InterfaceC0344jb interfaceC0344jb, String str) {
        this.f1286a = interfaceC0344jb;
        this.b = str;
    }

    public final int c(String str, int i) {
        return this.f1286a.getInt(str, i);
    }

    public final String c(String str, String str2) {
        return this.f1286a.getString(str, str2);
    }

    public final boolean c(String str, boolean z) {
        return this.f1286a.getBoolean(str, z);
    }

    public final <T extends AbstractC0711xf> T d(String str, String str2) {
        synchronized (this) {
            this.f1286a.a(str, str2);
        }
        return this;
    }

    public final <T extends AbstractC0711xf> T a(String str, String[] strArr) {
        String str2;
        try {
            JSONArray jSONArray = new JSONArray();
            for (String str3 : strArr) {
                jSONArray.put(str3);
            }
            str2 = jSONArray.toString();
        } catch (Throwable unused) {
            str2 = null;
        }
        this.f1286a.a(str, str2);
        return this;
    }

    public final boolean c(String str) {
        return this.f1286a.a(str);
    }

    public Set<String> c() {
        return this.f1286a.b();
    }

    public final <T extends AbstractC0711xf> T d(String str, long j) {
        synchronized (this) {
            this.f1286a.a(str, j);
        }
        return this;
    }

    public final <T extends AbstractC0711xf> T d(String str, int i) {
        synchronized (this) {
            this.f1286a.a(str, i);
        }
        return this;
    }

    public final <T extends AbstractC0711xf> T a(String str, List<String> list) {
        return (T) a(str, (String[]) list.toArray(new String[list.size()]));
    }

    public void a() {
        synchronized (this) {
            this.f1286a.a();
        }
    }

    public final <T extends AbstractC0711xf> T d(String str, boolean z) {
        synchronized (this) {
            this.f1286a.a(str, z);
        }
        return this;
    }
}

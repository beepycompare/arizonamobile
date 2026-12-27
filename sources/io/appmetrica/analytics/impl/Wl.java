package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
public final class Wl {
    public final C0192dd f837a;
    public final C0166cd b;

    public Wl(PublicLogger publicLogger, String str) {
        this(new C0192dd(str, publicLogger), new C0166cd(str, publicLogger));
    }

    public final synchronized boolean a(C0269gd c0269gd, String str, String str2) {
        int size = c0269gd.size();
        int i = this.f837a.c.f513a;
        if (size >= i && (i != c0269gd.size() || !c0269gd.containsKey(str))) {
            C0192dd c0192dd = this.f837a;
            c0192dd.d.warning("The %s has reached the limit of %d items. Item with key %s will be ignored", c0192dd.e, Integer.valueOf(c0192dd.c.f513a), str);
            return false;
        }
        this.b.getClass();
        int i2 = c0269gd.f1003a;
        if (str2 != null) {
            i2 += str2.length();
        }
        if (c0269gd.containsKey(str)) {
            String str3 = (String) c0269gd.get(str);
            if (str3 != null) {
                i2 -= str3.length();
            }
        } else {
            i2 += str.length();
        }
        if (i2 > 4500) {
            C0166cd c0166cd = this.b;
            c0166cd.b.warning("The %s has reached the total size limit that equals %d symbols. Item with key %s will be ignored", c0166cd.f932a, 4500, str);
            return false;
        }
        c0269gd.put(str, str2);
        return true;
    }

    public final boolean b(C0269gd c0269gd, String str, String str2) {
        if (c0269gd != null) {
            String a2 = this.f837a.f951a.a(str);
            String a3 = this.f837a.b.a(str2);
            if (!c0269gd.containsKey(a2)) {
                if (a3 != null) {
                    return a(c0269gd, a2, a3);
                }
                return false;
            }
            String str3 = (String) c0269gd.get(a2);
            if (a3 == null || !a3.equals(str3)) {
                return a(c0269gd, a2, a3);
            }
            return false;
        }
        return false;
    }

    public Wl(C0192dd c0192dd, C0166cd c0166cd) {
        this.f837a = c0192dd;
        this.b = c0166cd;
    }
}

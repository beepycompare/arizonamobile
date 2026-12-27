package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreapi.internal.identifiers.PlatformIdentifiers;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.coreutils.internal.ReferenceHolder;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceProvider;
import io.appmetrica.analytics.coreutils.internal.services.WaitForActivationDelayBarrier;
import io.appmetrica.analytics.coreutils.internal.system.SystemPropertiesHelper;
import io.appmetrica.analytics.locationapi.internal.LocationClient;
import java.io.File;
import kotlin.text.StringsKt;
public final class Na {
    public static volatile Na I;
    public volatile C0292ha C;
    public C0122al H;
    public final Context f688a;
    public volatile Fg b;
    public volatile W6 c;
    public volatile C0207e3 e;
    public volatile Mj f;
    public volatile W g;
    public volatile C0439n2 h;
    public volatile PlatformIdentifiers i;
    public volatile Tf j;
    public volatile Q3 k;
    public volatile C0763zf l;
    public volatile dp m;
    public volatile Fj n;
    public volatile C0294hc o;
    public C0175cm p;
    public volatile Zk r;
    public volatile InterfaceC0423mc w;
    public volatile Pn x;
    public volatile Yl y;
    public volatile Vd z;
    public final Ma q = new Ma();
    public final C0579sd s = new C0579sd();
    public final C0631ud t = new C0631ud();
    public final Jm u = new Jm();
    public final Gk v = new Gk();
    public final C0477oe A = new C0477oe();
    public final UtilityServiceProvider B = new UtilityServiceProvider();
    public final Ok D = new Ok();
    public final ReferenceHolder E = new ReferenceHolder();
    public final Yk F = new Yk();
    public final C0332j G = new C0332j();
    public final Mk d = new Mk();

    public Na(Context context) {
        this.f688a = context;
    }

    public static void a(Context context) {
        if (I == null) {
            synchronized (Na.class) {
                if (I == null) {
                    I = new Na(context.getApplicationContext());
                }
            }
        }
    }

    public static Na k() {
        return I;
    }

    public final Jm A() {
        return this.u;
    }

    public final C0122al B() {
        C0122al c0122al;
        File file;
        C0122al c0122al2 = this.H;
        if (c0122al2 == null) {
            synchronized (this) {
                c0122al = this.H;
                if (c0122al == null) {
                    Context context = this.f688a;
                    String readSystemProperty = SystemPropertiesHelper.readSystemProperty("ro.yndx.metrica.db.dir");
                    String readSystemProperty2 = SystemPropertiesHelper.readSystemProperty("debug.yndx.iaa.db.dir");
                    if (StringsKt.isBlank(readSystemProperty)) {
                        readSystemProperty = readSystemProperty2;
                    }
                    if (!StringsKt.isBlank(readSystemProperty)) {
                        file = new File(readSystemProperty, context.getPackageName());
                        try {
                            file.mkdirs();
                        } catch (Exception unused) {
                        }
                        c0122al = new C0122al(file);
                        this.H = c0122al;
                    }
                    file = null;
                    c0122al = new C0122al(file);
                    this.H = c0122al;
                }
            }
            return c0122al;
        }
        return c0122al2;
    }

    public final Pn C() {
        Pn pn;
        Pn pn2 = this.x;
        if (pn2 == null) {
            synchronized (this) {
                pn = this.x;
                if (pn == null) {
                    pn = new Pn(this.f688a);
                    this.x = pn;
                }
            }
            return pn;
        }
        return pn2;
    }

    public final synchronized dp D() {
        if (this.m == null) {
            this.m = new dp(this.f688a);
        }
        return this.m;
    }

    public final void E() {
        if (this.j == null) {
            synchronized (this) {
                if (this.j == null) {
                    InterfaceC0589sn a2 = C0563rn.a(Df.class);
                    Context context = this.f688a;
                    AbstractC0615tn abstractC0615tn = (AbstractC0615tn) a2;
                    ProtobufStateStorage<Object> a3 = abstractC0615tn.a(context, abstractC0615tn.a(context));
                    Df df = (Df) a3.read();
                    this.j = new Tf(this.f688a, a3, new Kf(), new Bf(df), new Sf(), new Jf(this.f688a), new Of(k().y()), new Ef(), df, "[PreloadInfoStorage]");
                }
            }
        }
    }

    public final C0332j b() {
        return this.G;
    }

    public final W c() {
        W w;
        W w2 = this.g;
        if (w2 == null) {
            synchronized (this) {
                w = this.g;
                if (w == null) {
                    w = new W(this.f688a, this.d.g(), this.u.a());
                    this.u.a(w);
                    this.g = w;
                }
            }
            return w;
        }
        return w2;
    }

    public final C0439n2 d() {
        C0439n2 c0439n2;
        C0439n2 c0439n22 = this.h;
        if (c0439n22 == null) {
            synchronized (this) {
                c0439n2 = this.h;
                if (c0439n2 == null) {
                    c0439n2 = new C0439n2(this.f688a, AbstractC0465o2.a());
                    this.h = c0439n2;
                }
            }
            return c0439n2;
        }
        return c0439n22;
    }

    public final C0594t2 e() {
        return l().b;
    }

    public final Q3 f() {
        if (this.k == null) {
            synchronized (this) {
                if (this.k == null) {
                    InterfaceC0589sn a2 = C0563rn.a(J3.class);
                    Context context = this.f688a;
                    AbstractC0615tn abstractC0615tn = (AbstractC0615tn) a2;
                    ProtobufStateStorage<Object> a3 = abstractC0615tn.a(context, abstractC0615tn.a(context));
                    this.k = new Q3(this.f688a, a3, new R3(), new E3(), new U3(), new C0637uj(this.f688a), new S3(y()), new F3(), (J3) a3.read(), "[ClidsInfoStorage]");
                }
            }
        }
        return this.k;
    }

    public final Context g() {
        return this.f688a;
    }

    public final W6 h() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    this.c = new W6(new V6(y()));
                }
            }
        }
        return this.c;
    }

    public final C0292ha i() {
        C0292ha c0292ha;
        C0292ha c0292ha2 = this.C;
        if (c0292ha2 == null) {
            synchronized (this) {
                c0292ha = this.C;
                if (c0292ha == null) {
                    c0292ha = new C0292ha(this.f688a);
                    this.C = c0292ha;
                }
            }
            return c0292ha;
        }
        return c0292ha2;
    }

    public final PermissionExtractor j() {
        Yl yl = this.y;
        if (yl != null) {
            return yl;
        }
        synchronized (this) {
            Yl yl2 = this.y;
            if (yl2 != null) {
                return yl2;
            }
            Yl yl3 = new Yl(p().c.getAskForPermissionStrategy());
            this.y = yl3;
            return yl3;
        }
    }

    public final C0294hc l() {
        C0294hc c0294hc;
        C0294hc c0294hc2 = this.o;
        if (c0294hc2 == null) {
            synchronized (this) {
                c0294hc = this.o;
                if (c0294hc == null) {
                    c0294hc = new C0294hc(new C0130b3(this.f688a, this.d.a()), new C0594t2());
                    this.o = c0294hc;
                }
            }
            return c0294hc;
        }
        return c0294hc2;
    }

    public final InterfaceC0423mc m() {
        InterfaceC0423mc interfaceC0423mc;
        InterfaceC0423mc interfaceC0423mc2 = this.w;
        if (interfaceC0423mc2 == null) {
            synchronized (this) {
                interfaceC0423mc = this.w;
                if (interfaceC0423mc == null) {
                    Context context = this.f688a;
                    ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
                    LocationClient locationClient = (LocationClient) ReflectionUtils.loadAndInstantiateClassWithDefaultConstructor("io.appmetrica.analytics.location.internal.LocationClientImpl", LocationClient.class);
                    if (locationClient == null) {
                        interfaceC0423mc = new C0475oc();
                    } else {
                        interfaceC0423mc = new C0449nc(context, new C0630uc(), locationClient);
                    }
                    this.w = interfaceC0423mc;
                }
            }
            return interfaceC0423mc;
        }
        return interfaceC0423mc2;
    }

    public final InterfaceC0423mc n() {
        return m();
    }

    public final C0631ud o() {
        return this.t;
    }

    public final Zk p() {
        Zk zk;
        Zk zk2 = this.r;
        if (zk2 == null) {
            synchronized (this) {
                zk = this.r;
                if (zk == null) {
                    zk = new Zk();
                    this.r = zk;
                }
            }
            return zk;
        }
        return zk2;
    }

    public final Vd q() {
        Vd vd;
        Vd vd2 = this.z;
        if (vd2 == null) {
            synchronized (this) {
                vd = this.z;
                if (vd == null) {
                    vd = new Vd(this.f688a, new Qo());
                    this.z = vd;
                }
            }
            return vd;
        }
        return vd2;
    }

    public final C0477oe r() {
        return this.A;
    }

    public final PlatformIdentifiers s() {
        PlatformIdentifiers platformIdentifiers;
        PlatformIdentifiers platformIdentifiers2 = this.i;
        if (platformIdentifiers2 == null) {
            synchronized (this) {
                platformIdentifiers = this.i;
                if (platformIdentifiers == null) {
                    platformIdentifiers = new PlatformIdentifiers(c(), d());
                    this.i = platformIdentifiers;
                }
            }
            return platformIdentifiers;
        }
        return platformIdentifiers2;
    }

    public final Tf t() {
        E();
        return this.j;
    }

    public final Fg u() {
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    this.b = new Fg(new Ig().a(this.f688a));
                }
            }
        }
        return this.b;
    }

    public final Fj v() {
        Fj fj;
        Fj fj2 = this.n;
        if (fj2 == null) {
            synchronized (this) {
                fj = this.n;
                if (fj == null) {
                    fj = new Fj(this.f688a);
                    this.n = fj;
                }
            }
            return fj;
        }
        return fj2;
    }

    public final Mk w() {
        return this.d;
    }

    public final Yk x() {
        return this.F;
    }

    public final C0763zf y() {
        if (this.l == null) {
            synchronized (this) {
                if (this.l == null) {
                    this.l = new C0763zf(B().d(this.f688a));
                }
            }
        }
        return this.l;
    }

    public final synchronized X2 z() {
        if (this.p == null) {
            C0175cm c0175cm = new C0175cm(this.f688a);
            this.p = c0175cm;
            this.u.a(c0175cm);
        }
        return this.p;
    }

    public final WaitForActivationDelayBarrier a() {
        return this.B.getActivationBarrier();
    }
}

package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
public abstract class F0 {
    public static T6 a(Handler handler, E0 e0) {
        return new T6(handler, e0);
    }

    public static C0169cg a(Context context, T6 t6) {
        return new C0169cg(context, t6);
    }

    public static Qi a(C0169cg c0169cg, Context context, ICommonExecutor iCommonExecutor) {
        C0540r0 c0540r0 = new C0540r0(context, iCommonExecutor);
        return new Qi(c0540r0, new C0668vo(new Nb()), new V4(c0169cg), new Ak(context, c0540r0));
    }

    public static C0537qm a(Context context, Qi qi, Handler handler) {
        return new C0537qm(qi, C0570s4.l().d(context), handler);
    }

    public static C0764zg a(Qi qi, C0659vf c0659vf, Handler handler) {
        return new C0764zg(qi, c0659vf, handler, c0659vf.s());
    }

    public static Di a(Context context, C0169cg c0169cg, Qi qi, Handler handler, C0537qm c0537qm) {
        return new Di(context, c0169cg, qi, handler, c0537qm);
    }

    public static Cd a(Context context) {
        return new Cd(C0570s4.l().c.a(), C0570s4.l().b(context), "client_modules", new SystemTimeProvider());
    }
}

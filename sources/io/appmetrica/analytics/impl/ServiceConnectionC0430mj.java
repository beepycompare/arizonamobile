package io.appmetrica.analytics.impl;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Parcel;
public final class ServiceConnectionC0430mj implements ServiceConnection {
    public final Dg f1106a;
    public final BinderC0404lj b;
    public final C0456nj c;

    public ServiceConnectionC0430mj(C0456nj c0456nj, Dg dg) {
        this.c = c0456nj;
        this.f1106a = dg;
        this.b = new BinderC0404lj(c0456nj, this);
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        C0456nj.a(this.c, this);
        this.f1106a.a(new Jg("RuStore service binding died", null, 2, null));
    }

    @Override
    public final void onNullBinding(ComponentName componentName) {
        C0456nj.a(this.c, this);
        this.f1106a.a(new Jg("RuStore service returned null binding", null, 2, null));
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            Ab a2 = AbstractBinderC0759zb.a(iBinder);
            if (a2 == null) {
                C0456nj.a(this.c, this);
                this.f1106a.a(new Jg("RuStore service binder is null", null, 2, null));
                return;
            }
            String packageName = this.c.f1125a.getPackageName();
            BinderC0404lj binderC0404lj = this.b;
            C0733yb c0733yb = (C0733yb) a2;
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            obtain.writeInterfaceToken("ru.vk.store.sdk.install.referrer.InstallReferrerProvider");
            obtain.writeString(packageName);
            obtain.writeStrongInterface(binderC0404lj);
            c0733yb.f1300a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            obtain2.recycle();
            obtain.recycle();
        } catch (Throwable th) {
            C0456nj.a(this.c, this);
            this.f1106a.a(new Jg("Failed to referrer from RuStore service", th));
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}

package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.location.Location;
import io.appmetrica.analytics.AnrListener;
import io.appmetrica.analytics.ExternalAttribution;
import java.util.List;
public interface InterfaceC0370kb extends InterfaceC0241fb, InterfaceC0321id {
    void a(Activity activity);

    void a(Location location);

    void a(AnrListener anrListener);

    void a(ExternalAttribution externalAttribution);

    void a(lp lpVar);

    void a(EnumC0436n enumC0436n);

    void a(String str);

    void a(String str, String str2);

    void a(String str, boolean z);

    void a(boolean z);

    void a(boolean z, boolean z2);

    void b(Activity activity);

    @Override
    void b(String str);

    @Override
    void b(String str, String str2);

    @Override
    boolean b();

    void c();

    List<String> f();
}

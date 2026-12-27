package io.appmetrica.analytics.impl;

import java.util.Set;
public final class Vb implements InterfaceC0344jb {
    public final InterfaceC0344jb f815a;

    public Vb(InterfaceC0344jb interfaceC0344jb) {
        this.f815a = interfaceC0344jb;
    }

    @Override
    public final InterfaceC0344jb a(String str, String str2) {
        this.f815a.a(str, str2);
        return this;
    }

    @Override
    public final Set b() {
        return this.f815a.b();
    }

    @Override
    public final void flushAsync() {
        this.f815a.flushAsync();
    }

    @Override
    public final boolean getBoolean(String str, boolean z) {
        return this.f815a.getBoolean(str, z);
    }

    @Override
    public final int getInt(String str, int i) {
        return this.f815a.getInt(str, i);
    }

    @Override
    public final long getLong(String str, long j) {
        return this.f815a.getLong(str, j);
    }

    @Override
    public final String getString(String str, String str2) {
        return this.f815a.getString(str, str2);
    }

    @Override
    public final InterfaceC0344jb remove(String str) {
        this.f815a.remove(str);
        return this;
    }

    @Override
    public final InterfaceC0344jb a(String str, long j) {
        this.f815a.a(str, j);
        return this;
    }

    @Override
    public final InterfaceC0344jb a(String str, int i) {
        this.f815a.a(str, i);
        return this;
    }

    @Override
    public final InterfaceC0344jb a(String str, boolean z) {
        this.f815a.a(str, z);
        return this;
    }

    @Override
    public final InterfaceC0344jb a(String str, float f) {
        this.f815a.a(str, f);
        return this;
    }

    @Override
    public final boolean a(String str) {
        return this.f815a.a(str);
    }

    @Override
    public final void a() {
        this.f815a.a();
    }
}

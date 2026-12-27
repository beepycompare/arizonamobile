package io.appmetrica.analytics.impl;

import java.util.List;
import kotlin.Pair;
public final class C0675w5 implements ep {
    public final List f1265a;

    public C0675w5(List<? extends Pair<String, ? extends ep>> list) {
        this.f1265a = list;
    }

    @Override
    public final void a(String str) {
        for (Pair pair : this.f1265a) {
            ((ep) pair.getSecond()).a(str);
        }
    }

    @Override
    public final String b() {
        for (Pair pair : this.f1265a) {
            String b = ((ep) pair.getSecond()).b();
            if (b != null && b.length() > 0) {
                return b;
            }
        }
        return null;
    }

    @Override
    public final void flushAsync() {
        for (Pair pair : this.f1265a) {
            ((ep) pair.getSecond()).flushAsync();
        }
    }

    @Override
    public final void a() {
        for (Pair pair : this.f1265a) {
            ((ep) pair.getSecond()).a();
        }
    }
}

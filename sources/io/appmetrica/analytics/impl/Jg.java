package io.appmetrica.analytics.impl;

import kotlin.jvm.internal.DefaultConstructorMarker;
public final class Jg implements Lg {
    public final String f617a;
    public final Throwable b;

    public Jg(String str, Throwable th) {
        this.f617a = str;
        this.b = th;
    }

    @Override
    public final Bg a() {
        return null;
    }

    public final String b() {
        return this.f617a;
    }

    public final Throwable c() {
        return this.b;
    }

    public final String toString() {
        return "Failure(message='" + this.f617a + "', throwable=" + this.b + ')';
    }

    public Jg(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th);
    }
}

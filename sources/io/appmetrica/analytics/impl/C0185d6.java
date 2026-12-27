package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public class C0185d6 extends BaseRequestConfig {
    public String f946a;
    public String b;
    public Hm c;

    public final String b() {
        return this.b;
    }

    @Override
    public String toString() {
        return "CoreRequestConfig{mAppDebuggable='" + this.f946a + "', mAppSystem='" + this.b + "', startupState=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }

    public final String a() {
        return this.f946a;
    }
}

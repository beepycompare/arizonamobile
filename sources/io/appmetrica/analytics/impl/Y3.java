package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.internal.CounterConfiguration;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public class Y3 {
    public final C0169cg f857a;
    public final CounterConfiguration b;

    public Y3(C0169cg c0169cg, CounterConfiguration counterConfiguration) {
        this.f857a = c0169cg;
        this.b = counterConfiguration;
    }

    public static Y3 a(Context context, Bundle bundle) {
        C0169cg c0169cg;
        CounterConfiguration fromBundle;
        String str = C0169cg.c;
        if (bundle != null) {
            try {
                c0169cg = (C0169cg) bundle.getParcelable("PROCESS_CFG_OBJ");
            } catch (Throwable unused) {
            }
            fromBundle = CounterConfiguration.fromBundle(bundle);
            if (fromBundle == null && c0169cg != null && context.getPackageName().equals(c0169cg.f935a.getAsString("PROCESS_CFG_PACKAGE_NAME")) && c0169cg.f935a.getAsInteger("PROCESS_CFG_SDK_API_LEVEL").intValue() == AppMetrica.getLibraryApiLevel()) {
                return new Y3(c0169cg, fromBundle);
            }
            return null;
        }
        c0169cg = null;
        fromBundle = CounterConfiguration.fromBundle(bundle);
        if (fromBundle == null) {
        }
        return null;
    }

    public final CounterConfiguration b() {
        return this.b;
    }

    public final String toString() {
        return "ClientConfiguration{mProcessConfiguration=" + this.f857a + ", mCounterConfiguration=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }

    public final C0169cg a() {
        return this.f857a;
    }
}

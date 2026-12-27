package io.appmetrica.analytics.impl;

import android.os.Bundle;
import com.arizonagames.feature.arizona.newyearmail.ui.MailCardAdapter;
import io.appmetrica.analytics.coreutils.internal.services.FrameworkDetector;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
public final class Uc implements Z8 {
    public final C0273gh f797a;
    public final C0685wf b;
    public final String c = "activation_unlock_event_sending";
    public final AtomicBoolean d;

    public Uc(C0273gh c0273gh, F4 f4, C0685wf c0685wf) {
        this.f797a = c0273gh;
        this.b = c0685wf;
        boolean z = false;
        this.d = new AtomicBoolean((c0685wf.a(false) || a(f4)) ? true : true);
    }

    public final void a(String str) {
        try {
            C0535qk c0535qk = Oj.f713a;
            String str2 = this.c;
            JSONObject put = new JSONObject().put("source", str).put("framework", FrameworkDetector.framework());
            C0292ha i = Na.I.i();
            Bundle applicationMetaData = i.d.getApplicationMetaData(i.f1018a);
            JSONObject put2 = put.put("appmetrica_plugin_id", applicationMetaData != null ? applicationMetaData.getString("io.appmetrica.analytics.plugin_id") : null);
            Ok ok = Na.I.D;
            String jSONObject = put2.put("activation_offset", TimeUnit.SECONDS.convert(ok.f714a.currentTimeMillis() - ok.b, TimeUnit.MILLISECONDS)).toString();
            c0535qk.getClass();
            c0535qk.a(new C0483ok(str2, jSONObject));
        } catch (Throwable unused) {
        }
    }

    @Override
    public final boolean b() {
        String str;
        if (!this.d.get() && (str = ((Eh) this.f797a.a()).m) != null && !Intrinsics.areEqual(str, "629a824d-c717-4ba5-bc0f-3f3968554d01") && this.d.compareAndSet(false, true)) {
            this.b.b(true);
            a("activation");
        }
        return this.d.get();
    }

    public final void a() {
        if (this.d.compareAndSet(false, true)) {
            this.b.b(true);
            a(MailCardAdapter.PAYLOAD_TIMER);
        }
    }

    public static boolean a(F4 f4) {
        String str = f4.f545a;
        return (str == null || Intrinsics.areEqual(str, "629a824d-c717-4ba5-bc0f-3f3968554d01")) ? false : true;
    }
}

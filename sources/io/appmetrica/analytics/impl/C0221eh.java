package io.appmetrica.analytics.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.adjust.sdk.Constants;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import java.util.HashSet;
import org.json.JSONObject;
public final class C0221eh extends AbstractC0299hh {
    public C0221eh(C0442n5 c0442n5) {
        super(c0442n5);
    }

    @Override
    public final boolean a(C0236f6 c0236f6) {
        String value = c0236f6.getValue();
        if (TextUtils.isEmpty(value)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            if (TtmlNode.TEXT_EMPHASIS_MARK_OPEN.equals(jSONObject.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY))) {
                ap apVar = this.f1021a.t;
                synchronized (apVar) {
                    apVar.c(apVar.b() + 1);
                }
                if (a(jSONObject.optString("link"))) {
                    c0236f6.n = Boolean.TRUE;
                    b();
                    return false;
                }
                return false;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void b() {
        ap apVar = this.f1021a.t;
        synchronized (apVar) {
            apVar.a(apVar.a() + 1);
        }
        this.f1021a.z();
        C0265g9 c0265g9 = this.f1021a.l;
        if (c0265g9.c == null) {
            c0265g9.a();
        }
        C0317i9 c0317i9 = c0265g9.c;
        c0317i9.getClass();
        c0317i9.b = new HashSet();
        c0317i9.d = 0;
        C0317i9 c0317i92 = c0265g9.c;
        c0317i92.f1034a = true;
        C0394l9 c0394l9 = c0265g9.b;
        IBinaryDataHelper iBinaryDataHelper = c0394l9.c;
        C0368k9 c0368k9 = c0394l9.b;
        c0394l9.f1081a.getClass();
        iBinaryDataHelper.insert("event_hashes", c0368k9.toByteArray((C0368k9) C0342j9.a(c0317i92)));
    }

    public final boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                String queryParameter = Uri.parse(str).getQueryParameter(Constants.REFERRER);
                if (!TextUtils.isEmpty(queryParameter)) {
                    C0750z2 c0750z2 = this.f1021a.t().y;
                    for (String str2 : Uri.decode(queryParameter).split("&")) {
                        String decode = Uri.decode(str2);
                        int indexOf = decode.indexOf("=");
                        if (indexOf >= 0 && a(Uri.decode(decode.substring(0, indexOf)), Uri.decode(decode.substring(indexOf + 1)), c0750z2)) {
                            return true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean a(String str, String str2, C0750z2 c0750z2) {
        Object obj;
        if ("reattribution".equals(str) && "1".equals(str2)) {
            return true;
        }
        if (c0750z2 != null) {
            for (Pair pair : c0750z2.f1309a) {
                if (Oo.a(pair.first, str) && ((obj = pair.second) == null || ((C0724y2) obj).f1289a.equals(str2))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}

package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import com.miami.game.core.firebase.notification.NotificationStatsPayloadFactory;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.networktasks.internal.NetworkResponseHandler;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
public final class C0614tm implements NetworkResponseHandler {
    public final Am f1224a;
    public final C0311i3 b;

    public C0614tm() {
        this(new Am(), new C0311i3());
    }

    @Override
    public final Fm handle(ResponseDataHolder responseDataHolder) {
        String str;
        String str2;
        if (200 == responseDataHolder.getResponseCode()) {
            byte[] responseData = responseDataHolder.getResponseData();
            Map<String, List<String>> responseHeaders = responseDataHolder.getResponseHeaders();
            List list = responseHeaders != null ? (List) CollectionUtils.getFromMapIgnoreCase(responseHeaders, "Content-Encoding") : null;
            if (!Oo.a((Collection) list) && "encrypted".equals(list.get(0))) {
                responseData = this.b.a(responseDataHolder.getResponseData());
            }
            if (responseData != null) {
                Am am = this.f1224a;
                am.getClass();
                Fm fm = new Fm();
                try {
                    am.h.getClass();
                    Hb hb = new Hb(new String(responseData, "UTF-8"));
                    JSONObject optJSONObject = hb.optJSONObject(NotificationStatsPayloadFactory.KEY_DEVICE_ID);
                    if (optJSONObject == null) {
                        str = "";
                        str2 = "";
                    } else {
                        str = optJSONObject.optString("hash");
                        str2 = optJSONObject.optString("value");
                    }
                    fm.h = str2;
                    fm.i = str;
                    am.a(fm, hb);
                    fm.f555a = TextUtils.isEmpty(fm.i) ? 1 : 2;
                } catch (Throwable unused) {
                    fm = new Fm();
                    fm.f555a = 1;
                }
                if (2 == fm.f555a) {
                    return fm;
                }
            }
        }
        return null;
    }

    public C0614tm(Am am, C0311i3 c0311i3) {
        this.f1224a = am;
        this.b = c0311i3;
    }
}

package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.adjust.sdk.Constants;
public final class Mg extends ResultReceiver {
    public final C0764zg f669a;

    public Mg(Handler handler, C0764zg c0764zg) {
        super(handler);
        this.f669a = c0764zg;
    }

    public static void a(ResultReceiver resultReceiver, Bg bg) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putByteArray(Constants.REFERRER, bg == null ? null : bg.a());
            resultReceiver.send(1, bundle);
        }
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        if (i == 1) {
            Bg bg = null;
            try {
                byte[] byteArray = bundle.getByteArray(Constants.REFERRER);
                if (byteArray != null && byteArray.length != 0) {
                    bg = new Bg(byteArray);
                }
            } catch (Throwable unused) {
            }
            this.f669a.a(bg);
        }
    }
}

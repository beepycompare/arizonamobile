package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
public final class T6 extends ResultReceiver {
    public final S6 f776a;

    public T6(Handler handler, S6 s6) {
        super(handler);
        this.f776a = s6;
    }

    public static void a(ResultReceiver resultReceiver, C0337j4 c0337j4) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            c0337j4.b(bundle);
            resultReceiver.send(1, bundle);
        }
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        this.f776a.a(i, bundle);
    }

    public static void a(ResultReceiver resultReceiver, EnumC0407lm enumC0407lm, C0337j4 c0337j4) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("startup_error_key_code", enumC0407lm.f1088a);
            c0337j4.b(bundle);
            resultReceiver.send(2, bundle);
        }
    }
}

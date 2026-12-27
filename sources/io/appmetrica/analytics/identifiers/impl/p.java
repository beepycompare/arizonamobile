package io.appmetrica.analytics.identifiers.impl;

import android.os.IBinder;
import android.os.IInterface;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
public final class p extends Lambda implements Function1 {
    public static final p f412a = new p();

    public p() {
        super(1);
    }

    @Override
    public final Object invoke(Object obj) {
        IBinder iBinder = (IBinder) obj;
        int i = t.f416a;
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.yandex.android.advid.service.YandexAdvIdInterface");
        if (queryLocalInterface != null && (queryLocalInterface instanceof u)) {
            return (u) queryLocalInterface;
        }
        return new s(iBinder);
    }
}

package io.appmetrica.analytics.impl;

import android.content.Context;
import com.miami.game.core.firebase.notification.NotificationStatsPayloadFactory;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
public final class Jm implements Mm {
    public volatile Hm f622a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();

    @Override
    public final void a(Hm hm) {
        this.f622a = hm;
        for (Mm mm : this.b) {
            mm.a(hm);
        }
    }

    public final void b(Mm mm) {
        this.b.remove(mm);
    }

    public final Hm a() {
        Hm hm = this.f622a;
        if (hm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startupState");
            return null;
        }
        return hm;
    }

    public final void a(Mm mm) {
        this.b.add(mm);
        if (this.f622a != null) {
            Hm hm = this.f622a;
            if (hm == null) {
                Intrinsics.throwUninitializedPropertyAccessException("startupState");
                hm = null;
            }
            mm.a(hm);
        }
    }

    public final void a(Context context) {
        String optStringOrNull;
        ProtobufStateStorage<Object> create = ((AbstractC0615tn) C0563rn.a(Lm.class)).create(context);
        Zo a2 = Na.k().D().a();
        synchronized (a2) {
            optStringOrNull = JsonUtils.optStringOrNull(a2.f880a.a(), NotificationStatsPayloadFactory.KEY_DEVICE_ID);
        }
        a(new Hm(optStringOrNull, a2.a(), (Lm) create.read()));
    }
}

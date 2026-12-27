package io.appmetrica.analytics.impl;

import android.content.Context;
import kotlin.jvm.functions.Function1;
public final class C0322ie {
    public final Function1 f1036a;

    public C0322ie(C0451ne c0451ne) {
        this.f1036a = c0451ne;
    }

    public final C0347je a(Context context, C0324ih c0324ih) {
        return new C0347je(context, c0324ih, this.f1036a, new InterfaceC0580se() {
            @Override
            public final Fl a(I0 i0) {
                return C0322ie.a(i0);
            }
        }, Db.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF, "actual", new G6());
    }

    public final C0347je b(Context context, C0324ih c0324ih) {
        return new C0347je(context, c0324ih, this.f1036a, new InterfaceC0580se() {
            @Override
            public final Fl a(I0 i0) {
                return C0322ie.b(i0);
            }
        }, Db.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF, "prev session", new G6());
    }

    public static final Fl a(I0 i0) {
        return new C0270ge(i0.f.d);
    }

    public static final Fl b(I0 i0) {
        return new Z();
    }
}

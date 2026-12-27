package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrash;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashHandler;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashSource;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
public final class C0347je implements NativeCrashHandler {
    public final Function1 f1053a;
    public final IHandlerExecutor b = Na.k().w().f();
    public final C0425me c;

    public C0347je(Context context, C0324ih c0324ih, Function1<? super String, Unit> function1, InterfaceC0580se interfaceC0580se, Db db, String str, InterfaceC0503pe interfaceC0503pe) {
        this.f1053a = function1;
        this.c = new C0425me(context, c0324ih, interfaceC0580se, db, interfaceC0503pe);
    }

    public static final void a(C0347je c0347je, NativeCrash nativeCrash, File file) {
        c0347je.f1053a.invoke(nativeCrash.getUuid());
    }

    @Override
    public final void newCrash(final NativeCrash nativeCrash) {
        I0 i0;
        C0654va c0654va;
        try {
            NativeCrashSource source = nativeCrash.getSource();
            String handlerVersion = nativeCrash.getHandlerVersion();
            String uuid = nativeCrash.getUuid();
            String dumpFile = nativeCrash.getDumpFile();
            long creationTime = nativeCrash.getCreationTime();
            J0 a2 = K0.a(nativeCrash.getMetadata());
            Intrinsics.checkNotNull(a2);
            i0 = new I0(source, handlerVersion, uuid, dumpFile, creationTime, a2);
        } catch (Throwable unused) {
            i0 = null;
        }
        if (i0 != null) {
            LoggerStorage.getOrCreatePublicLogger(i0.f.f606a).info("Detected native crash with uuid = " + i0.c, new Object[0]);
            IHandlerExecutor iHandlerExecutor = this.b;
            C0425me c0425me = this.c;
            Consumer consumer = new Consumer() {
                @Override
                public final void consume(Object obj) {
                    C0347je.a(C0347je.this, nativeCrash, (File) obj);
                }
            };
            c0425me.getClass();
            C0244fe c0244fe = new C0244fe(new C0296he(i0.f589a, i0.b), c0425me.g);
            C0167ce c0167ce = new C0167ce(c0425me.b, i0.f, new C0399le(i0, c0425me.d, c0425me.e));
            C0680wa c0680wa = c0425me.f;
            String str = i0.d;
            c0680wa.getClass();
            File file = new File(str);
            Context context = c0425me.f1100a;
            if (C0654va.c == null) {
                synchronized (Reflection.getOrCreateKotlinClass(C0654va.class)) {
                    if (C0654va.c == null) {
                        C0654va.c = new C0654va(context);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            C0654va c0654va2 = C0654va.c;
            if (c0654va2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("INSTANCE");
                c0654va = null;
            } else {
                c0654va = c0654va2;
            }
            iHandlerExecutor.execute(new RunnableC0634ug(file, c0244fe, consumer, c0167ce, c0654va, c0425me.c.a(i0)));
            return;
        }
        this.f1053a.invoke(nativeCrash.getUuid());
    }
}

package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
public abstract class AbstractC0290h8 {
    public final Context f1013a;
    public final ProtobufStateStorage b;
    public final AbstractC0341j8 c;
    public final Do d;
    public final InterfaceC0382kn e;
    public final InterfaceC0663vj f;
    public final InterfaceC0611tj g;
    public final R6 h;
    public InterfaceC0316i8 i;

    public AbstractC0290h8(Context context, ProtobufStateStorage protobufStateStorage, AbstractC0341j8 abstractC0341j8, Do r4, InterfaceC0382kn interfaceC0382kn, InterfaceC0663vj interfaceC0663vj, InterfaceC0611tj interfaceC0611tj, R6 r6, InterfaceC0316i8 interfaceC0316i8) {
        this.f1013a = context;
        this.b = protobufStateStorage;
        this.c = abstractC0341j8;
        this.d = r4;
        this.e = interfaceC0382kn;
        this.f = interfaceC0663vj;
        this.g = interfaceC0611tj;
        this.h = r6;
        this.i = interfaceC0316i8;
    }

    public final synchronized InterfaceC0316i8 a() {
        return this.i;
    }

    public final synchronized boolean b(InterfaceC0419m8 interfaceC0419m8) {
        boolean z = false;
        if (interfaceC0419m8.a() == EnumC0393l8.c) {
            return false;
        }
        if (Intrinsics.areEqual(interfaceC0419m8, this.i.b())) {
            return false;
        }
        List list = (List) this.d.invoke(this.i.a(), interfaceC0419m8);
        boolean z2 = list != null;
        if (list == null) {
            list = this.i.a();
        }
        if (this.c.a(interfaceC0419m8, this.i.b())) {
            z = true;
        } else {
            interfaceC0419m8 = (InterfaceC0419m8) this.i.b();
        }
        if (z || z2) {
            InterfaceC0316i8 interfaceC0316i8 = this.i;
            InterfaceC0316i8 interfaceC0316i82 = (InterfaceC0316i8) this.e.invoke(interfaceC0419m8, list);
            this.i = interfaceC0316i82;
            this.b.save(interfaceC0316i82);
            Gj.a("Update distribution data: %s -> %s", interfaceC0316i8, this.i);
        }
        return z;
    }

    public final synchronized InterfaceC0419m8 c() {
        if (!this.g.a()) {
            InterfaceC0419m8 interfaceC0419m8 = (InterfaceC0419m8) this.f.invoke();
            this.g.b();
            if (interfaceC0419m8 != null) {
                b(interfaceC0419m8);
            }
        }
        return (InterfaceC0419m8) this.i.b();
    }

    public final InterfaceC0419m8 a(InterfaceC0419m8 interfaceC0419m8) {
        InterfaceC0419m8 c;
        this.h.a(this.f1013a);
        synchronized (this) {
            b(interfaceC0419m8);
            c = c();
        }
        return c;
    }

    public final InterfaceC0419m8 b() {
        this.h.a(this.f1013a);
        return c();
    }
}

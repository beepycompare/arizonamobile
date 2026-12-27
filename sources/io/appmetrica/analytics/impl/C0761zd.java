package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter;
import java.util.Map;
public final class C0761zd implements ModuleSelfReporter {
    public final C0535qk f1321a = AbstractC0749z1.a();
    public final int b = 4;

    @Override
    public final void reportError(String str, Throwable th) {
        C0535qk c0535qk = this.f1321a;
        c0535qk.getClass();
        c0535qk.a(new Pj(str, th));
    }

    @Override
    public final void reportEvent(String str) {
        C0535qk c0535qk = this.f1321a;
        ModuleEvent build = ModuleEvent.newBuilder(this.b).withName(str).build();
        c0535qk.getClass();
        c0535qk.a(new C0250fk(build));
    }

    @Override
    public final void reportError(String str, String str2) {
        this.f1321a.reportError(str, str2);
    }

    @Override
    public final void reportEvent(String str, Map<String, ? extends Object> map) {
        C0535qk c0535qk = this.f1321a;
        ModuleEvent build = ModuleEvent.newBuilder(this.b).withName(str).withAttributes(map).build();
        c0535qk.getClass();
        c0535qk.a(new C0250fk(build));
    }

    @Override
    public final void reportEvent(String str, String str2) {
        C0535qk c0535qk = this.f1321a;
        ModuleEvent build = ModuleEvent.newBuilder(this.b).withName(str).withValue(str2).build();
        c0535qk.getClass();
        c0535qk.a(new C0250fk(build));
    }

    @Override
    public final void reportEvent(int i, String str, String str2) {
        C0535qk c0535qk = this.f1321a;
        ModuleEvent build = ModuleEvent.newBuilder(i).withName(str).withValue(str2).build();
        c0535qk.getClass();
        c0535qk.a(new C0250fk(build));
    }
}

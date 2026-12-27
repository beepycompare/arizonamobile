package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
public final class C0701x5 extends Lambda implements Function1 {
    public static final C0701x5 f1282a = new C0701x5();

    public C0701x5() {
        super(1);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((ModuleAdRevenueProcessor) obj).getDescription();
    }
}

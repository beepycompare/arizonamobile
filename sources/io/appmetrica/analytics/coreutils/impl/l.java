package io.appmetrica.analytics.coreutils.impl;

import io.appmetrica.analytics.coreutils.internal.services.FirstExecutionConditionServiceImpl;
import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
public final class l extends Lambda implements Function0 {
    public final UtilityServiceProvider f353a;

    public l(UtilityServiceProvider utilityServiceProvider) {
        super(0);
        this.f353a = utilityServiceProvider;
    }

    @Override
    public final Object invoke() {
        return new FirstExecutionConditionServiceImpl(this.f353a);
    }
}

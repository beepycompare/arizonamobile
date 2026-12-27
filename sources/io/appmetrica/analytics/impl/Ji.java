package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController;
import io.appmetrica.analytics.coreapi.internal.io.IExecutionPolicy;
public final class Ji implements IExecutionPolicy {
    public final DataSendingRestrictionController f621a;
    public final String b = "data restriction based";

    public Ji(DataSendingRestrictionController dataSendingRestrictionController) {
        this.f621a = dataSendingRestrictionController;
    }

    @Override
    public final boolean canBeExecuted() {
        return !this.f621a.isRestrictedForSdk();
    }

    @Override
    public final String description() {
        return this.b;
    }
}

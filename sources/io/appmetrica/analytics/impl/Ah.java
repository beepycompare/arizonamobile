package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
public abstract class Ah implements Bh {
    protected final DataSendingRestrictionController f464a;

    public Ah(DataSendingRestrictionController dataSendingRestrictionController) {
        this.f464a = dataSendingRestrictionController;
    }

    @Override
    public boolean a(Boolean bool) {
        return ((Boolean) WrapUtils.getOrDefault(bool, Boolean.TRUE)).booleanValue();
    }
}

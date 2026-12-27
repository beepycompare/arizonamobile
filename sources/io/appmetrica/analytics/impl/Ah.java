package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
public abstract class Ah implements Bh {
    protected final DataSendingRestrictionController f467a;

    public Ah(DataSendingRestrictionController dataSendingRestrictionController) {
        this.f467a = dataSendingRestrictionController;
    }

    @Override
    public boolean a(Boolean bool) {
        return ((Boolean) WrapUtils.getOrDefault(bool, Boolean.TRUE)).booleanValue();
    }
}

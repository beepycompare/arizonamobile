package io.appmetrica.analytics.billing.impl;

import io.appmetrica.analytics.billinginterface.internal.BillingInfo;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import java.util.List;
public final class k implements BillingInfoStorage {
    public final ProtobufStateStorage f269a;
    public C0091a b;

    public k(ProtobufStateStorage<C0091a> protobufStateStorage) {
        this.f269a = protobufStateStorage;
        this.b = protobufStateStorage.read();
    }

    @Override
    public final List<BillingInfo> getBillingInfo() {
        return this.b.f263a;
    }

    @Override
    public final boolean isFirstInappCheckOccurred() {
        return this.b.b;
    }

    @Override
    public final void saveInfo(List<? extends BillingInfo> list, boolean z) {
        for (BillingInfo billingInfo : list) {
        }
        C0091a c0091a = new C0091a(list, z);
        this.b = c0091a;
        this.f269a.save(c0091a);
    }
}

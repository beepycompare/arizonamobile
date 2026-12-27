package io.appmetrica.analytics.billingv8.impl;

import io.appmetrica.analytics.billinginterface.internal.BillingInfo;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoManager;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
public final class c implements BillingInfoManager {
    public final BillingInfoStorage f312a;
    public boolean b;
    public final LinkedHashMap c;

    public c(BillingInfoStorage billingInfoStorage) {
        this.f312a = billingInfoStorage;
        this.b = billingInfoStorage.isFirstInappCheckOccurred();
        List<BillingInfo> billingInfo = billingInfoStorage.getBillingInfo();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : billingInfo) {
            linkedHashMap.put(((BillingInfo) obj).productId, obj);
        }
        this.c = linkedHashMap;
    }

    @Override
    public final BillingInfo get(String str) {
        return (BillingInfo) this.c.get(str);
    }

    @Override
    public final boolean isFirstInappCheckOccurred() {
        return this.b;
    }

    @Override
    public final void markFirstInappCheckOccurred() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.f312a.saveInfo(CollectionsKt.toList(this.c.values()), this.b);
    }

    @Override
    public final void update(Map<String, ? extends BillingInfo> map) {
        for (BillingInfo billingInfo : map.values()) {
            this.c.put(billingInfo.productId, billingInfo);
        }
        this.f312a.saveInfo(CollectionsKt.toList(this.c.values()), this.b);
    }
}

package io.appmetrica.analytics.billing.impl;

import io.appmetrica.analytics.billinginterface.internal.BillingInfo;
import io.appmetrica.analytics.billinginterface.internal.ProductType;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
public final class i implements ProtobufConverter {
    @Override
    public final c fromModel(BillingInfo billingInfo) {
        c cVar = new c();
        int i = h.f267a[billingInfo.type.ordinal()];
        cVar.f265a = i != 1 ? i != 2 ? 1 : 3 : 2;
        cVar.b = billingInfo.productId;
        cVar.c = billingInfo.purchaseToken;
        cVar.d = billingInfo.purchaseTime;
        cVar.e = billingInfo.sendTime;
        return cVar;
    }

    @Override
    public final BillingInfo toModel(c cVar) {
        ProductType productType;
        int i = cVar.f265a;
        if (i == 2) {
            productType = ProductType.INAPP;
        } else if (i != 3) {
            productType = ProductType.UNKNOWN;
        } else {
            productType = ProductType.SUBS;
        }
        return new BillingInfo(productType, cVar.b, cVar.c, cVar.d, cVar.e);
    }
}

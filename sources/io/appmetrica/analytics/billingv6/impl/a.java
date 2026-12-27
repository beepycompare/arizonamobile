package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.QueryPurchaseHistoryParams;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import kotlin.collections.CollectionsKt;
public final class a extends SafeRunnable {
    public final b f293a;
    public final BillingResult b;

    public a(b bVar, BillingResult billingResult) {
        this.f293a = bVar;
        this.b = billingResult;
    }

    @Override
    public final void runSafety() {
        b bVar = this.f293a;
        BillingResult billingResult = this.b;
        bVar.getClass();
        if (billingResult.getResponseCode() != 0) {
            bVar.e.onUpdateFinished();
            return;
        }
        for (String str : CollectionsKt.listOf((Object[]) new String[]{"inapp", "subs"})) {
            BillingConfig billingConfig = bVar.f294a;
            BillingClient billingClient = bVar.b;
            UtilsProvider utilsProvider = bVar.c;
            d dVar = bVar.d;
            i iVar = new i(billingConfig, billingClient, utilsProvider, str, dVar, bVar.e);
            dVar.b.add(iVar);
            if (bVar.b.isReady()) {
                bVar.b.queryPurchaseHistoryAsync(QueryPurchaseHistoryParams.newBuilder().setProductType(str).build(), iVar);
            } else {
                bVar.d.a(iVar);
                bVar.e.onUpdateFinished();
            }
        }
    }
}

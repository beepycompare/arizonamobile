package io.appmetrica.analytics.adrevenue.ironsource.v7.internal;

import com.ironsource.mediationsdk.IronSource;
import io.appmetrica.analytics.adrevenue.ironsource.v7.impl.c;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import io.appmetrica.analytics.modulesapi.internal.client.ModuleClientEntryPoint;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.AdRevenueCollector;
import java.util.concurrent.atomic.AtomicBoolean;
public class IronSourceClientModuleEntryPoint extends ModuleClientEntryPoint<Object> {
    private ClientContext f238a = null;
    private final AtomicBoolean b = new AtomicBoolean(false);

    @Override
    public AdRevenueCollector getAdRevenueCollector() {
        return new a(this);
    }

    @Override
    public String getIdentifier() {
        return "ad-revenue-ironsource-v7";
    }

    @Override
    public void initClientSide(ClientContext clientContext) {
        this.f238a = clientContext;
    }

    @Override
    public void onActivated() {
        ClientContext clientContext;
        if (!ReflectionUtils.detectClassExists("com.ironsource.mediationsdk.IronSource") || (clientContext = this.f238a) == null) {
            return;
        }
        IronSource.addImpressionDataListener(new c(clientContext));
        this.b.set(true);
    }
}

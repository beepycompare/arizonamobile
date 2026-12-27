package io.appmetrica.analytics.adrevenue.ironsource.v9.internal;

import com.unity3d.mediation.LevelPlay;
import io.appmetrica.analytics.adrevenue.ironsource.v9.impl.c;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import io.appmetrica.analytics.modulesapi.internal.client.ModuleClientEntryPoint;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.AdRevenueCollector;
import java.util.concurrent.atomic.AtomicBoolean;
public class IronSourceV9ClientModuleEntryPoint extends ModuleClientEntryPoint<Object> {
    private ClientContext f241a = null;
    private final AtomicBoolean b = new AtomicBoolean(false);

    @Override
    public AdRevenueCollector getAdRevenueCollector() {
        return new a(this);
    }

    @Override
    public String getIdentifier() {
        return "ad-revenue-ironsource-v9";
    }

    @Override
    public void initClientSide(ClientContext clientContext) {
        this.f241a = clientContext;
    }

    @Override
    public void onActivated() {
        ClientContext clientContext;
        if (!ReflectionUtils.detectClassExists("com.unity3d.mediation.LevelPlay") || (clientContext = this.f241a) == null) {
            return;
        }
        LevelPlay.addImpressionDataListener(new c(clientContext));
        this.b.set(true);
    }
}

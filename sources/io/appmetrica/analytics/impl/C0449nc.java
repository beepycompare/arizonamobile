package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.Location;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.locationapi.internal.CacheArguments;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory;
import io.appmetrica.analytics.locationapi.internal.LocationClient;
import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import io.appmetrica.analytics.locationapi.internal.LocationFilter;
import io.appmetrica.analytics.locationapi.internal.LocationProvider;
import io.appmetrica.analytics.locationapi.internal.LocationReceiverProvider;
import io.appmetrica.analytics.locationapi.internal.LocationReceiverProviderFactory;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleLocationSourcesServiceController;
public final class C0449nc implements InterfaceC0423mc, Mm, LocationProvider {
    public final Context f1117a;
    public final InterfaceC0552rc b;
    public final LocationClient c;
    public final Yl d;
    public final Zk e;
    public final LastKnownLocationExtractorProviderFactory f;
    public final LocationReceiverProviderFactory g;

    public C0449nc(Context context, InterfaceC0552rc interfaceC0552rc, LocationClient locationClient) {
        this.f1117a = context;
        this.b = interfaceC0552rc;
        this.c = locationClient;
        C0682wc c0682wc = new C0682wc();
        this.d = new Yl(new C0753z5(c0682wc, Na.k().p().getAskForPermissionStrategy()));
        this.e = Na.k().p();
        ((C0630uc) interfaceC0552rc).a(c0682wc, true);
        ((C0630uc) interfaceC0552rc).a(locationClient, true);
        this.f = locationClient.getLastKnownExtractorProviderFactory();
        this.g = locationClient.getLocationReceiverProviderFactory();
    }

    public final Yl a() {
        return this.d;
    }

    @Override
    public final void b(Object obj) {
        ((C0630uc) this.b).a(obj);
    }

    @Override
    public final LastKnownLocationExtractorProviderFactory getLastKnownExtractorProviderFactory() {
        return this.f;
    }

    @Override
    public final LocationReceiverProviderFactory getLocationReceiverProviderFactory() {
        return this.g;
    }

    @Override
    public final PermissionExtractor getPermissionExtractor() {
        return this.d;
    }

    @Override
    public final Location getSystemLocation() {
        return this.c.getSystemLocation();
    }

    @Override
    public final Location getUserLocation() {
        return this.c.getUserLocation();
    }

    @Override
    public final void init() {
        this.c.init(this.f1117a, this.d, Na.I.d.c(), this.e.d());
        ModuleLocationSourcesServiceController e = this.e.e();
        if (e != null) {
            e.init();
        } else {
            LocationClient locationClient = this.c;
            locationClient.registerSystemLocationSource(locationClient.getLastKnownExtractorProviderFactory().getGplLastKnownLocationExtractorProvider());
            LocationClient locationClient2 = this.c;
            locationClient2.registerSystemLocationSource(locationClient2.getLastKnownExtractorProviderFactory().getNetworkLastKnownLocationExtractorProvider());
        }
        ((C0630uc) this.b).a(this.e.f());
        Na.I.u.a(this);
    }

    @Override
    public final void registerControllerObserver(LocationControllerObserver locationControllerObserver) {
        ((C0630uc) this.b).a(locationControllerObserver, true);
    }

    @Override
    public final void registerSource(LastKnownLocationExtractorProvider lastKnownLocationExtractorProvider) {
        this.c.registerSystemLocationSource(lastKnownLocationExtractorProvider);
    }

    @Override
    public final void unregisterSource(LastKnownLocationExtractorProvider lastKnownLocationExtractorProvider) {
        this.c.unregisterSystemLocationSource(lastKnownLocationExtractorProvider);
    }

    @Override
    public final void updateLocationFilter(LocationFilter locationFilter) {
        this.c.updateLocationFilter(locationFilter);
    }

    @Override
    public final void a(Hm hm) {
        C0595t3 c0595t3 = hm.x;
        if (c0595t3 != null) {
            long j = c0595t3.f1212a;
            this.c.updateCacheArguments(new CacheArguments(j, 2 * j));
        }
    }

    @Override
    public final void registerSource(LocationReceiverProvider locationReceiverProvider) {
        this.c.registerSystemLocationSource(locationReceiverProvider);
    }

    @Override
    public final void unregisterSource(LocationReceiverProvider locationReceiverProvider) {
        this.c.unregisterSystemLocationSource(locationReceiverProvider);
    }

    @Override
    public final void a(Object obj) {
        ((C0630uc) this.b).b(obj);
    }

    @Override
    public final void a(boolean z) {
        ((C0630uc) this.b).a(z);
    }

    @Override
    public final void a(Location location) {
        this.c.updateUserLocation(location);
    }
}

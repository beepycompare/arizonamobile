package io.appmetrica.analytics.impl;

import android.location.Location;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.control.Toggle;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleLocationSourcesServiceController;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServicesDatabase;
import java.util.List;
import java.util.Map;
public interface InterfaceC0528qd extends Od {
    List<ModuleServicesDatabase> a();

    Map b();

    Map c();

    List<Consumer<Location>> d();

    ModuleLocationSourcesServiceController e();

    Toggle f();

    List g();
}

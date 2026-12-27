package io.appmetrica.analytics.network.impl;

import io.appmetrica.analytics.networkapi.Call;
import io.appmetrica.analytics.networkapi.NetworkClient;
import io.appmetrica.analytics.networkapi.NetworkClientSettings;
import io.appmetrica.analytics.networkapi.Request;
public final class b extends NetworkClient {
    public b(NetworkClientSettings networkClientSettings) {
        super(networkClientSettings);
    }

    @Override
    public final Call newCall(Request request) {
        return new a();
    }
}

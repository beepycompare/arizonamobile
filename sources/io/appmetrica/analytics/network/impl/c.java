package io.appmetrica.analytics.network.impl;

import io.appmetrica.analytics.networkapi.NetworkClient;
public final class c extends NetworkClient.Builder {
    public final b a() {
        return new b(getSettings());
    }

    @Override
    public final NetworkClient build() {
        return new b(getSettings());
    }

    public final String toString() {
        return "Dummy Network Client Builder";
    }
}

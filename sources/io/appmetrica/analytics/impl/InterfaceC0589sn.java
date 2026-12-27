package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufBinaryStateStorageFactory;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
public interface InterfaceC0589sn extends ProtobufBinaryStateStorageFactory {
    @Override
    ProtobufStateStorage<Object> create(Context context);

    @Override
    ProtobufStateStorage<Object> createForMigration(Context context);
}

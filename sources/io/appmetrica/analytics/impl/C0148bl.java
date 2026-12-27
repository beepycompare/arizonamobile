package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteOpenHelper;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufBinaryStateStorageFactory;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateSerializer;
import io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage;
import io.appmetrica.analytics.coreutils.internal.io.FileUtils;
import io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.io.File;
public final class C0148bl implements ServiceStorageProvider {
    public final Context f915a;
    public final Zl b;
    public final SQLiteOpenHelper c;

    public C0148bl(Context context, Zl zl, SQLiteOpenHelper sQLiteOpenHelper) {
        this.f915a = context;
        this.b = zl;
        this.c = sQLiteOpenHelper;
    }

    @Override
    public final <T, P extends MessageNano> ProtobufBinaryStateStorageFactory<T> createBinaryStateStorageFactory(String str, ProtobufStateSerializer<P> protobufStateSerializer, ProtobufConverter<T, P> protobufConverter) {
        AbstractC0538qn.f1175a.getClass();
        return new C0512pn(str, protobufStateSerializer, protobufConverter);
    }

    @Override
    public final File getAppDataStorage() {
        return FileUtils.getAppDataDir(this.f915a);
    }

    @Override
    public final File getAppFileStorage() {
        return FileUtils.getAppStorageDirectory(this.f915a);
    }

    @Override
    public final SQLiteOpenHelper getDbStorage() {
        return this.c;
    }

    @Override
    public final File getSdkDataStorage() {
        return FileUtils.sdkStorage(this.f915a);
    }

    @Override
    public final TempCacheStorage getTempCacheStorage() {
        Vn vn;
        C0122al B = Na.I.B();
        Context context = this.f915a;
        synchronized (B) {
            vn = B.h;
            if (vn == null) {
                EnumC0641un enumC0641un = EnumC0641un.SERVICE;
                Un un = B.g;
                if (un == null) {
                    un = new Un(new Vl(B.f(context)), "temp_cache");
                    B.g = un;
                }
                vn = new Vn(context, enumC0641un, un);
                B.h = vn;
            }
        }
        return vn;
    }

    @Override
    public final ModulePreferences legacyModulePreferences() {
        return new C0139bc(this.b);
    }

    @Override
    public final ModulePreferences modulePreferences(String str) {
        return new C0709xd(str, this.b);
    }
}

package com.miami.game.core.downloader.sync.data.store;

import com.miami.game.core.downloader.database.DownloaderInfoDatabase;
import dagger.internal.Factory;
import dagger.internal.Provider;
public final class DownloaderSyncDbRepository_Factory implements Factory<DownloaderSyncDbRepository> {
    private final Provider<DownloaderInfoDatabase> databaseProvider;

    private DownloaderSyncDbRepository_Factory(Provider<DownloaderInfoDatabase> databaseProvider) {
        this.databaseProvider = databaseProvider;
    }

    @Override
    public DownloaderSyncDbRepository get() {
        return newInstance(this.databaseProvider.get());
    }

    public static DownloaderSyncDbRepository_Factory create(Provider<DownloaderInfoDatabase> databaseProvider) {
        return new DownloaderSyncDbRepository_Factory(databaseProvider);
    }

    public static DownloaderSyncDbRepository newInstance(DownloaderInfoDatabase database) {
        return new DownloaderSyncDbRepository(database);
    }
}

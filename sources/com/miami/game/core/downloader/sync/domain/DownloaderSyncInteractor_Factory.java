package com.miami.game.core.downloader.sync.domain;

import com.miami.game.core.downloader.sync.data.DownloaderSyncRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;
public final class DownloaderSyncInteractor_Factory implements Factory<DownloaderSyncInteractor> {
    private final Provider<DownloaderSyncRepository> repositoryProvider;

    private DownloaderSyncInteractor_Factory(Provider<DownloaderSyncRepository> repositoryProvider) {
        this.repositoryProvider = repositoryProvider;
    }

    @Override
    public DownloaderSyncInteractor get() {
        return newInstance(this.repositoryProvider.get());
    }

    public static DownloaderSyncInteractor_Factory create(Provider<DownloaderSyncRepository> repositoryProvider) {
        return new DownloaderSyncInteractor_Factory(repositoryProvider);
    }

    public static DownloaderSyncInteractor newInstance(DownloaderSyncRepository repository) {
        return new DownloaderSyncInteractor(repository);
    }
}

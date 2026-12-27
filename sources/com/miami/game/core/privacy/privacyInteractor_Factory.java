package com.miami.game.core.privacy;

import com.miami.game.core.local.repository.common.LocalRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;
public final class privacyInteractor_Factory implements Factory<privacyInteractor> {
    private final Provider<LocalRepository> localRepositoryProvider;

    private privacyInteractor_Factory(Provider<LocalRepository> provider) {
        this.localRepositoryProvider = provider;
    }

    @Override
    public privacyInteractor get() {
        return newInstance(this.localRepositoryProvider.get());
    }

    public static privacyInteractor_Factory create(Provider<LocalRepository> provider) {
        return new privacyInteractor_Factory(provider);
    }

    public static privacyInteractor newInstance(LocalRepository localRepository) {
        return new privacyInteractor(localRepository);
    }
}

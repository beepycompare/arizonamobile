package com.miami.game.core.news.domain;

import com.miami.game.core.news.data.NewsRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;
public final class NewsInteractor_Factory implements Factory<NewsInteractor> {
    private final Provider<NewsRepository> repositoryProvider;

    private NewsInteractor_Factory(Provider<NewsRepository> provider) {
        this.repositoryProvider = provider;
    }

    @Override
    public NewsInteractor get() {
        return newInstance(this.repositoryProvider.get());
    }

    public static NewsInteractor_Factory create(Provider<NewsRepository> provider) {
        return new NewsInteractor_Factory(provider);
    }

    public static NewsInteractor newInstance(NewsRepository newsRepository) {
        return new NewsInteractor(newsRepository);
    }
}

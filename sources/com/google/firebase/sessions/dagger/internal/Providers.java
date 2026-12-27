package com.google.firebase.sessions.dagger.internal;
public final class Providers {
    public static <T> Provider<T> asDaggerProvider(final javax.inject.Provider<T> provider) {
        Preconditions.checkNotNull(provider);
        if (provider instanceof Provider) {
            return (Provider) provider;
        }
        return new Provider<T>() {
            @Override
            public T get() {
                return (T) javax.inject.Provider.this.get();
            }
        };
    }

    private Providers() {
    }
}

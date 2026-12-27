package dagger.internal;

import dagger.Lazy;
import dagger.internal.AbstractMapFactory;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class MapProviderLazyFactory<K, V> extends AbstractMapFactory<K, V, Provider<Lazy<V>>> {
    private static final Provider<Map<Object, Object>> EMPTY = InstanceFactory.create(Collections.emptyMap());

    public static <K, V> Builder<K, V> builder(int size) {
        return new Builder<>(size);
    }

    public static <K, V> Provider<Map<K, Provider<Lazy<V>>>> emptyMapProvider() {
        return (Provider<Map<K, Provider<Lazy<V>>>>) EMPTY;
    }

    private MapProviderLazyFactory(Map<K, Provider<V>> map) {
        super(map);
    }

    @Override
    public Map<K, Provider<Lazy<V>>> get() {
        LinkedHashMap newLinkedHashMapWithExpectedSize = DaggerCollections.newLinkedHashMapWithExpectedSize(contributingMap().size());
        for (final Map.Entry<K, Provider<V>> entry : contributingMap().entrySet()) {
            newLinkedHashMapWithExpectedSize.put(entry.getKey(), new Provider() {
                @Override
                public final Object get() {
                    Lazy lazy;
                    lazy = DoubleCheck.lazy((Provider) entry.getValue());
                    return lazy;
                }
            });
        }
        return Collections.unmodifiableMap(newLinkedHashMapWithExpectedSize);
    }

    public static final class Builder<K, V> extends AbstractMapFactory.Builder<K, V, Provider<Lazy<V>>> {
        @Override
        public AbstractMapFactory.Builder put(Object key, Provider providerOfValue) {
            return put((Builder<K, V>) key, providerOfValue);
        }

        private Builder(int size) {
            super(size);
        }

        @Override
        public Builder<K, V> put(K key, Provider<V> providerOfValue) {
            super.put((Builder<K, V>) key, (Provider) providerOfValue);
            return this;
        }

        @Deprecated
        public Builder<K, V> put(K key, javax.inject.Provider<V> providerOfValue) {
            return put((Builder<K, V>) key, (Provider) Providers.asDaggerProvider(providerOfValue));
        }

        @Override
        public Builder<K, V> putAll(Provider<Map<K, Provider<Lazy<V>>>> mapFactory) {
            super.putAll((Provider) mapFactory);
            return this;
        }

        @Deprecated
        public Builder<K, V> putAll(javax.inject.Provider<Map<K, Provider<Lazy<V>>>> mapFactory) {
            return putAll((Provider) Providers.asDaggerProvider(mapFactory));
        }

        public MapProviderLazyFactory<K, V> build() {
            return new MapProviderLazyFactory<>(this.map);
        }
    }
}

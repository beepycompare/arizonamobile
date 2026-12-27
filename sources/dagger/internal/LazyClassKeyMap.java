package dagger.internal;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
public final class LazyClassKeyMap<V> implements Map<Class<?>, V> {
    private final Map<String, V> delegate;

    @Override
    public Object put(Class<?> key, Object value) {
        return put2(key, (Class<?>) value);
    }

    public static <V> Map<Class<?>, V> of(Map<String, V> delegate) {
        return new LazyClassKeyMap(delegate);
    }

    private LazyClassKeyMap(Map<String, V> delegate) {
        this.delegate = delegate;
    }

    @Override
    public V get(Object key) {
        if (!(key instanceof Class)) {
            throw new IllegalArgumentException("Key must be a class");
        }
        return this.delegate.get(((Class) key).getName());
    }

    @Override
    public Set<Class<?>> keySet() {
        throw new UnsupportedOperationException("Maps created with @LazyClassKey do not support usage of keySet(). Consider @ClassKey instead.");
    }

    @Override
    public Collection<V> values() {
        return this.delegate.values();
    }

    @Override
    public boolean isEmpty() {
        return this.delegate.isEmpty();
    }

    @Override
    public boolean containsKey(Object key) {
        if (!(key instanceof Class)) {
            throw new IllegalArgumentException("Key must be a class");
        }
        return this.delegate.containsKey(((Class) key).getName());
    }

    @Override
    public boolean containsValue(Object value) {
        return this.delegate.containsValue(value);
    }

    @Override
    public int size() {
        return this.delegate.size();
    }

    @Override
    public Set<Map.Entry<Class<?>, V>> entrySet() {
        throw new UnsupportedOperationException("Maps created with @LazyClassKey do not support usage of entrySet(). Consider @ClassKey instead.");
    }

    @Override
    public V remove(Object key) {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    public V put2(Class<?> key, V value) {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override
    public void putAll(Map<? extends Class<?>, ? extends V> map) {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    public static class MapFactory<V> implements Factory<Map<Class<?>, V>> {
        Factory<Map<String, V>> delegate;

        public static <V> MapFactory<V> of(Factory<Map<String, V>> delegate) {
            return new MapFactory<>(delegate);
        }

        private MapFactory(Factory<Map<String, V>> delegate) {
            this.delegate = delegate;
        }

        @Override
        public Map<Class<?>, V> get() {
            return LazyClassKeyMap.of(this.delegate.get());
        }
    }

    public static class MapProviderFactory<V> implements Factory<Map<Class<?>, Provider<V>>> {
        Factory<Map<String, Provider<V>>> delegate;

        public static <V> MapProviderFactory<V> of(Factory<Map<String, Provider<V>>> delegate) {
            return new MapProviderFactory<>(delegate);
        }

        private MapProviderFactory(Factory<Map<String, Provider<V>>> delegate) {
            this.delegate = delegate;
        }

        @Override
        public Map<Class<?>, Provider<V>> get() {
            return LazyClassKeyMap.of(this.delegate.get());
        }
    }
}

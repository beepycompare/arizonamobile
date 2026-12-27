package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.Enum;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;
@ElementTypesAreNonnullByDefault
public final class EnumHashBiMap<K extends Enum<K>, V> extends AbstractBiMap<K, V> {
    private static final long serialVersionUID = 0;
    transient Class<K> keyTypeOrObjectUnderJ2cl;

    @Override
    Object checkKey(Object key) {
        return checkKey((EnumHashBiMap<K, V>) ((Enum) key));
    }

    @Override
    public void clear() {
        super.clear();
    }

    @Override
    public boolean containsValue(@CheckForNull Object value) {
        return super.containsValue(value);
    }

    @Override
    public Set entrySet() {
        return super.entrySet();
    }

    @Override
    @CheckForNull
    public Object forcePut(Object key, @ParametricNullness Object value) {
        return forcePut((EnumHashBiMap<K, V>) ((Enum) key), (Enum) value);
    }

    @Override
    public BiMap inverse() {
        return super.inverse();
    }

    @Override
    public Set keySet() {
        return super.keySet();
    }

    @Override
    @CheckForNull
    public Object put(Object key, @ParametricNullness Object value) {
        return put((EnumHashBiMap<K, V>) ((Enum) key), (Enum) value);
    }

    @Override
    public void putAll(Map map) {
        super.putAll(map);
    }

    @Override
    @CheckForNull
    public Object remove(@CheckForNull Object key) {
        return super.remove(key);
    }

    @Override
    public Set values() {
        return super.values();
    }

    public static <K extends Enum<K>, V> EnumHashBiMap<K, V> create(Class<K> keyType) {
        return new EnumHashBiMap<>(keyType);
    }

    public static <K extends Enum<K>, V> EnumHashBiMap<K, V> create(Map<K, ? extends V> map) {
        EnumHashBiMap<K, V> create = create(EnumBiMap.inferKeyTypeOrObjectUnderJ2cl(map));
        create.putAll(map);
        return create;
    }

    private EnumHashBiMap(Class<K> keyType) {
        super(new EnumMap(keyType), new HashMap());
        this.keyTypeOrObjectUnderJ2cl = keyType;
    }

    K checkKey(K key) {
        return (K) Preconditions.checkNotNull(key);
    }

    @CheckForNull
    public V put(K key, @ParametricNullness V value) {
        return (V) super.put((EnumHashBiMap<K, V>) key, (K) value);
    }

    @CheckForNull
    public V forcePut(K key, @ParametricNullness V value) {
        return (V) super.forcePut((EnumHashBiMap<K, V>) key, (K) value);
    }

    public Class<K> keyType() {
        return this.keyTypeOrObjectUnderJ2cl;
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.keyTypeOrObjectUnderJ2cl);
        Serialization.writeMap(this, stream);
    }

    private void readObject(ObjectInputStream stream) throws IOException, ClassNotFoundException {
        stream.defaultReadObject();
        this.keyTypeOrObjectUnderJ2cl = (Class) Objects.requireNonNull(stream.readObject());
        setDelegates(new EnumMap(this.keyTypeOrObjectUnderJ2cl), new HashMap());
        Serialization.populateMap(this, stream);
    }
}

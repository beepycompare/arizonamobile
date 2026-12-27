package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
abstract class zzace<E> extends AbstractList<E> implements zzaef<E> {
    private boolean zza;

    zzace(boolean z) {
        this.zza = z;
    }

    @Override
    public void add(int i, Object obj) {
        zzcM();
        super.add(i, obj);
    }

    @Override
    public final boolean addAll(int i, Collection collection) {
        zzcM();
        return super.addAll(i, collection);
    }

    @Override
    public final void clear() {
        zzcM();
        super.clear();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            if (!(obj instanceof RandomAccess)) {
                return super.equals(obj);
            }
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                for (int i = 0; i < size; i++) {
                    if (!get(i).equals(list.get(i))) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = (i * 31) + get(i2).hashCode();
        }
        return i;
    }

    @Override
    public Object remove(int i) {
        zzcM();
        return super.remove(i);
    }

    @Override
    public final boolean removeAll(Collection collection) {
        zzcM();
        return super.removeAll(collection);
    }

    @Override
    public final boolean retainAll(Collection collection) {
        zzcM();
        return super.retainAll(collection);
    }

    @Override
    public Object set(int i, Object obj) {
        zzcM();
        return super.set(i, obj);
    }

    @Override
    public final boolean zza() {
        return this.zza;
    }

    @Override
    public final void zzb() {
        if (this.zza) {
            this.zza = false;
        }
    }

    protected final void zzcM() {
        if (!this.zza) {
            throw new UnsupportedOperationException();
        }
    }

    @Override
    public boolean add(Object obj) {
        zzcM();
        return super.add(obj);
    }

    @Override
    public boolean addAll(Collection collection) {
        zzcM();
        return super.addAll(collection);
    }

    @Override
    public final boolean remove(Object obj) {
        zzcM();
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }
}

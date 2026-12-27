package io.appmetrica.analytics.impl;

import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
public final class Ec {
    public final C0273gh f534a;
    public final L9 b;
    public final F4 c;
    public final C0685wf d;
    public final C0184d5 e;
    public final Wc f = new Wc();
    public final Lazy g = LazyKt.lazy(new Dc(this));

    public Ec(C0160c7 c0160c7, C0273gh c0273gh, L9 l9, F4 f4, C0685wf c0685wf) {
        this.f534a = c0273gh;
        this.b = l9;
        this.c = f4;
        this.d = c0685wf;
        this.e = new C0184d5(c0160c7, c0273gh);
    }

    public final List<Z8> a() {
        return this.e.a();
    }

    public final List<Z8> b() {
        return CollectionsKt.plus((Collection) CollectionsKt.listOf(this.e.c), (Iterable) CollectionsKt.listOf((Z8) this.g.getValue()));
    }
}

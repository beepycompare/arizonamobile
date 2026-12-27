package io.appmetrica.analytics.impl;

import java.util.List;
import kotlin.collections.CollectionsKt;
public final class C0184d5 {
    public final N5 f945a;
    public final C0243fd b;
    public final C0243fd c;

    public C0184d5(C0160c7 c0160c7, C0273gh c0273gh) {
        Ue ue = new Ue(c0160c7);
        this.f945a = new N5(c0160c7);
        this.b = new C0243fd(ue, new C0158c5(c0273gh));
        this.c = new C0243fd(ue, C0132b5.f908a);
    }

    public final List<Z8> a() {
        return CollectionsKt.listOf((Object[]) new Z8[]{this.f945a, this.b});
    }

    public final List<Z8> b() {
        return CollectionsKt.listOf(this.c);
    }
}

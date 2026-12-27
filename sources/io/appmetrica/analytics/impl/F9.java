package io.appmetrica.analytics.impl;

import java.util.LinkedList;
public final class F9 extends AbstractC0272gg {
    public final Gh f546a;
    public final Ih b;
    public final C0635uh c;

    public F9(C0442n5 c0442n5) {
        this.f546a = new Gh(c0442n5);
        this.b = new Ih(c0442n5);
        this.c = new C0635uh(c0442n5);
    }

    @Override
    public final AbstractC0524q9 a(int i) {
        LinkedList linkedList = new LinkedList();
        int ordinal = Db.a(i).ordinal();
        if (ordinal == 1) {
            linkedList.add(this.f546a);
        } else if (ordinal == 3) {
            linkedList.add(this.c);
        } else if (ordinal == 27) {
            linkedList.add(this.b);
            linkedList.add(this.f546a);
        }
        return new C0498p9(linkedList);
    }
}

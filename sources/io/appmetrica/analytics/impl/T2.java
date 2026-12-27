package io.appmetrica.analytics.impl;
public final class T2 implements Vo {
    @Override
    public final To a(Object obj) {
        Io[] ioArr = ((Lo) obj).f660a;
        if (ioArr != null && ioArr.length != 0) {
            return new To(this, true, "");
        }
        return new To(this, false, "attributes list is empty");
    }
}

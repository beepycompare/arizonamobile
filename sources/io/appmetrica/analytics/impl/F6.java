package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Function;
public final class F6 implements Function {
    @Override
    public final Zn apply(Thread thread) {
        String name = thread.getName();
        int priority = thread.getPriority();
        long id = thread.getId();
        ThreadGroup threadGroup = thread.getThreadGroup();
        return new Zn(name, priority, id, threadGroup != null ? threadGroup.getName() : "", null, null);
    }
}

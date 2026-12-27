package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
public final class C0451ne extends FunctionReferenceImpl implements Function1 {
    public C0451ne(Object obj) {
        super(1, obj, C0477oe.class, "markCrashCompletedAndDeleteCompletedCrashes", "markCrashCompletedAndDeleteCompletedCrashes(Ljava/lang/String;)V", 0);
    }

    @Override
    public final Object invoke(Object obj) {
        C0477oe c0477oe = (C0477oe) this.receiver;
        c0477oe.f1135a.markCrashCompleted((String) obj);
        c0477oe.f1135a.deleteCompletedCrashes();
        return Unit.INSTANCE;
    }
}

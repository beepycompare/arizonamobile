package io.appmetrica.analytics.impl;

import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class C0258g2 {
    public final List f994a;
    public final K2 b;
    public final List c;

    public C0258g2(List list, K2 k2, List list2) {
        this.f994a = list;
        this.b = k2;
        this.c = list2;
    }

    public final String toString() {
        return "AppPermissionsState{mPermissionStateList=" + this.f994a + ", mBackgroundRestrictionsState=" + this.b + ", mAvailableProviders=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}

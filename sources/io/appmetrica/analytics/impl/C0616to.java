package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class C0616to {
    public final C0357jo f1225a;
    public final X b;
    public final List c;
    public final String d;
    public final String e;
    public final Map f;
    public final String g;
    public final Boolean h;

    public C0616to(C0357jo c0357jo, X x, ArrayList arrayList, String str, String str2, Map map, String str3, Boolean bool) {
        this.f1225a = c0357jo;
        this.b = x;
        this.c = arrayList;
        this.d = str;
        this.e = str2;
        this.f = map;
        this.g = str3;
        this.h = bool;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        C0357jo c0357jo = this.f1225a;
        if (c0357jo != null) {
            for (C0252fm c0252fm : c0357jo.c) {
                sb.append("at " + c0252fm.f989a + "." + c0252fm.e + "(" + c0252fm.b + StringUtils.PROCESS_POSTFIX_DELIMITER + c0252fm.c + StringUtils.PROCESS_POSTFIX_DELIMITER + c0252fm.d + ")\n");
            }
        }
        return "UnhandledException{exception=" + this.f1225a + "\n" + sb.toString() + AbstractJsonLexerKt.END_OBJ;
    }
}

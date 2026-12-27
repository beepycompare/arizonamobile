package io.appmetrica.analytics.impl;

import android.util.SparseArray;
import coil3.util.UtilsKt;
public final class C0295hd {
    public static final SparseArray c;
    public final String f1020a;
    public final String b;

    static {
        SparseArray sparseArray = new SparseArray();
        c = sparseArray;
        Db db = Db.EVENT_TYPE_UNDEFINED;
        sparseArray.put(5891, new C0295hd("jvm", "binder"));
        Db db2 = Db.EVENT_TYPE_UNDEFINED;
        sparseArray.put(5890, new C0295hd("jvm", UtilsKt.SCHEME_FILE));
        Db db3 = Db.EVENT_TYPE_UNDEFINED;
        sparseArray.put(5889, new C0295hd("jvm", UtilsKt.SCHEME_FILE));
        Db db4 = Db.EVENT_TYPE_UNDEFINED;
        sparseArray.put(5897, new C0295hd("jni_native", UtilsKt.SCHEME_FILE));
        Db db5 = Db.EVENT_TYPE_UNDEFINED;
        sparseArray.put(5898, new C0295hd("jni_native", UtilsKt.SCHEME_FILE));
    }

    public C0295hd(String str, String str2) {
        this.f1020a = str;
        this.b = str2;
    }
}

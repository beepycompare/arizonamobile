package io.appmetrica.analytics.impl;

import android.os.FileObserver;
import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.io.File;
public final class FileObserverC0624u6 extends FileObserver {
    public final Consumer f1230a;
    public final File b;
    public final C0680wa c;

    public FileObserverC0624u6(File file, C0676w6 c0676w6, C0680wa c0680wa) {
        super(file.getAbsolutePath(), 8);
        this.f1230a = c0676w6;
        this.b = file;
        this.c = c0680wa;
    }

    @Override
    public final void onEvent(int i, String str) {
        if (i != 8 || TextUtils.isEmpty(str)) {
            return;
        }
        Consumer consumer = this.f1230a;
        C0680wa c0680wa = this.c;
        File file = this.b;
        c0680wa.getClass();
        consumer.consume(new File(file, str));
    }
}

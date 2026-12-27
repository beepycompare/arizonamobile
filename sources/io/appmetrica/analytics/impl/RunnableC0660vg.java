package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.io.File;
public final class RunnableC0660vg implements Runnable {
    public final File f1253a;
    public final Consumer b;

    public RunnableC0660vg(File file, C0676w6 c0676w6) {
        this.f1253a = file;
        this.b = c0676w6;
    }

    @Override
    public final void run() {
        File[] listFiles;
        if (!this.f1253a.exists() || !this.f1253a.isDirectory() || (listFiles = this.f1253a.listFiles()) == null || listFiles.length == 0) {
            return;
        }
        for (File file : listFiles) {
            try {
                this.b.consume(file);
            } catch (Throwable unused) {
            }
        }
    }
}

package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.backport.Function;
import java.io.File;
public final class RunnableC0634ug implements Runnable {
    public final File f1240a;
    public final Function b;
    public final Consumer c;
    public final Consumer d;
    public final C0654va e;
    public final Fl f;

    public RunnableC0634ug(File file, Function function, Consumer consumer, Consumer consumer2, C0654va c0654va, Fl fl) {
        this.f1240a = file;
        this.b = function;
        this.c = consumer;
        this.d = consumer2;
        this.e = c0654va;
        this.f = fl;
    }

    public static final void a(File file) {
    }

    @Override
    public final void run() {
        if (this.f1240a.exists()) {
            R9 b = this.e.b(this.f1240a.getName());
            Consumer consumer = this.c;
            try {
                b.f749a.lock();
                b.b.a();
            } catch (Throwable unused) {
            }
            if (!this.f1240a.exists()) {
                consumer.consume(this.f1240a);
                b.c();
                C0654va c0654va = this.e;
                String name = this.f1240a.getName();
                synchronized (c0654va) {
                    c0654va.b.remove(name);
                }
                return;
            }
            Object apply = this.b.apply(this.f1240a);
            if (apply != null) {
                if (this.f.a(apply)) {
                    this.d.consume(apply);
                } else {
                    consumer = new Consumer() {
                        @Override
                        public final void consume(Object obj) {
                            RunnableC0634ug.a((File) obj);
                        }
                    };
                }
            }
            consumer.consume(this.f1240a);
            b.c();
            this.e.a(this.f1240a.getName());
        }
    }
}

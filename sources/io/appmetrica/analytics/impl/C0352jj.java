package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
public final class C0352jj {
    public final Revenue f1059a;
    public final C0693wn b;
    public final En c;
    public final En d;
    public final PublicLogger e;

    public C0352jj(Revenue revenue, PublicLogger publicLogger) {
        this.e = publicLogger;
        this.f1059a = revenue;
        this.b = new C0693wn(30720, "revenue payload", publicLogger);
        this.c = new En(new C0693wn(184320, "receipt data", publicLogger), "<truncated data was not sent, exceeded the limit of 180kb>");
        this.d = new En(new C0771zn(1000, "receipt signature", publicLogger), "<truncated data was not sent, exceeded the limit of 180kb>");
    }
}

package io.appmetrica.analytics.impl;

import com.arizonagames.feature.minigames.firematch.FireMatchBoardLogic;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
public final class C0192dd {
    public final C0771zn f951a;
    public final C0771zn b;
    public final D4 c;
    public final PublicLogger d;
    public final String e;

    public C0192dd(String str, PublicLogger publicLogger) {
        this(new D4(30), new C0771zn(50, str.concat("map key"), publicLogger), new C0771zn(FireMatchBoardLogic.MAX_GENERATION_ATTEMPTS, str.concat("map value"), publicLogger), str, publicLogger);
    }

    public C0192dd(D4 d4, C0771zn c0771zn, C0771zn c0771zn2, String str, PublicLogger publicLogger) {
        this.c = d4;
        this.f951a = c0771zn;
        this.b = c0771zn2;
        this.e = str;
        this.d = publicLogger;
    }
}

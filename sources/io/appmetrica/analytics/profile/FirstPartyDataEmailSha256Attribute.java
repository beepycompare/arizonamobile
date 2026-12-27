package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.C0320ic;
import io.appmetrica.analytics.impl.C0600t8;
import io.appmetrica.analytics.impl.C0745yn;
import io.appmetrica.analytics.impl.C0771zn;
import io.appmetrica.analytics.impl.D4;
import io.appmetrica.analytics.impl.Dl;
import io.appmetrica.analytics.impl.Ho;
import io.appmetrica.analytics.impl.J4;
import io.appmetrica.analytics.impl.L6;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.ArrayList;
import java.util.Arrays;
public class FirstPartyDataEmailSha256Attribute {
    private final L6 f1419a = new L6("appmetrica_1pd_email_sha256", new C0600t8(), new C0320ic(new D4(100)));
    private final Dl b;

    FirstPartyDataEmailSha256Attribute(Dl dl) {
        this.b = dl;
    }

    public UserProfileUpdate<? extends Ho> withEmailValues(String... strArr) {
        return withEmailValues(Arrays.asList(strArr));
    }

    public UserProfileUpdate<? extends Ho> withEmailValues(Iterable<String> iterable) {
        String str = this.f1419a.c;
        ArrayList a2 = this.b.a(iterable);
        C0771zn c0771zn = new C0771zn(200, "First party data emails attribute", PublicLogger.getAnonymousInstance());
        L6 l6 = this.f1419a;
        return new UserProfileUpdate<>(new C0745yn(str, a2, 10, c0771zn, l6.f649a, new J4(l6.b)));
    }
}

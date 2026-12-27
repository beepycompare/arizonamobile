package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.An;
import io.appmetrica.analytics.impl.C0123am;
import io.appmetrica.analytics.impl.C0574s8;
import io.appmetrica.analytics.impl.C0600t8;
import io.appmetrica.analytics.impl.Cl;
import io.appmetrica.analytics.impl.Ho;
import io.appmetrica.analytics.impl.J4;
import io.appmetrica.analytics.impl.L6;
import io.appmetrica.analytics.impl.Vi;
public class GenderAttribute {
    private final L6 f1419a = new L6("appmetrica_gender", new C0600t8(), new C0123am());

    public enum Gender {
        MALE("M"),
        FEMALE("F"),
        OTHER("O");

        private final String f1420a;

        Gender(String str) {
            this.f1420a = str;
        }

        public String getStringValue() {
            return this.f1420a;
        }
    }

    GenderAttribute() {
    }

    public UserProfileUpdate<? extends Ho> withValue(Gender gender) {
        String str = this.f1419a.c;
        String stringValue = gender.getStringValue();
        C0574s8 c0574s8 = new C0574s8();
        L6 l6 = this.f1419a;
        return new UserProfileUpdate<>(new An(str, stringValue, c0574s8, l6.f646a, new J4(l6.b)));
    }

    public UserProfileUpdate<? extends Ho> withValueIfUndefined(Gender gender) {
        String str = this.f1419a.c;
        String stringValue = gender.getStringValue();
        C0574s8 c0574s8 = new C0574s8();
        L6 l6 = this.f1419a;
        return new UserProfileUpdate<>(new An(str, stringValue, c0574s8, l6.f646a, new Cl(l6.b)));
    }

    public UserProfileUpdate<? extends Ho> withValueReset() {
        L6 l6 = this.f1419a;
        return new UserProfileUpdate<>(new Vi(0, l6.c, l6.f646a, l6.b));
    }
}

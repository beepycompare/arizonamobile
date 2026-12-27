package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.C0123am;
import io.appmetrica.analytics.impl.C0600t8;
public class NotificationsEnabledAttribute extends BooleanAttribute {
    NotificationsEnabledAttribute() {
        super("appmetrica_notifications_enabled", new C0600t8(), new C0123am());
    }
}

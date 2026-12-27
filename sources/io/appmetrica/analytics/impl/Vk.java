package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleCounterReport;
public final class Vk {
    public static C0236f6 a(ServiceModuleCounterReport serviceModuleCounterReport) {
        String value;
        C0236f6 c0236f6 = new C0236f6("", "", 0);
        c0236f6.d = serviceModuleCounterReport.getType();
        String name = serviceModuleCounterReport.getName();
        if (name != null) {
            c0236f6.f982a = name;
        }
        if (serviceModuleCounterReport.getValueBytes() == null && (value = serviceModuleCounterReport.getValue()) != null) {
            c0236f6.b = value;
        }
        byte[] valueBytes = serviceModuleCounterReport.getValueBytes();
        if (valueBytes != null) {
            c0236f6.setValueBytes(valueBytes);
        }
        return c0236f6;
    }
}

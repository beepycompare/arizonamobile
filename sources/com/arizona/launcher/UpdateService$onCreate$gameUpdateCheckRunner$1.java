package com.arizona.launcher;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class UpdateService$onCreate$gameUpdateCheckRunner$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    UpdateService$onCreate$gameUpdateCheckRunner$1(Object obj) {
        super(0, obj, UpdateService.class, "isDeviceOnline", "isDeviceOnline()Z", 0);
    }

    @Override
    public final Boolean invoke() {
        boolean isDeviceOnline;
        isDeviceOnline = ((UpdateService) this.receiver).isDeviceOnline();
        return Boolean.valueOf(isDeviceOnline);
    }
}

package com.arizona.launcher;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class UpdateService$archiveMirrorExecutionCoordinator$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    UpdateService$archiveMirrorExecutionCoordinator$2(Object obj) {
        super(0, obj, UpdateService.class, "isDeviceNetworkValidated", "isDeviceNetworkValidated()Z", 0);
    }

    @Override
    public final Boolean invoke() {
        boolean isDeviceNetworkValidated;
        isDeviceNetworkValidated = ((UpdateService) this.receiver).isDeviceNetworkValidated();
        return Boolean.valueOf(isDeviceNetworkValidated);
    }
}

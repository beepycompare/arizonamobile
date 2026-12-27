package com.arizona.launcher;

import com.arizona.launcher.util.FileServers;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class UpdateService$archiveMirrorExecutionCoordinator$5 extends FunctionReferenceImpl implements Function0<String> {
    UpdateService$archiveMirrorExecutionCoordinator$5(Object obj) {
        super(0, obj, FileServers.class, "getCurrentGameServer", "getCurrentGameServer()Ljava/lang/String;", 0);
    }

    @Override
    public final String invoke() {
        return ((FileServers) this.receiver).getCurrentGameServer();
    }
}

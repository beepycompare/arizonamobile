package com.arizona.launcher.util;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class FileServers$launcherPool$1 extends FunctionReferenceImpl implements Function0<String[]> {
    FileServers$launcherPool$1(Object obj) {
        super(0, obj, FileServers.class, "buildLauncherServers", "buildLauncherServers()[Ljava/lang/String;", 0);
    }

    @Override
    public final String[] invoke() {
        String[] buildLauncherServers;
        buildLauncherServers = ((FileServers) this.receiver).buildLauncherServers();
        return buildLauncherServers;
    }
}

package com.arizona.launcher.util;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class FileServers$gamePool$1 extends FunctionReferenceImpl implements Function0<String[]> {
    FileServers$gamePool$1(Object obj) {
        super(0, obj, FileServers.class, "buildGameServers", "buildGameServers()[Ljava/lang/String;", 0);
    }

    @Override
    public final String[] invoke() {
        String[] buildGameServers;
        buildGameServers = ((FileServers) this.receiver).buildGameServers();
        return buildGameServers;
    }
}

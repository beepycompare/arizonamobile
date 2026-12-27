package com.arizona.launcher.util;

import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class FileServers$createPool$2 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    FileServers$createPool$2(Object obj) {
        super(1, obj, FirebaseConfigHelper.class, "isServiceAvailable", "isServiceAvailable(Ljava/lang/String;)Z", 0);
    }

    @Override
    public final Boolean invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((FirebaseConfigHelper) this.receiver).isServiceAvailable(p0));
    }
}

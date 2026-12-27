package com.arizona.launcher;

import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class UpdateService$onCreate$3 extends FunctionReferenceImpl implements Function0<Long> {
    UpdateService$onCreate$3(Object obj) {
        super(0, obj, FirebaseConfigHelper.class, "getLauncherResourceGeneration", "getLauncherResourceGeneration()J", 0);
    }

    @Override
    public final Long invoke() {
        return Long.valueOf(((FirebaseConfigHelper) this.receiver).getLauncherResourceGeneration());
    }
}

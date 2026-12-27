package com.arizona.launcher;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class UpdateService$onCreate$4 extends FunctionReferenceImpl implements Function0<Boolean> {
    UpdateService$onCreate$4(Object obj) {
        super(0, obj, UpdateService.class, "gameActivityExists", "gameActivityExists()Z", 0);
    }

    @Override
    public final Boolean invoke() {
        boolean gameActivityExists;
        gameActivityExists = ((UpdateService) this.receiver).gameActivityExists();
        return Boolean.valueOf(gameActivityExists);
    }
}

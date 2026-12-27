package com.arizona.game;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class ModsOverlayController$listener$1 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    ModsOverlayController$listener$1(Object obj) {
        super(1, obj, ModsOverlayController.class, "render", "render(Lorg/json/JSONObject;)V", 0);
    }

    @Override
    public Unit invoke(JSONObject jSONObject) {
        invoke2(jSONObject);
        return Unit.INSTANCE;
    }

    public final void invoke2(JSONObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ModsOverlayController) this.receiver).render(p0);
    }
}

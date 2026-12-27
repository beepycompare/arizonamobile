package com.miami.game.feature.download.dialog.ui.connection;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
public final class ComposableSingletons$InputFieldKt {
    public static final ComposableSingletons$InputFieldKt INSTANCE = new ComposableSingletons$InputFieldKt();
    private static Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> f55lambda$1682333503 = ComposableLambdaKt.composableLambdaInstance(-1682333503, false, new Function3() {
        @Override
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$InputFieldKt.lambda__1682333503$lambda$0((Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    public final Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> m9857getLambda$1682333503$dialogs() {
        return f55lambda$1682333503;
    }

    static final Unit lambda__1682333503$lambda$0(Function2 innerTextField, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
        ComposerKt.sourceInformation(composer, "CN(innerTextField)56@2159L16:InputField.kt#yp5s1q");
        if ((i & 6) == 0) {
            i |= composer.changedInstance(innerTextField) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1682333503, i, -1, "com.miami.game.feature.download.dialog.ui.connection.ComposableSingletons$InputFieldKt.lambda$-1682333503.<anonymous> (InputField.kt:56)");
            }
            innerTextField.invoke(composer, Integer.valueOf(i & 14));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}

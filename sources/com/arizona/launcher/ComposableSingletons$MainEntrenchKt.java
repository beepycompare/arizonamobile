package com.arizona.launcher;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
public final class ComposableSingletons$MainEntrenchKt {
    public static final ComposableSingletons$MainEntrenchKt INSTANCE = new ComposableSingletons$MainEntrenchKt();
    private static Function2<Composer, Integer, Unit> lambda$1442657406 = ComposableLambdaKt.composableLambdaInstance(1442657406, false, new Function2() {
        @Override
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainEntrenchKt.lambda_1442657406$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1442657406$app() {
        return lambda$1442657406;
    }

    static final Unit lambda_1442657406$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:MainEntrench.kt#5ji0rp");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1442657406, i, -1, "com.arizona.launcher.ComposableSingletons$MainEntrenchKt.lambda$1442657406.<anonymous> (MainEntrench.kt:168)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}

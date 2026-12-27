package com.miami.game.core.app.root;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
public final class ComposableSingletons$MainScaffoldKt {
    public static final ComposableSingletons$MainScaffoldKt INSTANCE = new ComposableSingletons$MainScaffoldKt();
    private static Function2<Composer, Integer, Unit> lambda$1170228028 = ComposableLambdaKt.composableLambdaInstance(1170228028, false, new Function2() {
        @Override
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainScaffoldKt.lambda_1170228028$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> f51lambda$863503316 = ComposableLambdaKt.composableLambdaInstance(-863503316, false, new Function2() {
        @Override
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainScaffoldKt.lambda__863503316$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> f50lambda$1632204659 = ComposableLambdaKt.composableLambdaInstance(-1632204659, false, new Function2() {
        @Override
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainScaffoldKt.lambda__1632204659$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    public final Function2<Composer, Integer, Unit> m9837getLambda$1632204659$app_root() {
        return f50lambda$1632204659;
    }

    public final Function2<Composer, Integer, Unit> m9838getLambda$863503316$app_root() {
        return f51lambda$863503316;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1170228028$app_root() {
        return lambda$1170228028;
    }

    static final Unit lambda_1170228028$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:MainScaffold.kt#v5ppa4");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1170228028, i, -1, "com.miami.game.core.app.root.ComposableSingletons$MainScaffoldKt.lambda$1170228028.<anonymous> (MainScaffold.kt:12)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__863503316$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:MainScaffold.kt#v5ppa4");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-863503316, i, -1, "com.miami.game.core.app.root.ComposableSingletons$MainScaffoldKt.lambda$-863503316.<anonymous> (MainScaffold.kt:13)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1632204659$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:MainScaffold.kt#v5ppa4");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1632204659, i, -1, "com.miami.game.core.app.root.ComposableSingletons$MainScaffoldKt.lambda$-1632204659.<anonymous> (MainScaffold.kt:14)");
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

package com.miami.game.feature.download.dialog.ui.error.compose;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
public final class ComposableSingletons$NoNetworkErrorDialogKt {
    public static final ComposableSingletons$NoNetworkErrorDialogKt INSTANCE = new ComposableSingletons$NoNetworkErrorDialogKt();
    private static Function3<BoxScope, Composer, Integer, Unit> f58lambda$1799389996 = ComposableLambdaKt.composableLambdaInstance(-1799389996, false, new Function3() {
        @Override
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$NoNetworkErrorDialogKt.lambda__1799389996$lambda$0((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    public final Function3<BoxScope, Composer, Integer, Unit> m9861getLambda$1799389996$dialogs() {
        return f58lambda$1799389996;
    }

    static final Unit lambda__1799389996$lambda$0(BoxScope DialogButtonYes, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(DialogButtonYes, "$this$DialogButtonYes");
        ComposerKt.sourceInformation(composer, "C74@2788L10,74@2761L88:NoNetworkErrorDialog.kt#d3gn1w");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1799389996, i, -1, "com.miami.game.feature.download.dialog.ui.error.compose.ComposableSingletons$NoNetworkErrorDialogKt.lambda$-1799389996.<anonymous> (NoNetworkErrorDialog.kt:74)");
            }
            TextKt.m3157TextNvy7gAk("ПОВТОРИТЬ", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}

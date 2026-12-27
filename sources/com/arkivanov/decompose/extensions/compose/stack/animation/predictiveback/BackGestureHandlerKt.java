package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.arkivanov.essenty.backhandler.BackCallback;
import com.arkivanov.essenty.backhandler.BackCallbackKt;
import com.arkivanov.essenty.backhandler.BackEvent;
import com.arkivanov.essenty.backhandler.BackHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a_\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0001¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"BackGestureHandler", "", "backHandler", "Lcom/arkivanov/essenty/backhandler/BackHandler;", "onBackStarted", "Lkotlin/Function1;", "Lcom/arkivanov/essenty/backhandler/BackEvent;", "onBackProgressed", "onBackCancelled", "Lkotlin/Function0;", "onBack", "(Lcom/arkivanov/essenty/backhandler/BackHandler;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "extensions-compose_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BackGestureHandlerKt {
    static final Unit BackGestureHandler$lambda$9(BackHandler backHandler, Function1 function1, Function1 function12, Function0 function0, Function0 function02, int i, int i2, Composer composer, int i3) {
        BackGestureHandler(backHandler, function1, function12, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit BackGestureHandler$lambda$1$lambda$0(BackEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    static final Unit BackGestureHandler$lambda$3$lambda$2(BackEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BackGestureHandler(com.arkivanov.essenty.backhandler.BackHandler r16, kotlin.jvm.functions.Function1<? super com.arkivanov.essenty.backhandler.BackEvent, kotlin.Unit> r17, kotlin.jvm.functions.Function1<? super com.arkivanov.essenty.backhandler.BackEvent, kotlin.Unit> r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, final kotlin.jvm.functions.Function0<kotlin.Unit> r20, androidx.compose.runtime.Composer r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.BackGestureHandlerKt.BackGestureHandler(com.arkivanov.essenty.backhandler.BackHandler, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    static final DisposableEffectResult BackGestureHandler$lambda$8$lambda$7(Function1 function1, Function1 function12, Function0 function0, Function0 function02, final BackHandler backHandler, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final BackCallback BackCallback$default = BackCallbackKt.BackCallback$default(false, 0, function1, function12, function0, function02, 3, null);
        backHandler.register(BackCallback$default);
        return new DisposableEffectResult() {
            @Override
            public void dispose() {
                BackHandler.this.unregister(BackCallback$default);
            }
        };
    }
}

package ru.mrlargha.feature.battlepassWinter2025;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class BattlePassRatingPage$render$1$3 extends FunctionReferenceImpl implements Function2<View, CharSequence, Unit> {
    BattlePassRatingPage$render$1$3(Object obj) {
        super(2, obj, BattlePassRatingPage.class, "showHint", "showHint(Landroid/view/View;Ljava/lang/CharSequence;)V", 0);
    }

    @Override
    public Unit invoke(View view, CharSequence charSequence) {
        invoke2(view, charSequence);
        return Unit.INSTANCE;
    }

    public final void invoke2(View p0, CharSequence p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((BattlePassRatingPage) this.receiver).showHint(p0, p1);
    }
}

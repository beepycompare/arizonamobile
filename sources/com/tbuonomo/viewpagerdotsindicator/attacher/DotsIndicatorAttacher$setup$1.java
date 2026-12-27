package com.tbuonomo.viewpagerdotsindicator.attacher;

import com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Attachable", "Adapter", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
final class DotsIndicatorAttacher$setup$1 extends Lambda implements Function0<Unit> {
    final BaseDotsIndicator $baseDotsIndicator;

    DotsIndicatorAttacher$setup$1(BaseDotsIndicator baseDotsIndicator) {
        super(0);
        this.$baseDotsIndicator = baseDotsIndicator;
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    static final void invoke$lambda$0(BaseDotsIndicator baseDotsIndicator) {
        Intrinsics.checkNotNullParameter(baseDotsIndicator, "$baseDotsIndicator");
        baseDotsIndicator.refreshDots();
    }

    public final void invoke2() {
        final BaseDotsIndicator baseDotsIndicator = this.$baseDotsIndicator;
        baseDotsIndicator.post(new Runnable() {
            @Override
            public final void run() {
                DotsIndicatorAttacher$setup$1.invoke$lambda$0(BaseDotsIndicator.this);
            }
        });
    }
}

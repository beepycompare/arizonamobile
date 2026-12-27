package ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.feature.mobile.presentation.MobilePHoneSendSubIds;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class MobileRentAccessoryMainPage$adapter$1 extends FunctionReferenceImpl implements Function3<MobilePHoneSendSubIds, String, Integer, Unit> {
    MobileRentAccessoryMainPage$adapter$1(Object obj) {
        super(3, obj, MobileRentAccessoryMainPage.class, "sendEvent", "sendEvent(Lru/mrlargha/feature/mobile/presentation/MobilePHoneSendSubIds;Ljava/lang/String;I)V", 0);
    }

    @Override
    public Unit invoke(MobilePHoneSendSubIds mobilePHoneSendSubIds, String str, Integer num) {
        invoke(mobilePHoneSendSubIds, str, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(MobilePHoneSendSubIds p0, String p1, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((MobileRentAccessoryMainPage) this.receiver).sendEvent(p0, p1, i);
    }
}

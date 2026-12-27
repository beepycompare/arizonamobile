package ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import ru.mrlargha.feature.mobile.presentation.page.rent_accessory.models.MobileRentAccessoryCategoryModel;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class MobileRentAccessoryMainPage$adapter$2 extends FunctionReferenceImpl implements Function1<Integer, MobileRentAccessoryCategoryModel> {
    MobileRentAccessoryMainPage$adapter$2(Object obj) {
        super(1, obj, MobileRentAccessoryMainPage.class, "getCategory", "getCategory(I)Lru/mrlargha/feature/mobile/presentation/page/rent_accessory/models/MobileRentAccessoryCategoryModel;", 0);
    }

    @Override
    public MobileRentAccessoryCategoryModel invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final MobileRentAccessoryCategoryModel invoke(int i) {
        MobileRentAccessoryCategoryModel category;
        category = ((MobileRentAccessoryMainPage) this.receiver).getCategory(i);
        return category;
    }
}

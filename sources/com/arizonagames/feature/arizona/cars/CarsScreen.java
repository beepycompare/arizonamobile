package com.arizonagames.feature.arizona.cars;

import android.app.Activity;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.arizona.common.utils.EasyAnimation;
import com.arizonagames.feature.arizona.cars.ActionsListAdapter;
import com.arizonagames.feature.arizona.cars.CarInfoListAdapter;
import com.arizonagames.feature.arizona.cars.ToggleSwitchListAdapter;
import com.arizonagames.feature.arizona.cars.databinding.CarsLayoutBinding;
import com.arizonagames.feature.arizona.cars.databinding.CarsSortOptionBinding;
import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import com.google.gson.JsonParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import ru.mrlargha.arizona.cars.BonusType;
import ru.mrlargha.arizona.cars.CarsApi;
import ru.mrlargha.arizona.cars.QualityType;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.utils.MapperKt;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.commonui.utils.ui.ArizonaRetrofit;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 _2\u00020\u0001:\u0002_`B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u00106\u001a\u000207H\u0002J(\u00108\u001a\u000207*\u0002092\f\b\u0001\u0010:\u001a\u00020\u0005:\u0002\b;2\f\b\u0001\u0010<\u001a\u00020\u0005:\u0002\b=H\u0002J\u0010\u0010>\u001a\u0002072\u0006\u0010?\u001a\u000205H\u0002J\u0010\u0010@\u001a\u0002072\u0006\u0010A\u001a\u00020BH\u0002J\b\u0010C\u001a\u000207H\u0002J\u0014\u0010D\u001a\u000207*\u0002092\u0006\u0010E\u001a\u00020BH\u0002J\u0018\u0010F\u001a\u0002072\u0006\u0010G\u001a\u0002012\u0006\u0010H\u001a\u00020\u0005H\u0016J\u0010\u0010I\u001a\u0002072\u0006\u0010G\u001a\u00020JH\u0002J\u0010\u0010K\u001a\u0002072\u0006\u0010L\u001a\u00020MH\u0002J\u0010\u0010N\u001a\u0002072\u0006\u0010O\u001a\u00020\u0005H\u0002J\b\u0010P\u001a\u000207H\u0002J\u0016\u0010Q\u001a\u0002072\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u001a0,H\u0002J\u0018\u0010S\u001a\u0002072\u0006\u0010T\u001a\u00020\u00052\u0006\u0010U\u001a\u00020\u0005H\u0002J\u0016\u0010V\u001a\u0002072\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u001c0,H\u0002J\u0016\u0010X\u001a\u0002072\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u001e0,H\u0002J\u0016\u0010Y\u001a\u0002072\f\u0010W\u001a\b\u0012\u0004\u0012\u00020 0,H\u0002J\u0016\u0010Z\u001a\u0002072\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\"0,H\u0002J\u0016\u0010[\u001a\u0002072\f\u0010W\u001a\b\u0012\u0004\u0012\u00020$0,H\u0002J\u0010\u0010\\\u001a\u0002072\u0006\u0010]\u001a\u00020^H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010%\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020/0,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00100\u001a\b\u0012\u0004\u0012\u0002010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006a"}, d2 = {"Lcom/arizonagames/feature/arizona/cars/CarsScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "layout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "binding", "Lcom/arizonagames/feature/arizona/cars/databinding/CarsLayoutBinding;", "carInfoListAdapter", "Lcom/arizonagames/feature/arizona/cars/CarInfoListAdapter;", "toggleSwitchListAdapter", "Lcom/arizonagames/feature/arizona/cars/ToggleSwitchListAdapter;", "actionsListAdapter", "Lcom/arizonagames/feature/arizona/cars/ActionsListAdapter;", "circleProgressbarListAdapter", "Lcom/arizonagames/feature/arizona/cars/CircleProgressbarListAdapter;", "carInfoSecondScreenListAdapter", "Lcom/arizonagames/feature/arizona/cars/CarInfoSecondScreenListAdapter;", "textListAdapter", "Lcom/arizonagames/feature/arizona/cars/TextListAdapter;", "carsItemList", "", "Lcom/arizonagames/feature/arizona/cars/CarInfoListItem;", "toggleSwitchItemList", "Lcom/arizonagames/feature/arizona/cars/ToggleSwitchInfo;", "actionButtonItemList", "Lcom/arizonagames/feature/arizona/cars/ActionButtonInfo;", "circleProgressBarItemList", "Lcom/arizonagames/feature/arizona/cars/CircleProgressBarInfo;", "textInfoItemList", "Lcom/arizonagames/feature/arizona/cars/TextInfo;", "carInfoSecondScreen", "Lcom/arizonagames/feature/arizona/cars/CarInfoSecondScreen;", "client", "Lru/mrlargha/commonui/utils/ui/ArizonaRetrofit;", "getClient", "()Lru/mrlargha/commonui/utils/ui/ArizonaRetrofit;", "api", "Lru/mrlargha/arizona/cars/CarsApi;", "qualityTypeList", "", "Lru/mrlargha/arizona/cars/QualityType;", "bonusType", "Lru/mrlargha/arizona/cars/BonusType;", "bonuses", "", "sortStorage", "Lcom/arizonagames/feature/arizona/cars/CarsSortStorage;", "sortType", "Lcom/arizonagames/feature/arizona/cars/CarsSortType;", "setupSort", "", "bind", "Lcom/arizonagames/feature/arizona/cars/databinding/CarsSortOptionBinding;", "iconRes", "Landroidx/annotation/DrawableRes;", "titleRes", "Landroidx/annotation/StringRes;", "applySort", "type", "setSortPopupVisible", "visible", "", "renderSortState", "renderSelected", "selected", "onBackendMessageHandled", "data", "subId", "updateFavorites", "Lcom/arizonagames/feature/arizona/cars/Favorite;", "setCarInfoArizona", FishingGameProtocol.CATCH_TYPE_ITEM, "Lcom/arizonagames/feature/arizona/cars/VehicleItem;", "onQuality", "rarity", "loadData", "setCarInfoList", "carInfoList", "setSlotsInfo", "slotsCount", "partCount", "setToggleSwitchInfo", "infoList", "setActionButtonsInfo", "setCircleProgressBarsInfo", "setTextInfo", "setCarInfoSecondScreen", "setCarRarity", "info", "Lcom/arizonagames/feature/arizona/cars/CarsRarity;", "Companion", "Spawner", "cars"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CarsScreen extends SAMPUIElement {
    private final List<ActionButtonInfo> actionButtonItemList;
    private final ActionsListAdapter actionsListAdapter;
    private final CarsApi api;
    private final CarsLayoutBinding binding;
    private List<BonusType> bonusType;
    private List<String> bonuses;
    private final CarInfoListAdapter carInfoListAdapter;
    private List<CarInfoSecondScreen> carInfoSecondScreen;
    private final CarInfoSecondScreenListAdapter carInfoSecondScreenListAdapter;
    private List<CarInfoListItem> carsItemList;
    private final List<CircleProgressBarInfo> circleProgressBarItemList;
    private final CircleProgressbarListAdapter circleProgressbarListAdapter;
    private final ArizonaRetrofit client;
    private final ConstraintLayout layout;
    private List<QualityType> qualityTypeList;
    private final CarsSortStorage sortStorage;
    private CarsSortType sortType;
    private final List<TextInfo> textInfoItemList;
    private final TextListAdapter textListAdapter;
    private final List<ToggleSwitchInfo> toggleSwitchItemList;
    private final ToggleSwitchListAdapter toggleSwitchListAdapter;
    private static final Companion Companion = new Companion(null);
    private static final int SORT_OPTION_COLOR = Color.parseColor("#292929");
    private static final int SORT_SELECTED_TEXT_COLOR = Color.parseColor("#131516");
    private static final int SORT_ACTIVE_START_COLOR = Color.parseColor("#364B84");
    private static final int SORT_ACTIVE_END_COLOR = Color.parseColor("#CC3048");

    public CarsScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        View inflate = targetActivity.getLayoutInflater().inflate(R.layout.cars_layout, (ViewGroup) null);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
        this.layout = constraintLayout;
        CarsLayoutBinding bind = CarsLayoutBinding.bind(constraintLayout);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        CarInfoListAdapter carInfoListAdapter = new CarInfoListAdapter(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return CarsScreen.carInfoListAdapter$lambda$0(CarsScreen.this, ((Integer) obj).intValue());
            }
        });
        this.carInfoListAdapter = carInfoListAdapter;
        ToggleSwitchListAdapter toggleSwitchListAdapter = new ToggleSwitchListAdapter(targetActivity);
        this.toggleSwitchListAdapter = toggleSwitchListAdapter;
        ActionsListAdapter actionsListAdapter = new ActionsListAdapter(targetActivity);
        this.actionsListAdapter = actionsListAdapter;
        CircleProgressbarListAdapter circleProgressbarListAdapter = new CircleProgressbarListAdapter(targetActivity);
        this.circleProgressbarListAdapter = circleProgressbarListAdapter;
        CarInfoSecondScreenListAdapter carInfoSecondScreenListAdapter = new CarInfoSecondScreenListAdapter(targetActivity, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return CarsScreen.carInfoSecondScreenListAdapter$lambda$0(CarsScreen.this, ((Integer) obj).intValue());
            }
        });
        this.carInfoSecondScreenListAdapter = carInfoSecondScreenListAdapter;
        TextListAdapter textListAdapter = new TextListAdapter(targetActivity);
        this.textListAdapter = textListAdapter;
        this.carsItemList = new ArrayList();
        this.toggleSwitchItemList = new ArrayList();
        this.actionButtonItemList = new ArrayList();
        this.circleProgressBarItemList = new ArrayList();
        this.textInfoItemList = new ArrayList();
        this.carInfoSecondScreen = new ArrayList();
        ArizonaRetrofit arizonaRetrofit = new ArizonaRetrofit(targetActivity, i);
        this.client = arizonaRetrofit;
        this.api = (CarsApi) ArizonaRetrofit.create$default(arizonaRetrofit, CarsApi.class, false, null, null, 14, null);
        this.qualityTypeList = CollectionsKt.emptyList();
        this.bonusType = CollectionsKt.emptyList();
        this.bonuses = CollectionsKt.emptyList();
        CarsSortStorage carsSortStorage = new CarsSortStorage(targetActivity);
        this.sortStorage = carsSortStorage;
        this.sortType = carsSortStorage.load();
        SAMPUIElement.addViewToConstraintLayout$default(this, constraintLayout, -1, -1, false, 8, null);
        loadData();
        bind.mainPageCarsRc.setAdapter(carInfoListAdapter);
        carInfoListAdapter.setOnCarInfoClickListener(new CarInfoListAdapter.OnCarInfoClickListener() {
            @Override
            public void onCarInfoClickListener(int i2) {
                List list;
                list = CarsScreen.this.carsItemList;
                list.clear();
                SAMPUIElement.notifyClick$default(CarsScreen.this, i2, 0, null, 4, null);
            }
        });
        carInfoListAdapter.setOnSpawnClickListener(new CarInfoListAdapter.OnSpawnClickListener() {
            @Override
            public void onSpawnClickListener(int i2) {
                List list;
                list = CarsScreen.this.carsItemList;
                list.clear();
                SAMPUIElement.notifyClick$default(CarsScreen.this, i2, 5, null, 4, null);
            }
        });
        bind.secondPageCarSwitchRc.setAdapter(toggleSwitchListAdapter);
        toggleSwitchListAdapter.setOnSwitchClickListener(new ToggleSwitchListAdapter.OnSwitchClickListener() {
            @Override
            public void onSwitchClickListener(int i2) {
                SAMPUIElement.notifyClick$default(CarsScreen.this, i2, 1, null, 4, null);
            }
        });
        bind.secondPageCarActionsRc.setAdapter(actionsListAdapter);
        actionsListAdapter.setOnActionClickListener(new ActionsListAdapter.OnActionClickListener() {
            @Override
            public void onActionClickListener(int i2) {
                SAMPUIElement.notifyClick$default(CarsScreen.this, i2, 2, null, 4, null);
            }
        });
        bind.secondPageCarCircleInfoRc.setAdapter(circleProgressbarListAdapter);
        bind.secondPageCarParamsRc.setAdapter(carInfoSecondScreenListAdapter);
        bind.secondPageCarTextInfoRc.setAdapter(textListAdapter);
        EasyAnimation easyAnimation = EasyAnimation.INSTANCE;
        ImageView secondPageBackButton = bind.secondPageBackButton;
        Intrinsics.checkNotNullExpressionValue(secondPageBackButton, "secondPageBackButton");
        EasyAnimation.animateClick$default(easyAnimation, secondPageBackButton, 0L, null, new Function0() {
            @Override
            public final Object invoke() {
                return CarsScreen.lambda$0$0(CarsScreen.this);
            }
        }, 3, null);
        EasyAnimation easyAnimation2 = EasyAnimation.INSTANCE;
        ImageView secondPageExitButton = bind.secondPageExitButton;
        Intrinsics.checkNotNullExpressionValue(secondPageExitButton, "secondPageExitButton");
        EasyAnimation.animateClick$default(easyAnimation2, secondPageExitButton, 0L, null, new Function0() {
            @Override
            public final Object invoke() {
                return CarsScreen.lambda$0$1(CarsScreen.this);
            }
        }, 3, null);
        EasyAnimation easyAnimation3 = EasyAnimation.INSTANCE;
        ImageView mainPageExitButton = bind.mainPageExitButton;
        Intrinsics.checkNotNullExpressionValue(mainPageExitButton, "mainPageExitButton");
        EasyAnimation.animateClick$default(easyAnimation3, mainPageExitButton, 0L, null, new Function0() {
            @Override
            public final Object invoke() {
                return CarsScreen.lambda$0$2(CarsScreen.this);
            }
        }, 3, null);
        if (!UtilsKt.isArizonaType()) {
            bind.ratingBnt.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    SAMPUIElement.notifyClick$default(CarsScreen.this, 0, 6, null, 4, null);
                }
            });
            bind.ratingBnt1.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    SAMPUIElement.notifyClick$default(CarsScreen.this, 0, 6, null, 4, null);
                }
            });
        } else {
            bind.ratingBnt.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    SAMPUIElement.notifyClick$default(CarsScreen.this, 0, 8, null, 4, null);
                }
            });
            bind.ratingBnt1.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    SAMPUIElement.notifyClick$default(CarsScreen.this, 0, 8, null, 4, null);
                }
            });
        }
        bind.overlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                CarsScreen._init_$lambda$1(CarsScreen.this, view);
            }
        });
        bind.editBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SAMPUIElement.notifyClick$default(CarsScreen.this, 0, 9, null, 4, null);
            }
        });
        setupSort();
    }

    static final Unit carInfoListAdapter$lambda$0(CarsScreen carsScreen, int i) {
        SAMPUIElement.notifyClick$default(carsScreen, i, 7, null, 4, null);
        return Unit.INSTANCE;
    }

    static final Unit carInfoSecondScreenListAdapter$lambda$0(CarsScreen carsScreen, int i) {
        carsScreen.onQuality(i);
        return Unit.INSTANCE;
    }

    public final ArizonaRetrofit getClient() {
        return this.client;
    }

    static final Unit lambda$0$0(CarsScreen carsScreen) {
        SAMPUIElement.notifyClick$default(carsScreen, 0, 3, null, 4, null);
        return Unit.INSTANCE;
    }

    static final Unit lambda$0$1(CarsScreen carsScreen) {
        SAMPUIElement.notifyClick$default(carsScreen, 0, 4, null, 4, null);
        return Unit.INSTANCE;
    }

    static final Unit lambda$0$2(CarsScreen carsScreen) {
        SAMPUIElement.notifyClick$default(carsScreen, 0, 4, null, 4, null);
        return Unit.INSTANCE;
    }

    static final void _init_$lambda$1(CarsScreen carsScreen, View view) {
        carsScreen.binding.overlay.setVisibility(8);
        carsScreen.binding.cardInfo.setVisibility(8);
    }

    private final void setupSort() {
        this.carInfoListAdapter.setSortType(this.sortType);
        CarsLayoutBinding carsLayoutBinding = this.binding;
        CarsSortOptionBinding sortOptionName = carsLayoutBinding.sortOptionName;
        Intrinsics.checkNotNullExpressionValue(sortOptionName, "sortOptionName");
        bind(sortOptionName, R.drawable.cars_sort_name_ic, R.string.cars_sort_by_name);
        CarsSortOptionBinding sortOptionDate = carsLayoutBinding.sortOptionDate;
        Intrinsics.checkNotNullExpressionValue(sortOptionDate, "sortOptionDate");
        bind(sortOptionDate, R.drawable.cars_sort_date_ic, R.string.cars_sort_by_date);
        CarsSortOptionBinding sortOptionQuality = carsLayoutBinding.sortOptionQuality;
        Intrinsics.checkNotNullExpressionValue(sortOptionQuality, "sortOptionQuality");
        bind(sortOptionQuality, R.drawable.cars_sort_quality_ic, R.string.cars_sort_by_quality);
        CarsSortOptionBinding sortOptionReset = carsLayoutBinding.sortOptionReset;
        Intrinsics.checkNotNullExpressionValue(sortOptionReset, "sortOptionReset");
        bind(sortOptionReset, R.drawable.cars_sort_reset_ic, R.string.cars_sort_reset);
        EasyAnimation easyAnimation = EasyAnimation.INSTANCE;
        CustomCardView sortBnt = carsLayoutBinding.sortBnt;
        Intrinsics.checkNotNullExpressionValue(sortBnt, "sortBnt");
        EasyAnimation.animateClick$default(easyAnimation, sortBnt, 0L, null, new Function0() {
            @Override
            public final Object invoke() {
                Unit unit;
                unit = CarsScreen.setupSort$lambda$0$0(CarsScreen.this);
                return unit;
            }
        }, 3, null);
        carsLayoutBinding.sortOverlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                CarsScreen.this.setSortPopupVisible(false);
            }
        });
        carsLayoutBinding.sortOptionName.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                CarsScreen.setupSort$lambda$0$2(CarsScreen.this, view);
            }
        });
        carsLayoutBinding.sortOptionDate.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                CarsScreen.setupSort$lambda$0$3(CarsScreen.this, view);
            }
        });
        carsLayoutBinding.sortOptionQuality.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                CarsScreen.setupSort$lambda$0$4(CarsScreen.this, view);
            }
        });
        carsLayoutBinding.sortOptionReset.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                CarsScreen.setupSort$lambda$0$5(CarsScreen.this, view);
            }
        });
        renderSortState();
    }

    public static final Unit setupSort$lambda$0$0(CarsScreen carsScreen) {
        carsScreen.setSortPopupVisible(true);
        return Unit.INSTANCE;
    }

    public static final void setupSort$lambda$0$2(CarsScreen carsScreen, View view) {
        carsScreen.applySort(CarsSortType.NAME);
    }

    public static final void setupSort$lambda$0$3(CarsScreen carsScreen, View view) {
        carsScreen.applySort(CarsSortType.RECEIVED_DATE);
    }

    public static final void setupSort$lambda$0$4(CarsScreen carsScreen, View view) {
        carsScreen.applySort(CarsSortType.QUALITY);
    }

    public static final void setupSort$lambda$0$5(CarsScreen carsScreen, View view) {
        carsScreen.applySort(CarsSortType.DEFAULT);
    }

    private final void bind(CarsSortOptionBinding carsSortOptionBinding, int i, int i2) {
        carsSortOptionBinding.sortOptionIcon.setImageResource(i);
        carsSortOptionBinding.sortOptionTitle.setText(i2);
    }

    private final void applySort(CarsSortType carsSortType) {
        this.sortType = carsSortType;
        this.sortStorage.save(carsSortType);
        this.carInfoListAdapter.setSortType(carsSortType);
        this.binding.mainPageCarsRc.scrollToPosition(0);
        renderSortState();
        setSortPopupVisible(false);
    }

    public final void setSortPopupVisible(boolean z) {
        int i = z ? 0 : 8;
        this.binding.sortPopup.setVisibility(i);
        this.binding.sortOverlay.setVisibility(i);
    }

    private final void renderSortState() {
        CarsLayoutBinding carsLayoutBinding = this.binding;
        CarsSortOptionBinding sortOptionName = carsLayoutBinding.sortOptionName;
        Intrinsics.checkNotNullExpressionValue(sortOptionName, "sortOptionName");
        renderSelected(sortOptionName, this.sortType == CarsSortType.NAME);
        CarsSortOptionBinding sortOptionDate = carsLayoutBinding.sortOptionDate;
        Intrinsics.checkNotNullExpressionValue(sortOptionDate, "sortOptionDate");
        renderSelected(sortOptionDate, this.sortType == CarsSortType.RECEIVED_DATE);
        CarsSortOptionBinding sortOptionQuality = carsLayoutBinding.sortOptionQuality;
        Intrinsics.checkNotNullExpressionValue(sortOptionQuality, "sortOptionQuality");
        renderSelected(sortOptionQuality, this.sortType == CarsSortType.QUALITY);
        CarsSortOptionBinding sortOptionReset = carsLayoutBinding.sortOptionReset;
        Intrinsics.checkNotNullExpressionValue(sortOptionReset, "sortOptionReset");
        renderSelected(sortOptionReset, false);
        if (this.sortType == CarsSortType.DEFAULT) {
            carsLayoutBinding.sortBnt.setBackground(SORT_OPTION_COLOR);
            carsLayoutBinding.sortBntIcon.setImageResource(R.drawable.cars_sort_ic);
            return;
        }
        CustomCardView sortBnt = carsLayoutBinding.sortBnt;
        Intrinsics.checkNotNullExpressionValue(sortBnt, "sortBnt");
        CustomCardView.setBackground$default(sortBnt, SORT_ACTIVE_START_COLOR, SORT_ACTIVE_END_COLOR, null, null, 12, null);
        carsLayoutBinding.sortBntIcon.setImageResource(R.drawable.cars_sort_active_ic);
    }

    private final void renderSelected(CarsSortOptionBinding carsSortOptionBinding, boolean z) {
        int i = z ? SORT_SELECTED_TEXT_COLOR : -1;
        carsSortOptionBinding.sortOptionCard.setBackground(z ? -1 : SORT_OPTION_COLOR);
        carsSortOptionBinding.sortOptionTitle.setTextColor(i);
        carsSortOptionBinding.sortOptionIcon.setColorFilter(i);
        carsSortOptionBinding.sortOptionCheck.setColorFilter(i);
        carsSortOptionBinding.sortOptionCheck.setVisibility(z ? 0 : 8);
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        switch (i) {
            case 0:
                setCarInfoList(MapperKt.toListModel(data, CarInfoListItem.class));
                return;
            case 1:
                setSlotsInfo(Integer.parseInt(data), 0);
                return;
            case 2:
                setSlotsInfo(Integer.parseInt(data), 1);
                return;
            case 3:
                setToggleSwitchInfo(MapperKt.toListModel(data, ToggleSwitchInfo.class));
                return;
            case 4:
                setActionButtonsInfo(MapperKt.toListModel(data, ActionButtonInfo.class));
                return;
            case 5:
                setCircleProgressBarsInfo(MapperKt.toListModel(data, CircleProgressBarInfo.class));
                return;
            case 6:
                setTextInfo(MapperKt.toListModel(data, TextInfo.class));
                return;
            case 7:
                setCarInfoSecondScreen(MapperKt.toListModel(data, CarInfoSecondScreen.class));
                return;
            case 8:
                this.binding.carName.setText(data);
                return;
            case 9:
                setSortPopupVisible(false);
                CarsLayoutBinding carsLayoutBinding = this.binding;
                carsLayoutBinding.mainPage.setVisibility(8);
                carsLayoutBinding.secondPage.setVisibility(0);
                return;
            case 10:
                if (MapperKt.isJsonValid(data)) {
                    setCarRarity((CarsRarity) MapperKt.getGson().fromJson(data, (Class<Object>) CarsRarity.class));
                    return;
                }
                throw new JsonParseException("Json is not valid");
            case 11:
                if (MapperKt.isJsonValid(data)) {
                    setCarInfoArizona((VehicleItem) MapperKt.getGson().fromJson(data, (Class<Object>) VehicleItem.class));
                    return;
                }
                throw new JsonParseException("Json is not valid");
            case 12:
                if (MapperKt.isJsonValid(data)) {
                    updateFavorites((Favorite) MapperKt.getGson().fromJson(data, (Class<Object>) Favorite.class));
                    return;
                }
                throw new JsonParseException("Json is not valid");
            default:
                return;
        }
    }

    private final void updateFavorites(Favorite favorite) {
        this.carInfoListAdapter.updateFav(favorite);
        this.binding.mainPageCarsRc.smoothScrollToPosition(0);
    }

    private final void setCarInfoArizona(VehicleItem vehicleItem) {
        Object obj;
        setCarRarity(new CarsRarity(vehicleItem.getRarity(), vehicleItem.getRarityLevel()));
        this.binding.carName.setText(vehicleItem.getTitle());
        ArrayList arrayList = new ArrayList();
        List<Bonus> bonuses = vehicleItem.getBonuses();
        if (bonuses == null) {
            bonuses = CollectionsKt.emptyList();
        }
        for (Bonus bonus : bonuses) {
            Iterator<T> it = this.bonusType.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((BonusType) obj).getId() == bonus.getId()) {
                    break;
                }
            }
            BonusType bonusType = (BonusType) obj;
            String str = (bonusType == null || (str = bonusType.getName()) == null) ? "" : "";
            String valueString = bonus.getValueString();
            if (valueString == null || valueString.length() == 0) {
                arrayList.add(str);
            } else {
                arrayList.add(str + " <span>" + bonus.getValueString() + "</span>");
            }
        }
        this.bonuses = CollectionsKt.toList(arrayList);
    }

    private final void onQuality(int i) {
        this.binding.cardInfo.setVisibility(0);
        this.binding.overlay.setVisibility(0);
        CarsLayoutBinding carsLayoutBinding = this.binding;
        if (i == 1) {
            carsLayoutBinding.bonusTitle.setText(getTargetActivity().getString(R.string.cars_disadvantages));
        } else {
            carsLayoutBinding.bonusTitle.setText(getTargetActivity().getString(R.string.cars_bonuses));
        }
        String str = "#9A9A9A";
        if (i != 1) {
            if (i == 2) {
                str = "#00FFFF";
            } else if (i == 3) {
                str = "#FFCC00";
            }
        }
        this.binding.textBonus.setText(ru.mrlargha.commonui.utils.ui.UtilsKt.buildSpannableList(this.bonuses, Color.parseColor("#223144"), true, Integer.valueOf(Color.parseColor(str)), true));
    }

    private final void loadData() {
        BuildersKt__Builders_commonKt.launch$default(this.client.getScope(), null, null, new CarsScreen$loadData$1(this, null), 3, null);
    }

    private final void setCarInfoList(List<CarInfoListItem> list) {
        this.binding.overlay.setVisibility(8);
        this.binding.cardInfo.setVisibility(8);
        CarsLayoutBinding carsLayoutBinding = this.binding;
        carsLayoutBinding.secondPage.setVisibility(8);
        carsLayoutBinding.mainPage.setVisibility(0);
        for (CarInfoListItem carInfoListItem : list) {
            boolean z = false;
            for (CarInfoListItem carInfoListItem2 : this.carsItemList) {
                if (carInfoListItem2.getId() == carInfoListItem.getId()) {
                    carInfoListItem2.setTitle(carInfoListItem.getTitle());
                    carInfoListItem2.setSysName(carInfoListItem.getSysName());
                    carInfoListItem2.setStatus(carInfoListItem.getStatus());
                    carInfoListItem2.setLabels(carInfoListItem.getLabels());
                    carInfoListItem2.setStatusButton(carInfoListItem.getStatusButton());
                    carInfoListItem2.setNameButton(carInfoListItem.getNameButton());
                    Long receivedDate = carInfoListItem.getReceivedDate();
                    if (receivedDate == null) {
                        receivedDate = carInfoListItem2.getReceivedDate();
                    }
                    carInfoListItem2.setReceivedDate(receivedDate);
                    z = true;
                }
            }
            if (!z) {
                this.carsItemList.add(carInfoListItem);
            }
        }
    }

    private final void setSlotsInfo(int i, int i2) {
        CarsLayoutBinding carsLayoutBinding = this.binding;
        String obj = carsLayoutBinding.slotsOccupied.getText().toString();
        List split$default = StringsKt.split$default((CharSequence) obj, new char[]{'/'}, false, 0, 6, (Object) null);
        String str = (String) split$default.get(i2);
        String replace$default = StringsKt.replace$default(str, str, String.valueOf(i), false, 4, (Object) null);
        if (i2 == 0) {
            TextView textView = carsLayoutBinding.slotsOccupied;
            String substring = obj.substring(str.length());
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            textView.setText(replace$default + substring);
            TextView textView2 = carsLayoutBinding.slotsOccupied1;
            String substring2 = obj.substring(str.length());
            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
            textView2.setText(replace$default + substring2);
        } else {
            carsLayoutBinding.slotsOccupied.setText(split$default.get(0) + "/" + replace$default);
            carsLayoutBinding.slotsOccupied1.setText(split$default.get(0) + "/" + replace$default);
        }
        CarInfoListAdapter carInfoListAdapter = this.carInfoListAdapter;
        List<CarInfoListItem> list = this.carsItemList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CarInfoListItem carInfoListItem : list) {
            arrayList.add(CarInfoListItem.copy$default(carInfoListItem, 0, null, null, 0, null, null, null, null, null, null, null, null, 4095, null));
        }
        carInfoListAdapter.addAllItems(arrayList);
        this.binding.mainPageCarsRc.smoothScrollToPosition(0);
    }

    private final void setToggleSwitchInfo(List<ToggleSwitchInfo> list) {
        for (ToggleSwitchInfo toggleSwitchInfo : list) {
            boolean z = false;
            for (ToggleSwitchInfo toggleSwitchInfo2 : this.toggleSwitchItemList) {
                if (toggleSwitchInfo2.getId() == toggleSwitchInfo.getId()) {
                    toggleSwitchInfo2.setTitle(toggleSwitchInfo.getTitle());
                    toggleSwitchInfo2.setValue(toggleSwitchInfo.getValue());
                    z = true;
                }
            }
            if (!z) {
                this.toggleSwitchItemList.add(toggleSwitchInfo);
            }
        }
        ToggleSwitchListAdapter toggleSwitchListAdapter = this.toggleSwitchListAdapter;
        List<ToggleSwitchInfo> list2 = this.toggleSwitchItemList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (ToggleSwitchInfo toggleSwitchInfo3 : list2) {
            arrayList.add(ToggleSwitchInfo.copy$default(toggleSwitchInfo3, 0, null, 0, 7, null));
        }
        toggleSwitchListAdapter.submitList(arrayList);
    }

    private final void setActionButtonsInfo(List<ActionButtonInfo> list) {
        this.actionButtonItemList.clear();
        for (ActionButtonInfo actionButtonInfo : list) {
            boolean z = false;
            for (ActionButtonInfo actionButtonInfo2 : this.actionButtonItemList) {
                if (actionButtonInfo2.getId() == actionButtonInfo.getId()) {
                    actionButtonInfo2.setTitle(actionButtonInfo.getTitle());
                    actionButtonInfo2.setIcon(actionButtonInfo.getIcon());
                    z = true;
                }
            }
            if (!z) {
                this.actionButtonItemList.add(actionButtonInfo);
            }
        }
        ActionsListAdapter actionsListAdapter = this.actionsListAdapter;
        List<ActionButtonInfo> list2 = this.actionButtonItemList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (ActionButtonInfo actionButtonInfo3 : list2) {
            arrayList.add(ActionButtonInfo.copy$default(actionButtonInfo3, 0, null, null, 7, null));
        }
        actionsListAdapter.submitList(arrayList);
    }

    private final void setCircleProgressBarsInfo(List<CircleProgressBarInfo> list) {
        for (CircleProgressBarInfo circleProgressBarInfo : list) {
            boolean z = false;
            for (CircleProgressBarInfo circleProgressBarInfo2 : this.circleProgressBarItemList) {
                if (circleProgressBarInfo2.getId() == circleProgressBarInfo.getId()) {
                    circleProgressBarInfo2.setTitle(circleProgressBarInfo.getTitle());
                    circleProgressBarInfo2.setIcon(circleProgressBarInfo.getIcon());
                    circleProgressBarInfo2.setPostfix(circleProgressBarInfo.getPostfix());
                    circleProgressBarInfo2.setMaxValue(circleProgressBarInfo.getMaxValue());
                    circleProgressBarInfo2.setValue(circleProgressBarInfo.getValue());
                    z = true;
                }
            }
            if (!z) {
                this.circleProgressBarItemList.add(circleProgressBarInfo);
            }
        }
        CircleProgressbarListAdapter circleProgressbarListAdapter = this.circleProgressbarListAdapter;
        List<CircleProgressBarInfo> list2 = this.circleProgressBarItemList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (CircleProgressBarInfo circleProgressBarInfo3 : list2) {
            arrayList.add(CircleProgressBarInfo.copy$default(circleProgressBarInfo3, 0, null, null, 0, 0, null, 63, null));
        }
        circleProgressbarListAdapter.submitList(arrayList);
    }

    private final void setTextInfo(List<TextInfo> list) {
        for (TextInfo textInfo : list) {
            boolean z = false;
            for (TextInfo textInfo2 : this.textInfoItemList) {
                if (textInfo2.getId() == textInfo.getId()) {
                    textInfo2.setTitle(textInfo.getTitle());
                    textInfo2.setValue(textInfo.getValue());
                    z = true;
                }
            }
            if (!z) {
                this.textInfoItemList.add(textInfo);
            }
        }
        TextListAdapter textListAdapter = this.textListAdapter;
        List<TextInfo> list2 = this.textInfoItemList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (TextInfo textInfo3 : list2) {
            arrayList.add(TextInfo.copy$default(textInfo3, 0, null, null, 7, null));
        }
        textListAdapter.submitList(arrayList);
    }

    private final void setCarInfoSecondScreen(List<CarInfoSecondScreen> list) {
        this.carInfoSecondScreen.clear();
        this.carInfoSecondScreen.addAll(list);
        this.carInfoSecondScreenListAdapter.submitList(CollectionsKt.toList(this.carInfoSecondScreen));
    }

    private final void setCarRarity(CarsRarity carsRarity) {
        this.carInfoSecondScreen.add(new CarInfoSecondScreen(null, null, carsRarity, 3, null));
        this.carInfoSecondScreenListAdapter.submitList(CollectionsKt.toList(this.carInfoSecondScreen));
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/arizonagames/feature/arizona/cars/CarsScreen$Companion;", "", "<init>", "()V", "SORT_OPTION_COLOR", "", "getSORT_OPTION_COLOR", "()I", "SORT_SELECTED_TEXT_COLOR", "getSORT_SELECTED_TEXT_COLOR", "SORT_ACTIVE_START_COLOR", "getSORT_ACTIVE_START_COLOR", "SORT_ACTIVE_END_COLOR", "getSORT_ACTIVE_END_COLOR", "cars"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getSORT_OPTION_COLOR() {
            return CarsScreen.SORT_OPTION_COLOR;
        }

        public final int getSORT_SELECTED_TEXT_COLOR() {
            return CarsScreen.SORT_SELECTED_TEXT_COLOR;
        }

        public final int getSORT_ACTIVE_START_COLOR() {
            return CarsScreen.SORT_ACTIVE_START_COLOR;
        }

        public final int getSORT_ACTIVE_END_COLOR() {
            return CarsScreen.SORT_ACTIVE_END_COLOR;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/arizona/cars/CarsScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "cars"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.CARS);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new CarsScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }
}

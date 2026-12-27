package ru.mrlargha.commonui.elements.donate.presentation;

import android.app.Activity;
import android.util.Log;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl;
import ru.mrlargha.commonui.elements.donate.domain.ResultState;
import ru.mrlargha.commonui.elements.donate.domain.models.DonateBadgesModel;
import ru.mrlargha.commonui.elements.donate.domain.models.DonateCategoryModel;
import ru.mrlargha.commonui.elements.donate.domain.models.DonateItemModel;
import ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetCategoriesUseCase;
import ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetItemUseCase;
import ru.mrlargha.commonui.elements.donate.presentation.UiState;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateBoostModelUi;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateCategoryModelUi;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateCategoryModelUiKt;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateItemModelUi;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonatePayPassLevel;
import ru.mrlargha.commonui.elements.donate.utils.DonateUtilsKt;
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u00106\u001a\u0002072\u0006\u00108\u001a\u000205J\b\u00109\u001a\u000207H\u0002J\u001c\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J\u0016\u0010<\u001a\u0002072\u0006\u00108\u001a\u00020!2\u0006\u0010=\u001a\u00020'J\u0016\u0010>\u001a\u0002072\u0006\u0010?\u001a\u00020\u00052\u0006\u0010@\u001a\u00020'J\u001e\u0010A\u001a\u0002072\u0006\u0010?\u001a\u00020\u00052\u0006\u0010B\u001a\u00020'2\u0006\u0010@\u001a\u00020'J$\u0010C\u001a\b\u0012\u0004\u0012\u00020!0\u00152\f\u0010D\u001a\b\u0012\u0004\u0012\u00020!0\u00152\u0006\u0010E\u001a\u00020\u0005H\u0002J$\u0010F\u001a\b\u0012\u0004\u0012\u00020!0\u00152\f\u0010D\u001a\b\u0012\u0004\u0012\u00020!0\u00152\u0006\u0010G\u001a\u00020\u0005H\u0002J$\u0010H\u001a\b\u0012\u0004\u0012\u00020!0\u00152\u0006\u0010?\u001a\u00020\u00052\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0\u0015H\u0002J\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020!0\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0\u0015H\u0002J\u001c\u0010J\u001a\b\u0012\u0004\u0012\u00020!0\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0\u0015H\u0002J\b\u0010K\u001a\u000207H\u0002J\b\u0010L\u001a\u000207H\u0002J\u0006\u0010M\u001a\u000207R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00140\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR \u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00150\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00150\u00140\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR#\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00150 0\u0018¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u00150\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u00150\u00140\u0018¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001aR \u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u00150\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u00150\u00140\u0018¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001aR\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020504X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/DonateStates;", "", "targetActivity", "Landroid/app/Activity;", "backendId", "", "<init>", "(Landroid/app/Activity;I)V", "repository", "Lru/mrlargha/commonui/elements/donate/data/repositories/DonateRepositoryImpl;", "getCategoriesUseCase", "Lru/mrlargha/commonui/elements/donate/domain/usecases/DonateGetCategoriesUseCase;", "handler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getItemsUseCase", "Lru/mrlargha/commonui/elements/donate/domain/usecases/DonateGetItemUseCase;", "_categoriesState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lru/mrlargha/commonui/elements/donate/presentation/UiState;", "", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateCategoryModelUi;", "categoriesState", "Lkotlinx/coroutines/flow/StateFlow;", "getCategoriesState", "()Lkotlinx/coroutines/flow/StateFlow;", "_itemsState", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateItemModelUi;", "itemState", "getItemState", "itemList", "Lru/mrlargha/commonui/elements/donate/domain/ResultState;", "Lru/mrlargha/commonui/elements/donate/domain/models/DonateItemModel;", "getItemList", "itemJob", "Lkotlinx/coroutines/Job;", "updateItemJob", "isWorkingMainItemSet", "", "_boostState", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateBoostModelUi;", "boostState", "getBoostState", "_payPassLevelsState", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonatePayPassLevel;", "payPassLevelsState", "getPayPassLevelsState", "badgesTime", "Lru/mrlargha/commonui/elements/donate/domain/models/DonateBadgesModel;", "currentCategory", "categoryUpdates", "", "Lru/mrlargha/commonui/elements/donate/domain/models/DonateCategoryModel;", "updateCategories", "", CommonUrlParts.MODEL, "setCategories", "applyCategoryUpdates", "categories", "updateItems", "isHasUpdate", "setItemsArizona", "categoriesId", "isActionCategory", "setItemsRodina", "isLimitCategory", "ownItemsFirst", "items", "categoryId", "capRodinaActionItems", "actionCategoryId", "filterItemOrdinary", "filterItemByAction", "filterItemByLimit", "setBoosts", "setPayPassLevels", "clearJobs", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateStates {
    private final MutableStateFlow<UiState<List<DonateBoostModelUi>>> _boostState;
    private final MutableStateFlow<UiState<List<DonateCategoryModelUi>>> _categoriesState;
    private final MutableStateFlow<UiState<List<DonateItemModelUi>>> _itemsState;
    private final MutableStateFlow<UiState<List<DonatePayPassLevel>>> _payPassLevelsState;
    private final DonateBadgesModel badgesTime;
    private final StateFlow<UiState<List<DonateBoostModelUi>>> boostState;
    private final StateFlow<UiState<List<DonateCategoryModelUi>>> categoriesState;
    private final Map<Integer, DonateCategoryModel> categoryUpdates;
    private int currentCategory;
    private final DonateGetCategoriesUseCase getCategoriesUseCase;
    private final DonateGetItemUseCase getItemsUseCase;
    private final CoroutineExceptionHandler handler;
    private boolean isWorkingMainItemSet;
    private Job itemJob;
    private final StateFlow<ResultState<List<DonateItemModel>>> itemList;
    private final StateFlow<UiState<List<DonateItemModelUi>>> itemState;
    private final StateFlow<UiState<List<DonatePayPassLevel>>> payPassLevelsState;
    private final DonateRepositoryImpl repository;
    private final CoroutineScope scope;
    private Job updateItemJob;

    public DonateStates(Activity targetActivity, int i) {
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        DonateRepositoryImpl donateRepositoryImpl = DonateRepositoryImpl.INSTANCE;
        donateRepositoryImpl.setParams(targetActivity, i);
        this.repository = donateRepositoryImpl;
        this.getCategoriesUseCase = new DonateGetCategoriesUseCase(donateRepositoryImpl);
        DonateStates$special$$inlined$CoroutineExceptionHandler$1 donateStates$special$$inlined$CoroutineExceptionHandler$1 = new DonateStates$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, targetActivity);
        this.handler = donateStates$special$$inlined$CoroutineExceptionHandler$1;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(donateStates$special$$inlined$CoroutineExceptionHandler$1));
        this.scope = CoroutineScope;
        DonateGetItemUseCase donateGetItemUseCase = new DonateGetItemUseCase(donateRepositoryImpl, CoroutineScope);
        this.getItemsUseCase = donateGetItemUseCase;
        MutableStateFlow<UiState<List<DonateCategoryModelUi>>> MutableStateFlow = StateFlowKt.MutableStateFlow(UiState.Loading.INSTANCE);
        this._categoriesState = MutableStateFlow;
        this.categoriesState = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<UiState<List<DonateItemModelUi>>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(UiState.Loading.INSTANCE);
        this._itemsState = MutableStateFlow2;
        this.itemState = FlowKt.asStateFlow(MutableStateFlow2);
        this.itemList = donateGetItemUseCase.getItemList();
        MutableStateFlow<UiState<List<DonateBoostModelUi>>> MutableStateFlow3 = StateFlowKt.MutableStateFlow(UiState.Loading.INSTANCE);
        this._boostState = MutableStateFlow3;
        this.boostState = FlowKt.asStateFlow(MutableStateFlow3);
        MutableStateFlow<UiState<List<DonatePayPassLevel>>> MutableStateFlow4 = StateFlowKt.MutableStateFlow(UiState.Loading.INSTANCE);
        this._payPassLevelsState = MutableStateFlow4;
        this.payPassLevelsState = FlowKt.asStateFlow(MutableStateFlow4);
        this.badgesTime = new DonateBadgesModel(CollectionsKt.listOf((Object[]) new String[]{"", ""}), "", "TIME");
        this.categoryUpdates = new LinkedHashMap();
        setCategories();
        setBoosts();
        setPayPassLevels();
    }

    public final StateFlow<UiState<List<DonateCategoryModelUi>>> getCategoriesState() {
        return this.categoriesState;
    }

    public final StateFlow<UiState<List<DonateItemModelUi>>> getItemState() {
        return this.itemState;
    }

    public final StateFlow<ResultState<List<DonateItemModel>>> getItemList() {
        return this.itemList;
    }

    public final StateFlow<UiState<List<DonateBoostModelUi>>> getBoostState() {
        return this.boostState;
    }

    public final StateFlow<UiState<List<DonatePayPassLevel>>> getPayPassLevelsState() {
        return this.payPassLevelsState;
    }

    public final void updateCategories(DonateCategoryModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.categoryUpdates.put(Integer.valueOf(model.getKey()), model);
        UiState<List<DonateCategoryModelUi>> value = this._categoriesState.getValue();
        if (value instanceof UiState.Successful) {
            this._categoriesState.setValue(new UiState.Successful(applyCategoryUpdates((List) ((UiState.Successful) value).getData())));
        }
    }

    private final void setCategories() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new DonateStates$setCategories$1(this, null), 3, null);
    }

    public final List<DonateCategoryModelUi> applyCategoryUpdates(List<DonateCategoryModelUi> list) {
        List<DonateCategoryModelUi> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Object obj : list2) {
            linkedHashMap.put(Integer.valueOf(((DonateCategoryModelUi) obj).getId()), obj);
        }
        Map mutableMap = MapsKt.toMutableMap(linkedHashMap);
        for (DonateCategoryModel donateCategoryModel : this.categoryUpdates.values()) {
            DonateCategoryModelUi ui = DonateCategoryModelUiKt.toUi(donateCategoryModel);
            if (ui.getVisible()) {
                mutableMap.put(Integer.valueOf(ui.getId()), ui);
            } else {
                mutableMap.remove(Integer.valueOf(ui.getId()));
            }
        }
        return CollectionsKt.sortedWith(mutableMap.values(), new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((DonateCategoryModelUi) t).getPosition()), Integer.valueOf(((DonateCategoryModelUi) t2).getPosition()));
            }
        });
    }

    public final void updateItems(DonateItemModel model, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        Log.e(DonateUtilsKt.DONATE_TAG, "collected update");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new DonateStates$updateItems$1(this, model, null), 3, null);
    }

    public final void setItemsArizona(int i, boolean z) {
        Job launch$default;
        this.isWorkingMainItemSet = true;
        this.currentCategory = i;
        Job job = this.itemJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.itemJob = null;
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new DonateStates$setItemsArizona$1(this, z, i, null), 3, null);
        this.itemJob = launch$default;
    }

    public final void setItemsRodina(int i, boolean z, boolean z2) {
        Job launch$default;
        this.isWorkingMainItemSet = true;
        this.currentCategory = i;
        Job job = this.itemJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.itemJob = null;
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new DonateStates$setItemsRodina$1(this, i, z2, z, null), 3, null);
        this.itemJob = launch$default;
    }

    public final List<DonateItemModel> ownItemsFirst(List<DonateItemModel> list, final int i) {
        return CollectionsKt.sortedWith(list, new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Boolean.valueOf(((DonateItemModel) t).getCategory() != i), Boolean.valueOf(((DonateItemModel) t2).getCategory() != i));
            }
        });
    }

    public final List<DonateItemModel> capRodinaActionItems(List<DonateItemModel> list, int i) {
        int i2;
        if (list.size() <= 100) {
            return list;
        }
        List<DonateItemModel> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            i2 = 0;
        } else {
            i2 = 0;
            for (DonateItemModel donateItemModel : list2) {
                if (donateItemModel.getCategory() == i && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int coerceAtLeast = RangesKt.coerceAtLeast(100 - i2, 0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            boolean z = true;
            if (((DonateItemModel) obj).getCategory() != i) {
                if (coerceAtLeast > 0) {
                    coerceAtLeast--;
                } else {
                    z = false;
                }
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<DonateItemModel> filterItemOrdinary(int i, List<DonateItemModel> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((DonateItemModel) obj).getCategory() == i) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((DonateItemModel) obj2).getVisible() == 1) {
                arrayList2.add(obj2);
            }
        }
        List<DonateItemModel> sortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((DonateItemModel) t).getPosition()), Integer.valueOf(((DonateItemModel) t2).getPosition()));
            }
        });
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedWith, 10));
        for (DonateItemModel donateItemModel : sortedWith) {
            if (donateItemModel.getLeftUnixTime() > 0) {
                List<DonateBadgesModel> badges = donateItemModel.getBadges();
                if (badges == null) {
                    badges = CollectionsKt.emptyList();
                }
                donateItemModel = DonateItemModel.copy$default(donateItemModel, 0, 0, null, null, 0, 0, 0, 0, 0, 0, null, null, 0, null, 0, 0, 0, CollectionsKt.plus((Collection<? extends DonateBadgesModel>) badges, DonateBadgesModel.copy$default(this.badgesTime, null, String.valueOf(donateItemModel.getLeftUnixTime()), null, 5, null)), 0, null, 0, 0, 0, null, 0L, 0, 0, 134086655, null);
            }
            arrayList3.add(donateItemModel);
        }
        return arrayList3;
    }

    public final List<DonateItemModel> filterItemByAction(List<DonateItemModel> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            DonateItemModel donateItemModel = (DonateItemModel) obj;
            if (donateItemModel.getDiscount() > 0 || donateItemModel.getCategory() == this.currentCategory) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((DonateItemModel) obj2).getVisible() == 1) {
                arrayList2.add(obj2);
            }
        }
        List<DonateItemModel> sortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((DonateItemModel) t).getPosition()), Integer.valueOf(((DonateItemModel) t2).getPosition()));
            }
        });
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedWith, 10));
        for (DonateItemModel donateItemModel2 : sortedWith) {
            if (donateItemModel2.getLeftUnixTime() > 0) {
                List<DonateBadgesModel> badges = donateItemModel2.getBadges();
                if (badges == null) {
                    badges = CollectionsKt.emptyList();
                }
                donateItemModel2 = DonateItemModel.copy$default(donateItemModel2, 0, 0, null, null, 0, 0, 0, 0, 0, 0, null, null, 0, null, 0, 0, 0, CollectionsKt.plus((Collection<? extends DonateBadgesModel>) badges, DonateBadgesModel.copy$default(this.badgesTime, null, String.valueOf(donateItemModel2.getLeftUnixTime()), null, 5, null)), 0, null, 0, 0, 0, null, 0L, 0, 0, 134086655, null);
            }
            arrayList3.add(donateItemModel2);
        }
        return arrayList3;
    }

    public final List<DonateItemModel> filterItemByLimit(List<DonateItemModel> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            DonateItemModel donateItemModel = (DonateItemModel) obj;
            if (donateItemModel.getLimited() > 0 || donateItemModel.getCategory() == this.currentCategory) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((DonateItemModel) obj2).getVisible() == 1) {
                arrayList2.add(obj2);
            }
        }
        List<DonateItemModel> sortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((DonateItemModel) t).getPosition()), Integer.valueOf(((DonateItemModel) t2).getPosition()));
            }
        });
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedWith, 10));
        for (DonateItemModel donateItemModel2 : sortedWith) {
            if (donateItemModel2.getLeftUnixTime() > 0) {
                List<DonateBadgesModel> badges = donateItemModel2.getBadges();
                if (badges == null) {
                    badges = CollectionsKt.emptyList();
                }
                donateItemModel2 = DonateItemModel.copy$default(donateItemModel2, 0, 0, null, null, 0, 0, 0, 0, 0, 0, null, null, 0, null, 0, 0, 0, CollectionsKt.plus((Collection<? extends DonateBadgesModel>) badges, DonateBadgesModel.copy$default(this.badgesTime, null, String.valueOf(donateItemModel2.getLeftUnixTime()), null, 5, null)), 0, null, 0, 0, 0, null, 0L, 0, 0, 134086655, null);
            }
            arrayList3.add(donateItemModel2);
        }
        return arrayList3;
    }

    private final void setBoosts() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new DonateStates$setBoosts$1(this, null), 3, null);
    }

    private final void setPayPassLevels() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new DonateStates$setPayPassLevels$1(this, null), 3, null);
    }

    public final void clearJobs() {
        Job job = this.itemJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.itemJob = null;
        Job job2 = this.updateItemJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.updateItemJob = null;
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
    }
}

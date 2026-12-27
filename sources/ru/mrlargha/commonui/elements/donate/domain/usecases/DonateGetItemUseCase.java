package ru.mrlargha.commonui.elements.donate.domain.usecases;

import androidx.appcompat.app.AppCompatDelegate;
import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import ru.mrlargha.commonui.elements.donate.domain.ResultState;
import ru.mrlargha.commonui.elements.donate.domain.models.DonateBadgesModel;
import ru.mrlargha.commonui.elements.donate.domain.models.DonateItemModel;
import ru.mrlargha.commonui.elements.donate.domain.repositories.DonateRepository;
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR \u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lru/mrlargha/commonui/elements/donate/domain/usecases/DonateGetItemUseCase;", "", "repository", "Lru/mrlargha/commonui/elements/donate/domain/repositories/DonateRepository;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lru/mrlargha/commonui/elements/donate/domain/repositories/DonateRepository;Lkotlinx/coroutines/CoroutineScope;)V", "getRepository", "()Lru/mrlargha/commonui/elements/donate/domain/repositories/DonateRepository;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "_itemList", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lru/mrlargha/commonui/elements/donate/domain/ResultState;", "", "Lru/mrlargha/commonui/elements/donate/domain/models/DonateItemModel;", "updatedItem", "", "updateMutex", "Lkotlinx/coroutines/sync/Mutex;", "itemList", "Lkotlinx/coroutines/flow/StateFlow;", "getItemList", "()Lkotlinx/coroutines/flow/StateFlow;", "updateItem", "", FishingGameProtocol.CATCH_TYPE_ITEM, "(Lru/mrlargha/commonui/elements/donate/domain/models/DonateItemModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateItemLocked", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateGetItemUseCase {
    private final MutableStateFlow<ResultState<List<DonateItemModel>>> _itemList;
    private final StateFlow<ResultState<List<DonateItemModel>>> itemList;
    private final DonateRepository repository;
    private final CoroutineScope scope;
    private final Mutex updateMutex;
    private final List<DonateItemModel> updatedItem;

    public DonateGetItemUseCase(DonateRepository repository, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.repository = repository;
        this.scope = scope;
        MutableStateFlow<ResultState<List<DonateItemModel>>> MutableStateFlow = StateFlowKt.MutableStateFlow(new ResultState.Success(CollectionsKt.emptyList()));
        this._itemList = MutableStateFlow;
        this.updatedItem = new ArrayList();
        this.updateMutex = MutexKt.Mutex$default(false, 1, null);
        this.itemList = FlowKt.asStateFlow(MutableStateFlow);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(null), 3, null);
    }

    public final DonateRepository getRepository() {
        return this.repository;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final StateFlow<ResultState<List<DonateItemModel>>> getItemList() {
        return this.itemList;
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetItemUseCase$1", f = "DonateGetItemUseCase.kt", i = {1, 1, 2, 2, 3, 3, 3, 3, 3, 3}, l = {35, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 37, 43}, m = "invokeSuspend", n = {"items", "$this$withLock_u24default$iv", "items", "$this$withLock_u24default$iv", "items", "$this$withLock_u24default$iv", "pendingUpdates", "$this$forEach$iv", "element$iv", "updatedModel"}, nl = {36, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, 39, 44}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$3", "L$4", "L$6", "L$7"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instructions count: 293
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetItemUseCase.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateItem(ru.mrlargha.commonui.elements.donate.domain.models.DonateItemModel r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetItemUseCase$updateItem$1
            if (r0 == 0) goto L14
            r0 = r9
            ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetItemUseCase$updateItem$1 r0 = (ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetItemUseCase$updateItem$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetItemUseCase$updateItem$1 r0 = new ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetItemUseCase$updateItem$1
            r0.<init>(r7, r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r7 = r0.L$1
            kotlinx.coroutines.sync.Mutex r7 = (kotlinx.coroutines.sync.Mutex) r7
            java.lang.Object r8 = r0.L$0
            ru.mrlargha.commonui.elements.donate.domain.models.DonateItemModel r8 = (ru.mrlargha.commonui.elements.donate.domain.models.DonateItemModel) r8
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L36
            goto L72
        L36:
            r8 = move-exception
            goto L7e
        L38:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L40:
            java.lang.Object r8 = r0.L$1
            kotlinx.coroutines.sync.Mutex r8 = (kotlinx.coroutines.sync.Mutex) r8
            java.lang.Object r2 = r0.L$0
            ru.mrlargha.commonui.elements.donate.domain.models.DonateItemModel r2 = (ru.mrlargha.commonui.elements.donate.domain.models.DonateItemModel) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L60
        L4c:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.sync.Mutex r9 = r7.updateMutex
            r0.L$0 = r8
            r0.L$1 = r9
            r0.label = r4
            java.lang.Object r2 = r9.lock(r5, r0)
            if (r2 != r1) goto L5e
            goto L70
        L5e:
            r2 = r8
            r8 = r9
        L60:
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)     // Catch: java.lang.Throwable -> L7a
            r0.L$0 = r9     // Catch: java.lang.Throwable -> L7a
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L7a
            r0.label = r3     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r7 = r7.updateItemLocked(r2, r0)     // Catch: java.lang.Throwable -> L7a
            if (r7 != r1) goto L71
        L70:
            return r1
        L71:
            r7 = r8
        L72:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L36
            r7.unlock(r5)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L7a:
            r7 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L7e:
            r7.unlock(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetItemUseCase.updateItem(ru.mrlargha.commonui.elements.donate.domain.models.DonateItemModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object updateItemLocked(DonateItemModel donateItemModel, Continuation<? super Unit> continuation) {
        ResultState<List<DonateItemModel>> value = this._itemList.getValue();
        if (value instanceof ResultState.Success) {
            ResultState.Success success = (ResultState.Success) value;
            if (((List) success.getData()).isEmpty()) {
                this.updatedItem.add(donateItemModel);
                return Unit.INSTANCE;
            }
            Iterable<DonateItemModel> iterable = (Iterable) success.getData();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            for (DonateItemModel donateItemModel2 : iterable) {
                if (donateItemModel2.getKey() == donateItemModel.getKey()) {
                    int position = donateItemModel.getPosition() > -1 ? donateItemModel.getPosition() : donateItemModel2.getPosition();
                    String name = donateItemModel.getName();
                    if (name == null) {
                        name = donateItemModel2.getName();
                    }
                    String str = name;
                    String description = donateItemModel.getDescription();
                    if (description == null) {
                        description = donateItemModel2.getDescription();
                    }
                    String str2 = description;
                    int price = donateItemModel.getPrice() > -1 ? donateItemModel.getPrice() : donateItemModel2.getPrice();
                    int priceCurrency = donateItemModel.getPriceCurrency() > -1 ? donateItemModel.getPriceCurrency() : donateItemModel2.getPriceCurrency();
                    int category = donateItemModel.getCategory() > -1 ? donateItemModel.getCategory() : donateItemModel2.getCategory();
                    int discount = donateItemModel.getDiscount() > -1 ? donateItemModel.getDiscount() : donateItemModel2.getDiscount();
                    int discountPrice = donateItemModel.getDiscountPrice() > -1 ? donateItemModel.getDiscountPrice() : donateItemModel2.getDiscountPrice();
                    int typeTemplate = donateItemModel.getTypeTemplate() > -1 ? donateItemModel.getTypeTemplate() : donateItemModel2.getTypeTemplate();
                    int iconButton = donateItemModel.getIconButton() > -1 ? donateItemModel.getIconButton() : donateItemModel2.getIconButton();
                    int isEnable = donateItemModel.isEnable() > -1 ? donateItemModel.isEnable() : donateItemModel2.isEnable();
                    List<String> colorListButton = donateItemModel.getColorListButton();
                    if (colorListButton == null) {
                        colorListButton = donateItemModel2.getColorListButton();
                    }
                    List<String> list = colorListButton;
                    String titleButton = donateItemModel.getTitleButton();
                    if (titleButton == null) {
                        titleButton = donateItemModel2.getTitleButton();
                    }
                    String str3 = titleButton;
                    int image = donateItemModel.getImage() > -1 ? donateItemModel.getImage() : donateItemModel2.getImage();
                    String imageEffect = donateItemModel.getImageEffect();
                    if (imageEffect == null) {
                        imageEffect = donateItemModel2.getImageEffect();
                    }
                    String str4 = imageEffect;
                    int backgroundId = donateItemModel.getBackgroundId() > -1 ? donateItemModel.getBackgroundId() : donateItemModel2.getBackgroundId();
                    int leftUnixTime = donateItemModel.getLeftUnixTime() > -1 ? donateItemModel.getLeftUnixTime() : donateItemModel2.getLeftUnixTime();
                    List<DonateBadgesModel> badges = donateItemModel.getBadges();
                    if (badges == null) {
                        badges = donateItemModel2.getBadges();
                    }
                    List<DonateBadgesModel> list2 = badges;
                    int animation = donateItemModel.getAnimation() > -1 ? donateItemModel.getAnimation() : donateItemModel2.getAnimation();
                    List<String> textGradientColor = donateItemModel.getTextGradientColor();
                    if (textGradientColor == null) {
                        textGradientColor = donateItemModel2.getTextGradientColor();
                    }
                    List<String> list3 = textGradientColor;
                    long totalEarnings = donateItemModel.getTotalEarnings() > -1 ? donateItemModel.getTotalEarnings() : donateItemModel2.getTotalEarnings();
                    int gifId = donateItemModel.getGifId() > -1 ? donateItemModel.getGifId() : donateItemModel2.getGifId();
                    int blockedType = donateItemModel.getBlockedType() > -1 ? donateItemModel.getBlockedType() : donateItemModel2.getBlockedType();
                    String blockedReason = donateItemModel.getBlockedReason();
                    if (blockedReason == null) {
                        blockedReason = donateItemModel2.getBlockedReason();
                    }
                    donateItemModel2 = DonateItemModel.copy$default(donateItemModel2, 0, position, str, str2, price, priceCurrency, category, typeTemplate, iconButton, isEnable, list, str3, image, str4, discount, backgroundId, discountPrice, list2, blockedType, blockedReason, leftUnixTime, donateItemModel.getVisible() > -1 ? donateItemModel.getVisible() : donateItemModel2.getVisible(), animation, list3, totalEarnings, gifId, donateItemModel.getLimited() > -1 ? donateItemModel.getLimited() : donateItemModel2.getLimited(), 1, null);
                }
                arrayList.add(donateItemModel2);
            }
            return this._itemList.emit(new ResultState.Success(arrayList), continuation);
        }
        return Unit.INSTANCE;
    }
}

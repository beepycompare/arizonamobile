package ru.mrlargha.commonui.elements.donate.data.repositories;

import android.app.Activity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.elements.donate.data.remote.DonateRetrofitClient;
import ru.mrlargha.commonui.elements.donate.domain.models.DonateBoostModel;
import ru.mrlargha.commonui.elements.donate.domain.models.DonateCategoryModel;
import ru.mrlargha.commonui.elements.donate.domain.models.DonateItemModel;
import ru.mrlargha.commonui.elements.donate.domain.repositories.DonateRepository;
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0014H\u0096@¢\u0006\u0002\u0010\u0015J\u001a\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0014H\u0096@¢\u0006\u0002\u0010\u0015J\u001a\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00070\u0014H\u0096@¢\u0006\u0002\u0010\u0015J\u001a\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00070\u0014H\u0096@¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lru/mrlargha/commonui/elements/donate/data/repositories/DonateRepositoryImpl;", "Lru/mrlargha/commonui/elements/donate/domain/repositories/DonateRepository;", "<init>", "()V", "retrofitClient", "Lru/mrlargha/commonui/elements/donate/data/remote/DonateRetrofitClient;", "categoryList", "", "Lru/mrlargha/commonui/elements/donate/domain/models/DonateCategoryModel;", "itemsList", "Lru/mrlargha/commonui/elements/donate/domain/models/DonateItemModel;", "boostList", "Lru/mrlargha/commonui/elements/donate/domain/models/DonateBoostModel;", "setParams", "", "targetActivity", "Landroid/app/Activity;", "backendId", "", "getCategories", "Lru/mrlargha/commonui/elements/donate/domain/ResultState;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getItems", "getBoost", "getPayPassLevels", "Lru/mrlargha/commonui/elements/donate/domain/models/DonatePayPassLevelModel;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateRepositoryImpl implements DonateRepository {
    private static DonateRetrofitClient retrofitClient;
    public static final DonateRepositoryImpl INSTANCE = new DonateRepositoryImpl();
    private static List<DonateCategoryModel> categoryList = CollectionsKt.emptyList();
    private static List<DonateItemModel> itemsList = CollectionsKt.emptyList();
    private static List<DonateBoostModel> boostList = CollectionsKt.emptyList();

    private DonateRepositoryImpl() {
    }

    public final void setParams(Activity targetActivity, int i) {
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        retrofitClient = new DonateRetrofitClient(targetActivity, i);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getCategories(kotlin.coroutines.Continuation<? super ru.mrlargha.commonui.elements.donate.domain.ResultState<? extends java.util.List<ru.mrlargha.commonui.elements.donate.domain.models.DonateCategoryModel>>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getCategories$1
            if (r0 == 0) goto L14
            r0 = r5
            ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getCategories$1 r0 = (ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getCategories$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r4 = r0.label
            int r4 = r4 - r2
            r0.label = r4
            goto L19
        L14:
            ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getCategories$1 r0 = new ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getCategories$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r4 = r0.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L91
            goto L5f
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.throwOnFailure(r4)
            java.util.List<ru.mrlargha.commonui.elements.donate.domain.models.DonateCategoryModel> r4 = ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.categoryList
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L48
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Success r4 = new ru.mrlargha.commonui.elements.donate.domain.ResultState$Success
            java.util.List<ru.mrlargha.commonui.elements.donate.domain.models.DonateCategoryModel> r5 = ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.categoryList
            r4.<init>(r5)
            return r4
        L48:
            ru.mrlargha.commonui.elements.donate.data.remote.DonateRetrofitClient r4 = ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.retrofitClient     // Catch: java.lang.Exception -> L91
            if (r4 != 0) goto L52
            java.lang.String r4 = "retrofitClient"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)     // Catch: java.lang.Exception -> L91
            r4 = r3
        L52:
            ru.mrlargha.commonui.elements.donate.data.remote.apiservices.DonateApiService r4 = r4.getDonateApiService()     // Catch: java.lang.Exception -> L91
            r0.label = r2     // Catch: java.lang.Exception -> L91
            java.lang.Object r4 = ru.mrlargha.commonui.elements.donate.data.remote.apiservices.DonateApiService.getCategories$default(r4, r3, r0, r2, r3)     // Catch: java.lang.Exception -> L91
            if (r4 != r5) goto L5f
            return r5
        L5f:
            retrofit2.Response r4 = (retrofit2.Response) r4     // Catch: java.lang.Exception -> L91
            boolean r5 = r4.isSuccessful()     // Catch: java.lang.Exception -> L91
            if (r5 == 0) goto L7f
            java.lang.Object r4 = r4.body()     // Catch: java.lang.Exception -> L91
            java.util.List r4 = (java.util.List) r4     // Catch: java.lang.Exception -> L91
            if (r4 != 0) goto L73
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Exception -> L91
        L73:
            ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.categoryList = r4     // Catch: java.lang.Exception -> L91
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Success r4 = new ru.mrlargha.commonui.elements.donate.domain.ResultState$Success     // Catch: java.lang.Exception -> L91
            java.util.List<ru.mrlargha.commonui.elements.donate.domain.models.DonateCategoryModel> r5 = ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.categoryList     // Catch: java.lang.Exception -> L91
            r4.<init>(r5)     // Catch: java.lang.Exception -> L91
            ru.mrlargha.commonui.elements.donate.domain.ResultState r4 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r4     // Catch: java.lang.Exception -> L91
            return r4
        L7f:
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Error r5 = new ru.mrlargha.commonui.elements.donate.domain.ResultState$Error     // Catch: java.lang.Exception -> L91
            java.lang.String r4 = r4.message()     // Catch: java.lang.Exception -> L91
            java.lang.String r0 = "message(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)     // Catch: java.lang.Exception -> L91
            r0 = 2
            r5.<init>(r4, r3, r0, r3)     // Catch: java.lang.Exception -> L91
            ru.mrlargha.commonui.elements.donate.domain.ResultState r5 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r5     // Catch: java.lang.Exception -> L91
            return r5
        L91:
            r4 = move-exception
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Error r5 = new ru.mrlargha.commonui.elements.donate.domain.ResultState$Error
            java.lang.String r0 = r4.getMessage()
            if (r0 != 0) goto L9c
            java.lang.String r0 = ""
        L9c:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            r5.<init>(r0, r4)
            ru.mrlargha.commonui.elements.donate.domain.ResultState r5 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.getCategories(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getItems(kotlin.coroutines.Continuation<? super ru.mrlargha.commonui.elements.donate.domain.ResultState<? extends java.util.List<ru.mrlargha.commonui.elements.donate.domain.models.DonateItemModel>>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getItems$1
            if (r0 == 0) goto L14
            r0 = r5
            ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getItems$1 r0 = (ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getItems$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r4 = r0.label
            int r4 = r4 - r2
            r0.label = r4
            goto L19
        L14:
            ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getItems$1 r0 = new ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getItems$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r4 = r0.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L91
            goto L5f
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.throwOnFailure(r4)
            java.util.List<ru.mrlargha.commonui.elements.donate.domain.models.DonateItemModel> r4 = ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.itemsList
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L48
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Success r4 = new ru.mrlargha.commonui.elements.donate.domain.ResultState$Success
            java.util.List<ru.mrlargha.commonui.elements.donate.domain.models.DonateItemModel> r5 = ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.itemsList
            r4.<init>(r5)
            return r4
        L48:
            ru.mrlargha.commonui.elements.donate.data.remote.DonateRetrofitClient r4 = ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.retrofitClient     // Catch: java.lang.Exception -> L91
            if (r4 != 0) goto L52
            java.lang.String r4 = "retrofitClient"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)     // Catch: java.lang.Exception -> L91
            r4 = r3
        L52:
            ru.mrlargha.commonui.elements.donate.data.remote.apiservices.DonateApiService r4 = r4.getDonateApiService()     // Catch: java.lang.Exception -> L91
            r0.label = r2     // Catch: java.lang.Exception -> L91
            java.lang.Object r4 = ru.mrlargha.commonui.elements.donate.data.remote.apiservices.DonateApiService.getItems$default(r4, r3, r0, r2, r3)     // Catch: java.lang.Exception -> L91
            if (r4 != r5) goto L5f
            return r5
        L5f:
            retrofit2.Response r4 = (retrofit2.Response) r4     // Catch: java.lang.Exception -> L91
            boolean r5 = r4.isSuccessful()     // Catch: java.lang.Exception -> L91
            if (r5 == 0) goto L7f
            java.lang.Object r4 = r4.body()     // Catch: java.lang.Exception -> L91
            java.util.List r4 = (java.util.List) r4     // Catch: java.lang.Exception -> L91
            if (r4 != 0) goto L73
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Exception -> L91
        L73:
            ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.itemsList = r4     // Catch: java.lang.Exception -> L91
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Success r4 = new ru.mrlargha.commonui.elements.donate.domain.ResultState$Success     // Catch: java.lang.Exception -> L91
            java.util.List<ru.mrlargha.commonui.elements.donate.domain.models.DonateItemModel> r5 = ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.itemsList     // Catch: java.lang.Exception -> L91
            r4.<init>(r5)     // Catch: java.lang.Exception -> L91
            ru.mrlargha.commonui.elements.donate.domain.ResultState r4 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r4     // Catch: java.lang.Exception -> L91
            return r4
        L7f:
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Error r5 = new ru.mrlargha.commonui.elements.donate.domain.ResultState$Error     // Catch: java.lang.Exception -> L91
            java.lang.String r4 = r4.message()     // Catch: java.lang.Exception -> L91
            java.lang.String r0 = "message(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)     // Catch: java.lang.Exception -> L91
            r0 = 2
            r5.<init>(r4, r3, r0, r3)     // Catch: java.lang.Exception -> L91
            ru.mrlargha.commonui.elements.donate.domain.ResultState r5 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r5     // Catch: java.lang.Exception -> L91
            return r5
        L91:
            r4 = move-exception
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Error r5 = new ru.mrlargha.commonui.elements.donate.domain.ResultState$Error
            java.lang.String r0 = r4.getMessage()
            if (r0 != 0) goto L9c
            java.lang.String r0 = ""
        L9c:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            r5.<init>(r0, r4)
            ru.mrlargha.commonui.elements.donate.domain.ResultState r5 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.getItems(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getBoost(kotlin.coroutines.Continuation<? super ru.mrlargha.commonui.elements.donate.domain.ResultState<? extends java.util.List<ru.mrlargha.commonui.elements.donate.domain.models.DonateBoostModel>>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getBoost$1
            if (r0 == 0) goto L14
            r0 = r5
            ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getBoost$1 r0 = (ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getBoost$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r4 = r0.label
            int r4 = r4 - r2
            r0.label = r4
            goto L19
        L14:
            ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getBoost$1 r0 = new ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getBoost$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r4 = r0.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L91
            goto L5f
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.throwOnFailure(r4)
            java.util.List<ru.mrlargha.commonui.elements.donate.domain.models.DonateBoostModel> r4 = ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.boostList
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L48
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Success r4 = new ru.mrlargha.commonui.elements.donate.domain.ResultState$Success
            java.util.List<ru.mrlargha.commonui.elements.donate.domain.models.DonateBoostModel> r5 = ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.boostList
            r4.<init>(r5)
            return r4
        L48:
            ru.mrlargha.commonui.elements.donate.data.remote.DonateRetrofitClient r4 = ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.retrofitClient     // Catch: java.lang.Exception -> L91
            if (r4 != 0) goto L52
            java.lang.String r4 = "retrofitClient"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)     // Catch: java.lang.Exception -> L91
            r4 = r3
        L52:
            ru.mrlargha.commonui.elements.donate.data.remote.apiservices.DonateApiService r4 = r4.getDonateApiService()     // Catch: java.lang.Exception -> L91
            r0.label = r2     // Catch: java.lang.Exception -> L91
            java.lang.Object r4 = ru.mrlargha.commonui.elements.donate.data.remote.apiservices.DonateApiService.getBoost$default(r4, r3, r0, r2, r3)     // Catch: java.lang.Exception -> L91
            if (r4 != r5) goto L5f
            return r5
        L5f:
            retrofit2.Response r4 = (retrofit2.Response) r4     // Catch: java.lang.Exception -> L91
            boolean r5 = r4.isSuccessful()     // Catch: java.lang.Exception -> L91
            if (r5 == 0) goto L7f
            java.lang.Object r4 = r4.body()     // Catch: java.lang.Exception -> L91
            java.util.List r4 = (java.util.List) r4     // Catch: java.lang.Exception -> L91
            if (r4 != 0) goto L73
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Exception -> L91
        L73:
            ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.boostList = r4     // Catch: java.lang.Exception -> L91
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Success r4 = new ru.mrlargha.commonui.elements.donate.domain.ResultState$Success     // Catch: java.lang.Exception -> L91
            java.util.List<ru.mrlargha.commonui.elements.donate.domain.models.DonateBoostModel> r5 = ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.boostList     // Catch: java.lang.Exception -> L91
            r4.<init>(r5)     // Catch: java.lang.Exception -> L91
            ru.mrlargha.commonui.elements.donate.domain.ResultState r4 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r4     // Catch: java.lang.Exception -> L91
            return r4
        L7f:
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Error r5 = new ru.mrlargha.commonui.elements.donate.domain.ResultState$Error     // Catch: java.lang.Exception -> L91
            java.lang.String r4 = r4.message()     // Catch: java.lang.Exception -> L91
            java.lang.String r0 = "message(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)     // Catch: java.lang.Exception -> L91
            r0 = 2
            r5.<init>(r4, r3, r0, r3)     // Catch: java.lang.Exception -> L91
            ru.mrlargha.commonui.elements.donate.domain.ResultState r5 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r5     // Catch: java.lang.Exception -> L91
            return r5
        L91:
            r4 = move-exception
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Error r5 = new ru.mrlargha.commonui.elements.donate.domain.ResultState$Error
            java.lang.String r0 = r4.getMessage()
            if (r0 != 0) goto L9c
            java.lang.String r0 = ""
        L9c:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            r5.<init>(r0, r4)
            ru.mrlargha.commonui.elements.donate.domain.ResultState r5 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.getBoost(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getPayPassLevels(kotlin.coroutines.Continuation<? super ru.mrlargha.commonui.elements.donate.domain.ResultState<? extends java.util.List<ru.mrlargha.commonui.elements.donate.domain.models.DonatePayPassLevelModel>>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getPayPassLevels$1
            if (r0 == 0) goto L14
            r0 = r5
            ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getPayPassLevels$1 r0 = (ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getPayPassLevels$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r4 = r0.label
            int r4 = r4 - r2
            r0.label = r4
            goto L19
        L14:
            ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getPayPassLevels$1 r0 = new ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl$getPayPassLevels$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r4 = r0.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L7b
            goto L4d
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.throwOnFailure(r4)
            ru.mrlargha.commonui.elements.donate.data.remote.DonateRetrofitClient r4 = ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.retrofitClient     // Catch: java.lang.Exception -> L7b
            if (r4 != 0) goto L40
            java.lang.String r4 = "retrofitClient"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)     // Catch: java.lang.Exception -> L7b
            r4 = r3
        L40:
            ru.mrlargha.commonui.elements.donate.data.remote.apiservices.DonateApiService r4 = r4.getDonateApiService()     // Catch: java.lang.Exception -> L7b
            r0.label = r2     // Catch: java.lang.Exception -> L7b
            java.lang.Object r4 = ru.mrlargha.commonui.elements.donate.data.remote.apiservices.DonateApiService.getPayPassLevels$default(r4, r3, r0, r2, r3)     // Catch: java.lang.Exception -> L7b
            if (r4 != r5) goto L4d
            return r5
        L4d:
            retrofit2.Response r4 = (retrofit2.Response) r4     // Catch: java.lang.Exception -> L7b
            boolean r5 = r4.isSuccessful()     // Catch: java.lang.Exception -> L7b
            if (r5 == 0) goto L69
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Success r5 = new ru.mrlargha.commonui.elements.donate.domain.ResultState$Success     // Catch: java.lang.Exception -> L7b
            java.lang.Object r4 = r4.body()     // Catch: java.lang.Exception -> L7b
            java.util.List r4 = (java.util.List) r4     // Catch: java.lang.Exception -> L7b
            if (r4 != 0) goto L63
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Exception -> L7b
        L63:
            r5.<init>(r4)     // Catch: java.lang.Exception -> L7b
            ru.mrlargha.commonui.elements.donate.domain.ResultState r5 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r5     // Catch: java.lang.Exception -> L7b
            return r5
        L69:
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Error r5 = new ru.mrlargha.commonui.elements.donate.domain.ResultState$Error     // Catch: java.lang.Exception -> L7b
            java.lang.String r4 = r4.message()     // Catch: java.lang.Exception -> L7b
            java.lang.String r0 = "message(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)     // Catch: java.lang.Exception -> L7b
            r0 = 2
            r5.<init>(r4, r3, r0, r3)     // Catch: java.lang.Exception -> L7b
            ru.mrlargha.commonui.elements.donate.domain.ResultState r5 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r5     // Catch: java.lang.Exception -> L7b
            return r5
        L7b:
            r4 = move-exception
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Error r5 = new ru.mrlargha.commonui.elements.donate.domain.ResultState$Error
            java.lang.String r0 = r4.getMessage()
            if (r0 != 0) goto L86
            java.lang.String r0 = ""
        L86:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            r5.<init>(r0, r4)
            ru.mrlargha.commonui.elements.donate.domain.ResultState r5 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.data.repositories.DonateRepositoryImpl.getPayPassLevels(kotlin.coroutines.Continuation):java.lang.Object");
    }
}

package ru.mrlargha.feature.arizona.cases;

import android.util.Log;
import androidx.compose.runtime.ComposerKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import ru.mrlargha.commonui.utils.StringKt;
import ru.mrlargha.feature.arizona.cases.CasesScreen$setCollectors$1;
import ru.mrlargha.feature.arizona.cases.data.local.CasesSharedPreference;
import ru.mrlargha.feature.arizona.cases.data.remote.models.CasesModel;
import ru.mrlargha.feature.arizona.cases.data.remote.models.CasesPrizeModel;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.arizona.cases.CasesScreen$setCollectors$1", f = "CasesScreen.kt", i = {}, l = {ComposerKt.reuseKey, 206, 221}, m = "invokeSuspend", n = {}, nl = {206, 209, 269}, s = {}, v = 2)
final class CasesScreen$setCollectors$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final CasesScreen this$0;

    CasesScreen$setCollectors$1(CasesScreen casesScreen, Continuation<? super CasesScreen$setCollectors$1> continuation) {
        super(2, continuation);
        this.this$0 = casesScreen;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CasesScreen$setCollectors$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CasesScreen$setCollectors$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L2d
            if (r1 == r4) goto L25
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lb5
        L17:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1f:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lb8
            goto L83
        L23:
            r8 = move-exception
            goto L58
        L25:
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.flow.MutableStateFlow r1 = (kotlinx.coroutines.flow.MutableStateFlow) r1
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lb8
            goto L4a
        L2d:
            kotlin.ResultKt.throwOnFailure(r8)
            ru.mrlargha.feature.arizona.cases.CasesScreen r8 = r7.this$0     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lb8
            kotlinx.coroutines.flow.MutableStateFlow r1 = ru.mrlargha.feature.arizona.cases.CasesScreen.access$getCasesState$p(r8)     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lb8
            ru.mrlargha.feature.arizona.cases.CasesScreen r8 = r7.this$0     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lb8
            ru.mrlargha.feature.arizona.cases.data.remote.apiservices.CasesApiService r8 = ru.mrlargha.feature.arizona.cases.CasesScreen.access$getApi$p(r8)     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lb8
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lb8
            r7.L$0 = r1     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lb8
            r7.label = r4     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lb8
            java.lang.Object r8 = ru.mrlargha.feature.arizona.cases.data.remote.apiservices.CasesApiService.getCases$default(r8, r5, r6, r4, r5)     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lb8
            if (r8 != r0) goto L4a
            goto Lb4
        L4a:
            r4 = r7
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lb8
            r7.L$0 = r5     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lb8
            r7.label = r3     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lb8
            java.lang.Object r8 = r1.emit(r8, r4)     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lb8
            if (r8 != r0) goto L83
            goto Lb4
        L58:
            ru.mrlargha.feature.arizona.cases.CasesScreen r1 = r7.this$0
            android.app.Activity r1 = ru.mrlargha.feature.arizona.cases.CasesScreen.access$getTargetActivity(r1)
            android.content.Context r1 = (android.content.Context) r1
            ru.mrlargha.feature.arizona.cases.CasesScreen r3 = r7.this$0
            android.app.Activity r3 = ru.mrlargha.feature.arizona.cases.CasesScreen.access$getTargetActivity(r3)
            int r4 = ru.mrlargha.feature.arizona.cases.R.string.cases_error_load_data
            java.lang.String r3 = r3.getString(r4)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r4 = 0
            android.widget.Toast r1 = android.widget.Toast.makeText(r1, r3, r4)
            r1.show()
            java.lang.String r8 = r8.getMessage()
            if (r8 != 0) goto L7e
            java.lang.String r8 = "error with retrofit request"
        L7e:
            java.lang.String r1 = "donate"
            android.util.Log.e(r1, r8)
        L83:
            ru.mrlargha.feature.arizona.cases.CasesScreen r8 = r7.this$0
            kotlinx.coroutines.flow.MutableStateFlow r8 = ru.mrlargha.feature.arizona.cases.CasesScreen.access$getCasesState$p(r8)
            kotlinx.coroutines.flow.Flow r8 = (kotlinx.coroutines.flow.Flow) r8
            ru.mrlargha.feature.arizona.cases.CasesScreen r1 = r7.this$0
            kotlinx.coroutines.flow.MutableStateFlow r1 = ru.mrlargha.feature.arizona.cases.CasesScreen.access$getInfoState$p(r1)
            kotlinx.coroutines.flow.Flow r1 = (kotlinx.coroutines.flow.Flow) r1
            ru.mrlargha.feature.arizona.cases.CasesScreen$setCollectors$1$1 r3 = new ru.mrlargha.feature.arizona.cases.CasesScreen$setCollectors$1$1
            r3.<init>(r5)
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            kotlinx.coroutines.flow.Flow r8 = kotlinx.coroutines.flow.FlowKt.combine(r8, r1, r3)
            ru.mrlargha.feature.arizona.cases.CasesScreen$setCollectors$1$2 r1 = new ru.mrlargha.feature.arizona.cases.CasesScreen$setCollectors$1$2
            ru.mrlargha.feature.arizona.cases.CasesScreen r3 = r7.this$0
            r1.<init>(r3)
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            r3 = r7
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r7.L$0 = r5
            r7.label = r2
            java.lang.Object r7 = r8.collect(r1, r3)
            if (r7 != r0) goto Lb5
        Lb4:
            return r0
        Lb5:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        Lb8:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.arizona.cases.CasesScreen$setCollectors$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lru/mrlargha/feature/arizona/cases/data/remote/models/CasesModel;", "Lru/mrlargha/feature/arizona/cases/CasesInfoModel;", "cases", "info"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "ru.mrlargha.feature.arizona.cases.CasesScreen$setCollectors$1$1", f = "CasesScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function3<List<? extends CasesModel>, CasesInfoModel, Continuation<? super Pair<? extends List<? extends CasesModel>, ? extends CasesInfoModel>>, Object> {
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        @Override
        public Object invoke(List<? extends CasesModel> list, CasesInfoModel casesInfoModel, Continuation<? super Pair<? extends List<? extends CasesModel>, ? extends CasesInfoModel>> continuation) {
            return invoke2((List<CasesModel>) list, casesInfoModel, (Continuation<? super Pair<? extends List<CasesModel>, CasesInfoModel>>) continuation);
        }

        public final Object invoke2(List<CasesModel> list, CasesInfoModel casesInfoModel, Continuation<? super Pair<? extends List<CasesModel>, CasesInfoModel>> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = list;
            anonymousClass1.L$1 = casesInfoModel;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            List list = (List) this.L$0;
            CasesInfoModel casesInfoModel = (CasesInfoModel) this.L$1;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new Pair(list, casesInfoModel);
        }
    }

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    static final class AnonymousClass2<T> implements FlowCollector {
        final CasesScreen this$0;

        AnonymousClass2(CasesScreen casesScreen) {
            this.this$0 = casesScreen;
        }

        @Override
        public Object emit(Object obj, Continuation continuation) {
            return emit((Pair) obj, (Continuation<? super Unit>) continuation);
        }

        public final Object emit(Pair<? extends List<CasesModel>, CasesInfoModel> pair, Continuation<? super Unit> continuation) {
            T t;
            CasesSharedPreference casesSharedPreference;
            CasesSharedPreference casesSharedPreference2;
            List<CasesModel> component1 = pair.component1();
            final CasesInfoModel component2 = pair.component2();
            Log.d("Case", "setCollectors: ");
            if (component2 != null) {
                List<CasesModel> list = component1;
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        t = null;
                        break;
                    }
                    t = it.next();
                    if (((CasesModel) t).getId() == component2.getCaseId()) {
                        break;
                    }
                }
                CasesModel casesModel = (CasesModel) t;
                if (casesModel == null) {
                    return Unit.INSTANCE;
                }
                if (component2.getLegendary() == 0) {
                    casesSharedPreference2 = this.this$0.casesSharedPreference;
                    casesSharedPreference2.setHaveSpecialCase(false);
                }
                CasesScreen casesScreen = this.this$0;
                List<CasesPrizeModel> prizes = casesModel.getPrizes();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(prizes, 10));
                for (CasesPrizeModel casesPrizeModel : prizes) {
                    arrayList.add(casesPrizeModel.toModel());
                }
                casesScreen.prizesList = arrayList;
                this.this$0.setLoadingScreen(false);
                int unix = casesModel.getUnix();
                int price = casesModel.getPrice();
                CasesInfoModel copy$default = CasesInfoModel.copy$default(component2, 0, 0, 0, 0, 0, casesModel.getDiscount(), casesModel.getDiscountCount(), Boxing.boxInt(price), Boxing.boxInt(casesModel.getCurrency()), Boxing.boxInt(unix), 31, null);
                this.this$0.sendEventToPage(StringKt.toStringJson(copy$default), CasesId.MAIN_PAGE_INIT.getSubId(), CasesPages.MAIN);
                this.this$0.initInfo(copy$default);
                casesSharedPreference = this.this$0.casesSharedPreference;
                if (!casesSharedPreference.isHaveSpecialCase()) {
                    CollectionsKt.drop(list, 1);
                }
                List mutableList = CollectionsKt.toMutableList((Collection) component1);
                CollectionsKt.removeAll(mutableList, new Function1() {
                    @Override
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CasesScreen$setCollectors$1.AnonymousClass2.emit$lambda$2(CasesInfoModel.this, (CasesModel) obj));
                    }
                });
                CasesScreen casesScreen2 = this.this$0;
                List<CasesModel> list2 = mutableList;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (CasesModel casesModel2 : list2) {
                    arrayList2.add(casesModel2.toModel());
                }
                casesScreen2.sendEventToPage(StringKt.toStringJson(arrayList2), CasesId.SET_SAME_CASES.getSubId(), CasesPages.MAIN);
                List mutableList2 = CollectionsKt.toMutableList((Collection) casesModel.getPrizes());
                CollectionsKt.removeAll(mutableList2, new Function1() {
                    @Override
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CasesScreen$setCollectors$1.AnonymousClass2.emit$lambda$4((CasesPrizeModel) obj));
                    }
                });
                CasesScreen casesScreen3 = this.this$0;
                List<CasesPrizeModel> list3 = mutableList2;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                for (CasesPrizeModel casesPrizeModel2 : list3) {
                    arrayList3.add(casesPrizeModel2.toModel());
                }
                CasesScreen.sendEventToPage$default(casesScreen3, StringKt.toStringJson(arrayList3), CasesId.SET_GUARANTEED_LIST.getSubId(), null, 4, null);
                List mutableList3 = CollectionsKt.toMutableList((Collection) casesModel.getPrizes());
                CollectionsKt.removeAll(mutableList3, new Function1() {
                    @Override
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CasesScreen$setCollectors$1.AnonymousClass2.emit$lambda$6((CasesPrizeModel) obj));
                    }
                });
                CasesScreen casesScreen4 = this.this$0;
                List<CasesPrizeModel> list4 = mutableList3;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                for (CasesPrizeModel casesPrizeModel3 : list4) {
                    arrayList4.add(casesPrizeModel3.toModel());
                }
                CasesScreen.sendEventToPage$default(casesScreen4, StringKt.toStringJson(arrayList4), CasesId.SET_CAN_WIN_LIST.getSubId(), null, 4, null);
            }
            return Unit.INSTANCE;
        }

        static final boolean emit$lambda$2(CasesInfoModel casesInfoModel, CasesModel it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getId() == casesInfoModel.getCaseId();
        }

        static final boolean emit$lambda$4(CasesPrizeModel it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getGarante() == 0;
        }

        static final boolean emit$lambda$6(CasesPrizeModel it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getGarante() != 0;
        }
    }
}

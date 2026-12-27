package ru.mrlargha.commonui.elements.donate.presentation;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.commonui.elements.hud.presentation.hud_screens.chicken_charge.ExpressTestRenderer;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.donate.presentation.DonateStates$setCategories$1", f = "DonateStates.kt", i = {1, 2, 2}, l = {ExpressTestRenderer.CLICK_STOP, 93, 101}, m = "invokeSuspend", n = {RemoteConfigConstants.ResponseFieldKey.STATE, RemoteConfigConstants.ResponseFieldKey.STATE, "categories"}, nl = {ExpressTestRenderer.CLICK_CLOSE, 96, ExpressTestRenderer.CLICK_STOP}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class DonateStates$setCategories$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final DonateStates this$0;

    DonateStates$setCategories$1(DonateStates donateStates, Continuation<? super DonateStates$setCategories$1> continuation) {
        super(2, continuation);
        this.this$0 = donateStates;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DonateStates$setCategories$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DonateStates$setCategories$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2b
            if (r1 == r4) goto L27
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r0 = r6.L$1
            java.util.List r0 = (java.util.List) r0
            goto L1e
        L16:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1e:
            java.lang.Object r6 = r6.L$0
            ru.mrlargha.commonui.elements.donate.domain.ResultState r6 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto Lcf
        L27:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L41
        L2b:
            kotlin.ResultKt.throwOnFailure(r7)
            ru.mrlargha.commonui.elements.donate.presentation.DonateStates r7 = r6.this$0
            ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetCategoriesUseCase r7 = ru.mrlargha.commonui.elements.donate.presentation.DonateStates.access$getGetCategoriesUseCase$p(r7)
            r1 = r6
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r6.label = r4
            java.lang.Object r7 = r7.invoke(r1)
            if (r7 != r0) goto L41
            goto Lce
        L41:
            ru.mrlargha.commonui.elements.donate.domain.ResultState r7 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r7
            boolean r1 = r7 instanceof ru.mrlargha.commonui.elements.donate.domain.ResultState.Error
            if (r1 == 0) goto L6b
            ru.mrlargha.commonui.elements.donate.presentation.DonateStates r1 = r6.this$0
            kotlinx.coroutines.flow.MutableStateFlow r1 = ru.mrlargha.commonui.elements.donate.presentation.DonateStates.access$get_categoriesState$p(r1)
            ru.mrlargha.commonui.elements.donate.presentation.UiState$Error r2 = new ru.mrlargha.commonui.elements.donate.presentation.UiState$Error
            r4 = r7
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Error r4 = (ru.mrlargha.commonui.elements.donate.domain.ResultState.Error) r4
            java.lang.String r4 = r4.getMessage()
            r2.<init>(r4)
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r6 = r1.emit(r2, r4)
            if (r6 != r0) goto Lcf
            goto Lce
        L6b:
            boolean r1 = r7 instanceof ru.mrlargha.commonui.elements.donate.domain.ResultState.Success
            if (r1 == 0) goto Ld2
            r1 = r7
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Success r1 = (ru.mrlargha.commonui.elements.donate.domain.ResultState.Success) r1
            java.lang.Object r1 = r1.getData()
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.collections.List<ru.mrlargha.commonui.elements.donate.domain.models.DonateCategoryModel>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)
            java.util.List r1 = (java.util.List) r1
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r4)
            r3.<init>(r4)
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.Iterator r1 = r1.iterator()
        L90:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto La4
            java.lang.Object r4 = r1.next()
            ru.mrlargha.commonui.elements.donate.domain.models.DonateCategoryModel r4 = (ru.mrlargha.commonui.elements.donate.domain.models.DonateCategoryModel) r4
            ru.mrlargha.commonui.elements.donate.presentation.models.DonateCategoryModelUi r4 = ru.mrlargha.commonui.elements.donate.presentation.models.DonateCategoryModelUiKt.toUi(r4)
            r3.add(r4)
            goto L90
        La4:
            java.util.List r3 = (java.util.List) r3
            ru.mrlargha.commonui.elements.donate.presentation.DonateStates r1 = r6.this$0
            java.util.List r1 = ru.mrlargha.commonui.elements.donate.presentation.DonateStates.access$applyCategoryUpdates(r1, r3)
            ru.mrlargha.commonui.elements.donate.presentation.DonateStates r3 = r6.this$0
            kotlinx.coroutines.flow.MutableStateFlow r3 = ru.mrlargha.commonui.elements.donate.presentation.DonateStates.access$get_categoriesState$p(r3)
            ru.mrlargha.commonui.elements.donate.presentation.UiState$Successful r4 = new ru.mrlargha.commonui.elements.donate.presentation.UiState$Successful
            r4.<init>(r1)
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r6.L$1 = r7
            r6.label = r2
            java.lang.Object r6 = r3.emit(r4, r5)
            if (r6 != r0) goto Lcf
        Lce:
            return r0
        Lcf:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        Ld2:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.presentation.DonateStates$setCategories$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

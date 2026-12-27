package ru.mrlargha.commonui.elements.donate.domain.usecases;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.elements.donate.domain.repositories.DonateRepository;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH\u0086B¢\u0006\u0002\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lru/mrlargha/commonui/elements/donate/domain/usecases/DonateGetCategoriesUseCase;", "", "repository", "Lru/mrlargha/commonui/elements/donate/domain/repositories/DonateRepository;", "<init>", "(Lru/mrlargha/commonui/elements/donate/domain/repositories/DonateRepository;)V", "getRepository", "()Lru/mrlargha/commonui/elements/donate/domain/repositories/DonateRepository;", "invoke", "Lru/mrlargha/commonui/elements/donate/domain/ResultState;", "", "Lru/mrlargha/commonui/elements/donate/domain/models/DonateCategoryModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateGetCategoriesUseCase {
    private final DonateRepository repository;

    public DonateGetCategoriesUseCase(DonateRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    public final DonateRepository getRepository() {
        return this.repository;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super ru.mrlargha.commonui.elements.donate.domain.ResultState<? extends java.util.List<ru.mrlargha.commonui.elements.donate.domain.models.DonateCategoryModel>>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetCategoriesUseCase$invoke$1
            if (r0 == 0) goto L14
            r0 = r5
            ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetCategoriesUseCase$invoke$1 r0 = (ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetCategoriesUseCase$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetCategoriesUseCase$invoke$1 r0 = new ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetCategoriesUseCase$invoke$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)
            goto L40
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            ru.mrlargha.commonui.elements.donate.domain.repositories.DonateRepository r4 = r4.repository
            r0.label = r3
            java.lang.Object r5 = r4.getCategories(r0)
            if (r5 != r1) goto L40
            return r1
        L40:
            ru.mrlargha.commonui.elements.donate.domain.ResultState r5 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r5
            boolean r4 = r5 instanceof ru.mrlargha.commonui.elements.donate.domain.ResultState.Success
            if (r4 == 0) goto L54
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Success r4 = new ru.mrlargha.commonui.elements.donate.domain.ResultState$Success
            ru.mrlargha.commonui.elements.donate.domain.ResultState$Success r5 = (ru.mrlargha.commonui.elements.donate.domain.ResultState.Success) r5
            java.lang.Object r5 = r5.getData()
            r4.<init>(r5)
            ru.mrlargha.commonui.elements.donate.domain.ResultState r4 = (ru.mrlargha.commonui.elements.donate.domain.ResultState) r4
            return r4
        L54:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.domain.usecases.DonateGetCategoriesUseCase.invoke(kotlin.coroutines.Continuation):java.lang.Object");
    }
}

package com.arizonagames.feature.arizona.imageviewer;

import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0086@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/arizona/imageviewer/WelcomeBannersRepository;", "", "api", "Lcom/arizonagames/feature/arizona/imageviewer/WelcomeBannersApi;", "projectResourceUrlProvider", "Lkotlin/Function0;", "", "<init>", "(Lcom/arizonagames/feature/arizona/imageviewer/WelcomeBannersApi;Lkotlin/jvm/functions/Function0;)V", "load", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "image-viewer"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WelcomeBannersRepository {
    private final WelcomeBannersApi api;
    private final Function0<String> projectResourceUrlProvider;

    public WelcomeBannersRepository(WelcomeBannersApi api, Function0<String> projectResourceUrlProvider) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(projectResourceUrlProvider, "projectResourceUrlProvider");
        this.api = api;
        this.projectResourceUrlProvider = projectResourceUrlProvider;
    }

    public WelcomeBannersRepository(WelcomeBannersApi welcomeBannersApi, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(welcomeBannersApi, (i & 2) != 0 ? new Function0() {
            @Override
            public final Object invoke() {
                String projectResourceUrl$default;
                projectResourceUrl$default = FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null);
                return projectResourceUrl$default;
            }
        } : function0);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object load(kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.arizonagames.feature.arizona.imageviewer.WelcomeBannersRepository$load$1
            if (r0 == 0) goto L14
            r0 = r6
            com.arizonagames.feature.arizona.imageviewer.WelcomeBannersRepository$load$1 r0 = (com.arizonagames.feature.arizona.imageviewer.WelcomeBannersRepository$load$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.arizonagames.feature.arizona.imageviewer.WelcomeBannersRepository$load$1 r0 = new com.arizonagames.feature.arizona.imageviewer.WelcomeBannersRepository$load$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L51
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.functions.Function0<java.lang.String> r6 = r5.projectResourceUrlProvider
            java.lang.Object r6 = r6.invoke()
            java.lang.String r6 = (java.lang.String) r6
            com.arizonagames.feature.arizona.imageviewer.WelcomeBannersApi r5 = r5.api
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r5 = r5.getWelcomeBanners(r0)
            if (r5 != r1) goto L4e
            return r1
        L4e:
            r4 = r6
            r6 = r5
            r5 = r4
        L51:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.Iterator r6 = r6.iterator()
        L5e:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L8f
            java.lang.Object r1 = r6.next()
            com.arizonagames.feature.arizona.imageviewer.WelcomeBannerDto r1 = (com.arizonagames.feature.arizona.imageviewer.WelcomeBannerDto) r1
            java.lang.String r1 = r1.getImagePath()
            r2 = 0
            if (r1 == 0) goto L89
            r3 = r1
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            boolean r3 = kotlin.text.StringsKt.isBlank(r3)
            if (r3 != 0) goto L7b
            goto L7c
        L7b:
            r1 = r2
        L7c:
            if (r1 != 0) goto L7f
            goto L89
        L7f:
            com.arizonagames.feature.arizona.imageviewer.WelcomeBannerUrlResolver r3 = com.arizonagames.feature.arizona.imageviewer.WelcomeBannerUrlResolver.INSTANCE
            java.lang.String r1 = r3.resolve(r1, r5)
            if (r1 != 0) goto L88
            goto L89
        L88:
            r2 = r1
        L89:
            if (r2 == 0) goto L5e
            r0.add(r2)
            goto L5e
        L8f:
            java.util.List r0 = (java.util.List) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.imageviewer.WelcomeBannersRepository.load(kotlin.coroutines.Continuation):java.lang.Object");
    }
}

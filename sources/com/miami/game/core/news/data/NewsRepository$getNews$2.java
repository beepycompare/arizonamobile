package com.miami.game.core.news.data;

import com.miami.game.core.api.model.response.news.NewsApiModelItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/miami/game/core/api/model/response/news/NewsApiModelItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.news.data.NewsRepository$getNews$2", f = "NewsRepository.kt", i = {1}, l = {22, 24}, m = "invokeSuspend", n = {"response"}, nl = {24, 26}, s = {"L$0"}, v = 2)
final class NewsRepository$getNews$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends NewsApiModelItem>>, Object> {
    Object L$0;
    int label;
    final NewsRepository this$0;

    NewsRepository$getNews$2(NewsRepository newsRepository, Continuation<? super NewsRepository$getNews$2> continuation) {
        super(2, continuation);
        this.this$0 = newsRepository;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewsRepository$getNews$2(this.this$0, continuation);
    }

    @Override
    public Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends NewsApiModelItem>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<NewsApiModelItem>>) continuation);
    }

    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<NewsApiModelItem>> continuation) {
        return ((NewsRepository$getNews$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r4 = r4.L$0
            java.util.List r4 = (java.util.List) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4e
        L16:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L1e:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L37
        L22:
            kotlin.ResultKt.throwOnFailure(r5)
            com.miami.game.core.news.data.NewsRepository r5 = r4.this$0
            com.miami.game.core.news.data.api.NewsApiRepository r5 = com.miami.game.core.news.data.NewsRepository.access$getApiRepository$p(r5)
            r1 = r4
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r4.label = r3
            java.lang.Object r5 = r5.getNews(r1)
            if (r5 != r0) goto L37
            goto L4c
        L37:
            java.util.List r5 = (java.util.List) r5
            com.miami.game.core.news.data.NewsRepository r1 = r4.this$0
            com.miami.game.core.news.data.store.NewsPrefRepository r1 = com.miami.game.core.news.data.NewsRepository.access$getPrefRepository$p(r1)
            r3 = r4
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r4.L$0 = r5
            r4.label = r2
            java.lang.Object r4 = r1.saveCache(r5, r3)
            if (r4 != r0) goto L4d
        L4c:
            return r0
        L4d:
            r4 = r5
        L4e:
            if (r4 != 0) goto L54
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
        L54:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.news.data.NewsRepository$getNews$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

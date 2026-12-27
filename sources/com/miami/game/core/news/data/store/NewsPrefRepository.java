package com.miami.game.core.news.data.store;

import com.miami.game.core.api.model.response.news.NewsApiModelItem;
import com.miami.game.core.local.repository.common.LocalRepository;
import com.miami.game.core.news.data.store.model.NewsPrefModelKt;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0086@¢\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0086@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/miami/game/core/news/data/store/NewsPrefRepository;", "", "localRepository", "Lcom/miami/game/core/local/repository/common/LocalRepository;", "<init>", "(Lcom/miami/game/core/local/repository/common/LocalRepository;)V", "Ljavax/inject/Inject;", "getCache", "", "Lcom/miami/game/core/api/model/response/news/NewsApiModelItem;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveCache", "", "news", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remove", "Companion"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewsPrefRepository {
    public static final Companion Companion = new Companion(null);
    private static final String NEWS_CACHE_KEY = "NEWS_CACHE_KEY";
    private final LocalRepository localRepository;

    @Inject
    public NewsPrefRepository(LocalRepository localRepository) {
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        this.localRepository = localRepository;
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/miami/game/core/news/data/store/NewsPrefRepository$Companion;", "", "<init>", "()V", NewsPrefRepository.NEWS_CACHE_KEY, "", "news"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getCache(kotlin.coroutines.Continuation<? super java.util.List<com.miami.game.core.api.model.response.news.NewsApiModelItem>> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.miami.game.core.news.data.store.NewsPrefRepository$getCache$1
            if (r0 == 0) goto L14
            r0 = r7
            com.miami.game.core.news.data.store.NewsPrefRepository$getCache$1 r0 = (com.miami.game.core.news.data.store.NewsPrefRepository$getCache$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.miami.game.core.news.data.store.NewsPrefRepository$getCache$1 r0 = new com.miami.game.core.news.data.store.NewsPrefRepository$getCache$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 != r4) goto L33
            java.lang.Object r6 = r0.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.L$0
            com.miami.game.core.local.repository.common.IKeyValueRepository r6 = (com.miami.game.core.local.repository.common.IKeyValueRepository) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L66
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            kotlin.ResultKt.throwOnFailure(r7)
            com.miami.game.core.local.repository.common.LocalRepository r6 = r6.localRepository
            com.miami.game.core.local.repository.common.IKeyValueRepository r6 = (com.miami.game.core.local.repository.common.IKeyValueRepository) r6
            kotlinx.coroutines.CoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7
            com.miami.game.core.news.data.store.NewsPrefRepository$getCache$$inlined$getSuspend$1 r2 = new com.miami.game.core.news.data.store.NewsPrefRepository$getCache$$inlined$getSuspend$1
            java.lang.String r5 = "NEWS_CACHE_KEY"
            r2.<init>(r6, r5, r3)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L66
            return r1
        L66:
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto L94
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r6 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r7, r0)
            r6.<init>(r0)
            java.util.Collection r6 = (java.util.Collection) r6
            java.util.Iterator r7 = r7.iterator()
        L7d:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L91
            java.lang.Object r0 = r7.next()
            com.miami.game.core.news.data.store.model.NewsPrefModelItem r0 = (com.miami.game.core.news.data.store.model.NewsPrefModelItem) r0
            com.miami.game.core.api.model.response.news.NewsApiModelItem r0 = com.miami.game.core.news.data.store.model.NewsPrefModelKt.toDomain(r0)
            r6.add(r0)
            goto L7d
        L91:
            java.util.List r6 = (java.util.List) r6
            return r6
        L94:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.news.data.store.NewsPrefRepository.getCache(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object saveCache(List<NewsApiModelItem> list, Continuation<? super Unit> continuation) {
        ArrayList arrayList;
        if (list != null) {
            List<NewsApiModelItem> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (NewsApiModelItem newsApiModelItem : list2) {
                arrayList2.add(NewsPrefModelKt.toPrefsModel(newsApiModelItem));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return this.localRepository.save2(NEWS_CACHE_KEY, (String) arrayList, continuation);
    }

    public final Object remove(Continuation<? super Unit> continuation) {
        return this.localRepository.remove2(NEWS_CACHE_KEY, continuation);
    }
}

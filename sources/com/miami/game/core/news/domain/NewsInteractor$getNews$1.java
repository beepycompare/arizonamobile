package com.miami.game.core.news.domain;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.news.domain.NewsInteractor", f = "NewsInteractor.kt", i = {}, l = {58}, m = "getNews", n = {}, nl = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT}, s = {}, v = 2)
final class NewsInteractor$getNews$1 extends ContinuationImpl {
    int label;
    Object result;
    final NewsInteractor this$0;

    NewsInteractor$getNews$1(NewsInteractor newsInteractor, Continuation<? super NewsInteractor$getNews$1> continuation) {
        super(continuation);
        this.this$0 = newsInteractor;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object news;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        news = this.this$0.getNews(this);
        return news;
    }
}

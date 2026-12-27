package androidx.paging;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.paging.PageFetcher", f = "PageFetcher.kt", i = {0}, l = {322}, m = "generateNewPagingSource", n = {"currentPagingSource"}, s = {"L$0"}, v = 1)
final class PageFetcher$generateNewPagingSource$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final PageFetcher<Key, Value> this$0;

    PageFetcher$generateNewPagingSource$1(PageFetcher<Key, Value> pageFetcher, Continuation<? super PageFetcher$generateNewPagingSource$1> continuation) {
        super(continuation);
        this.this$0 = pageFetcher;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object generateNewPagingSource;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        generateNewPagingSource = this.this$0.generateNewPagingSource(null, this);
        return generateNewPagingSource;
    }
}

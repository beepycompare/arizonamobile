package androidx.paging;

import androidx.paging.PageEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.paging.PageEvent$StaticList", f = "PageEvent.kt", i = {0, 0}, l = {50}, m = "map", n = {"transform", "destination$iv$iv"}, s = {"L$0", "L$1"}, v = 1)
final class PageEvent$StaticList$map$1<R> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;
    final PageEvent.StaticList<T> this$0;

    PageEvent$StaticList$map$1(PageEvent.StaticList<T> staticList, Continuation<? super PageEvent$StaticList$map$1> continuation) {
        super(continuation);
        this.this$0 = staticList;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.map(null, this);
    }
}

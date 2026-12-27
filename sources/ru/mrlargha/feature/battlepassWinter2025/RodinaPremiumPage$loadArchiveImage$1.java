package ru.mrlargha.feature.battlepassWinter2025;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.RodinaPremiumPage", f = "RodinaPremiumPage.kt", i = {0, 0}, l = {261}, m = "loadArchiveImage", n = {"view", "imageId"}, nl = {262}, s = {"L$0", "I$0"}, v = 2)
final class RodinaPremiumPage$loadArchiveImage$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    Object result;
    final RodinaPremiumPage this$0;

    RodinaPremiumPage$loadArchiveImage$1(RodinaPremiumPage rodinaPremiumPage, Continuation<? super RodinaPremiumPage$loadArchiveImage$1> continuation) {
        super(continuation);
        this.this$0 = rodinaPremiumPage;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object loadArchiveImage;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        loadArchiveImage = this.this$0.loadArchiveImage(null, 0, this);
        return loadArchiveImage;
    }
}

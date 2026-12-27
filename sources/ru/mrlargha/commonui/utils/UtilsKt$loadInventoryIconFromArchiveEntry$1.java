package ru.mrlargha.commonui.utils;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.utils.UtilsKt", f = "Utils.kt", i = {0, 0, 0, 0, 0}, l = {984}, m = "loadInventoryIconFromArchiveEntry", n = {"entryName", "requestContext", "entry", "decodeMutex", "$this$withLock_u24default$iv"}, nl = {985}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
final class UtilsKt$loadInventoryIconFromArchiveEntry$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    Object result;

    UtilsKt$loadInventoryIconFromArchiveEntry$1(Continuation<? super UtilsKt$loadInventoryIconFromArchiveEntry$1> continuation) {
        super(continuation);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object loadInventoryIconFromArchiveEntry;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        loadInventoryIconFromArchiveEntry = UtilsKt.loadInventoryIconFromArchiveEntry(null, this);
        return loadInventoryIconFromArchiveEntry;
    }
}

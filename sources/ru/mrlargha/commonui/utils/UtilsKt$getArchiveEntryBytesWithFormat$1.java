package ru.mrlargha.commonui.utils;

import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.utils.UtilsKt", f = "Utils.kt", i = {0, 0, 0, 0}, l = {987}, m = "getArchiveEntryBytesWithFormat", n = {"folderName", FishingGameProtocol.CATCH_TYPE_ITEM, "coroutineContext", "$this$withLock_u24default$iv"}, nl = {988}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
final class UtilsKt$getArchiveEntryBytesWithFormat$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;

    UtilsKt$getArchiveEntryBytesWithFormat$1(Continuation<? super UtilsKt$getArchiveEntryBytesWithFormat$1> continuation) {
        super(continuation);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return UtilsKt.getArchiveEntryBytesWithFormat(null, null, this);
    }
}

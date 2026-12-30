package ru.mrlargha.commonui.utils;

import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.utils.UtilsKt", f = "Utils.kt", i = {0, 0, 0}, l = {960}, m = "setImageFromZipAcync", n = {"$this$setImageFromZipAcync", "folderName", FishingGameProtocol.CATCH_TYPE_ITEM}, nl = {963}, s = {"L$0", "L$1", "L$2"}, v = 2)
final class UtilsKt$setImageFromZipAcync$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;

    UtilsKt$setImageFromZipAcync$1(Continuation<? super UtilsKt$setImageFromZipAcync$1> continuation) {
        super(continuation);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return UtilsKt.setImageFromZipAcync(null, null, null, this);
    }
}

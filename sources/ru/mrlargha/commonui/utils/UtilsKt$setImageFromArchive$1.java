package ru.mrlargha.commonui.utils;

import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.utils.UtilsKt", f = "Utils.kt", i = {0, 0, 0}, l = {968}, m = "setImageFromArchive", n = {"$this$setImageFromArchive", "folderName", FishingGameProtocol.CATCH_TYPE_ITEM}, nl = {971}, s = {"L$0", "L$1", "I$0"}, v = 2)
final class UtilsKt$setImageFromArchive$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    Object result;

    UtilsKt$setImageFromArchive$1(Continuation<? super UtilsKt$setImageFromArchive$1> continuation) {
        super(continuation);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return UtilsKt.setImageFromArchive(null, null, 0, this);
    }
}

package ru.mrlargha.commonui.utils;

import com.arizona.launcher.updater.apk.LauncherApkNetworkPolicy;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.utils.UtilsKt", f = "Utils.kt", i = {0, 0}, l = {243}, m = "preloadInventoryIcons", n = {"requests", "missingRequests"}, nl = {LauncherApkNetworkPolicy.IPV6_UNIQUE_LOCAL_PREFIX}, s = {"L$0", "L$1"}, v = 2)
final class UtilsKt$preloadInventoryIcons$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    UtilsKt$preloadInventoryIcons$1(Continuation<? super UtilsKt$preloadInventoryIcons$1> continuation) {
        super(continuation);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return UtilsKt.preloadInventoryIcons(null, this);
    }
}

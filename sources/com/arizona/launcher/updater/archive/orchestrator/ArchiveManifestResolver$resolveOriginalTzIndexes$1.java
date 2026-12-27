package com.arizona.launcher.updater.archive.orchestrator;

import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolver", f = "ArchiveManifestResolver.kt", i = {0, 0, 0, 0, 0}, l = {ComposerKt.compositionLocalMapKey}, m = "resolveOriginalTzIndexes", n = {"descriptor", "serverBaseUrl", "loadedState", "packages", "remoteSlots"}, nl = {225}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
final class ArchiveManifestResolver$resolveOriginalTzIndexes$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    Object result;
    final ArchiveManifestResolver this$0;

    ArchiveManifestResolver$resolveOriginalTzIndexes$1(ArchiveManifestResolver archiveManifestResolver, Continuation<? super ArchiveManifestResolver$resolveOriginalTzIndexes$1> continuation) {
        super(continuation);
        this.this$0 = archiveManifestResolver;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object resolveOriginalTzIndexes;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        resolveOriginalTzIndexes = this.this$0.resolveOriginalTzIndexes(null, null, null, this);
        return resolveOriginalTzIndexes;
    }
}

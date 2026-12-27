package com.arizona.launcher.updater.archive.orchestrator;

import com.arizona.launcher.updater.archive.orchestrator.OkHttpArchiveByteRangeSource;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Response;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.updater.archive.orchestrator.OkHttpArchiveByteRangeSource$executeOnce$2", f = "ArchiveManifestResolver.kt", i = {0, 0, 0, 0, 0, 0}, l = {712}, m = "invokeSuspend", n = {"$this$withContext", "callClient", "currentUrl", "terminalResult", "httpRequest", "redirectsFollowed"}, nl = {724}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
final class OkHttpArchiveByteRangeSource$executeOnce$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ArchiveByteRangeResult>, Object> {
    final Function1<InputStream, Unit> $consumer;
    final int $expectedBodyBytes;
    final ArchiveByteRangeRequest $request;
    int I$0;
    private Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final OkHttpArchiveByteRangeSource this$0;

    OkHttpArchiveByteRangeSource$executeOnce$2(Function1<? super InputStream, Unit> function1, OkHttpArchiveByteRangeSource okHttpArchiveByteRangeSource, ArchiveByteRangeRequest archiveByteRangeRequest, int i, Continuation<? super OkHttpArchiveByteRangeSource$executeOnce$2> continuation) {
        super(2, continuation);
        this.$consumer = function1;
        this.this$0 = okHttpArchiveByteRangeSource;
        this.$request = archiveByteRangeRequest;
        this.$expectedBodyBytes = i;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OkHttpArchiveByteRangeSource$executeOnce$2 okHttpArchiveByteRangeSource$executeOnce$2 = new OkHttpArchiveByteRangeSource$executeOnce$2(this.$consumer, this.this$0, this.$request, this.$expectedBodyBytes, continuation);
        okHttpArchiveByteRangeSource$executeOnce$2.L$0 = obj;
        return okHttpArchiveByteRangeSource$executeOnce$2;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ArchiveByteRangeResult> continuation) {
        return ((OkHttpArchiveByteRangeSource$executeOnce$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.OkHttpArchiveByteRangeSource$executeOnce$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final OkHttpArchiveByteRangeSource.ArchiveHttpHop invokeSuspend$lambda$1(OkHttpArchiveByteRangeSource okHttpArchiveByteRangeSource, ArchiveByteRangeRequest archiveByteRangeRequest, int i, Function1 function1, Response response) {
        OkHttpArchiveByteRangeSource.Companion companion;
        ArchiveByteRangeResult validatePartialResponse;
        companion = OkHttpArchiveByteRangeSource.Companion;
        if (!companion.getREDIRECT_HTTP_STATUSES().contains(Integer.valueOf(response.code()))) {
            validatePartialResponse = okHttpArchiveByteRangeSource.validatePartialResponse(response, archiveByteRangeRequest, i, function1);
            return new OkHttpArchiveByteRangeSource.ArchiveHttpHop.Terminal(validatePartialResponse);
        }
        return new OkHttpArchiveByteRangeSource.ArchiveHttpHop.Redirect(response.request().url().toString(), Response.header$default(response, "Location", null, 2, null));
    }
}

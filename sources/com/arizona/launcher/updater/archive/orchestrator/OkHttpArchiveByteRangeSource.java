package com.arizona.launcher.updater.archive.orchestrator;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizona.launcher.DownloadRetryPolicy;
import com.arizona.launcher.UpdateServiceContract;
import com.arizona.launcher.updater.archive.download.ArchiveNetworkMonitor;
import com.arizona.launcher.updater.archive.download.ArchiveRemoteNetworkPolicy;
import com.arizona.launcher.updater.archive.download.SafeArchiveDns;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeResult;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveRangeRetryListener;
import com.arizona.launcher.updater.archive.range.StrongEtag;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import java.io.InputStream;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.ResponseBody;
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 =2\u00020\u0001:\u0004:;<=B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J*\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bH\u0086@¢\u0006\u0002\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\rH\u0002JD\u0010!\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020#2\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001b2\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0%H\u0082@¢\u0006\u0002\u0010&J6\u0010'\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020#2\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001bH\u0082@¢\u0006\u0002\u0010(J6\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020+2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020#2\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001bH\u0002J0\u0010,\u001a\u0002H-\"\u0004\b\u0000\u0010-2\u0006\u0010.\u001a\u00020/2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u0002H-0\u001bH\u0082@¢\u0006\u0002\u00101J\u001a\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u00020\u001c2\u0006\u00105\u001a\u00020#H\u0002J\u0014\u00106\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u000109H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b?\u0012\b\b@\u0012\u0004\b\u0003\u0010\u0000¨\u0006>"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/OkHttpArchiveByteRangeSource;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeSource;", "retryPolicy", "Lcom/arizona/launcher/DownloadRetryPolicy;", "networkMonitor", "Lcom/arizona/launcher/updater/archive/download/ArchiveNetworkMonitor;", "retryListener", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveRangeRetryListener;", "client", "Lokhttp3/OkHttpClient;", "allowInsecureLoopback", "", "callTimeoutSeconds", "", "<init>", "(Lcom/arizona/launcher/DownloadRetryPolicy;Lcom/arizona/launcher/updater/archive/download/ArchiveNetworkMonitor;Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveRangeRetryListener;Lokhttp3/OkHttpClient;ZJ)V", "streamingClient", RemoteConfigComponent.FETCH_FILE_NAME, "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeResult;", "request", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeRequest;", "(Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "asStreamer", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeStreamer;", "stream", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeStreamResult;", "consumer", "Lkotlin/Function1;", "Ljava/io/InputStream;", "", "(Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeRequest;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isValidRange", "rangeLength", "fetchWithRetry", "expectedBodyBytes", "", "bodyHasStarted", "Lkotlin/Function0;", "(Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeRequest;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeOnce", "(Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeRequest;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validatePartialResponse", "response", "Lokhttp3/Response;", "executeCancellable", ExifInterface.GPS_DIRECTION_TRUE, NotificationCompat.CATEGORY_CALL, "Lokhttp3/Call;", "consume", "(Lokhttp3/Call;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readExactly", "", "input", "expectedBytes", "parseContentRange", "Lcom/arizona/launcher/updater/archive/orchestrator/OkHttpArchiveByteRangeSource$ParsedContentRange;", "raw", "", "ArchiveHttpHop", "LimitedInputStream", "ParsedContentRange", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class OkHttpArchiveByteRangeSource implements ArchiveByteRangeSource {
    @Deprecated
    public static final long CALL_TIMEOUT_SECONDS = 120;
    @Deprecated
    public static final int HTTP_PARTIAL_CONTENT = 206;
    @Deprecated
    public static final long MAX_RANGE_BODY_BYTES = 67108864;
    @Deprecated
    public static final int MAX_REDIRECT_HOPS = 5;
    private final boolean allowInsecureLoopback;
    private final OkHttpClient client;
    private final ArchiveNetworkMonitor networkMonitor;
    private final ArchiveRangeRetryListener retryListener;
    private final DownloadRetryPolicy retryPolicy;
    private final OkHttpClient streamingClient;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Set<Integer> REDIRECT_HTTP_STATUSES = SetsKt.setOf((Object[]) new Integer[]{300, 301, 302, 303, 307, 308});
    private static final Regex CONTENT_RANGE = new Regex("bytes ([0-9]+)-([0-9]+)/([0-9]+)");

    static final boolean fetchWithRetry$lambda$0() {
        return false;
    }

    public OkHttpArchiveByteRangeSource(DownloadRetryPolicy retryPolicy, ArchiveNetworkMonitor networkMonitor, ArchiveRangeRetryListener retryListener, OkHttpClient client, boolean z, long j) {
        Intrinsics.checkNotNullParameter(retryPolicy, "retryPolicy");
        Intrinsics.checkNotNullParameter(networkMonitor, "networkMonitor");
        Intrinsics.checkNotNullParameter(retryListener, "retryListener");
        Intrinsics.checkNotNullParameter(client, "client");
        this.retryPolicy = retryPolicy;
        this.networkMonitor = networkMonitor;
        this.retryListener = retryListener;
        this.allowInsecureLoopback = z;
        OkHttpClient build = client.newBuilder().followRedirects(false).followSslRedirects(false).callTimeout(j, TimeUnit.SECONDS).dns(new SafeArchiveDns(client.dns(), z)).build();
        this.client = build;
        this.streamingClient = build.newBuilder().callTimeout(0L, TimeUnit.SECONDS).build();
    }

    public OkHttpArchiveByteRangeSource(DownloadRetryPolicy downloadRetryPolicy, ArchiveNetworkMonitor archiveNetworkMonitor, ArchiveRangeRetryListener.None none, OkHttpClient okHttpClient, boolean z, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(downloadRetryPolicy, archiveNetworkMonitor, (i & 4) != 0 ? ArchiveRangeRetryListener.None.INSTANCE : none, (i & 8) != 0 ? new OkHttpClient.Builder().connectTimeout(30L, TimeUnit.SECONDS).readTimeout(60L, TimeUnit.SECONDS).retryOnConnectionFailure(true).build() : okHttpClient, (i & 16) != 0 ? false : z, (i & 32) != 0 ? 120L : j);
    }

    @Override
    public Object fetch(ArchiveByteRangeRequest archiveByteRangeRequest, Continuation<? super ArchiveByteRangeResult> continuation) {
        long endInclusive = (archiveByteRangeRequest.getEndInclusive() - archiveByteRangeRequest.getStartInclusive()) + 1;
        if (!isValidRange(archiveByteRangeRequest, endInclusive) || endInclusive > MAX_RANGE_BODY_BYTES) {
            return new ArchiveByteRangeResult.Failure(ArchiveByteRangeErrorCode.INVALID_REQUEST, null, null, 6, null);
        }
        return fetchWithRetry$default(this, archiveByteRangeRequest, (int) endInclusive, null, null, continuation, 8, null);
    }

    public final ArchiveByteRangeStreamer asStreamer() {
        return new ArchiveByteRangeStreamer() {
            @Override
            public final Object stream(ArchiveByteRangeRequest archiveByteRangeRequest, Function1<? super InputStream, Unit> function1, Continuation<? super ArchiveByteRangeStreamResult> continuation) {
                return OkHttpArchiveByteRangeSource.this.stream(archiveByteRangeRequest, function1, continuation);
            }
        };
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object stream(com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeRequest r10, final kotlin.jvm.functions.Function1<? super java.io.InputStream, kotlin.Unit> r11, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeStreamResult> r12) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.OkHttpArchiveByteRangeSource.stream(com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeRequest, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final Unit stream$lambda$0(Ref.BooleanRef booleanRef, Function1 function1, InputStream input) {
        Intrinsics.checkNotNullParameter(input, "input");
        booleanRef.element = true;
        function1.invoke(input);
        return Unit.INSTANCE;
    }

    private final boolean isValidRange(ArchiveByteRangeRequest archiveByteRangeRequest, long j) {
        return !StringsKt.isBlank(archiveByteRangeRequest.getPackageId()) && archiveByteRangeRequest.getExpectedArchiveSize() > 0 && archiveByteRangeRequest.getStartInclusive() >= 0 && archiveByteRangeRequest.getEndInclusive() >= archiveByteRangeRequest.getStartInclusive() && archiveByteRangeRequest.getEndInclusive() < archiveByteRangeRequest.getExpectedArchiveSize() && j > 0;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchWithRetry(com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeRequest r27, int r28, kotlin.jvm.functions.Function1<? super java.io.InputStream, kotlin.Unit> r29, kotlin.jvm.functions.Function0<java.lang.Boolean> r30, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeResult> r31) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.OkHttpArchiveByteRangeSource.fetchWithRetry(com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeRequest, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static Object fetchWithRetry$default(OkHttpArchiveByteRangeSource okHttpArchiveByteRangeSource, ArchiveByteRangeRequest archiveByteRangeRequest, int i, Function1 function1, Function0 function0, Continuation continuation, int i2, Object obj) {
        Function0 function02 = function0;
        if ((i2 & 8) != 0) {
            function02 = new Function0() {
                @Override
                public final Object invoke() {
                    return Boolean.valueOf(OkHttpArchiveByteRangeSource.fetchWithRetry$lambda$0());
                }
            };
        }
        return okHttpArchiveByteRangeSource.fetchWithRetry(archiveByteRangeRequest, i, function1, function02, continuation);
    }

    static Object executeOnce$default(OkHttpArchiveByteRangeSource okHttpArchiveByteRangeSource, ArchiveByteRangeRequest archiveByteRangeRequest, int i, Function1 function1, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        return okHttpArchiveByteRangeSource.executeOnce(archiveByteRangeRequest, i, function1, continuation);
    }

    public final Object executeOnce(ArchiveByteRangeRequest archiveByteRangeRequest, int i, Function1<? super InputStream, Unit> function1, Continuation<? super ArchiveByteRangeResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new OkHttpArchiveByteRangeSource$executeOnce$2(function1, this, archiveByteRangeRequest, i, null), continuation);
    }

    public final ArchiveByteRangeResult validatePartialResponse(Response response, ArchiveByteRangeRequest archiveByteRangeRequest, int i, Function1<? super InputStream, Unit> function1) {
        if (response.code() != 206) {
            return new ArchiveByteRangeResult.Failure(ArchiveByteRangeErrorCode.HTTP_STATUS, Integer.valueOf(response.code()), null, 4, null);
        }
        String httpUrl = response.request().url().toString();
        if (!ArchiveRemoteNetworkPolicy.INSTANCE.isAllowedUrl(httpUrl, this.allowInsecureLoopback)) {
            return new ArchiveByteRangeResult.Failure(ArchiveByteRangeErrorCode.EFFECTIVE_URL_UNSAFE, null, null, 6, null);
        }
        String header$default = Response.header$default(response, "Content-Encoding", null, 2, null);
        if (header$default != null && !StringsKt.equals(header$default, "identity", true)) {
            return new ArchiveByteRangeResult.Failure(ArchiveByteRangeErrorCode.CONTENT_ENCODING_UNSUPPORTED, null, null, 6, null);
        }
        ParsedContentRange parseContentRange = parseContentRange(Response.header$default(response, "Content-Range", null, 2, null));
        if (parseContentRange == null) {
            return new ArchiveByteRangeResult.Failure(ArchiveByteRangeErrorCode.CONTENT_RANGE_INVALID, null, null, 6, null);
        }
        if (parseContentRange.getStart() != archiveByteRangeRequest.getStartInclusive() || parseContentRange.getEnd() != archiveByteRangeRequest.getEndInclusive() || parseContentRange.getTotal() != archiveByteRangeRequest.getExpectedArchiveSize()) {
            return new ArchiveByteRangeResult.Failure(ArchiveByteRangeErrorCode.CONTENT_RANGE_MISMATCH, null, null, 6, null);
        }
        ResponseBody body = response.body();
        long contentLength = body.contentLength();
        if (contentLength >= 0 && contentLength != i) {
            return new ArchiveByteRangeResult.Failure(ArchiveByteRangeErrorCode.BODY_LENGTH_MISMATCH, null, null, 6, null);
        }
        StrongEtag parse = StrongEtag.Companion.parse(Response.header$default(response, "ETag", null, 2, null));
        if (function1 != null) {
            InputStream byteStream = body.byteStream();
            try {
                InputStream inputStream = byteStream;
                LimitedInputStream limitedInputStream = new LimitedInputStream(inputStream, i);
                function1.invoke(limitedInputStream);
                if (limitedInputStream.getRemaining() == 0 && inputStream.read() == -1) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(byteStream, null);
                    return new ArchiveByteRangeResult.Success(new ArchiveByteRangeResponse(new byte[0], parse, httpUrl));
                }
                ArchiveByteRangeResult.Failure failure = new ArchiveByteRangeResult.Failure(ArchiveByteRangeErrorCode.BODY_LENGTH_MISMATCH, null, null, 6, null);
                CloseableKt.closeFinally(byteStream, null);
                return failure;
            } finally {
            }
        } else {
            byte[] readExactly = readExactly(body.byteStream(), i);
            if (readExactly == null) {
                return new ArchiveByteRangeResult.Failure(ArchiveByteRangeErrorCode.BODY_LENGTH_MISMATCH, null, null, 6, null);
            }
            return new ArchiveByteRangeResult.Success(new ArchiveByteRangeResponse(readExactly, parse, httpUrl));
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/OkHttpArchiveByteRangeSource$ArchiveHttpHop;", "", "Redirect", "Terminal", "Lcom/arizona/launcher/updater/archive/orchestrator/OkHttpArchiveByteRangeSource$ArchiveHttpHop$Redirect;", "Lcom/arizona/launcher/updater/archive/orchestrator/OkHttpArchiveByteRangeSource$ArchiveHttpHop$Terminal;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private interface ArchiveHttpHop {

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/OkHttpArchiveByteRangeSource$ArchiveHttpHop$Redirect;", "Lcom/arizona/launcher/updater/archive/orchestrator/OkHttpArchiveByteRangeSource$ArchiveHttpHop;", "fromUrl", "", FirebaseAnalytics.Param.LOCATION, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFromUrl", "()Ljava/lang/String;", "getLocation", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Redirect implements ArchiveHttpHop {
            public static final int $stable = 0;
            private final String fromUrl;
            private final String location;

            public static Redirect copy$default(Redirect redirect, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = redirect.fromUrl;
                }
                if ((i & 2) != 0) {
                    str2 = redirect.location;
                }
                return redirect.copy(str, str2);
            }

            public final String component1() {
                return this.fromUrl;
            }

            public final String component2() {
                return this.location;
            }

            public final Redirect copy(String fromUrl, String str) {
                Intrinsics.checkNotNullParameter(fromUrl, "fromUrl");
                return new Redirect(fromUrl, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Redirect) {
                    Redirect redirect = (Redirect) obj;
                    return Intrinsics.areEqual(this.fromUrl, redirect.fromUrl) && Intrinsics.areEqual(this.location, redirect.location);
                }
                return false;
            }

            public int hashCode() {
                int hashCode = this.fromUrl.hashCode() * 31;
                String str = this.location;
                return hashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                String str = this.fromUrl;
                return "Redirect(fromUrl=" + str + ", location=" + this.location + ")";
            }

            public Redirect(String fromUrl, String str) {
                Intrinsics.checkNotNullParameter(fromUrl, "fromUrl");
                this.fromUrl = fromUrl;
                this.location = str;
            }

            public final String getFromUrl() {
                return this.fromUrl;
            }

            public final String getLocation() {
                return this.location;
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0012"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/OkHttpArchiveByteRangeSource$ArchiveHttpHop$Terminal;", "Lcom/arizona/launcher/updater/archive/orchestrator/OkHttpArchiveByteRangeSource$ArchiveHttpHop;", "result", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeResult;", "<init>", "(Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeResult;)V", "getResult", "()Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Terminal implements ArchiveHttpHop {
            public static final int $stable = 8;
            private final ArchiveByteRangeResult result;

            public static Terminal copy$default(Terminal terminal, ArchiveByteRangeResult archiveByteRangeResult, int i, Object obj) {
                if ((i & 1) != 0) {
                    archiveByteRangeResult = terminal.result;
                }
                return terminal.copy(archiveByteRangeResult);
            }

            public final ArchiveByteRangeResult component1() {
                return this.result;
            }

            public final Terminal copy(ArchiveByteRangeResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                return new Terminal(result);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Terminal) && Intrinsics.areEqual(this.result, ((Terminal) obj).result);
            }

            public int hashCode() {
                return this.result.hashCode();
            }

            public String toString() {
                return "Terminal(result=" + this.result + ")";
            }

            public Terminal(ArchiveByteRangeResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.result = result;
            }

            public final ArchiveByteRangeResult getResult() {
                return this.result;
            }
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/OkHttpArchiveByteRangeSource$LimitedInputStream;", "Ljava/io/InputStream;", "delegate", "expectedBytes", "", "<init>", "(Ljava/io/InputStream;J)V", "value", "remaining", "getRemaining", "()J", "read", "", "buffer", "", TypedValues.CycleType.S_WAVE_OFFSET, "length", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class LimitedInputStream extends InputStream {
        private final InputStream delegate;
        private long remaining;

        public LimitedInputStream(InputStream delegate, long j) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.delegate = delegate;
            this.remaining = j;
        }

        public final long getRemaining() {
            return this.remaining;
        }

        @Override
        public int read() {
            int read;
            if (this.remaining > 0 && (read = this.delegate.read()) >= 0) {
                this.remaining--;
                return read;
            }
            return -1;
        }

        @Override
        public int read(byte[] buffer, int i, int i2) {
            Intrinsics.checkNotNullParameter(buffer, "buffer");
            long j = this.remaining;
            if (j <= 0 || i2 <= 0) {
                return j <= 0 ? -1 : 0;
            }
            int read = this.delegate.read(buffer, i, (int) Math.min(i2, j));
            if (read < 0) {
                return -1;
            }
            this.remaining -= read;
            return read;
        }
    }

    private final byte[] readExactly(InputStream inputStream, int i) {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int read = inputStream.read(bArr, i2, i - i2);
            if (read < 0) {
                return null;
            }
            if (read != 0) {
                i2 += read;
            }
        }
        if (inputStream.read() == -1) {
            return bArr;
        }
        return null;
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/OkHttpArchiveByteRangeSource$ParsedContentRange;", "", TtmlNode.START, "", TtmlNode.END, UpdateServiceContract.BundleKey.TOTAL, "<init>", "(JJJ)V", "getStart", "()J", "getEnd", "getTotal", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class ParsedContentRange {
        private final long end;
        private final long start;
        private final long total;

        public static ParsedContentRange copy$default(ParsedContentRange parsedContentRange, long j, long j2, long j3, int i, Object obj) {
            if ((i & 1) != 0) {
                j = parsedContentRange.start;
            }
            long j4 = j;
            if ((i & 2) != 0) {
                j2 = parsedContentRange.end;
            }
            long j5 = j2;
            if ((i & 4) != 0) {
                j3 = parsedContentRange.total;
            }
            return parsedContentRange.copy(j4, j5, j3);
        }

        public final long component1() {
            return this.start;
        }

        public final long component2() {
            return this.end;
        }

        public final long component3() {
            return this.total;
        }

        public final ParsedContentRange copy(long j, long j2, long j3) {
            return new ParsedContentRange(j, j2, j3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ParsedContentRange) {
                ParsedContentRange parsedContentRange = (ParsedContentRange) obj;
                return this.start == parsedContentRange.start && this.end == parsedContentRange.end && this.total == parsedContentRange.total;
            }
            return false;
        }

        public int hashCode() {
            return (((Long.hashCode(this.start) * 31) + Long.hashCode(this.end)) * 31) + Long.hashCode(this.total);
        }

        public String toString() {
            long j = this.start;
            long j2 = this.end;
            return "ParsedContentRange(start=" + j + ", end=" + j2 + ", total=" + this.total + ")";
        }

        public ParsedContentRange(long j, long j2, long j3) {
            this.start = j;
            this.end = j2;
            this.total = j3;
        }

        public final long getEnd() {
            return this.end;
        }

        public final long getStart() {
            return this.start;
        }

        public final long getTotal() {
            return this.total;
        }
    }

    private final ParsedContentRange parseContentRange(String str) {
        Long longOrNull;
        Regex regex = CONTENT_RANGE;
        String obj = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        if (obj == null) {
            obj = "";
        }
        MatchResult matchEntire = regex.matchEntire(obj);
        if (matchEntire != null && (longOrNull = StringsKt.toLongOrNull(matchEntire.getGroupValues().get(1))) != null) {
            long longValue = longOrNull.longValue();
            Long longOrNull2 = StringsKt.toLongOrNull(matchEntire.getGroupValues().get(2));
            if (longOrNull2 != null) {
                long longValue2 = longOrNull2.longValue();
                Long longOrNull3 = StringsKt.toLongOrNull(matchEntire.getGroupValues().get(3));
                if (longOrNull3 != null) {
                    long longValue3 = longOrNull3.longValue();
                    if (longValue >= 0 && longValue2 >= longValue && longValue3 > longValue2) {
                        return new ParsedContentRange(longValue, longValue2, longValue3);
                    }
                }
            }
        }
        return null;
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/OkHttpArchiveByteRangeSource$Companion;", "", "<init>", "()V", "HTTP_PARTIAL_CONTENT", "", "MAX_REDIRECT_HOPS", "MAX_RANGE_BODY_BYTES", "", "CALL_TIMEOUT_SECONDS", "REDIRECT_HTTP_STATUSES", "", "getREDIRECT_HTTP_STATUSES", "()Ljava/util/Set;", "CONTENT_RANGE", "Lkotlin/text/Regex;", "getCONTENT_RANGE", "()Lkotlin/text/Regex;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<Integer> getREDIRECT_HTTP_STATUSES() {
            return OkHttpArchiveByteRangeSource.REDIRECT_HTTP_STATUSES;
        }

        public final Regex getCONTENT_RANGE() {
            return OkHttpArchiveByteRangeSource.CONTENT_RANGE;
        }
    }

    public final <T> Object executeCancellable(final Call call, Function1<? super Response, ? extends T> function1, Continuation<? super T> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() {
            @Override
            public Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            public final void invoke2(Throwable th) {
                Call.this.cancel();
            }
        });
        try {
            Response execute = call.execute();
            T invoke = function1.invoke(execute);
            CloseableKt.closeFinally(execute, null);
            if (cancellableContinuationImpl2.isActive()) {
                Result.Companion companion = Result.Companion;
                cancellableContinuationImpl2.resumeWith(Result.m9987constructorimpl(invoke));
            }
        } catch (Throwable th) {
            if (cancellableContinuationImpl2.isActive()) {
                Result.Companion companion2 = Result.Companion;
                cancellableContinuationImpl2.resumeWith(Result.m9987constructorimpl(ResultKt.createFailure(th)));
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}

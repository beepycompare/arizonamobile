package com.arizona.launcher.updater.http;

import com.arizona.launcher.updater.http.UpdateMetadataHttpResult;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u000eR\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, d2 = {"Lcom/arizona/launcher/updater/http/UpdateMetadataFetcher;", "Lcom/arizona/launcher/updater/http/UpdateMetadataRequest;", "firstAttempt", "retryAttempt", "<init>", "(Lcom/arizona/launcher/updater/http/UpdateMetadataRequest;Lcom/arizona/launcher/updater/http/UpdateMetadataRequest;)V", "get", "Lcom/arizona/launcher/updater/http/UpdateMetadataHttpResult;", ImagesContract.URL, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldRetry", "", "result", "shouldRetry$app", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class UpdateMetadataFetcher implements UpdateMetadataRequest {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private static final long FIRST_TIMEOUT_SECONDS = 10;
    private static final long RETRY_TIMEOUT_SECONDS = 20;
    private final UpdateMetadataRequest firstAttempt;
    private final UpdateMetadataRequest retryAttempt;

    public UpdateMetadataFetcher(UpdateMetadataRequest firstAttempt, UpdateMetadataRequest retryAttempt) {
        Intrinsics.checkNotNullParameter(firstAttempt, "firstAttempt");
        Intrinsics.checkNotNullParameter(retryAttempt, "retryAttempt");
        this.firstAttempt = firstAttempt;
        this.retryAttempt = retryAttempt;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object get(java.lang.String r6, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.http.UpdateMetadataHttpResult> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.arizona.launcher.updater.http.UpdateMetadataFetcher$get$1
            if (r0 == 0) goto L14
            r0 = r7
            com.arizona.launcher.updater.http.UpdateMetadataFetcher$get$1 r0 = (com.arizona.launcher.updater.http.UpdateMetadataFetcher$get$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.arizona.launcher.updater.http.UpdateMetadataFetcher$get$1 r0 = new com.arizona.launcher.updater.http.UpdateMetadataFetcher$get$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r5 = r0.L$1
            com.arizona.launcher.updater.http.UpdateMetadataHttpResult r5 = (com.arizona.launcher.updater.http.UpdateMetadataHttpResult) r5
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r7)
            return r7
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L55
        L45:
            kotlin.ResultKt.throwOnFailure(r7)
            com.arizona.launcher.updater.http.UpdateMetadataRequest r7 = r5.firstAttempt
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.get(r6, r0)
            if (r7 != r1) goto L55
            goto L73
        L55:
            com.arizona.launcher.updater.http.UpdateMetadataHttpResult r7 = (com.arizona.launcher.updater.http.UpdateMetadataHttpResult) r7
            boolean r2 = r5.shouldRetry$app(r7)
            if (r2 == 0) goto L75
            com.arizona.launcher.updater.http.UpdateMetadataRequest r5 = r5.retryAttempt
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r2
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r5 = r5.get(r6, r0)
            if (r5 != r1) goto L74
        L73:
            return r1
        L74:
            return r5
        L75:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.http.UpdateMetadataFetcher.get(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean shouldRetry$app(UpdateMetadataHttpResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof UpdateMetadataHttpResult.Timeout) {
            return true;
        }
        if (result instanceof UpdateMetadataHttpResult.HttpError) {
            UpdateMetadataHttpResult.HttpError httpError = (UpdateMetadataHttpResult.HttpError) result;
            return httpError.getStatusCode() == 401 || httpError.getStatusCode() == 403;
        } else if (result instanceof UpdateMetadataHttpResult.NetworkError) {
            return ((UpdateMetadataHttpResult.NetworkError) result).getResponseStarted();
        } else {
            if ((result instanceof UpdateMetadataHttpResult.Success) || (result instanceof UpdateMetadataHttpResult.BodyTooLarge) || (result instanceof UpdateMetadataHttpResult.InvalidRequest)) {
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\n*\u00020\n2\u0006\u0010\f\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/arizona/launcher/updater/http/UpdateMetadataFetcher$Companion;", "", "<init>", "()V", "FIRST_TIMEOUT_SECONDS", "", "RETRY_TIMEOUT_SECONDS", "create", "Lcom/arizona/launcher/updater/http/UpdateMetadataFetcher;", "baseClient", "Lokhttp3/OkHttpClient;", "forMetadataTimeout", "timeoutSeconds", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final UpdateMetadataFetcher create(OkHttpClient baseClient) {
            Intrinsics.checkNotNullParameter(baseClient, "baseClient");
            return new UpdateMetadataFetcher(new UpdateMetadataHttpClient(forMetadataTimeout(baseClient, 10L), 0L, 2, null), new UpdateMetadataHttpClient(forMetadataTimeout(baseClient, 20L), 0L, 2, null));
        }

        private final OkHttpClient forMetadataTimeout(OkHttpClient okHttpClient, long j) {
            return okHttpClient.newBuilder().retryOnConnectionFailure(false).followSslRedirects(false).connectTimeout(j, TimeUnit.SECONDS).readTimeout(j, TimeUnit.SECONDS).writeTimeout(j, TimeUnit.SECONDS).build();
        }
    }
}

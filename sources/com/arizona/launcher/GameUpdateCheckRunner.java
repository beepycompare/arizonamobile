package com.arizona.launcher;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizona.launcher.updater.http.UpdateMetadataRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\\\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u0012!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u000b¢\u0006\u0004\b\u0010\u0010\u0011J®\u0001\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u000b2\u001a\b\u0002\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000f0\u001b2F\u0010\u001d\u001aB\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b( \u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001eH\u0086@¢\u0006\u0002\u0010#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0000¨\u0006$"}, d2 = {"Lcom/arizona/launcher/GameUpdateCheckRunner;", "", TtmlNode.TAG_METADATA, "Lcom/arizona/launcher/updater/http/UpdateMetadataRequest;", "isOnline", "Lkotlin/Function0;", "", "isNetworkValidated", "currentServer", "", "markCurrentServerUnreachable", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "failedServer", "", "<init>", "(Lcom/arizona/launcher/updater/http/UpdateMetadataRequest;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "run", "Lcom/arizona/launcher/GameUpdateCheckRunResult;", "initialServer", "mirrorCount", "", "metadataFileName", "isCurrent", "onMetadataLoaded", "onMirrorRetry", "Lkotlin/Function2;", "Lcom/arizona/launcher/GameUpdateMirrorRetryReason;", "prepare", "Lkotlin/Function3;", "responseBody", "serverBaseUrl", "Lkotlin/coroutines/Continuation;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdateCheckDecision;", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GameUpdateCheckRunner {
    public static final int $stable = 8;
    private final Function0<String> currentServer;
    private final Function0<Boolean> isNetworkValidated;
    private final Function0<Boolean> isOnline;
    private final Function1<String, Unit> markCurrentServerUnreachable;
    private final UpdateMetadataRequest metadata;

    public GameUpdateCheckRunner(UpdateMetadataRequest metadata, Function0<Boolean> isOnline, Function0<Boolean> isNetworkValidated, Function0<String> currentServer, Function1<? super String, Unit> markCurrentServerUnreachable) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(isOnline, "isOnline");
        Intrinsics.checkNotNullParameter(isNetworkValidated, "isNetworkValidated");
        Intrinsics.checkNotNullParameter(currentServer, "currentServer");
        Intrinsics.checkNotNullParameter(markCurrentServerUnreachable, "markCurrentServerUnreachable");
        this.metadata = metadata;
        this.isOnline = isOnline;
        this.isNetworkValidated = isNetworkValidated;
        this.currentServer = currentServer;
        this.markCurrentServerUnreachable = markCurrentServerUnreachable;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object run(java.lang.String r18, int r19, java.lang.String r20, kotlin.jvm.functions.Function0<java.lang.Boolean> r21, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r22, kotlin.jvm.functions.Function2<? super java.lang.String, ? super com.arizona.launcher.GameUpdateMirrorRetryReason, kotlin.Unit> r23, kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.String, ? super kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateCheckDecision>, ? extends java.lang.Object> r24, kotlin.coroutines.Continuation<? super com.arizona.launcher.GameUpdateCheckRunResult> r25) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.GameUpdateCheckRunner.run(java.lang.String, int, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object run$default(GameUpdateCheckRunner gameUpdateCheckRunner, String str, int i, String str2, Function0 function0, Function1 function1, Function2 function2, Function3 function3, Continuation continuation, int i2, Object obj) {
        Function1 function12 = function1;
        if ((i2 & 16) != 0) {
            function12 = new Function1() {
                @Override
                public final Object invoke(Object obj2) {
                    return GameUpdateCheckRunner.run$lambda$0((String) obj2);
                }
            };
        }
        return gameUpdateCheckRunner.run(str, i, str2, function0, function12, (i2 & 32) != 0 ? new Function2() {
            @Override
            public final Object invoke(Object obj2, Object obj3) {
                return GameUpdateCheckRunner.run$lambda$1((String) obj2, (GameUpdateMirrorRetryReason) obj3);
            }
        } : function2, function3, continuation);
    }

    static final Unit run$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    static final Unit run$lambda$1(String str, GameUpdateMirrorRetryReason gameUpdateMirrorRetryReason) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(gameUpdateMirrorRetryReason, "<unused var>");
        return Unit.INSTANCE;
    }
}

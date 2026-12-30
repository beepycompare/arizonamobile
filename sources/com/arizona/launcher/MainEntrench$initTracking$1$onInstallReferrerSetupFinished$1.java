package com.arizona.launcher;

import android.content.SharedPreferences;
import com.android.installreferrer.api.InstallReferrerClient;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.MainEntrench$initTracking$1$onInstallReferrerSetupFinished$1", f = "MainEntrench.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class MainEntrench$initTracking$1$onInstallReferrerSetupFinished$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final long $installedAt;
    final InstallReferrerClient $referrerClient;
    final SharedPreferences $referrerPrefs;
    int label;
    final MainEntrench this$0;

    MainEntrench$initTracking$1$onInstallReferrerSetupFinished$1(MainEntrench mainEntrench, InstallReferrerClient installReferrerClient, SharedPreferences sharedPreferences, long j, Continuation<? super MainEntrench$initTracking$1$onInstallReferrerSetupFinished$1> continuation) {
        super(2, continuation);
        this.this$0 = mainEntrench;
        this.$referrerClient = installReferrerClient;
        this.$referrerPrefs = sharedPreferences;
        this.$installedAt = j;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainEntrench$initTracking$1$onInstallReferrerSetupFinished$1(this.this$0, this.$referrerClient, this.$referrerPrefs, this.$installedAt, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainEntrench$initTracking$1$onInstallReferrerSetupFinished$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MainEntrench mainEntrench = this.this$0;
        InstallReferrerClient installReferrerClient = this.$referrerClient;
        Intrinsics.checkNotNull(installReferrerClient);
        SharedPreferences sharedPreferences = this.$referrerPrefs;
        Intrinsics.checkNotNull(sharedPreferences);
        mainEntrench.obtainReferrerDetails(installReferrerClient, sharedPreferences, this.$installedAt);
        return Unit.INSTANCE;
    }
}

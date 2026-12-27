package com.miami.game.core.design.system.component.background;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$start$1", f = "BackgroundManager.kt", i = {}, l = {102, 103}, m = "invokeSuspend", n = {}, nl = {103, -1}, s = {}, v = 2)
final class LauncherBackgroundWriter$start$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final Job $initialJob;
    int label;

    LauncherBackgroundWriter$start$1(Job job, Continuation<? super LauncherBackgroundWriter$start$1> continuation) {
        super(2, continuation);
        this.$initialJob = job;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LauncherBackgroundWriter$start$1(this.$initialJob, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LauncherBackgroundWriter$start$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 == r2) goto L16
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L16:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L45
        L1a:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L2f
        L1e:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.Job r5 = r4.$initialJob
            r1 = r4
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r4.label = r3
            java.lang.Object r5 = r5.join(r1)
            if (r5 != r0) goto L2f
            goto L44
        L2f:
            com.miami.game.core.connection.resolver.FirebaseConfigHelper r5 = com.miami.game.core.connection.resolver.FirebaseConfigHelper.INSTANCE
            kotlinx.coroutines.flow.SharedFlow r5 = r5.getRemoteConfigUpdates()
            com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$start$1$1<T> r1 = new kotlinx.coroutines.flow.FlowCollector() {
                static {
                    /*
                        com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$start$1$1 r0 = new com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$start$1$1
                        r0.<init>()

                        // error: 0x0005: SPUT  (r0 I:com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$start$1$1<T>) com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$start$1.1.INSTANCE com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$start$1$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$start$1.AnonymousClass1.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$start$1.AnonymousClass1.<init>():void");
                }

                @Override
                public java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    /*
                        r0 = this;
                        java.util.Set r1 = (java.util.Set) r1
                        java.lang.Object r0 = r0.emit(r1, r2)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$start$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }

                public final java.lang.Object emit(java.util.Set<java.lang.String> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    /*
                        r0 = this;
                        java.lang.StringBuilder r0 = new java.lang.StringBuilder
                        java.lang.String r2 = "remote config activated keys="
                        r0.<init>(r2)
                        java.lang.StringBuilder r0 = r0.append(r1)
                        java.lang.String r1 = "; reread current background spec"
                        java.lang.StringBuilder r0 = r0.append(r1)
                        java.lang.String r0 = r0.toString()
                        java.lang.String r1 = "LauncherBgWriter"
                        android.util.Log.d(r1, r0)
                        com.miami.game.core.design.system.component.background.LauncherBackgroundWriter r0 = com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.INSTANCE
                        r0.refresh()
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$start$1.AnonymousClass1.emit(java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            r3 = r4
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r4.label = r2
            java.lang.Object r4 = r5.collect(r1, r3)
            if (r4 != r0) goto L45
        L44:
            return r0
        L45:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$start$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

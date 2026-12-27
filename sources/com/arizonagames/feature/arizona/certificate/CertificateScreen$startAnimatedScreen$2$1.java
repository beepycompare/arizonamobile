package com.arizonagames.feature.arizona.certificate;

import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizonagames.feature.arizona.certificate.CertificateScreen$startAnimatedScreen$2$1", f = "CertificateScreen.kt", i = {0, 0}, l = {133}, m = "invokeSuspend", n = {"$this$launch", "currentZoom"}, nl = {TsExtractor.TS_STREAM_TYPE_SPLICE_INFO}, s = {"L$0", "F$0"}, v = 2)
final class CertificateScreen$startAnimatedScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final MainInfo $it;
    final float $zoomBase;
    final float $zoomMax;
    final float $zoomTick;
    float F$0;
    private Object L$0;
    int label;
    final CertificateScreen this$0;

    CertificateScreen$startAnimatedScreen$2$1(float f, float f2, float f3, CertificateScreen certificateScreen, MainInfo mainInfo, Continuation<? super CertificateScreen$startAnimatedScreen$2$1> continuation) {
        super(2, continuation);
        this.$zoomMax = f;
        this.$zoomBase = f2;
        this.$zoomTick = f3;
        this.this$0 = certificateScreen;
        this.$it = mainInfo;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CertificateScreen$startAnimatedScreen$2$1 certificateScreen$startAnimatedScreen$2$1 = new CertificateScreen$startAnimatedScreen$2$1(this.$zoomMax, this.$zoomBase, this.$zoomTick, this.this$0, this.$it, continuation);
        certificateScreen$startAnimatedScreen$2$1.L$0 = obj;
        return certificateScreen$startAnimatedScreen$2$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CertificateScreen$startAnimatedScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r6.label
            r3 = 1
            if (r2 == 0) goto L1d
            if (r2 != r3) goto L15
            float r2 = r6.F$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L41
        L15:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1d:
            kotlin.ResultKt.throwOnFailure(r7)
            float r7 = r6.$zoomMax
            r2 = r7
        L23:
            boolean r7 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
            if (r7 == 0) goto L61
            float r7 = r6.$zoomBase
            int r7 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r7 <= 0) goto L61
            r7 = r6
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r6.L$0 = r0
            r6.F$0 = r2
            r6.label = r3
            r4 = 5
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r7)
            if (r7 != r1) goto L41
            return r1
        L41:
            float r7 = r6.$zoomTick
            float r2 = r2 - r7
            com.arizonagames.feature.arizona.certificate.CertificateScreen r7 = r6.this$0
            ru.mrlargha.commonui.elements.items3d.ItemScene r7 = r7.getScene()
            com.arizonagames.feature.arizona.certificate.MainInfo r4 = r6.$it
            com.arizonagames.feature.arizona.certificate.ObjectViewer r4 = r4.getObjectViewer()
            com.arizonagames.feature.arizona.certificate.ObjectModel r4 = r4.getObjectModel()
            int r4 = r4.getId()
            r7.scaleModel(r4, r2)
            float r7 = r6.$zoomBase
            int r7 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r7 > 0) goto L23
        L61:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.certificate.CertificateScreen$startAnimatedScreen$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

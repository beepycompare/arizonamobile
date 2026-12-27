package com.arizonagames.feature.arizona.imageviewer;

import com.arizonagames.feature.arizona.imageviewer.databinding.ArizonaImageViewerBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizonagames.feature.arizona.imageviewer.ArizonaImageViewerView$loadWelcomeBanners$1", f = "ArizonaImageViewerView.kt", i = {1, 2}, l = {86, 87, 94}, m = "invokeSuspend", n = {"loadedItems", "error"}, nl = {87, 90, 98}, s = {"L$0", "L$0"}, v = 2)
final class ArizonaImageViewerView$loadWelcomeBanners$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final ArizonaImageViewerView this$0;

    ArizonaImageViewerView$loadWelcomeBanners$1(ArizonaImageViewerView arizonaImageViewerView, Continuation<? super ArizonaImageViewerView$loadWelcomeBanners$1> continuation) {
        super(2, continuation);
        this.this$0 = arizonaImageViewerView;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArizonaImageViewerView$loadWelcomeBanners$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ArizonaImageViewerView$loadWelcomeBanners$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L31
            if (r1 == r5) goto L2b
            if (r1 == r4) goto L23
            if (r1 != r3) goto L1b
            java.lang.Object r7 = r7.L$0
            java.lang.Exception r7 = (java.lang.Exception) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L94
        L1b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L23:
            java.lang.Object r1 = r7.L$0
            java.util.List r1 = (java.util.List) r1
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            goto L94
        L2b:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            goto L46
        L2f:
            r8 = move-exception
            goto L69
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            com.arizonagames.feature.arizona.imageviewer.ArizonaImageViewerView r8 = r7.this$0     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            com.arizonagames.feature.arizona.imageviewer.WelcomeBannersRepository r8 = com.arizonagames.feature.arizona.imageviewer.ArizonaImageViewerView.access$getWelcomeBannersRepository(r8)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            r7.label = r5     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            java.lang.Object r8 = r8.load(r1)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            if (r8 != r0) goto L46
            goto L93
        L46:
            java.util.List r8 = (java.util.List) r8     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            com.arizonagames.feature.arizona.imageviewer.ArizonaImageViewerView$loadWelcomeBanners$1$1 r5 = new com.arizonagames.feature.arizona.imageviewer.ArizonaImageViewerView$loadWelcomeBanners$1$1     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            com.arizonagames.feature.arizona.imageviewer.ArizonaImageViewerView r6 = r7.this$0     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            r5.<init>(r6, r8, r2)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            r7.L$0 = r8     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            r7.label = r4     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r5, r6)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L97
            if (r7 != r0) goto L94
            goto L93
        L69:
            java.lang.String r1 = "Unable to load welcome banners"
            r4 = r8
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.String r5 = "ArizonaImageViewer"
            android.util.Log.e(r5, r1, r4)
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            com.arizonagames.feature.arizona.imageviewer.ArizonaImageViewerView$loadWelcomeBanners$1$2 r4 = new com.arizonagames.feature.arizona.imageviewer.ArizonaImageViewerView$loadWelcomeBanners$1$2
            com.arizonagames.feature.arizona.imageviewer.ArizonaImageViewerView r5 = r7.this$0
            r4.<init>(r5, r2)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r2 = r7
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r4, r2)
            if (r7 != r0) goto L94
        L93:
            return r0
        L94:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L97:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.imageviewer.ArizonaImageViewerView$loadWelcomeBanners$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "com.arizonagames.feature.arizona.imageviewer.ArizonaImageViewerView$loadWelcomeBanners$1$1", f = "ArizonaImageViewerView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final List<String> $loadedItems;
        int label;
        final ArizonaImageViewerView this$0;

        AnonymousClass1(ArizonaImageViewerView arizonaImageViewerView, List<String> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = arizonaImageViewerView;
            this.$loadedItems = list;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$loadedItems, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.submitImageUrls(this.$loadedItems);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "com.arizonagames.feature.arizona.imageviewer.ArizonaImageViewerView$loadWelcomeBanners$1$2", f = "ArizonaImageViewerView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final ArizonaImageViewerView this$0;

        AnonymousClass2(ArizonaImageViewerView arizonaImageViewerView, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = arizonaImageViewerView;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            ArizonaImageViewerBinding arizonaImageViewerBinding;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                arizonaImageViewerBinding = this.this$0.binding;
                arizonaImageViewerBinding.contentLoader.setVisibility(8);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

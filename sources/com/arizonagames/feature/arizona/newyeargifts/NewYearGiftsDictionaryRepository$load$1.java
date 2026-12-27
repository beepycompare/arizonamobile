package com.arizonagames.feature.arizona.newyeargifts;

import androidx.media3.extractor.ts.TsExtractor;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsDictionaryRepository$load$1", f = "NewYearGiftsDictionary.kt", i = {1}, l = {120, 127}, m = "invokeSuspend", n = {"dictionary"}, nl = {TsExtractor.TS_STREAM_TYPE_DTS, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO}, s = {"L$0"}, v = 2)
final class NewYearGiftsDictionaryRepository$load$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final NewYearGiftsDictionaryApi $api;
    final int $requestServerId;
    Object L$0;
    int label;

    NewYearGiftsDictionaryRepository$load$1(NewYearGiftsDictionaryApi newYearGiftsDictionaryApi, int i, Continuation<? super NewYearGiftsDictionaryRepository$load$1> continuation) {
        super(2, continuation);
        this.$api = newYearGiftsDictionaryApi;
        this.$requestServerId = i;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewYearGiftsDictionaryRepository$load$1(this.$api, this.$requestServerId, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NewYearGiftsDictionaryRepository$load$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L25
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r5 = r5.L$0
            com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsDictionary r5 = (com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsDictionary) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L72
        L17:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1f:
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L75
            goto L36
        L23:
            r6 = move-exception
            goto L49
        L25:
            kotlin.ResultKt.throwOnFailure(r6)
            com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsDictionaryApi r6 = r5.$api     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L75
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L75
            r5.label = r3     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L75
            java.lang.Object r6 = r6.get(r1)     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L75
            if (r6 != r0) goto L36
            goto L71
        L36:
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L75
            java.lang.Object r6 = kotlin.collections.CollectionsKt.firstOrNull(r6)     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L75
            com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsDictionaryDto r6 = (com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsDictionaryDto) r6     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L75
            if (r6 == 0) goto L52
            int r1 = r5.$requestServerId     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L75
            com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsDictionary$Companion r3 = com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsDictionary.Companion     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L75
            com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsDictionary r6 = r3.from(r6, r1)     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L75
            goto L53
        L49:
            java.lang.String r1 = "Unable to load newyear_tree"
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            java.lang.String r3 = "NewYearGiftsDictionary"
            android.util.Log.e(r3, r1, r6)
        L52:
            r6 = r4
        L53:
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsDictionaryRepository$load$1$1 r3 = new com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsDictionaryRepository$load$1$1
            r3.<init>(r6, r4)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r5.L$0 = r6
            r5.label = r2
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r4)
            if (r5 != r0) goto L72
        L71:
            return r0
        L72:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L75:
            r5 = move-exception
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsDictionaryRepository$load$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsDictionaryRepository$load$1$1", f = "NewYearGiftsDictionary.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final NewYearGiftsDictionary $dictionary;
        int label;

        AnonymousClass1(NewYearGiftsDictionary newYearGiftsDictionary, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$dictionary = newYearGiftsDictionary;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$dictionary, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            List list;
            List list2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$dictionary != null) {
                NewYearGiftsDictionaryRepository newYearGiftsDictionaryRepository = NewYearGiftsDictionaryRepository.INSTANCE;
                NewYearGiftsDictionaryRepository.cached = this.$dictionary;
            }
            NewYearGiftsDictionaryRepository newYearGiftsDictionaryRepository2 = NewYearGiftsDictionaryRepository.INSTANCE;
            NewYearGiftsDictionaryRepository.isLoading = false;
            list = NewYearGiftsDictionaryRepository.callbacks;
            List<Function1> list3 = CollectionsKt.toList(list);
            list2 = NewYearGiftsDictionaryRepository.callbacks;
            list2.clear();
            NewYearGiftsDictionary newYearGiftsDictionary = this.$dictionary;
            for (Function1 function1 : list3) {
                function1.invoke(newYearGiftsDictionary);
            }
            return Unit.INSTANCE;
        }
    }
}

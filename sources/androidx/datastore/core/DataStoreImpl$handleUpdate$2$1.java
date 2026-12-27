package androidx.datastore.core;

import androidx.datastore.core.Message;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$handleUpdate$2$1", f = "DataStoreImpl.kt", i = {}, l = {256, 262, 265}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class DataStoreImpl$handleUpdate$2$1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
    final DataStoreImpl<T> $this_runCatching;
    final Message.Update<T> $update;
    int label;

    DataStoreImpl$handleUpdate$2$1(DataStoreImpl<T> dataStoreImpl, Message.Update<T> update, Continuation<? super DataStoreImpl$handleUpdate$2$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = dataStoreImpl;
        this.$update = update;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DataStoreImpl$handleUpdate$2$1(this.$this_runCatching, this.$update, continuation);
    }

    @Override
    public Object invoke(CoroutineScope coroutineScope, Object obj) {
        return invoke(coroutineScope, (Continuation) ((Continuation) obj));
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
        return ((DataStoreImpl$handleUpdate$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L26
            if (r1 == r4) goto L22
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r6)
            return r6
        L15:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1d:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L92
        L22:
            kotlin.ResultKt.throwOnFailure(r6)
            return r6
        L26:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.datastore.core.DataStoreImpl<T> r6 = r5.$this_runCatching
            androidx.datastore.core.DataStoreInMemoryCache r6 = androidx.datastore.core.DataStoreImpl.access$getInMemoryCache$p(r6)
            androidx.datastore.core.State r6 = r6.getCurrentState()
            boolean r1 = r6 instanceof androidx.datastore.core.Data
            if (r1 == 0) goto L52
            androidx.datastore.core.DataStoreImpl<T> r6 = r5.$this_runCatching
            androidx.datastore.core.Message$Update<T> r1 = r5.$update
            kotlin.jvm.functions.Function2 r1 = r1.getTransform()
            androidx.datastore.core.Message$Update<T> r2 = r5.$update
            kotlin.coroutines.CoroutineContext r2 = r2.getCallerContext()
            r3 = r5
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r5.label = r4
            java.lang.Object r5 = androidx.datastore.core.DataStoreImpl.access$transformAndWrite(r6, r1, r2, r3)
            if (r5 != r0) goto L51
            goto Lab
        L51:
            return r5
        L52:
            boolean r1 = r6 instanceof androidx.datastore.core.ReadException
            if (r1 != 0) goto L7c
            boolean r1 = r6 instanceof androidx.datastore.core.UnInitialized
            if (r1 == 0) goto L5b
            goto L7c
        L5b:
            boolean r5 = r6 instanceof androidx.datastore.core.Final
            if (r5 != 0) goto L75
            boolean r5 = r6 instanceof androidx.datastore.core.NoValueDataState
            if (r5 == 0) goto L6f
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L6f:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L75:
            androidx.datastore.core.Final r6 = (androidx.datastore.core.Final) r6
            java.lang.Throwable r5 = r6.getFinalException()
            throw r5
        L7c:
            androidx.datastore.core.Message$Update<T> r1 = r5.$update
            androidx.datastore.core.State r1 = r1.getLastState()
            if (r6 != r1) goto Lad
            androidx.datastore.core.DataStoreImpl<T> r6 = r5.$this_runCatching
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r5.label = r3
            java.lang.Object r6 = androidx.datastore.core.DataStoreImpl.access$readAndInitOrPropagateAndThrowFailure(r6, r1)
            if (r6 != r0) goto L92
            goto Lab
        L92:
            androidx.datastore.core.DataStoreImpl<T> r6 = r5.$this_runCatching
            androidx.datastore.core.Message$Update<T> r1 = r5.$update
            kotlin.jvm.functions.Function2 r1 = r1.getTransform()
            androidx.datastore.core.Message$Update<T> r3 = r5.$update
            kotlin.coroutines.CoroutineContext r3 = r3.getCallerContext()
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r5.label = r2
            java.lang.Object r5 = androidx.datastore.core.DataStoreImpl.access$transformAndWrite(r6, r1, r3, r4)
            if (r5 != r0) goto Lac
        Lab:
            return r0
        Lac:
            return r5
        Lad:
            androidx.datastore.core.ReadException r6 = (androidx.datastore.core.ReadException) r6
            java.lang.Throwable r5 = r6.getReadException()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$handleUpdate$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

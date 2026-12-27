package androidx.datastore.core;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
@Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.datastore.core.FileReadScope$readData$2", f = "FileStorage.kt", i = {}, l = {162, 170}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class FileReadScope$readData$2<T> extends SuspendLambda implements Function1<Continuation<? super T>, Object> {
    Object L$0;
    int label;
    final FileReadScope<T> this$0;

    FileReadScope$readData$2(FileReadScope<T> fileReadScope, Continuation<? super FileReadScope$readData$2> continuation) {
        super(1, continuation);
        this.this$0 = fileReadScope;
    }

    @Override
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new FileReadScope$readData$2(this.this$0, continuation);
    }

    @Override
    public Object invoke(Object obj) {
        return invoke((Continuation) ((Continuation) obj));
    }

    public final Object invoke(Continuation<? super T> continuation) {
        return ((FileReadScope$readData$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L2d
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            java.lang.Object r0 = r7.L$0
            java.io.Closeable r0 = (java.io.Closeable) r0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L18
            goto L8f
        L18:
            r8 = move-exception
            goto L97
        L1b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L23:
            java.lang.Object r1 = r7.L$0
            java.io.Closeable r1 = (java.io.Closeable) r1
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L2b
            goto L54
        L2b:
            r8 = move-exception
            goto L58
        L2d:
            kotlin.ResultKt.throwOnFailure(r8)
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L5e
            androidx.datastore.core.FileReadScope<T> r1 = r7.this$0     // Catch: java.io.FileNotFoundException -> L5e
            java.io.File r1 = r1.getFile()     // Catch: java.io.FileNotFoundException -> L5e
            r8.<init>(r1)     // Catch: java.io.FileNotFoundException -> L5e
            r1 = r8
            java.io.Closeable r1 = (java.io.Closeable) r1     // Catch: java.io.FileNotFoundException -> L5e
            androidx.datastore.core.FileReadScope<T> r8 = r7.this$0     // Catch: java.io.FileNotFoundException -> L5e
            r5 = r1
            java.io.FileInputStream r5 = (java.io.FileInputStream) r5     // Catch: java.lang.Throwable -> L2b
            androidx.datastore.core.Serializer r8 = r8.getSerializer()     // Catch: java.lang.Throwable -> L2b
            java.io.InputStream r5 = (java.io.InputStream) r5     // Catch: java.lang.Throwable -> L2b
            r7.L$0 = r1     // Catch: java.lang.Throwable -> L2b
            r7.label = r3     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r8 = r8.readFrom(r5, r7)     // Catch: java.lang.Throwable -> L2b
            if (r8 != r0) goto L54
            goto L8c
        L54:
            kotlin.io.CloseableKt.closeFinally(r1, r4)     // Catch: java.io.FileNotFoundException -> L5e
            return r8
        L58:
            throw r8     // Catch: java.lang.Throwable -> L59
        L59:
            r3 = move-exception
            kotlin.io.CloseableKt.closeFinally(r1, r8)     // Catch: java.io.FileNotFoundException -> L5e
            throw r3     // Catch: java.io.FileNotFoundException -> L5e
        L5e:
            androidx.datastore.core.FileReadScope<T> r8 = r7.this$0
            java.io.File r8 = r8.getFile()
            boolean r8 = r8.exists()
            if (r8 == 0) goto Lb7
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L9d
            androidx.datastore.core.FileReadScope<T> r1 = r7.this$0     // Catch: java.lang.Exception -> L9d
            java.io.File r1 = r1.getFile()     // Catch: java.lang.Exception -> L9d
            r8.<init>(r1)     // Catch: java.lang.Exception -> L9d
            java.io.Closeable r8 = (java.io.Closeable) r8     // Catch: java.lang.Exception -> L9d
            androidx.datastore.core.FileReadScope<T> r1 = r7.this$0     // Catch: java.lang.Exception -> L9d
            r3 = r8
            java.io.FileInputStream r3 = (java.io.FileInputStream) r3     // Catch: java.lang.Throwable -> L93
            androidx.datastore.core.Serializer r1 = r1.getSerializer()     // Catch: java.lang.Throwable -> L93
            java.io.InputStream r3 = (java.io.InputStream) r3     // Catch: java.lang.Throwable -> L93
            r7.L$0 = r8     // Catch: java.lang.Throwable -> L93
            r7.label = r2     // Catch: java.lang.Throwable -> L93
            java.lang.Object r1 = r1.readFrom(r3, r7)     // Catch: java.lang.Throwable -> L93
            if (r1 != r0) goto L8d
        L8c:
            return r0
        L8d:
            r0 = r8
            r8 = r1
        L8f:
            kotlin.io.CloseableKt.closeFinally(r0, r4)     // Catch: java.lang.Exception -> L9d
            goto Lc1
        L93:
            r0 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
        L97:
            throw r8     // Catch: java.lang.Throwable -> L98
        L98:
            r1 = move-exception
            kotlin.io.CloseableKt.closeFinally(r0, r8)     // Catch: java.lang.Exception -> L9d
            throw r1     // Catch: java.lang.Exception -> L9d
        L9d:
            r8 = move-exception
            boolean r0 = r8 instanceof java.io.FileNotFoundException
            if (r0 == 0) goto Lb3
            androidx.datastore.core.FileReadScope<T> r7 = r7.this$0
            java.io.File r7 = r7.getFile()
            java.lang.String r7 = r7.getParent()
            java.lang.Exception r7 = androidx.datastore.core.DirectBootExceptionUtilKt.wrapExceptionIfDueToDirectBoot(r7, r8)
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            goto Lb6
        Lb3:
            r7 = r8
            java.lang.Throwable r7 = (java.lang.Throwable) r7
        Lb6:
            throw r7
        Lb7:
            androidx.datastore.core.FileReadScope<T> r7 = r7.this$0
            androidx.datastore.core.Serializer r7 = r7.getSerializer()
            java.lang.Object r8 = r7.getDefaultValue()
        Lc1:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.FileReadScope$readData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package androidx.room;

import android.os.CancellationSignal;
import androidx.room.CoroutinesRoom;
import androidx.room.coroutines.FlowUtil;
import androidx.sqlite.SQLiteConnection;
import java.util.concurrent.Callable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/room/CoroutinesRoom;", "", "<init>", "()V", "Companion", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CoroutinesRoom {
    public static final Companion Companion = new Companion(null);

    @Deprecated(message = "No longer called by generated implementation")
    @JvmStatic
    public static final <R> Flow<R> createFlow(RoomDatabase roomDatabase, boolean z, String[] strArr, Callable<R> callable) {
        return Companion.createFlow(roomDatabase, z, strArr, callable);
    }

    @Deprecated(message = "No longer called by generated implementation")
    @JvmStatic
    public static final <R> Object execute(RoomDatabase roomDatabase, boolean z, CancellationSignal cancellationSignal, Callable<R> callable, Continuation<? super R> continuation) {
        return Companion.execute(roomDatabase, z, cancellationSignal, callable, continuation);
    }

    @Deprecated(message = "No longer called by generated implementation")
    @JvmStatic
    public static final <R> Object execute(RoomDatabase roomDatabase, boolean z, Callable<R> callable, Continuation<? super R> continuation) {
        return Companion.execute(roomDatabase, z, callable, continuation);
    }

    private CoroutinesRoom() {
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000bH\u0087@¢\u0006\u0002\u0010\fJ<\u0010\u0004\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000bH\u0087@¢\u0006\u0002\u0010\u000fJJ\u0010\u0010\u001a\r\u0012\t\u0012\u0007H\u0005¢\u0006\u0002\b\u00120\u0011\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000bH\u0007¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/room/CoroutinesRoom$Companion;", "", "<init>", "()V", "execute", "R", "db", "Landroidx/room/RoomDatabase;", "inTransaction", "", "callable", "Ljava/util/concurrent/Callable;", "(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancellationSignal", "Landroid/os/CancellationSignal;", "(Landroidx/room/RoomDatabase;ZLandroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createFlow", "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/jvm/JvmSuppressWildcards;", "tableNames", "", "", "(Landroidx/room/RoomDatabase;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)Lkotlinx/coroutines/flow/Flow;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @kotlin.Deprecated(message = "No longer called by generated implementation")
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final <R> java.lang.Object execute(androidx.room.RoomDatabase r5, boolean r6, java.util.concurrent.Callable<R> r7, kotlin.coroutines.Continuation<? super R> r8) {
            /*
                r4 = this;
                boolean r0 = r8 instanceof androidx.room.CoroutinesRoom$Companion$execute$1
                if (r0 == 0) goto L14
                r0 = r8
                androidx.room.CoroutinesRoom$Companion$execute$1 r0 = (androidx.room.CoroutinesRoom$Companion$execute$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r4 = r0.label
                int r4 = r4 - r2
                r0.label = r4
                goto L19
            L14:
                androidx.room.CoroutinesRoom$Companion$execute$1 r0 = new androidx.room.CoroutinesRoom$Companion$execute$1
                r0.<init>(r4, r8)
            L19:
                java.lang.Object r4 = r0.result
                java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r0.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L3e
                if (r1 == r3) goto L35
                if (r1 != r2) goto L2d
                kotlin.ResultKt.throwOnFailure(r4)
                return r4
            L2d:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L35:
                java.lang.Object r5 = r0.L$0
                r7 = r5
                java.util.concurrent.Callable r7 = (java.util.concurrent.Callable) r7
                kotlin.ResultKt.throwOnFailure(r4)
                goto L5d
            L3e:
                kotlin.ResultKt.throwOnFailure(r4)
                boolean r4 = r5.isOpenInternal$room_runtime()
                if (r4 == 0) goto L52
                boolean r4 = r5.inTransaction()
                if (r4 == 0) goto L52
                java.lang.Object r4 = r7.call()
                return r4
            L52:
                r0.L$0 = r7
                r0.label = r3
                java.lang.Object r4 = androidx.room.util.DBUtil.getCoroutineContext(r5, r6, r0)
                if (r4 != r8) goto L5d
                goto L71
            L5d:
                kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
                androidx.room.CoroutinesRoom$Companion$execute$2 r5 = new androidx.room.CoroutinesRoom$Companion$execute$2
                r6 = 0
                r5.<init>(r7, r6)
                kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
                r0.L$0 = r6
                r0.label = r2
                java.lang.Object r4 = kotlinx.coroutines.BuildersKt.withContext(r4, r5, r0)
                if (r4 != r8) goto L72
            L71:
                return r8
            L72:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.CoroutinesRoom.Companion.execute(androidx.room.RoomDatabase, boolean, java.util.concurrent.Callable, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @kotlin.Deprecated(message = "No longer called by generated implementation")
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final <R> java.lang.Object execute(androidx.room.RoomDatabase r11, boolean r12, final android.os.CancellationSignal r13, java.util.concurrent.Callable<R> r14, kotlin.coroutines.Continuation<? super R> r15) {
            /*
                r10 = this;
                boolean r0 = r15 instanceof androidx.room.CoroutinesRoom$Companion$execute$3
                if (r0 == 0) goto L14
                r0 = r15
                androidx.room.CoroutinesRoom$Companion$execute$3 r0 = (androidx.room.CoroutinesRoom$Companion$execute$3) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r10 = r0.label
                int r10 = r10 - r2
                r0.label = r10
                goto L19
            L14:
                androidx.room.CoroutinesRoom$Companion$execute$3 r0 = new androidx.room.CoroutinesRoom$Companion$execute$3
                r0.<init>(r10, r15)
            L19:
                java.lang.Object r10 = r0.result
                java.lang.Object r15 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r0.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L57
                if (r1 == r3) goto L45
                if (r1 != r2) goto L3d
                java.lang.Object r11 = r0.L$3
                kotlin.coroutines.CoroutineContext r11 = (kotlin.coroutines.CoroutineContext) r11
                java.lang.Object r11 = r0.L$2
                java.util.concurrent.Callable r11 = (java.util.concurrent.Callable) r11
                java.lang.Object r11 = r0.L$1
                android.os.CancellationSignal r11 = (android.os.CancellationSignal) r11
                java.lang.Object r11 = r0.L$0
                androidx.room.RoomDatabase r11 = (androidx.room.RoomDatabase) r11
                kotlin.ResultKt.throwOnFailure(r10)
                return r10
            L3d:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L45:
                java.lang.Object r11 = r0.L$2
                r14 = r11
                java.util.concurrent.Callable r14 = (java.util.concurrent.Callable) r14
                java.lang.Object r11 = r0.L$1
                r13 = r11
                android.os.CancellationSignal r13 = (android.os.CancellationSignal) r13
                java.lang.Object r11 = r0.L$0
                androidx.room.RoomDatabase r11 = (androidx.room.RoomDatabase) r11
                kotlin.ResultKt.throwOnFailure(r10)
                goto L7a
            L57:
                kotlin.ResultKt.throwOnFailure(r10)
                boolean r10 = r11.isOpenInternal$room_runtime()
                if (r10 == 0) goto L6b
                boolean r10 = r11.inTransaction()
                if (r10 == 0) goto L6b
                java.lang.Object r10 = r14.call()
                return r10
            L6b:
                r0.L$0 = r11
                r0.L$1 = r13
                r0.L$2 = r14
                r0.label = r3
                java.lang.Object r10 = androidx.room.util.DBUtil.getCoroutineContext(r11, r12, r0)
                if (r10 != r15) goto L7a
                goto Lc5
            L7a:
                r5 = r10
                kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
                r0.L$0 = r11
                r0.L$1 = r13
                r0.L$2 = r14
                r0.L$3 = r5
                r0.label = r2
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                kotlinx.coroutines.CancellableContinuationImpl r10 = new kotlinx.coroutines.CancellableContinuationImpl
                kotlin.coroutines.Continuation r12 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)
                r10.<init>(r12, r3)
                r10.initCancellability()
                r12 = r10
                kotlinx.coroutines.CancellableContinuation r12 = (kotlinx.coroutines.CancellableContinuation) r12
                kotlinx.coroutines.CoroutineScope r4 = r11.getCoroutineScope()
                androidx.room.CoroutinesRoom$Companion$execute$4$job$1 r11 = new androidx.room.CoroutinesRoom$Companion$execute$4$job$1
                r1 = 0
                r11.<init>(r14, r12, r1)
                r7 = r11
                kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
                r8 = 2
                r9 = 0
                r6 = 0
                kotlinx.coroutines.Job r11 = kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
                androidx.room.CoroutinesRoom$Companion$execute$4$1 r14 = new androidx.room.CoroutinesRoom$Companion$execute$4$1
                r14.<init>()
                kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
                r12.invokeOnCancellation(r14)
                java.lang.Object r10 = r10.getResult()
                java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r10 != r11) goto Lc3
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
            Lc3:
                if (r10 != r15) goto Lc6
            Lc5:
                return r15
            Lc6:
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.CoroutinesRoom.Companion.execute(androidx.room.RoomDatabase, boolean, android.os.CancellationSignal, java.util.concurrent.Callable, kotlin.coroutines.Continuation):java.lang.Object");
        }

        static final Object createFlow$lambda$1(Callable callable, SQLiteConnection it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return callable.call();
        }

        @Deprecated(message = "No longer called by generated implementation")
        @JvmStatic
        public final <R> Flow<R> createFlow(RoomDatabase db, boolean z, String[] tableNames, final Callable<R> callable) {
            Intrinsics.checkNotNullParameter(db, "db");
            Intrinsics.checkNotNullParameter(tableNames, "tableNames");
            Intrinsics.checkNotNullParameter(callable, "callable");
            return FlowUtil.createFlow(db, z, tableNames, new Function1() {
                @Override
                public final Object invoke(Object obj) {
                    return CoroutinesRoom.Companion.createFlow$lambda$1(callable, (SQLiteConnection) obj);
                }
            });
        }
    }
}

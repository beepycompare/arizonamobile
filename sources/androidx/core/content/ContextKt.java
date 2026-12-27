package androidx.core.content;

import android.content.Context;
import android.content.IntentFilter;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u0003H\u0086\b¢\u0006\u0002\u0010\u0004\u001aQ\u0010\u0005\u001a\u00020\u0006*\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0003\u0010\u000b\u001a\u00020\f2\b\b\u0003\u0010\r\u001a\u00020\f2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0002\b\u0011H\u0086\bø\u0001\u0000\u001a;\u0010\u0005\u001a\u00020\u0006*\u00020\u00032\b\b\u0001\u0010\u0012\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0002\b\u0011H\u0086\bø\u0001\u0000\u001a[\u0010\u0013\u001a\u00020\u0014*\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u001f\u0010\u001c\u001a\u001b\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020\u00060\u001d¢\u0006\u0002\b\u0011H\u0086@¢\u0006\u0002\u0010 \u001ak\u0010!\u001a\u00020\u0014*\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2/\u0010\u001c\u001a+\b\u0001\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060$\u0012\u0006\u0012\u0004\u0018\u00010\u00020\"¢\u0006\u0002\b\u0011H\u0086@¢\u0006\u0002\u0010%\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006&"}, d2 = {"getSystemService", ExifInterface.GPS_DIRECTION_TRUE, "", "Landroid/content/Context;", "(Landroid/content/Context;)Ljava/lang/Object;", "withStyledAttributes", "", "set", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "", "defStyleRes", "block", "Lkotlin/Function1;", "Landroid/content/res/TypedArray;", "Lkotlin/ExtensionFunctionType;", "resourceId", "receiveBroadcasts", "", "filter", "Landroid/content/IntentFilter;", "flags", "broadcastPermission", "", "scheduler", "Landroid/os/Handler;", "onReceive", "Lkotlin/Function2;", "Landroid/content/BroadcastReceiver;", "Landroid/content/Intent;", "(Landroid/content/Context;Landroid/content/IntentFilter;ILjava/lang/String;Landroid/os/Handler;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveBroadcastsAsync", "Lkotlin/Function3;", "Landroid/content/BroadcastReceiver$PendingResult;", "Lkotlin/coroutines/Continuation;", "(Landroid/content/Context;Landroid/content/IntentFilter;ILjava/lang/String;Landroid/os/Handler;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ContextKt {
    public static final <T> T getSystemService(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) ContextCompat.getSystemService(context, Object.class);
    }

    public static void withStyledAttributes$default(Context context, AttributeSet attributeSet, int[] attrs, int i, int i2, Function1 block, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(block, "block");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, attrs, i, i2);
        block.invoke(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
    }

    public static final void withStyledAttributes(Context context, AttributeSet attributeSet, int[] attrs, int i, int i2, Function1<? super TypedArray, Unit> block) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(block, "block");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, attrs, i, i2);
        block.invoke(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
    }

    public static final void withStyledAttributes(Context context, int i, int[] attrs, Function1<? super TypedArray, Unit> block) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(block, "block");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, attrs);
        block.invoke(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object receiveBroadcasts(android.content.Context r13, android.content.IntentFilter r14, int r15, java.lang.String r16, android.os.Handler r17, kotlin.jvm.functions.Function2<? super android.content.BroadcastReceiver, ? super android.content.Intent, kotlin.Unit> r18, kotlin.coroutines.Continuation<?> r19) {
        /*
            r0 = r18
            r1 = r19
            boolean r2 = r1 instanceof androidx.core.content.ContextKt$receiveBroadcasts$1
            if (r2 == 0) goto L18
            r2 = r1
            androidx.core.content.ContextKt$receiveBroadcasts$1 r2 = (androidx.core.content.ContextKt$receiveBroadcasts$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r4
            if (r3 == 0) goto L18
            int r1 = r2.label
            int r1 = r1 - r4
            r2.label = r1
            goto L1d
        L18:
            androidx.core.content.ContextKt$receiveBroadcasts$1 r2 = new androidx.core.content.ContextKt$receiveBroadcasts$1
            r2.<init>(r1)
        L1d:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L55
            if (r4 == r5) goto L32
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L32:
            int r13 = r2.I$0
            java.lang.Object r13 = r2.L$5
            kotlin.jvm.internal.Ref$ObjectRef r13 = (kotlin.jvm.internal.Ref.ObjectRef) r13
            java.lang.Object r14 = r2.L$4
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            java.lang.Object r14 = r2.L$3
            android.os.Handler r14 = (android.os.Handler) r14
            java.lang.Object r14 = r2.L$2
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r14 = r2.L$1
            android.content.IntentFilter r14 = (android.content.IntentFilter) r14
            java.lang.Object r14 = r2.L$0
            android.content.Context r14 = (android.content.Context) r14
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L52
            r1 = r13
            r13 = r14
            goto La9
        L52:
            r0 = move-exception
            r15 = r0
            goto Lb3
        L55:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            r2.L$0 = r13     // Catch: java.lang.Throwable -> Laf
            r2.L$1 = r14     // Catch: java.lang.Throwable -> Laf
            r9 = r16
            r2.L$2 = r9     // Catch: java.lang.Throwable -> Laf
            r10 = r17
            r2.L$3 = r10     // Catch: java.lang.Throwable -> Laf
            r2.L$4 = r0     // Catch: java.lang.Throwable -> Laf
            r2.L$5 = r1     // Catch: java.lang.Throwable -> Laf
            r2.I$0 = r15     // Catch: java.lang.Throwable -> Laf
            r2.label = r5     // Catch: java.lang.Throwable -> Laf
            r4 = r2
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Throwable -> Laf
            kotlinx.coroutines.CancellableContinuationImpl r12 = new kotlinx.coroutines.CancellableContinuationImpl     // Catch: java.lang.Throwable -> Laf
            kotlin.coroutines.Continuation r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r4)     // Catch: java.lang.Throwable -> Laf
            r12.<init>(r4, r5)     // Catch: java.lang.Throwable -> Laf
            r12.initCancellability()     // Catch: java.lang.Throwable -> Laf
            r4 = r12
            kotlinx.coroutines.CancellableContinuation r4 = (kotlinx.coroutines.CancellableContinuation) r4     // Catch: java.lang.Throwable -> Laf
            androidx.core.content.ContinuationBroadcastReceiver r5 = new androidx.core.content.ContinuationBroadcastReceiver     // Catch: java.lang.Throwable -> Laf
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Throwable -> Laf
            r5.<init>(r4, r0)     // Catch: java.lang.Throwable -> Laf
            r1.element = r5     // Catch: java.lang.Throwable -> Laf
            T r0 = r1.element     // Catch: java.lang.Throwable -> Laf
            r7 = r0
            android.content.BroadcastReceiver r7 = (android.content.BroadcastReceiver) r7     // Catch: java.lang.Throwable -> Laf
            r6 = r13
            r8 = r14
            r11 = r15
            androidx.core.content.ContextCompat.registerReceiver(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Laf
            java.lang.Object r14 = r12.getResult()     // Catch: java.lang.Throwable -> Laf
            java.lang.Object r15 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Throwable -> Laf
            if (r14 != r15) goto La6
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2     // Catch: java.lang.Throwable -> Laf
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r2)     // Catch: java.lang.Throwable -> Laf
        La6:
            if (r14 != r3) goto La9
            return r3
        La9:
            kotlin.KotlinNothingValueException r14 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> Laf
            r14.<init>()     // Catch: java.lang.Throwable -> Laf
            throw r14     // Catch: java.lang.Throwable -> Laf
        Laf:
            r0 = move-exception
            r15 = r0
            r14 = r13
            r13 = r1
        Lb3:
            T r0 = r13.element
            if (r0 == 0) goto Lbe
            T r13 = r13.element
            android.content.BroadcastReceiver r13 = (android.content.BroadcastReceiver) r13
            r14.unregisterReceiver(r13)
        Lbe:
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.ContextKt.receiveBroadcasts(android.content.Context, android.content.IntentFilter, int, java.lang.String, android.os.Handler, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object receiveBroadcasts$default(Context context, IntentFilter intentFilter, int i, String str, Handler handler, Function2 function2, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        if ((i2 & 8) != 0) {
            handler = null;
        }
        return receiveBroadcasts(context, intentFilter, i, str, handler, function2, continuation);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object receiveBroadcastsAsync(android.content.Context r13, android.content.IntentFilter r14, int r15, java.lang.String r16, android.os.Handler r17, kotlin.jvm.functions.Function3<? super android.content.BroadcastReceiver.PendingResult, ? super android.content.Intent, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r18, kotlin.coroutines.Continuation<?> r19) {
        /*
            r0 = r19
            boolean r1 = r0 instanceof androidx.core.content.ContextKt$receiveBroadcastsAsync$1
            if (r1 == 0) goto L16
            r1 = r0
            androidx.core.content.ContextKt$receiveBroadcastsAsync$1 r1 = (androidx.core.content.ContextKt$receiveBroadcastsAsync$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L16
            int r0 = r1.label
            int r0 = r0 - r3
            r1.label = r0
            goto L1b
        L16:
            androidx.core.content.ContextKt$receiveBroadcastsAsync$1 r1 = new androidx.core.content.ContextKt$receiveBroadcastsAsync$1
            r1.<init>(r0)
        L1b:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L34
            if (r3 == r4) goto L30
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L30:
            kotlin.ResultKt.throwOnFailure(r0)
            goto L51
        L34:
            kotlin.ResultKt.throwOnFailure(r0)
            androidx.core.content.ContextKt$receiveBroadcastsAsync$2 r5 = new androidx.core.content.ContextKt$receiveBroadcastsAsync$2
            r12 = 0
            r6 = r13
            r7 = r14
            r8 = r15
            r9 = r16
            r10 = r17
            r11 = r18
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r1.label = r4
            java.lang.Object r13 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r5, r1)
            if (r13 != r2) goto L51
            return r2
        L51:
            kotlin.KotlinNothingValueException r13 = new kotlin.KotlinNothingValueException
            r13.<init>()
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.ContextKt.receiveBroadcastsAsync(android.content.Context, android.content.IntentFilter, int, java.lang.String, android.os.Handler, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object receiveBroadcastsAsync$default(Context context, IntentFilter intentFilter, int i, String str, Handler handler, Function3 function3, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        if ((i2 & 8) != 0) {
            handler = null;
        }
        return receiveBroadcastsAsync(context, intentFilter, i, str, handler, function3, continuation);
    }
}

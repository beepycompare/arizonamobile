package ru.mrlargha.commonui.elements.hud.presentation.hud_screens.capt;

import android.widget.TextView;
import androidx.media3.extractor.ts.TsExtractor;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.commonui.databinding.HudCaptBinding;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.hud.presentation.hud_screens.capt.HudCapt$startTimer$1", f = "HudCapt.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {133, 137}, m = "invokeSuspend", n = {"pastTime", "secondsLeft", "minutes", "seconds", "pastTime", "secondsLeft", "minutes", "seconds"}, nl = {137, TsExtractor.TS_STREAM_TYPE_DTS}, s = {"I$0", "J$0", "J$1", "J$2", "I$0", "J$0", "J$1", "J$2"}, v = 2)
final class HudCapt$startTimer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final HudCaptBinding $binding;
    final long $time;
    int I$0;
    long J$0;
    long J$1;
    long J$2;
    int label;

    HudCapt$startTimer$1(long j, HudCaptBinding hudCaptBinding, Continuation<? super HudCapt$startTimer$1> continuation) {
        super(2, continuation);
        this.$time = j;
        this.$binding = hudCaptBinding;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HudCapt$startTimer$1(this.$time, this.$binding, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HudCapt$startTimer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1000(0x3e8, double:4.94E-321)
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L2c
            if (r2 == r6) goto L20
            if (r2 != r5) goto L18
            int r2 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r21)
            goto L7f
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            long r7 = r0.J$2
            long r9 = r0.J$1
            long r11 = r0.J$0
            int r2 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r21)
            goto L6b
        L2c:
            kotlin.ResultKt.throwOnFailure(r21)
            r2 = 0
        L30:
            long r7 = (long) r2
            long r9 = r0.$time
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 >= 0) goto L82
            long r9 = r9 - r7
            long r11 = r9 / r3
            r7 = 60
            long r15 = r11 / r7
            long r17 = r11 % r7
            kotlinx.coroutines.MainCoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.capt.HudCapt$startTimer$1$1 r13 = new ru.mrlargha.commonui.elements.hud.presentation.hud_screens.capt.HudCapt$startTimer$1$1
            ru.mrlargha.commonui.databinding.HudCaptBinding r14 = r0.$binding
            r19 = 0
            r13.<init>(r14, r15, r17, r19)
            r10 = r13
            r13 = r15
            r8 = r17
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r15 = r0
            kotlin.coroutines.Continuation r15 = (kotlin.coroutines.Continuation) r15
            r0.I$0 = r2
            r0.J$0 = r11
            r0.J$1 = r13
            r0.J$2 = r8
            r0.label = r6
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r10, r15)
            if (r7 != r1) goto L69
            goto L7e
        L69:
            r7 = r8
            r9 = r13
        L6b:
            r13 = r0
            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
            r0.I$0 = r2
            r0.J$0 = r11
            r0.J$1 = r9
            r0.J$2 = r7
            r0.label = r5
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r3, r13)
            if (r7 != r1) goto L7f
        L7e:
            return r1
        L7f:
            int r2 = r2 + 1000
            goto L30
        L82:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.hud.presentation.hud_screens.capt.HudCapt$startTimer$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "ru.mrlargha.commonui.elements.hud.presentation.hud_screens.capt.HudCapt$startTimer$1$1", f = "HudCapt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final HudCaptBinding $binding;
        final long $minutes;
        final long $seconds;
        int label;

        AnonymousClass1(HudCaptBinding hudCaptBinding, long j, long j2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$binding = hudCaptBinding;
            this.$minutes = j;
            this.$seconds = j2;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$binding, this.$minutes, this.$seconds, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TextView textView = this.$binding.tvTimer;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Boxing.boxLong(this.$minutes), Boxing.boxLong(this.$seconds)}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            textView.setText(format);
            return Unit.INSTANCE;
        }
    }
}

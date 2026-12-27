package kotlin.text;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "kotlin.text.Regex$splitToSequence$1", f = "Regex.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {296, 304, 308}, m = "invokeSuspend", n = {"$this$sequence", "matcher", "$this$sequence", "matcher", "nextStart", "splitCount", "$this$sequence", "matcher", "nextStart", "splitCount"}, nl = {297, 305, 309}, s = {"L$0", "L$1", "L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"}, v = 2)
final class Regex$splitToSequence$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super String>, Continuation<? super Unit>, Object> {
    final CharSequence $input;
    final int $limit;
    int I$0;
    int I$1;
    private Object L$0;
    Object L$1;
    int label;
    final Regex this$0;

    Regex$splitToSequence$1(Regex regex, CharSequence charSequence, int i, Continuation<? super Regex$splitToSequence$1> continuation) {
        super(2, continuation);
        this.this$0 = regex;
        this.$input = charSequence;
        this.$limit = i;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Regex$splitToSequence$1 regex$splitToSequence$1 = new Regex$splitToSequence$1(this.this$0, this.$input, this.$limit, continuation);
        regex$splitToSequence$1.L$0 = obj;
        return regex$splitToSequence$1;
    }

    @Override
    public final Object invoke(SequenceScope<? super String> sequenceScope, Continuation<? super Unit> continuation) {
        return ((Regex$splitToSequence$1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.L$0
            kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r10.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L39
            if (r2 == r5) goto L30
            if (r2 == r4) goto L26
            if (r2 != r3) goto L1e
            java.lang.Object r10 = r10.L$1
            java.util.regex.Matcher r10 = (java.util.regex.Matcher) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lb9
        L1e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L26:
            int r2 = r10.I$1
            java.lang.Object r6 = r10.L$1
            java.util.regex.Matcher r6 = (java.util.regex.Matcher) r6
            kotlin.ResultKt.throwOnFailure(r11)
            goto L7a
        L30:
            java.lang.Object r10 = r10.L$1
            java.util.regex.Matcher r10 = (java.util.regex.Matcher) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lda
        L39:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlin.text.Regex r11 = r10.this$0
            java.util.regex.Pattern r11 = kotlin.text.Regex.access$getNativePattern$p(r11)
            java.lang.CharSequence r2 = r10.$input
            java.util.regex.Matcher r11 = r11.matcher(r2)
            int r2 = r10.$limit
            if (r2 == r5) goto Lbc
            boolean r2 = r11.find()
            if (r2 != 0) goto L54
            goto Lbc
        L54:
            r2 = 0
            r6 = r11
            r11 = r2
        L57:
            java.lang.CharSequence r7 = r10.$input
            int r8 = r6.start()
            java.lang.CharSequence r7 = r7.subSequence(r2, r8)
            java.lang.String r7 = r7.toString()
            r8 = r10
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r10.L$0 = r0
            r10.L$1 = r6
            r10.I$0 = r2
            r10.I$1 = r11
            r10.label = r4
            java.lang.Object r2 = r0.yield(r7, r8)
            if (r2 != r1) goto L79
            goto Ld9
        L79:
            r2 = r11
        L7a:
            int r11 = r6.end()
            int r2 = r2 + r5
            int r7 = r10.$limit
            int r7 = r7 - r5
            if (r2 == r7) goto L8f
            boolean r7 = r6.find()
            if (r7 != 0) goto L8b
            goto L8f
        L8b:
            r9 = r2
            r2 = r11
            r11 = r9
            goto L57
        L8f:
            java.lang.CharSequence r4 = r10.$input
            int r5 = r4.length()
            java.lang.CharSequence r4 = r4.subSequence(r11, r5)
            java.lang.String r4 = r4.toString()
            r5 = r10
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r10.L$0 = r7
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r10.L$1 = r6
            r10.I$0 = r11
            r10.I$1 = r2
            r10.label = r3
            java.lang.Object r10 = r0.yield(r4, r5)
            if (r10 != r1) goto Lb9
            goto Ld9
        Lb9:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        Lbc:
            java.lang.CharSequence r2 = r10.$input
            java.lang.String r2 = r2.toString()
            r3 = r10
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r10.L$0 = r4
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r10.L$1 = r11
            r10.label = r5
            java.lang.Object r10 = r0.yield(r2, r3)
            if (r10 != r1) goto Lda
        Ld9:
            return r1
        Lda:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.Regex$splitToSequence$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

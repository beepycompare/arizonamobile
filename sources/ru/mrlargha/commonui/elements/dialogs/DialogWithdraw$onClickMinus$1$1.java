package ru.mrlargha.commonui.elements.dialogs;

import android.widget.EditText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.dialogs.DialogWithdraw$onClickMinus$1$1", f = "DialogWithdraw.kt", i = {0, 0}, l = {339}, m = "invokeSuspend", n = {"$this$launch", "count"}, nl = {340}, s = {"L$0", "I$0"}, v = 2)
final class DialogWithdraw$onClickMinus$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final EditText $et;
    final boolean $isDouble;
    final Ref.BooleanRef $isLongPress;
    final CustomCardView $this_onClickMinus;
    int I$0;
    private Object L$0;
    int label;
    final DialogWithdraw this$0;

    DialogWithdraw$onClickMinus$1$1(Ref.BooleanRef booleanRef, DialogWithdraw dialogWithdraw, EditText editText, boolean z, CustomCardView customCardView, Continuation<? super DialogWithdraw$onClickMinus$1$1> continuation) {
        super(2, continuation);
        this.$isLongPress = booleanRef;
        this.this$0 = dialogWithdraw;
        this.$et = editText;
        this.$isDouble = z;
        this.$this_onClickMinus = customCardView;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DialogWithdraw$onClickMinus$1$1 dialogWithdraw$onClickMinus$1$1 = new DialogWithdraw$onClickMinus$1$1(this.$isLongPress, this.this$0, this.$et, this.$isDouble, this.$this_onClickMinus, continuation);
        dialogWithdraw$onClickMinus$1$1.L$0 = obj;
        return dialogWithdraw$onClickMinus$1$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DialogWithdraw$onClickMinus$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r8.label
            r3 = 1
            if (r2 == 0) goto L1d
            if (r2 != r3) goto L15
            int r2 = r8.I$0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L3a
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1d:
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = 0
            r2 = r9
        L22:
            boolean r9 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
            if (r9 == 0) goto L6e
            r9 = r8
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r8.L$0 = r0
            r8.I$0 = r2
            r8.label = r3
            r4 = 150(0x96, double:7.4E-322)
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r4, r9)
            if (r9 != r1) goto L3a
            return r1
        L3a:
            int r2 = r2 + r3
            kotlin.jvm.internal.Ref$BooleanRef r9 = r8.$isLongPress
            r9.element = r3
            ru.mrlargha.commonui.elements.dialogs.DialogWithdraw r9 = r8.this$0
            r4 = 33
            if (r2 <= r4) goto L4f
            android.widget.EditText r4 = r8.$et
            r5 = 25
            boolean r6 = r8.$isDouble
            ru.mrlargha.commonui.elements.dialogs.DialogWithdraw.access$minusOne(r9, r4, r5, r6)
            goto L58
        L4f:
            android.widget.EditText r4 = r8.$et
            r5 = 10
            boolean r6 = r8.$isDouble
            ru.mrlargha.commonui.elements.dialogs.DialogWithdraw.access$minusOne(r9, r4, r5, r6)
        L58:
            ru.mrlargha.commonui.elements.dialogs.DialogWithdraw r9 = r8.this$0
            ru.mrlargha.commonui.elements.dialogs.DialogWithdraw.access$checkEtValidates(r9)
            ru.mrlargha.commonui.utils.ui.CustomCardView r9 = r8.$this_onClickMinus
            ru.mrlargha.commonui.elements.dialogs.DialogWithdraw r4 = r8.this$0
            android.widget.EditText r5 = r8.$et
            boolean r4 = ru.mrlargha.commonui.elements.dialogs.DialogWithdraw.access$checkIsZero(r4, r5)
            r5 = 2
            r6 = 0
            r7 = 0
            ru.mrlargha.commonui.utils.ui.CustomCardView.changeValidate$default(r9, r4, r7, r5, r6)
            goto L22
        L6e:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.dialogs.DialogWithdraw$onClickMinus$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

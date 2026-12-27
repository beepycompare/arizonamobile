package com.arizonagames.feature.arizona.bank;

import android.app.Activity;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.arizonagames.feature.arizona.bank.BankScreen$requestHistory$1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.elements.dialogs.DialogBankHistory;
import ru.mrlargha.commonui.utils.MapperKt;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizonagames.feature.arizona.bank.BankScreen$requestHistory$1", f = "BankScreen.kt", i = {1}, l = {799, 800}, m = "invokeSuspend", n = {TtmlNode.TAG_BODY}, nl = {800, 821}, s = {"L$0"}, v = 2)
final class BankScreen$requestHistory$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final int $addType;
    final Function1<Continuation<? super String>, Object> $loadBody;
    final String $title;
    Object L$0;
    int label;
    final BankScreen this$0;

    BankScreen$requestHistory$1(Function1<? super Continuation<? super String>, ? extends Object> function1, BankScreen bankScreen, String str, int i, Continuation<? super BankScreen$requestHistory$1> continuation) {
        super(2, continuation);
        this.$loadBody = function1;
        this.this$0 = bankScreen;
        this.$title = str;
        this.$addType = i;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BankScreen$requestHistory$1(this.$loadBody, this.this$0, this.$title, this.$addType, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BankScreen$requestHistory$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r9 = r9.L$0
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L59
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L1e:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L30
        L22:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> r10 = r9.$loadBody
            r9.label = r3
            java.lang.Object r10 = r10.invoke(r9)
            if (r10 != r0) goto L30
            goto L58
        L30:
            r7 = r10
            java.lang.String r7 = (java.lang.String) r7
            kotlinx.coroutines.MainCoroutineDispatcher r10 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r10 = (kotlin.coroutines.CoroutineContext) r10
            com.arizonagames.feature.arizona.bank.BankScreen$requestHistory$1$1 r3 = new com.arizonagames.feature.arizona.bank.BankScreen$requestHistory$1$1
            com.arizonagames.feature.arizona.bank.BankScreen r4 = r9.this$0
            java.lang.String r5 = r9.$title
            int r6 = r9.$addType
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r1 = r9
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r9.L$0 = r4
            r9.label = r2
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r10, r3, r1)
            if (r9 != r0) goto L59
        L58:
            return r0
        L59:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.bank.BankScreen$requestHistory$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "com.arizonagames.feature.arizona.bank.BankScreen$requestHistory$1$1", f = "BankScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final int $addType;
        final String $body;
        final String $title;
        int label;
        final BankScreen this$0;

        AnonymousClass1(BankScreen bankScreen, String str, int i, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = bankScreen;
            this.$title = str;
            this.$addType = i;
            this.$body = str2;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$title, this.$addType, this.$body, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            DialogBankHistory dialogBankHistory;
            Activity targetActivity;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                dialogBankHistory = this.this$0.historyDialog;
                if (dialogBankHistory != null) {
                    dialogBankHistory.closeSilently();
                }
                BankScreen bankScreen = this.this$0;
                targetActivity = this.this$0.getTargetActivity();
                int id = UIElementID.DIALOG.getId();
                String str = this.$title;
                String json = MapperKt.getGson().toJson(MapsKt.mapOf(TuplesKt.to(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, Boxing.boxInt(10)), TuplesKt.to("header", this.$title), TuplesKt.to("addType", Boxing.boxInt(this.$addType)), TuplesKt.to(TtmlNode.TAG_BODY, this.$body)));
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                final BankScreen bankScreen2 = this.this$0;
                bankScreen.historyDialog = new DialogBankHistory(targetActivity, id, str, json, 0, false, new Function0() {
                    @Override
                    public final Object invoke() {
                        return BankScreen$requestHistory$1.AnonymousClass1.invokeSuspend$lambda$0(BankScreen.this);
                    }
                });
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        static final Unit invokeSuspend$lambda$0(BankScreen bankScreen) {
            bankScreen.historyDialog = null;
            return Unit.INSTANCE;
        }
    }
}

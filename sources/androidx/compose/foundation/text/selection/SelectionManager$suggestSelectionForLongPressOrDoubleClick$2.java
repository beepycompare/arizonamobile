package androidx.compose.foundation.text.selection;

import androidx.compose.ui.text.TextRange;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionManager$suggestSelectionForLongPressOrDoubleClick$2", f = "SelectionManager.kt", i = {}, l = {455}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class SelectionManager$suggestSelectionForLongPressOrDoubleClick$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final Ref.ObjectRef<TextRange> $selectionInSelectable;
    final Ref.LongRef $targetSelectableId;
    final Ref.ObjectRef<CharSequence> $textInSelectable;
    int label;
    final SelectionManager this$0;

    SelectionManager$suggestSelectionForLongPressOrDoubleClick$2(SelectionManager selectionManager, Ref.ObjectRef<CharSequence> objectRef, Ref.ObjectRef<TextRange> objectRef2, Ref.LongRef longRef, Continuation<? super SelectionManager$suggestSelectionForLongPressOrDoubleClick$2> continuation) {
        super(2, continuation);
        this.this$0 = selectionManager;
        this.$textInSelectable = objectRef;
        this.$selectionInSelectable = objectRef2;
        this.$targetSelectableId = longRef;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelectionManager$suggestSelectionForLongPressOrDoubleClick$2(this.this$0, this.$textInSelectable, this.$selectionInSelectable, this.$targetSelectableId, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SelectionManager$suggestSelectionForLongPressOrDoubleClick$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L18
            if (r1 != r3) goto L10
            kotlin.ResultKt.throwOnFailure(r10)
            goto L3f
        L10:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L18:
            kotlin.ResultKt.throwOnFailure(r10)
            androidx.compose.foundation.text.selection.SelectionManager r10 = r9.this$0
            androidx.compose.foundation.text.selection.PlatformSelectionBehaviors r10 = r10.getPlatformSelectionBehaviors$foundation()
            if (r10 == 0) goto L42
            kotlin.jvm.internal.Ref$ObjectRef<java.lang.CharSequence> r1 = r9.$textInSelectable
            T r1 = r1.element
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.ui.text.TextRange> r4 = r9.$selectionInSelectable
            T r4 = r4.element
            androidx.compose.ui.text.TextRange r4 = (androidx.compose.ui.text.TextRange) r4
            long r4 = r4.m7612unboximpl()
            r6 = r9
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r9.label = r3
            java.lang.Object r10 = r10.mo2037suggestSelectionForLongPressOrDoubleClickpYaCww(r1, r4, r6)
            if (r10 != r0) goto L3f
            return r0
        L3f:
            androidx.compose.ui.text.TextRange r10 = (androidx.compose.ui.text.TextRange) r10
            goto L43
        L42:
            r10 = r2
        L43:
            if (r10 == 0) goto Ldb
            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.ui.text.TextRange> r0 = r9.$selectionInSelectable
            T r0 = r0.element
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r0)
            if (r0 != 0) goto Ldb
            androidx.compose.foundation.text.selection.SelectionManager r0 = r9.this$0
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r0 = androidx.compose.foundation.text.selection.SelectionManager.access$getSelectionRegistrar$p(r0)
            androidx.collection.LongObjectMap r0 = r0.getSelectableMap$foundation()
            kotlin.jvm.internal.Ref$LongRef r1 = r9.$targetSelectableId
            long r3 = r1.element
            java.lang.Object r0 = r0.get(r3)
            androidx.compose.foundation.text.selection.Selectable r0 = (androidx.compose.foundation.text.selection.Selectable) r0
            if (r0 == 0) goto Ldb
            androidx.compose.ui.text.AnnotatedString r1 = r0.getText()
            kotlin.jvm.internal.Ref$ObjectRef<java.lang.CharSequence> r3 = r9.$textInSelectable
            T r3 = r3.element
            if (r1 != r3) goto Ldb
            androidx.compose.ui.text.TextLayoutResult r0 = r0.textLayoutResult()
            if (r0 != 0) goto L78
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L78:
            androidx.compose.foundation.text.selection.Selection r3 = new androidx.compose.foundation.text.selection.Selection
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r4 = new androidx.compose.foundation.text.selection.Selection$AnchorInfo
            long r5 = r10.m7612unboximpl()
            int r1 = androidx.compose.ui.text.TextRange.m7608getStartimpl(r5)
            androidx.compose.ui.text.style.ResolvedTextDirection r1 = androidx.compose.foundation.text.selection.SelectionHelpersKt.getTextDirectionForOffset(r0, r1)
            long r5 = r10.m7612unboximpl()
            int r5 = androidx.compose.ui.text.TextRange.m7608getStartimpl(r5)
            kotlin.jvm.internal.Ref$LongRef r6 = r9.$targetSelectableId
            long r6 = r6.element
            r4.<init>(r1, r5, r6)
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r5 = new androidx.compose.foundation.text.selection.Selection$AnchorInfo
            long r6 = r10.m7612unboximpl()
            int r1 = androidx.compose.ui.text.TextRange.m7603getEndimpl(r6)
            androidx.compose.ui.text.style.ResolvedTextDirection r0 = androidx.compose.foundation.text.selection.SelectionHelpersKt.getTextDirectionForOffset(r0, r1)
            long r6 = r10.m7612unboximpl()
            int r10 = androidx.compose.ui.text.TextRange.m7603getEndimpl(r6)
            kotlin.jvm.internal.Ref$LongRef r1 = r9.$targetSelectableId
            long r6 = r1.element
            r5.<init>(r0, r10, r6)
            r7 = 4
            r8 = 0
            r6 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            androidx.compose.foundation.text.selection.SelectionManager r10 = r9.this$0
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r10 = androidx.compose.foundation.text.selection.SelectionManager.access$getSelectionRegistrar$p(r10)
            kotlin.jvm.internal.Ref$LongRef r0 = r9.$targetSelectableId
            long r0 = r0.element
            androidx.collection.MutableLongObjectMap r0 = androidx.collection.LongObjectMapKt.mutableLongObjectMapOf(r0, r3)
            androidx.collection.LongObjectMap r0 = (androidx.collection.LongObjectMap) r0
            r10.setSubselections(r0)
            androidx.compose.foundation.text.selection.SelectionManager r10 = r9.this$0
            kotlin.jvm.functions.Function1 r10 = r10.getOnSelectionChange()
            r10.invoke(r3)
            androidx.compose.foundation.text.selection.SelectionManager r9 = r9.this$0
            r9.setPreviousSelectionLayout$foundation(r2)
        Ldb:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionManager$suggestSelectionForLongPressOrDoubleClick$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

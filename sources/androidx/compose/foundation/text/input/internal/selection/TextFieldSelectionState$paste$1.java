package androidx.compose.foundation.text.input.internal.selection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", i = {1}, l = {1570, 1572, 1572}, m = "paste", n = {"receiveContentConfiguration"}, s = {"L$0"}, v = 1)
final class TextFieldSelectionState$paste$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final TextFieldSelectionState this$0;

    TextFieldSelectionState$paste$1(TextFieldSelectionState textFieldSelectionState, Continuation<? super TextFieldSelectionState$paste$1> continuation) {
        super(continuation);
        this.this$0 = textFieldSelectionState;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.paste(this);
    }
}

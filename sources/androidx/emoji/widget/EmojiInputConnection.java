package androidx.emoji.widget;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import androidx.emoji.text.EmojiCompat;
final class EmojiInputConnection extends InputConnectionWrapper {
    private final TextView mTextView;

    EmojiInputConnection(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        super(inputConnection, false);
        this.mTextView = textView;
        EmojiCompat.get().updateEditorInfoAttrs(editorInfo);
    }

    @Override
    public boolean deleteSurroundingText(int i, int i2) {
        return EmojiCompat.handleDeleteSurroundingText(this, getEditable(), i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override
    public boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        return EmojiCompat.handleDeleteSurroundingText(this, getEditable(), i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }

    private Editable getEditable() {
        return this.mTextView.getEditableText();
    }
}

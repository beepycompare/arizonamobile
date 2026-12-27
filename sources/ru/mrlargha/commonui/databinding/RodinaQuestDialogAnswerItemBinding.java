package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.emoji.widget.EmojiTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class RodinaQuestDialogAnswerItemBinding implements ViewBinding {
    public final EmojiTextView rodinaQuestDialogItemEmoji;
    public final TextView rodinaQuestDialogItemText;
    private final CustomCardView rootView;

    private RodinaQuestDialogAnswerItemBinding(CustomCardView rootView, EmojiTextView rodinaQuestDialogItemEmoji, TextView rodinaQuestDialogItemText) {
        this.rootView = rootView;
        this.rodinaQuestDialogItemEmoji = rodinaQuestDialogItemEmoji;
        this.rodinaQuestDialogItemText = rodinaQuestDialogItemText;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static RodinaQuestDialogAnswerItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static RodinaQuestDialogAnswerItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.rodina_quest_dialog_answer_item, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static RodinaQuestDialogAnswerItemBinding bind(View rootView) {
        int i = R.id.rodina_quest_dialog_item_emoji;
        EmojiTextView emojiTextView = (EmojiTextView) ViewBindings.findChildViewById(rootView, i);
        if (emojiTextView != null) {
            i = R.id.rodina_quest_dialog_item_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                return new RodinaQuestDialogAnswerItemBinding((CustomCardView) rootView, emojiTextView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class QuestDialogRodinaBinding implements ViewBinding {
    public final RecyclerView questDialogAnswers;
    public final CustomCardView questDialogClose;
    public final ImageView questDialogNpcImage;
    public final TextView questDialogNpcName;
    public final CustomCardView questDialogNpcNameLineEnd;
    public final CustomCardView questDialogNpcNameLineStart;
    public final LinearLayout questDialogNpcNameRow;
    public final TextView questDialogNpcText;
    public final FrameLayout questDialogRoot;
    private final FrameLayout rootView;

    private QuestDialogRodinaBinding(FrameLayout rootView, RecyclerView questDialogAnswers, CustomCardView questDialogClose, ImageView questDialogNpcImage, TextView questDialogNpcName, CustomCardView questDialogNpcNameLineEnd, CustomCardView questDialogNpcNameLineStart, LinearLayout questDialogNpcNameRow, TextView questDialogNpcText, FrameLayout questDialogRoot) {
        this.rootView = rootView;
        this.questDialogAnswers = questDialogAnswers;
        this.questDialogClose = questDialogClose;
        this.questDialogNpcImage = questDialogNpcImage;
        this.questDialogNpcName = questDialogNpcName;
        this.questDialogNpcNameLineEnd = questDialogNpcNameLineEnd;
        this.questDialogNpcNameLineStart = questDialogNpcNameLineStart;
        this.questDialogNpcNameRow = questDialogNpcNameRow;
        this.questDialogNpcText = questDialogNpcText;
        this.questDialogRoot = questDialogRoot;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static QuestDialogRodinaBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static QuestDialogRodinaBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.quest_dialog_rodina, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static QuestDialogRodinaBinding bind(View rootView) {
        int i = R.id.quest_dialog_answers;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.quest_dialog_close;
            CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
            if (customCardView != null) {
                i = R.id.quest_dialog_npc_image;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.quest_dialog_npc_name;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.quest_dialog_npc_name_line_end;
                        CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                        if (customCardView2 != null) {
                            i = R.id.quest_dialog_npc_name_line_start;
                            CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                            if (customCardView3 != null) {
                                i = R.id.quest_dialog_npc_name_row;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                if (linearLayout != null) {
                                    i = R.id.quest_dialog_npc_text;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView2 != null) {
                                        FrameLayout frameLayout = (FrameLayout) rootView;
                                        return new QuestDialogRodinaBinding(frameLayout, recyclerView, customCardView, imageView, textView, customCardView2, customCardView3, linearLayout, textView2, frameLayout);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

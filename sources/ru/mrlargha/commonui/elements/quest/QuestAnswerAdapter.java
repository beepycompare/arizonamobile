package ru.mrlargha.commonui.elements.quest;

import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.emoji.text.EmojiCompat;
import androidx.emoji.widget.EmojiTextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.databinding.RodinaQuestDialogAnswerItemBinding;
import ru.mrlargha.commonui.databinding.RodinaQuestDialogItemBinding;
import ru.mrlargha.commonui.elements.quest.QuestAnswerAdapter;
import ru.mrlargha.commonui.utils.emoji.ChatEmoji;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018BC\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t:\u0002\b\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tH\u0016J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\tH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\b\u001a\u0004\u0018\u00010\t8\u0002X\u0083\u0004\u0092\u0002\u0002\b\n¢\u0006\u0004\n\u0002\u0010\u0010R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lru/mrlargha/commonui/elements/quest/QuestAnswerAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lru/mrlargha/commonui/elements/quest/QuestAnswer;", "Lru/mrlargha/commonui/elements/quest/QuestAnswerAdapter$QuestAnswerViewHolder;", "answers", "", "useGridStyle", "", "buttonColor", "", "Landroidx/annotation/ColorInt;", "onClick", "Lkotlin/Function1;", "", "<init>", "(Ljava/util/List;ZLjava/lang/Integer;Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/Integer;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "QuestAnswerViewHolder", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class QuestAnswerAdapter extends ListAdapter<QuestAnswer, QuestAnswerViewHolder> {
    private final Integer buttonColor;
    private final Function1<Integer, Unit> onClick;
    private final boolean useGridStyle;

    public QuestAnswerAdapter(List list, boolean z, Integer num, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : num, function1);
    }

    public QuestAnswerAdapter(List<QuestAnswer> answers, boolean z, Integer num, Function1<? super Integer, Unit> onClick) {
        super(new DiffUtil.ItemCallback<QuestAnswer>() {
            @Override
            public boolean areItemsTheSame(QuestAnswer oldItem, QuestAnswer newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }

            @Override
            public boolean areContentsTheSame(QuestAnswer oldItem, QuestAnswer newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }
        });
        Intrinsics.checkNotNullParameter(answers, "answers");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.useGridStyle = z;
        this.buttonColor = num;
        this.onClick = onClick;
        submitList(answers);
    }

    @Override
    public QuestAnswerViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return QuestAnswerViewHolder.Companion.create(parent, this.useGridStyle, this.buttonColor, this.onClick);
    }

    @Override
    public void onBindViewHolder(QuestAnswerViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        QuestAnswer questAnswer = getCurrentList().get(i);
        Intrinsics.checkNotNullExpressionValue(questAnswer, "get(...)");
        holder.bind(questAnswer);
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0001\u0010\t\u001a\u0004\u0018\u00010\n:\u0002\b\u000b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\t\u001a\u0004\u0018\u00010\n8\u0002X\u0083\u0004\u0092\u0002\u0002\b\u000b¢\u0006\u0004\n\u0002\u0010\u0011R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lru/mrlargha/commonui/elements/quest/QuestAnswerAdapter$QuestAnswerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "emojiView", "Landroid/widget/TextView;", "textView", "buttonCard", "Lru/mrlargha/commonui/utils/ui/CustomCardView;", "buttonColor", "", "Landroidx/annotation/ColorInt;", "onClick", "Lkotlin/Function1;", "", "<init>", "(Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;Lru/mrlargha/commonui/utils/ui/CustomCardView;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/Integer;", "bind", "questAnswer", "Lru/mrlargha/commonui/elements/quest/QuestAnswer;", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class QuestAnswerViewHolder extends RecyclerView.ViewHolder {
        public static final Companion Companion = new Companion(null);
        private static final String TAG = "QuestAnswerAdapter";
        private final CustomCardView buttonCard;
        private final Integer buttonColor;
        private final TextView emojiView;
        private final Function1<Integer, Unit> onClick;
        private final TextView textView;

        public QuestAnswerViewHolder(View itemView, TextView emojiView, TextView textView, CustomCardView customCardView, Integer num, Function1<? super Integer, Unit> onClick) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(emojiView, "emojiView");
            Intrinsics.checkNotNullParameter(textView, "textView");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            this.emojiView = emojiView;
            this.textView = textView;
            this.buttonCard = customCardView;
            this.buttonColor = num;
            this.onClick = onClick;
        }

        public final void bind(QuestAnswer questAnswer) {
            Intrinsics.checkNotNullParameter(questAnswer, "questAnswer");
            this.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    r0.onClick.invoke(Integer.valueOf(QuestAnswerAdapter.QuestAnswerViewHolder.this.getAdapterPosition()));
                }
            });
            CustomCardView customCardView = this.buttonCard;
            if (customCardView != null) {
                Integer num = this.buttonColor;
                customCardView.setBackground(num != null ? num.intValue() : ContextCompat.getColor(this.itemView.getContext(), R.color.rodina_btn_bg));
            }
            this.textView.setText(ChatEmoji.toSpannable$default(ChatEmoji.INSTANCE, questAnswer.getText(), 0.0f, null, 3, null));
            if (this.buttonCard != null) {
                String emoji = questAnswer.getEmoji();
                boolean z = emoji == null || StringsKt.isBlank(emoji);
                this.emojiView.setVisibility(z ? 8 : 0);
                this.textView.setGravity(!z ? GravityCompat.START : 1);
                if (z) {
                    return;
                }
            }
            if (Intrinsics.areEqual(questAnswer.getEmoji(), " ")) {
                this.emojiView.setText(Html.fromHtml("&#12539;"));
            } else if (EmojiCompat.get().getLoadState() == 1) {
                this.emojiView.setText(EmojiCompat.get().process(Html.fromHtml(questAnswer.getEmoji())));
            } else {
                Log.w(TAG, "Emoji could not be rendered, EmojiCompatState: " + EmojiCompat.get().getLoadState());
            }
        }

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u000e\b\u0001\u0010\f\u001a\u0004\u0018\u00010\r:\u0002\b\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lru/mrlargha/commonui/elements/quest/QuestAnswerAdapter$QuestAnswerViewHolder$Companion;", "", "<init>", "()V", "TAG", "", "create", "Lru/mrlargha/commonui/elements/quest/QuestAnswerAdapter$QuestAnswerViewHolder;", "parent", "Landroid/view/ViewGroup;", "useGridStyle", "", "buttonColor", "", "Landroidx/annotation/ColorInt;", "onClick", "Lkotlin/Function1;", "", "(Landroid/view/ViewGroup;ZLjava/lang/Integer;Lkotlin/jvm/functions/Function1;)Lru/mrlargha/commonui/elements/quest/QuestAnswerAdapter$QuestAnswerViewHolder;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Companion {
            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final QuestAnswerViewHolder create(ViewGroup parent, boolean z, Integer num, Function1<? super Integer, Unit> onClick) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                LayoutInflater from = LayoutInflater.from(parent.getContext());
                if (z) {
                    RodinaQuestDialogAnswerItemBinding inflate = RodinaQuestDialogAnswerItemBinding.inflate(from, parent, false);
                    Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                    CustomCardView root = inflate.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                    EmojiTextView rodinaQuestDialogItemEmoji = inflate.rodinaQuestDialogItemEmoji;
                    Intrinsics.checkNotNullExpressionValue(rodinaQuestDialogItemEmoji, "rodinaQuestDialogItemEmoji");
                    TextView rodinaQuestDialogItemText = inflate.rodinaQuestDialogItemText;
                    Intrinsics.checkNotNullExpressionValue(rodinaQuestDialogItemText, "rodinaQuestDialogItemText");
                    return new QuestAnswerViewHolder(root, rodinaQuestDialogItemEmoji, rodinaQuestDialogItemText, inflate.getRoot(), num, onClick);
                }
                RodinaQuestDialogItemBinding inflate2 = RodinaQuestDialogItemBinding.inflate(from, parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
                LinearLayout root2 = inflate2.getRoot();
                Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                EmojiTextView rodinaQuestDialogItemEmoji2 = inflate2.rodinaQuestDialogItemEmoji;
                Intrinsics.checkNotNullExpressionValue(rodinaQuestDialogItemEmoji2, "rodinaQuestDialogItemEmoji");
                TextView rodinaQuestDialogItemText2 = inflate2.rodinaQuestDialogItemText;
                Intrinsics.checkNotNullExpressionValue(rodinaQuestDialogItemText2, "rodinaQuestDialogItemText");
                return new QuestAnswerViewHolder(root2, rodinaQuestDialogItemEmoji2, rodinaQuestDialogItemText2, null, null, onClick);
            }
        }
    }
}

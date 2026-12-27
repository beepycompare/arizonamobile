package ru.mrlargha.commonui.elements.quest;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.databinding.QuestDialogRodinaBinding;
import ru.mrlargha.commonui.databinding.RodinaQuestDialogBinding;
import ru.mrlargha.commonui.utils.PicassoLoadSafeKt;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.commonui.utils.emoji.ChatEmoji;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0004\u0018\u0000 (2\u00020\u0001:\u0002()B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0016J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J%\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\t2\u000e\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u0005:\u0002\b\u001aH\u0002¢\u0006\u0002\u0010\u001bJ\u001a\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0011H\u0002J\u0018\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0005H\u0002J\u0018\u0010$\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010%\u001a\u00020&H\u0002J\u000e\u0010'\u001a\u00020\u0011*\u0004\u0018\u00010\u0011H\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lru/mrlargha/commonui/elements/quest/QuestDialogScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "rodinaBinding", "Lru/mrlargha/commonui/databinding/QuestDialogRodinaBinding;", "arizonaBinding", "Lru/mrlargha/commonui/databinding/RodinaQuestDialogBinding;", "npcTextAnimator", "Landroid/animation/ValueAnimator;", "onBackendMessageHandled", "", "data", "", "subId", "bindArizona", "binding", "questData", "Lru/mrlargha/commonui/elements/quest/QuestData;", "bindRodina", "bindTitleColor", "titleColor", "Landroidx/annotation/ColorInt;", "(Lru/mrlargha/commonui/databinding/QuestDialogRodinaBinding;Ljava/lang/Integer;)V", "bindNpcImage", "imageUrl", "applyImageState", "hasImage", "", "createAnswersGridLayoutManager", "Landroidx/recyclerview/widget/GridLayoutManager;", "answersCount", "startNpcTextTyping", "text", "", "trimmedOrEmpty", "Companion", "Spawner", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class QuestDialogScreen extends SAMPUIElement {
    @Deprecated
    public static final int ANSWERS_PER_ROW = 3;
    @Deprecated
    public static final int ANSWER_BUTTON_ID = 1;
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final int EXIT_BUTTON_ID = 0;
    @Deprecated
    public static final int NAME_LINE_GRADIENT_ANGLE = 0;
    @Deprecated
    public static final long NPC_TEXT_CHAR_DELAY_MS = 20;
    @Deprecated
    public static final long NPC_TEXT_MAX_DURATION_MS = 2500;
    private final RodinaQuestDialogBinding arizonaBinding;
    private ValueAnimator npcTextAnimator;
    private final QuestDialogRodinaBinding rodinaBinding;

    public QuestDialogScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        View root;
        CustomCardView customCardView;
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        QuestDialogRodinaBinding inflate = UtilsKt.isArizonaType() ? null : QuestDialogRodinaBinding.inflate(targetActivity.getLayoutInflater());
        this.rodinaBinding = inflate;
        RodinaQuestDialogBinding inflate2 = UtilsKt.isArizonaType() ? RodinaQuestDialogBinding.inflate(targetActivity.getLayoutInflater()) : null;
        this.arizonaBinding = inflate2;
        if (inflate == null || (root = inflate.getRoot()) == null) {
            if (inflate2 == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            root = inflate2.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        }
        QuestDialogScreen questDialogScreen = this;
        SAMPUIElement.addViewToConstraintLayout$default(questDialogScreen, root, -1, -1, false, 8, null);
        if (inflate == null || (customCardView = inflate.questDialogClose) == null) {
            return;
        }
        SAMPUIElement.bindBackendClick$default(questDialogScreen, customCardView, 0, 0, (String) null, 6, (Object) null);
    }

    private final void bindArizona(RodinaQuestDialogBinding rodinaQuestDialogBinding, QuestData questData) {
        rodinaQuestDialogBinding.rodinaQuestTitle.setText(questData.getQuestName());
        rodinaQuestDialogBinding.rodinaQuestNpcName.setText(questData.getNpcName());
        rodinaQuestDialogBinding.rodinaQuestNpcText.setText(ChatEmoji.toSpannable$default(ChatEmoji.INSTANCE, questData.getNpcText(), 0.0f, null, 3, null));
        rodinaQuestDialogBinding.rodinaQuestDialogRecycler.setAdapter(new QuestAnswerAdapter(questData.getAnswers(), false, null, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                Unit bindArizona$lambda$0$0;
                bindArizona$lambda$0$0 = QuestDialogScreen.bindArizona$lambda$0$0(QuestDialogScreen.this, ((Integer) obj).intValue());
                return bindArizona$lambda$0$0;
            }
        }, 6, null));
    }

    public static final Unit bindArizona$lambda$0$0(QuestDialogScreen questDialogScreen, int i) {
        questDialogScreen.getNotifier().clickedWrapper(questDialogScreen.getBackendID(), 1, i);
        return Unit.INSTANCE;
    }

    private final void bindRodina(QuestDialogRodinaBinding questDialogRodinaBinding, QuestData questData) {
        String trimmedOrEmpty = trimmedOrEmpty(questData.getNpcName());
        if (trimmedOrEmpty.length() == 0) {
            trimmedOrEmpty = trimmedOrEmpty(questData.getQuestName());
        }
        String str = trimmedOrEmpty;
        questDialogRodinaBinding.questDialogNpcName.setText(str);
        LinearLayout questDialogNpcNameRow = questDialogRodinaBinding.questDialogNpcNameRow;
        Intrinsics.checkNotNullExpressionValue(questDialogNpcNameRow, "questDialogNpcNameRow");
        questDialogNpcNameRow.setVisibility(str.length() > 0 ? 0 : 8);
        startNpcTextTyping(questDialogRodinaBinding, ChatEmoji.toSpannable$default(ChatEmoji.INSTANCE, questData.getNpcText(), 0.0f, null, 3, null));
        bindNpcImage(questDialogRodinaBinding, QuestImageUrlKt.buildQuestImageUrl(FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null), questData.getImage()));
        questDialogRodinaBinding.questDialogAnswers.setLayoutManager(createAnswersGridLayoutManager(questData.getAnswers().size()));
        bindTitleColor(questDialogRodinaBinding, QuestColorKt.parseQuestColor(questData.getTitleColor()));
        Integer parseQuestColor = QuestColorKt.parseQuestColor(questData.getBackgroundColor());
        questDialogRodinaBinding.questDialogClose.setBackground(parseQuestColor != null ? parseQuestColor.intValue() : ContextCompat.getColor(getTargetActivity(), R.color.rodina_btn_bg));
        questDialogRodinaBinding.questDialogAnswers.setAdapter(new QuestAnswerAdapter(questData.getAnswers(), true, parseQuestColor, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                Unit bindRodina$lambda$0$1;
                bindRodina$lambda$0$1 = QuestDialogScreen.bindRodina$lambda$0$1(QuestDialogScreen.this, ((Integer) obj).intValue());
                return bindRodina$lambda$0$1;
            }
        }));
    }

    public static final Unit bindRodina$lambda$0$1(QuestDialogScreen questDialogScreen, int i) {
        questDialogScreen.getNotifier().clickedWrapper(questDialogScreen.getBackendID(), 1, i);
        return Unit.INSTANCE;
    }

    private final void bindTitleColor(QuestDialogRodinaBinding questDialogRodinaBinding, Integer num) {
        int intValue = num != null ? num.intValue() : ContextCompat.getColor(getTargetActivity(), R.color.rodina_quest_dialog_name);
        int withZeroAlpha = QuestColorKt.withZeroAlpha(intValue);
        questDialogRodinaBinding.questDialogNpcName.setTextColor(intValue);
        CustomCardView questDialogNpcNameLineStart = questDialogRodinaBinding.questDialogNpcNameLineStart;
        Intrinsics.checkNotNullExpressionValue(questDialogNpcNameLineStart, "questDialogNpcNameLineStart");
        CustomCardView.setBackground$default(questDialogNpcNameLineStart, withZeroAlpha, intValue, 0, null, 8, null);
        CustomCardView questDialogNpcNameLineEnd = questDialogRodinaBinding.questDialogNpcNameLineEnd;
        Intrinsics.checkNotNullExpressionValue(questDialogNpcNameLineEnd, "questDialogNpcNameLineEnd");
        CustomCardView.setBackground$default(questDialogNpcNameLineEnd, intValue, withZeroAlpha, 0, null, 8, null);
    }

    private final void bindNpcImage(final QuestDialogRodinaBinding questDialogRodinaBinding, String str) {
        applyImageState(questDialogRodinaBinding, str != null);
        Picasso picasso = Picasso.get();
        Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
        PicassoLoadSafeKt.loadSafe(picasso, str).into(questDialogRodinaBinding.questDialogNpcImage, new Callback() {
            @Override
            public void onSuccess() {
            }

            @Override
            public void onError(Exception exc) {
                QuestDialogScreen.this.applyImageState(questDialogRodinaBinding, false);
            }
        });
    }

    public final void applyImageState(QuestDialogRodinaBinding questDialogRodinaBinding, boolean z) {
        Resources resources = getTargetActivity().getResources();
        ImageView questDialogNpcImage = questDialogRodinaBinding.questDialogNpcImage;
        Intrinsics.checkNotNullExpressionValue(questDialogNpcImage, "questDialogNpcImage");
        questDialogNpcImage.setVisibility(z ? 0 : 8);
        CustomCardView questDialogNpcNameLineStart = questDialogRodinaBinding.questDialogNpcNameLineStart;
        Intrinsics.checkNotNullExpressionValue(questDialogNpcNameLineStart, "questDialogNpcNameLineStart");
        questDialogNpcNameLineStart.setVisibility(!z ? 0 : 8);
        CustomCardView questDialogNpcNameLineEnd = questDialogRodinaBinding.questDialogNpcNameLineEnd;
        Intrinsics.checkNotNullExpressionValue(questDialogNpcNameLineEnd, "questDialogNpcNameLineEnd");
        questDialogNpcNameLineEnd.setVisibility(z ? 8 : 0);
        LinearLayout linearLayout = questDialogRodinaBinding.questDialogNpcNameRow;
        int i = GravityCompat.START;
        linearLayout.setGravity((z ? 8388611 : 1) | 16);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen._28sdp);
        LinearLayout questDialogNpcNameRow = questDialogRodinaBinding.questDialogNpcNameRow;
        Intrinsics.checkNotNullExpressionValue(questDialogNpcNameRow, "questDialogNpcNameRow");
        LinearLayout linearLayout2 = questDialogNpcNameRow;
        linearLayout2.setPadding(z ? 0 : dimensionPixelSize, linearLayout2.getPaddingTop(), dimensionPixelSize, linearLayout2.getPaddingBottom());
        TextView textView = questDialogRodinaBinding.questDialogNpcText;
        if (!z) {
            i = 1;
        }
        textView.setGravity(i);
        int dimensionPixelSize2 = z ? 0 : resources.getDimensionPixelSize(R.dimen._64sdp);
        TextView questDialogNpcText = questDialogRodinaBinding.questDialogNpcText;
        Intrinsics.checkNotNullExpressionValue(questDialogNpcText, "questDialogNpcText");
        TextView textView2 = questDialogNpcText;
        textView2.setPadding(dimensionPixelSize2, textView2.getPaddingTop(), dimensionPixelSize2, textView2.getPaddingBottom());
    }

    private final GridLayoutManager createAnswersGridLayoutManager(int i) {
        final int i2 = i - (i % 3);
        final int i3 = i - i2;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getTargetActivity(), 6);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            @Override
            public int getSpanSize(int i4) {
                int i5;
                return (i4 < i2 || (i5 = i3) <= 0) ? r3 / 3 : r3 / i5;
            }
        });
        return gridLayoutManager;
    }

    private final void startNpcTextTyping(QuestDialogRodinaBinding questDialogRodinaBinding, CharSequence charSequence) {
        ValueAnimator valueAnimator = this.npcTextAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final TextView questDialogNpcText = questDialogRodinaBinding.questDialogNpcText;
        Intrinsics.checkNotNullExpressionValue(questDialogNpcText, "questDialogNpcText");
        questDialogNpcText.setText(charSequence);
        if (charSequence.length() == 0) {
            return;
        }
        final SpannableString spannableString = new SpannableString(charSequence);
        final ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(0);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, charSequence.length());
        ofInt.setDuration(RangesKt.coerceAtMost(charSequence.length() * 20, (long) NPC_TEXT_MAX_DURATION_MS));
        ofInt.setInterpolator(new LinearInterpolator());
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                QuestDialogScreen.startNpcTextTyping$lambda$0$0(spannableString, foregroundColorSpan, questDialogNpcText, valueAnimator2);
            }
        });
        ofInt.start();
        this.npcTextAnimator = ofInt;
        questDialogNpcText.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                QuestDialogScreen.startNpcTextTyping$lambda$1(QuestDialogScreen.this, view);
            }
        });
    }

    public static final void startNpcTextTyping$lambda$0$0(SpannableString spannableString, ForegroundColorSpan foregroundColorSpan, TextView textView, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) animatedValue).intValue();
        spannableString.removeSpan(foregroundColorSpan);
        if (intValue < spannableString.length()) {
            spannableString.setSpan(foregroundColorSpan, intValue, spannableString.length(), 33);
        }
        textView.setText(spannableString);
    }

    static final void startNpcTextTyping$lambda$1(QuestDialogScreen questDialogScreen, View view) {
        ValueAnimator valueAnimator = questDialogScreen.npcTextAnimator;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
    }

    private final String trimmedOrEmpty(String str) {
        String obj = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        return obj == null ? "" : obj;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lru/mrlargha/commonui/elements/quest/QuestDialogScreen$Companion;", "", "<init>", "()V", "EXIT_BUTTON_ID", "", "ANSWER_BUTTON_ID", "ANSWERS_PER_ROW", "NAME_LINE_GRADIENT_ANGLE", "NPC_TEXT_CHAR_DELAY_MS", "", "NPC_TEXT_MAX_DURATION_MS", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lru/mrlargha/commonui/elements/quest/QuestDialogScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.QUEST_DIALOG);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new QuestDialogScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        Object fromJson = GsonStore.INSTANCE.getGson().fromJson(data, (Class<Object>) QuestData.class);
        Intrinsics.checkNotNullExpressionValue(fromJson, "fromJson(...)");
        QuestData questData = (QuestData) ((RodinaSerializableData) fromJson);
        QuestDialogRodinaBinding questDialogRodinaBinding = this.rodinaBinding;
        if (questDialogRodinaBinding != null) {
            bindRodina(questDialogRodinaBinding, questData);
        }
        RodinaQuestDialogBinding rodinaQuestDialogBinding = this.arizonaBinding;
        if (rodinaQuestDialogBinding != null) {
            bindArizona(rodinaQuestDialogBinding, questData);
        }
    }
}

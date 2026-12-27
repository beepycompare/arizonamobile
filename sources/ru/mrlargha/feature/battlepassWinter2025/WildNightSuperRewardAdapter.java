package ru.mrlargha.feature.battlepassWinter2025;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.miami.game.core.firebase.notification.NotificationStatsPayloadFactory;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaSuperReward;
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u008d\u0001\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00126\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t\u00126\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u000f0\t¢\u0006\u0004\b\u0015\u0010\u0016J\u0094\u0001\u0010\u0018\u001a\u00020\u000f2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\n26\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t26\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u000f0\tJ\u0018\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\nH\u0016J\b\u0010\u001d\u001a\u00020\nH\u0016J\u0018\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\nH\u0016J\u0010\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0005H\u0002J\u0010\u0010#\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u0002H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R>\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\tX\u0082\u000e¢\u0006\u0002\n\u0000R>\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u000f0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightSuperRewardAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lru/mrlargha/feature/battlepassWinter2025/WildNightSuperRewardAdapter$Holder;", "rewards", "", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaSuperReward;", "hasPremium", "", "onClick", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", FirebaseAnalytics.Param.LEVEL, "info", "", "onLabelClick", "Landroid/view/View;", "anchor", "", "description", "<init>", "(Ljava/util/List;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "totalLevel", "setData", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "getItemCount", "onBindViewHolder", "holder", "position", "isReached", "reward", "onViewRecycled", "Holder", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WildNightSuperRewardAdapter extends RecyclerView.Adapter<Holder> {
    private boolean hasPremium;
    private Function2<? super Integer, ? super Boolean, Unit> onClick;
    private Function2<? super View, ? super String, Unit> onLabelClick;
    private List<ArizonaSuperReward> rewards;
    private int totalLevel;

    public WildNightSuperRewardAdapter(List<ArizonaSuperReward> rewards, boolean z, Function2<? super Integer, ? super Boolean, Unit> onClick, Function2<? super View, ? super String, Unit> onLabelClick) {
        Intrinsics.checkNotNullParameter(rewards, "rewards");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onLabelClick, "onLabelClick");
        this.rewards = rewards;
        this.hasPremium = z;
        this.onClick = onClick;
        this.onLabelClick = onLabelClick;
    }

    public final void setData(List<ArizonaSuperReward> rewards, boolean z, int i, Function2<? super Integer, ? super Boolean, Unit> onClick, Function2<? super View, ? super String, Unit> onLabelClick) {
        Intrinsics.checkNotNullParameter(rewards, "rewards");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onLabelClick, "onLabelClick");
        this.rewards = rewards;
        this.hasPremium = z;
        this.totalLevel = i;
        this.onClick = onClick;
        this.onLabelClick = onLabelClick;
        notifyDataSetChanged();
    }

    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.wild_night_super_reward_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new Holder(inflate);
    }

    @Override
    public int getItemCount() {
        return this.rewards.size();
    }

    @Override
    public void onBindViewHolder(Holder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ArizonaSuperReward arizonaSuperReward = this.rewards.get(i);
        boolean z = this.hasPremium;
        boolean isReached = isReached(this.rewards.get(i));
        ArizonaSuperReward arizonaSuperReward2 = (ArizonaSuperReward) CollectionsKt.getOrNull(this.rewards, i + 1);
        holder.bind(arizonaSuperReward, z, isReached, arizonaSuperReward2 != null && isReached(arizonaSuperReward2), this.onClick, this.onLabelClick);
    }

    private final boolean isReached(ArizonaSuperReward arizonaSuperReward) {
        Integer level = arizonaSuperReward.getLevel();
        int intValue = level != null ? level.intValue() : 0;
        return intValue > 0 && this.totalLevel >= intValue;
    }

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 02\u00020\u0001:\u00010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0096\u0001\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!26\u0010$\u001a2\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110!¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u001d0%26\u0010(\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b()\u0012\u0013\u0012\u00110*¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u001d0%J\u0010\u0010,\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u001aH\u0002J\u0010\u0010.\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0006\u0010/\u001a\u00020\u001dR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001b¨\u00061"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightSuperRewardAdapter$Holder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "card", "Lru/mrlargha/commonui/utils/ui/CustomCardView;", "image", "Landroid/widget/ImageView;", FirebaseAnalytics.Param.LEVEL, "Landroid/widget/TextView;", "marker", "lineBefore", "lineAfter", "title", "action", "actionText", NotificationStatsPayloadFactory.API_EVENT_RECEIVED, "lock", "info", Constants.ScionAnalytics.PARAM_LABEL, "labelText", "archiveImageJob", "Lkotlinx/coroutines/Job;", "textureLevel", "", "Ljava/lang/Integer;", "bind", "", "reward", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaSuperReward;", "hasPremium", "", "lineReached", "nextReached", "onClick", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "onLabelClick", "anchor", "", "description", "bindTexture", "rewardLevel", "bindImage", "cancelImageLoading", "Companion", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Holder extends RecyclerView.ViewHolder {
        private static final Companion Companion = new Companion(null);
        @Deprecated
        public static final String STATUS_AVAILABLE = "available";
        @Deprecated
        public static final String STATUS_CLAIMED = "claimed";
        private final View action;
        private final TextView actionText;
        private Job archiveImageJob;
        private final CustomCardView card;
        private final ImageView image;
        private final View info;
        private final View label;
        private final TextView labelText;
        private final TextView level;
        private final View lineAfter;
        private final View lineBefore;
        private final View lock;
        private final ImageView marker;
        private final View received;
        private Integer textureLevel;
        private final TextView title;

        public Holder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View findViewById = itemView.findViewById(R.id.wild_night_super_reward_card);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.card = (CustomCardView) findViewById;
            View findViewById2 = itemView.findViewById(R.id.wild_night_super_reward_image);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.image = (ImageView) findViewById2;
            View findViewById3 = itemView.findViewById(R.id.wild_night_super_reward_level);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.level = (TextView) findViewById3;
            View findViewById4 = itemView.findViewById(R.id.wild_night_super_reward_marker);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
            this.marker = (ImageView) findViewById4;
            View findViewById5 = itemView.findViewById(R.id.wild_night_super_reward_line_before);
            Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
            this.lineBefore = findViewById5;
            View findViewById6 = itemView.findViewById(R.id.wild_night_super_reward_line_after);
            Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
            this.lineAfter = findViewById6;
            View findViewById7 = itemView.findViewById(R.id.wild_night_super_reward_title);
            Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
            this.title = (TextView) findViewById7;
            View findViewById8 = itemView.findViewById(R.id.wild_night_super_reward_action);
            Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(...)");
            this.action = findViewById8;
            View findViewById9 = itemView.findViewById(R.id.wild_night_super_reward_action_text);
            Intrinsics.checkNotNullExpressionValue(findViewById9, "findViewById(...)");
            this.actionText = (TextView) findViewById9;
            View findViewById10 = itemView.findViewById(R.id.wild_night_super_reward_received);
            Intrinsics.checkNotNullExpressionValue(findViewById10, "findViewById(...)");
            this.received = findViewById10;
            View findViewById11 = itemView.findViewById(R.id.wild_night_super_reward_lock);
            Intrinsics.checkNotNullExpressionValue(findViewById11, "findViewById(...)");
            this.lock = findViewById11;
            View findViewById12 = itemView.findViewById(R.id.wild_night_super_reward_info);
            Intrinsics.checkNotNullExpressionValue(findViewById12, "findViewById(...)");
            this.info = findViewById12;
            View findViewById13 = itemView.findViewById(R.id.wild_night_super_reward_label);
            Intrinsics.checkNotNullExpressionValue(findViewById13, "findViewById(...)");
            this.label = findViewById13;
            View findViewById14 = itemView.findViewById(R.id.wild_night_super_reward_label_text);
            Intrinsics.checkNotNullExpressionValue(findViewById14, "findViewById(...)");
            this.labelText = (TextView) findViewById14;
        }

        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void bind(ru.mrlargha.feature.battlepassWinter2025.data.ArizonaSuperReward r9, boolean r10, boolean r11, boolean r12, final kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Boolean, kotlin.Unit> r13, final kotlin.jvm.functions.Function2<? super android.view.View, ? super java.lang.String, kotlin.Unit> r14) {
            /*
                Method dump skipped, instructions count: 397
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.WildNightSuperRewardAdapter.Holder.bind(ru.mrlargha.feature.battlepassWinter2025.data.ArizonaSuperReward, boolean, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2):void");
        }

        static final void bind$lambda$3(Function2 function2, String str, View view) {
            Intrinsics.checkNotNull(view);
            function2.invoke(view, str);
        }

        private final void bindTexture(int i) {
            int i2;
            Integer num = this.textureLevel;
            if (num != null && num.intValue() == i) {
                return;
            }
            this.textureLevel = Integer.valueOf(i);
            CustomCardView customCardView = this.card;
            if (i == 0) {
                i2 = R.drawable.wild_night_card_super_green;
            } else {
                i2 = R.drawable.wild_night_card_super_cyan;
            }
            BattlePassTextureKt.setStretchedTexture(customCardView, i2);
        }

        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void bindImage(ru.mrlargha.feature.battlepassWinter2025.data.ArizonaSuperReward r9) {
            /*
                r8 = this;
                kotlinx.coroutines.Job r0 = r8.archiveImageJob
                r1 = 0
                if (r0 == 0) goto L9
                r2 = 1
                kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r1, r2, r1)
            L9:
                r8.archiveImageJob = r1
                java.lang.String r0 = r9.getImage()
                if (r0 == 0) goto L1e
                r2 = r0
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                boolean r2 = kotlin.text.StringsKt.isBlank(r2)
                if (r2 != 0) goto L1b
                goto L1c
            L1b:
                r0 = r1
            L1c:
                if (r0 != 0) goto L3b
            L1e:
                java.lang.Integer r0 = r9.getItemID()
                if (r0 == 0) goto L3a
                r2 = r0
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                if (r2 <= 0) goto L2e
                goto L2f
            L2e:
                r0 = r1
            L2f:
                if (r0 == 0) goto L3a
                int r0 = r0.intValue()
                java.lang.String r0 = java.lang.String.valueOf(r0)
                goto L3b
            L3a:
                r0 = r1
            L3b:
                java.lang.String r0 = ru.mrlargha.feature.battlepassWinter2025.data.ArizonaBattlePassContractKt.arizonaBattlePassImageUrl(r0)
                if (r0 == 0) goto L60
                com.squareup.picasso.Picasso r9 = com.squareup.picasso.Picasso.get()
                java.lang.String r1 = "get(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r1)
                com.squareup.picasso.RequestCreator r9 = ru.mrlargha.commonui.utils.PicassoLoadSafeKt.loadSafe(r9, r0)
                int r0 = ru.mrlargha.feature.battlepassWinter2025.R.drawable.wild_night_premium_reward_case
                com.squareup.picasso.RequestCreator r9 = r9.placeholder(r0)
                int r0 = ru.mrlargha.feature.battlepassWinter2025.R.drawable.wild_night_premium_reward_case
                com.squareup.picasso.RequestCreator r9 = r9.error(r0)
                android.widget.ImageView r8 = r8.image
                r9.into(r8)
                return
            L60:
                android.widget.ImageView r0 = r8.image
                int r2 = ru.mrlargha.feature.battlepassWinter2025.R.drawable.wild_night_premium_reward_case
                r0.setImageResource(r2)
                java.lang.String r9 = r9.getSysName()
                if (r9 == 0) goto La3
                java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                java.lang.CharSequence r9 = kotlin.text.StringsKt.trim(r9)
                java.lang.String r9 = r9.toString()
                if (r9 == 0) goto La3
                r0 = r9
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                int r0 = r0.length()
                if (r0 <= 0) goto L83
                goto L84
            L83:
                r9 = r1
            L84:
                if (r9 != 0) goto L87
                goto La3
            L87:
                kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
                kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
                kotlinx.coroutines.CoroutineScope r2 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
                ru.mrlargha.feature.battlepassWinter2025.WildNightSuperRewardAdapter$Holder$bindImage$1 r0 = new ru.mrlargha.feature.battlepassWinter2025.WildNightSuperRewardAdapter$Holder$bindImage$1
                r0.<init>(r9, r8, r1)
                r5 = r0
                kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
                r6 = 3
                r7 = 0
                r3 = 0
                r4 = 0
                kotlinx.coroutines.Job r9 = kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
                r8.archiveImageJob = r9
            La3:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.WildNightSuperRewardAdapter.Holder.bindImage(ru.mrlargha.feature.battlepassWinter2025.data.ArizonaSuperReward):void");
        }

        public final void cancelImageLoading() {
            Job job = this.archiveImageJob;
            if (job != null) {
                Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.archiveImageJob = null;
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightSuperRewardAdapter$Holder$Companion;", "", "<init>", "()V", "STATUS_CLAIMED", "", "STATUS_AVAILABLE", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
        private static final class Companion {
            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }
    }

    @Override
    public void onViewRecycled(Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.cancelImageLoading();
        super.onViewRecycled((WildNightSuperRewardAdapter) holder);
    }
}

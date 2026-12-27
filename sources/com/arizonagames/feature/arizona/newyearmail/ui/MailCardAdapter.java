package com.arizonagames.feature.arizona.newyearmail.ui;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Outline;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.arizona.newyearmail.MailCard;
import com.arizonagames.feature.arizona.newyearmail.MailKind;
import com.arizonagames.feature.arizona.newyearmail.MailTime;
import com.arizonagames.feature.arizona.newyearmail.databinding.NewYearMailCardBinding;
import com.arizonagames.feature.arizona.newyearmail.ui.MailCardAdapter;
import com.arizonagames.feature.arizona.santachase.SantaChaseIntroScreen;
import io.appmetrica.analytics.impl.M2;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 %2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0003#$%B)\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u0010\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u000fJ\u0006\u0010\u0016\u001a\u00020\tJ\b\u0010\u0017\u001a\u00020\u0014H\u0016J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0014H\u0016J\u001c\u0010\u001a\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0014H\u0016J\u001c\u0010\u001e\u001a\u00020\t2\n\u0010\u001f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0014H\u0016J*\u0010\u001e\u001a\u00020\t2\n\u0010\u001f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00142\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/ui/MailCardAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/arizonagames/feature/arizona/newyearmail/ui/MailCardAdapter$Holder;", "nowMs", "Lkotlin/Function0;", "", "onClick", "Lkotlin/Function1;", "Lcom/arizonagames/feature/arizona/newyearmail/MailCard;", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "items", "", "selectedKey", "", "submit", "cards", "selected", "indexOf", "", "key", "refreshTimers", "getItemCount", "getItemId", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "payloads", "", "", "Holder", "CardStyle", "Companion", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MailCardAdapter extends RecyclerView.Adapter<Holder> {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final String PAYLOAD_TIMER = "timer";
    private List<MailCard> items;
    private final Function0<Long> nowMs;
    private final Function1<MailCard, Unit> onClick;
    private String selectedKey;

    public MailCardAdapter(Function0<Long> nowMs, Function1<? super MailCard, Unit> onClick) {
        Intrinsics.checkNotNullParameter(nowMs, "nowMs");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.nowMs = nowMs;
        this.onClick = onClick;
        this.items = CollectionsKt.emptyList();
        setHasStableIds(true);
    }

    @Override
    public void onBindViewHolder(Holder holder, int i, List list) {
        onBindViewHolder2(holder, i, (List<Object>) list);
    }

    public final void submit(final List<MailCard> cards, final String str) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        final List<MailCard> list = this.items;
        final String str2 = this.selectedKey;
        this.items = cards;
        this.selectedKey = str;
        DiffUtil.calculateDiff(new DiffUtil.Callback() {
            @Override
            public int getOldListSize() {
                return list.size();
            }

            @Override
            public int getNewListSize() {
                return cards.size();
            }

            @Override
            public boolean areItemsTheSame(int i, int i2) {
                return Intrinsics.areEqual(list.get(i).getKey(), cards.get(i2).getKey());
            }

            @Override
            public boolean areContentsTheSame(int i, int i2) {
                return Intrinsics.areEqual(list.get(i), cards.get(i2)) && Intrinsics.areEqual(list.get(i).getKey(), str2) == Intrinsics.areEqual(cards.get(i2).getKey(), str);
            }
        }).dispatchUpdatesTo(this);
    }

    public final int indexOf(String str) {
        int i = 0;
        for (MailCard mailCard : this.items) {
            if (Intrinsics.areEqual(mailCard.getKey(), str)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final void refreshTimers() {
        if (this.items.isEmpty()) {
            return;
        }
        notifyItemRangeChanged(0, this.items.size(), PAYLOAD_TIMER);
    }

    @Override
    public int getItemCount() {
        return this.items.size();
    }

    @Override
    public long getItemId(int i) {
        return this.items.get(i).getKey().hashCode();
    }

    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        NewYearMailCardBinding inflate = NewYearMailCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new Holder(this, inflate);
    }

    @Override
    public void onBindViewHolder(Holder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.items.get(i), Intrinsics.areEqual(this.items.get(i).getKey(), this.selectedKey));
    }

    public void onBindViewHolder2(Holder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        List<Object> list = payloads;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (Object obj : list) {
                if (!Intrinsics.areEqual(obj, PAYLOAD_TIMER)) {
                    onBindViewHolder(holder, i);
                    return;
                }
            }
        }
        holder.bindTimer(this.items.get(i), Intrinsics.areEqual(this.items.get(i).getKey(), this.selectedKey));
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\n\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/ui/MailCardAdapter$Holder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/arizonagames/feature/arizona/newyearmail/databinding/NewYearMailCardBinding;", "<init>", "(Lcom/arizonagames/feature/arizona/newyearmail/ui/MailCardAdapter;Lcom/arizonagames/feature/arizona/newyearmail/databinding/NewYearMailCardBinding;)V", "resources", "Landroid/content/res/Resources;", "kotlin.jvm.PlatformType", "cornerRadius", "", "glowElevation", "bind", "", "card", "Lcom/arizonagames/feature/arizona/newyearmail/MailCard;", "selected", "", "bindTimer", "currentCard", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public final class Holder extends RecyclerView.ViewHolder {
        private final NewYearMailCardBinding binding;
        private final float cornerRadius;
        private final float glowElevation;
        private final Resources resources;
        final MailCardAdapter this$0;

        public Holder(final MailCardAdapter mailCardAdapter, NewYearMailCardBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = mailCardAdapter;
            this.binding = binding;
            Resources resources = binding.getRoot().getResources();
            this.resources = resources;
            this.cornerRadius = resources.getDimension(R.dimen._6sdp);
            float dimension = resources.getDimension(R.dimen._3sdp);
            this.glowElevation = dimension;
            binding.card.setOutlineProvider(new ViewOutlineProvider() {
                @Override
                public void getOutline(View view, Outline outline) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), Holder.this.cornerRadius);
                }
            });
            binding.card.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    MailCardAdapter.Holder._init_$lambda$0(MailCardAdapter.Holder.this, mailCardAdapter, view);
                }
            });
            binding.accent.setOutlineProvider(null);
            binding.accent.setTranslationZ(dimension * 2.0f);
        }

        static final void _init_$lambda$0(Holder holder, MailCardAdapter mailCardAdapter, View view) {
            MailCard currentCard = holder.currentCard();
            if (currentCard != null) {
                mailCardAdapter.onClick.invoke(currentCard);
            }
        }

        public final void bind(MailCard card, boolean z) {
            Intrinsics.checkNotNullParameter(card, "card");
            NewYearMailCardBinding newYearMailCardBinding = this.binding;
            CardStyle of = CardStyle.Companion.of(card.getKind(), z);
            if (of.getBackgroundEnd() != null) {
                CustomCardView card2 = newYearMailCardBinding.card;
                Intrinsics.checkNotNullExpressionValue(card2, "card");
                CustomCardView.setBackground$default(card2, of.getBackground(), of.getBackgroundEnd().intValue(), 0, null, 8, null);
            } else {
                newYearMailCardBinding.card.setBackground(of.getBackground());
            }
            newYearMailCardBinding.card.setBorder(of.getBorder());
            newYearMailCardBinding.card.setElevation(z ? this.glowElevation : 0.0f);
            if (Build.VERSION.SDK_INT >= 28) {
                newYearMailCardBinding.card.setOutlineSpotShadowColor(of.getGlow());
                newYearMailCardBinding.card.setOutlineAmbientShadowColor(of.getGlow());
            }
            newYearMailCardBinding.ivEnvelope.setImageResource(card.getKind() == MailKind.MIDNIGHT ? com.arizonagames.feature.arizona.newyearmail.R.drawable.new_year_mail_envelope_midnight : com.arizonagames.feature.arizona.newyearmail.R.drawable.new_year_mail_envelope);
            CustomCardView dotNew = newYearMailCardBinding.dotNew;
            Intrinsics.checkNotNullExpressionValue(dotNew, "dotNew");
            dotNew.setVisibility(card.isNew() && !z ? 0 : 8);
            newYearMailCardBinding.dotNew.setBackground(of.getDot());
            newYearMailCardBinding.tvSender.setText(card.getSender());
            newYearMailCardBinding.tvSender.setTextColor(of.getName());
            CustomCardView cardRare = newYearMailCardBinding.cardRare;
            Intrinsics.checkNotNullExpressionValue(cardRare, "cardRare");
            cardRare.setVisibility(card.getKind() == MailKind.MIDNIGHT ? 0 : 8);
            newYearMailCardBinding.tvKind.setText(card.getKind() == MailKind.MIDNIGHT ? com.arizonagames.feature.arizona.newyearmail.R.string.new_year_mail_kind_midnight : com.arizonagames.feature.arizona.newyearmail.R.string.new_year_mail_kind_normal);
            newYearMailCardBinding.tvKind.setTextColor(of.getKind());
            newYearMailCardBinding.cardCount.setBackground(of.getCountBackground());
            newYearMailCardBinding.tvCount.setTextColor(of.getCountText());
            newYearMailCardBinding.tvCount.setText(this.resources.getString(com.arizonagames.feature.arizona.newyearmail.R.string.new_year_mail_card_count, Integer.valueOf(card.getCount())));
            CustomCardView accent = newYearMailCardBinding.accent;
            Intrinsics.checkNotNullExpressionValue(accent, "accent");
            accent.setVisibility(z ? 0 : 8);
            newYearMailCardBinding.accent.setBackground(of.getAccent());
            bindTimer(card, z);
        }

        public final void bindTimer(MailCard card, boolean z) {
            Intrinsics.checkNotNullParameter(card, "card");
            NewYearMailCardBinding newYearMailCardBinding = this.binding;
            MailCardAdapter mailCardAdapter = this.this$0;
            CardStyle of = CardStyle.Companion.of(card.getKind(), z);
            long expiresAtMs = card.getExpiresAtMs() - ((Number) mailCardAdapter.nowMs.invoke()).longValue();
            boolean isUrgent = card.isUrgent(((Number) mailCardAdapter.nowMs.invoke()).longValue());
            newYearMailCardBinding.tvTimer.setText(MailTime.INSTANCE.hoursMinutes(expiresAtMs));
            int urgentText = isUrgent ? of.getUrgentText() : of.getTimerText();
            newYearMailCardBinding.tvTimer.setTextColor(urgentText);
            newYearMailCardBinding.ivTimer.setColorFilter(urgentText);
            newYearMailCardBinding.cardTimer.setBackground(isUrgent ? of.getUrgentBackground() : of.getTimerBackground());
        }

        private final MailCard currentCard() {
            Integer valueOf = Integer.valueOf(getBindingAdapterPosition());
            if (valueOf.intValue() == -1) {
                valueOf = null;
            }
            if (valueOf != null) {
                return (MailCard) CollectionsKt.getOrNull(this.this$0.items, valueOf.intValue());
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\b\u0018\u0000 :2\u00020\u0001:\u0001:By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u009c\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u00103J\u0014\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00107\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00108\u001a\u000209HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0014¨\u0006;"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/ui/MailCardAdapter$CardStyle;", "", M2.g, "", "backgroundEnd", "border", "glow", SantaChaseIntroScreen.ANNOTATION_ACCENT, TtmlNode.TEXT_EMPHASIS_MARK_DOT, "name", "kind", "countBackground", "countText", "timerBackground", "timerText", "urgentBackground", "urgentText", "<init>", "(ILjava/lang/Integer;IIIIIIIIIIII)V", "getBackground", "()I", "getBackgroundEnd", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBorder", "getGlow", "getAccent", "getDot", "getName", "getKind", "getCountBackground", "getCountText", "getTimerBackground", "getTimerText", "getUrgentBackground", "getUrgentText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(ILjava/lang/Integer;IIIIIIIIIIII)Lcom/arizonagames/feature/arizona/newyearmail/ui/MailCardAdapter$CardStyle;", "equals", "", "other", "hashCode", "toString", "", "Companion", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class CardStyle {
        public static final Companion Companion;
        private static final CardStyle MIDNIGHT;
        private static final CardStyle MIDNIGHT_SELECTED;
        private static final CardStyle NORMAL;
        private static final CardStyle NORMAL_SELECTED;
        private final int accent;
        private final int background;
        private final Integer backgroundEnd;
        private final int border;
        private final int countBackground;
        private final int countText;
        private final int dot;
        private final int glow;
        private final int kind;
        private final int name;
        private final int timerBackground;
        private final int timerText;
        private final int urgentBackground;
        private final int urgentText;

        public final int component1() {
            return this.background;
        }

        public final int component10() {
            return this.countText;
        }

        public final int component11() {
            return this.timerBackground;
        }

        public final int component12() {
            return this.timerText;
        }

        public final int component13() {
            return this.urgentBackground;
        }

        public final int component14() {
            return this.urgentText;
        }

        public final Integer component2() {
            return this.backgroundEnd;
        }

        public final int component3() {
            return this.border;
        }

        public final int component4() {
            return this.glow;
        }

        public final int component5() {
            return this.accent;
        }

        public final int component6() {
            return this.dot;
        }

        public final int component7() {
            return this.name;
        }

        public final int component8() {
            return this.kind;
        }

        public final int component9() {
            return this.countBackground;
        }

        public final CardStyle copy(int i, Integer num, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
            return new CardStyle(i, num, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof CardStyle) {
                CardStyle cardStyle = (CardStyle) obj;
                return this.background == cardStyle.background && Intrinsics.areEqual(this.backgroundEnd, cardStyle.backgroundEnd) && this.border == cardStyle.border && this.glow == cardStyle.glow && this.accent == cardStyle.accent && this.dot == cardStyle.dot && this.name == cardStyle.name && this.kind == cardStyle.kind && this.countBackground == cardStyle.countBackground && this.countText == cardStyle.countText && this.timerBackground == cardStyle.timerBackground && this.timerText == cardStyle.timerText && this.urgentBackground == cardStyle.urgentBackground && this.urgentText == cardStyle.urgentText;
            }
            return false;
        }

        public int hashCode() {
            int hashCode = Integer.hashCode(this.background) * 31;
            Integer num = this.backgroundEnd;
            return ((((((((((((((((((((((((hashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.border)) * 31) + Integer.hashCode(this.glow)) * 31) + Integer.hashCode(this.accent)) * 31) + Integer.hashCode(this.dot)) * 31) + Integer.hashCode(this.name)) * 31) + Integer.hashCode(this.kind)) * 31) + Integer.hashCode(this.countBackground)) * 31) + Integer.hashCode(this.countText)) * 31) + Integer.hashCode(this.timerBackground)) * 31) + Integer.hashCode(this.timerText)) * 31) + Integer.hashCode(this.urgentBackground)) * 31) + Integer.hashCode(this.urgentText);
        }

        public String toString() {
            int i = this.background;
            Integer num = this.backgroundEnd;
            int i2 = this.border;
            int i3 = this.glow;
            int i4 = this.accent;
            int i5 = this.dot;
            int i6 = this.name;
            int i7 = this.kind;
            int i8 = this.countBackground;
            int i9 = this.countText;
            int i10 = this.timerBackground;
            int i11 = this.timerText;
            int i12 = this.urgentBackground;
            return "CardStyle(background=" + i + ", backgroundEnd=" + num + ", border=" + i2 + ", glow=" + i3 + ", accent=" + i4 + ", dot=" + i5 + ", name=" + i6 + ", kind=" + i7 + ", countBackground=" + i8 + ", countText=" + i9 + ", timerBackground=" + i10 + ", timerText=" + i11 + ", urgentBackground=" + i12 + ", urgentText=" + this.urgentText + ")";
        }

        public CardStyle(int i, Integer num, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
            this.background = i;
            this.backgroundEnd = num;
            this.border = i2;
            this.glow = i3;
            this.accent = i4;
            this.dot = i5;
            this.name = i6;
            this.kind = i7;
            this.countBackground = i8;
            this.countText = i9;
            this.timerBackground = i10;
            this.timerText = i11;
            this.urgentBackground = i12;
            this.urgentText = i13;
        }

        public final int getBackground() {
            return this.background;
        }

        public final Integer getBackgroundEnd() {
            return this.backgroundEnd;
        }

        public final int getBorder() {
            return this.border;
        }

        public final int getGlow() {
            return this.glow;
        }

        public final int getAccent() {
            return this.accent;
        }

        public final int getDot() {
            return this.dot;
        }

        public final int getName() {
            return this.name;
        }

        public final int getKind() {
            return this.kind;
        }

        public final int getCountBackground() {
            return this.countBackground;
        }

        public final int getCountText() {
            return this.countText;
        }

        public final int getTimerBackground() {
            return this.timerBackground;
        }

        public final int getTimerText() {
            return this.timerText;
        }

        public final int getUrgentBackground() {
            return this.urgentBackground;
        }

        public final int getUrgentText() {
            return this.urgentText;
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/ui/MailCardAdapter$CardStyle$Companion;", "", "<init>", "()V", "NORMAL", "Lcom/arizonagames/feature/arizona/newyearmail/ui/MailCardAdapter$CardStyle;", "NORMAL_SELECTED", "MIDNIGHT", "MIDNIGHT_SELECTED", "of", "kind", "Lcom/arizonagames/feature/arizona/newyearmail/MailKind;", "selected", "", "c", "", "hex", "", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Companion {

            @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
            public static final class WhenMappings {
                public static final int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[MailKind.values().length];
                    try {
                        iArr[MailKind.NORMAL.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[MailKind.MIDNIGHT.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final CardStyle of(MailKind kind, boolean z) {
                Intrinsics.checkNotNullParameter(kind, "kind");
                int i = WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
                if (i == 1) {
                    return z ? CardStyle.NORMAL_SELECTED : CardStyle.NORMAL;
                } else if (i == 2) {
                    return z ? CardStyle.MIDNIGHT_SELECTED : CardStyle.MIDNIGHT;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }

            public final int c(String str) {
                return Color.parseColor(str);
            }
        }

        static {
            Companion companion = new Companion(null);
            Companion = companion;
            NORMAL = new CardStyle(companion.c("#0FFFFFFF"), null, companion.c("#14FFFFFF"), 0, companion.c("#E8202A"), companion.c("#E8202A"), companion.c("#FFF6DF"), companion.c("#99FFF6DF"), companion.c("#1AFFFFFF"), companion.c("#FFF6DF"), companion.c("#0FFFFFFF"), companion.c("#BFC8BF"), companion.c("#29E8202A"), companion.c("#FF787E"));
            NORMAL_SELECTED = new CardStyle(companion.c("#FAF6EC"), null, companion.c("#DEB462"), companion.c("#DEB462"), companion.c("#E8202A"), companion.c("#E8202A"), companion.c("#172C24"), companion.c("#99172C24"), companion.c("#14172C24"), companion.c("#172C24"), companion.c("#0F172C24"), companion.c("#5B6B60"), companion.c("#1FE8202A"), companion.c("#D62430"));
            MIDNIGHT = new CardStyle(companion.c("#47C76DF0"), Integer.valueOf(companion.c("#14C76DF0")), companion.c("#A6C76DF0"), 0, companion.c("#C76DF0"), companion.c("#C76DF0"), companion.c("#FFF6DF"), companion.c("#99E1B8F4"), companion.c("#C76DF0"), companion.c("#FFFFFF"), companion.c("#0FFFFFFF"), companion.c("#BFC8BF"), companion.c("#29E8202A"), companion.c("#FF787E"));
            MIDNIGHT_SELECTED = new CardStyle(companion.c("#F6EEFC"), null, companion.c("#C76DF0"), companion.c("#C76DF0"), companion.c("#C76DF0"), companion.c("#C76DF0"), companion.c("#4A2068"), companion.c("#994A2068"), companion.c("#C76DF0"), companion.c("#FFFFFF"), companion.c("#0F4A2068"), companion.c("#6E4E86"), companion.c("#1FE8202A"), companion.c("#D62430"));
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/ui/MailCardAdapter$Companion;", "", "<init>", "()V", "PAYLOAD_TIMER", "", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

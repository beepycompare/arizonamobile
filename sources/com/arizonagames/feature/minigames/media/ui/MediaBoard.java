package com.arizonagames.feature.minigames.media.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizonagames.feature.minigames.media.databinding.ItemMediaCardBinding;
import com.arizonagames.feature.minigames.media.model.MediaAssets;
import com.arizonagames.feature.minigames.media.model.MediaCard;
import com.arizonagames.feature.minigames.media.model.MediaCardFace;
import com.arizonagames.feature.minigames.media.model.MediaCardState;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import ru.mrlargha.commonui.R;
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B4\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012#\b\u0002\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u0014\u001a\u00020\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0019J\u0018\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J \u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/arizonagames/feature/minigames/media/ui/MediaBoard;", "", TtmlNode.RUBY_CONTAINER, "Landroid/widget/LinearLayout;", "onCardClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", FirebaseAnalytics.Param.INDEX, "", "<init>", "(Landroid/widget/LinearLayout;Lkotlin/jvm/functions/Function1;)V", "inflater", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "cardViews", "", "Lcom/arizonagames/feature/minigames/media/databinding/ItemMediaCardBinding;", "columns", "render", "cards", "", "Lcom/arizonagames/feature/minigames/media/model/MediaCard;", "isLocked", "", "build", "count", "bindCard", "view", "card", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MediaBoard {
    private final List<ItemMediaCardBinding> cardViews;
    private int columns;
    private final LinearLayout container;
    private final LayoutInflater inflater;
    private final Function1<Integer, Unit> onCardClick;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MediaCardState.values().length];
            try {
                iArr[MediaCardState.OPENED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaCardState.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MediaBoard(LinearLayout container, Function1<? super Integer, Unit> onCardClick) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(onCardClick, "onCardClick");
        this.container = container;
        this.onCardClick = onCardClick;
        this.inflater = LayoutInflater.from(container.getContext());
        this.cardViews = new ArrayList();
    }

    public MediaBoard(LinearLayout linearLayout, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(linearLayout, (i & 2) != 0 ? new Function1() {
            @Override
            public final Object invoke(Object obj) {
                Unit unit;
                ((Integer) obj).intValue();
                unit = Unit.INSTANCE;
                return unit;
            }
        } : function1);
    }

    public final void render(List<MediaCard> cards, int i, boolean z) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        if (cards.size() != this.cardViews.size() || i != this.columns) {
            build(cards.size(), i);
        }
        int i2 = 0;
        for (Object obj : cards) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            bindCard(this.cardViews.get(i2), (MediaCard) obj, z);
            i2 = i3;
        }
    }

    private final void build(int i, int i2) {
        this.columns = i2;
        this.container.removeAllViews();
        this.cardViews.clear();
        Resources resources = this.container.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen._5sdp);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen._4sdp);
        int i3 = 0;
        for (Object obj : CollectionsKt.chunked(RangesKt.until(0, i), i2)) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            LinearLayout linearLayout = new LinearLayout(this.container.getContext());
            linearLayout.setOrientation(0);
            int i5 = 0;
            for (Object obj2 : (List) obj) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final int intValue = ((Number) obj2).intValue();
                ItemMediaCardBinding inflate = ItemMediaCardBinding.inflate(this.inflater, linearLayout, false);
                Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                ViewGroup.LayoutParams layoutParams = inflate.getRoot().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ((LinearLayout.LayoutParams) layoutParams).setMarginStart(i5 == 0 ? 0 : dimensionPixelSize2);
                inflate.getRoot().setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        MediaBoard.build$lambda$0$1$0(MediaBoard.this, intValue, view);
                    }
                });
                linearLayout.addView(inflate.getRoot());
                this.cardViews.add(inflate);
                i5 = i6;
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.topMargin = i3 == 0 ? 0 : dimensionPixelSize;
            this.container.addView(linearLayout, layoutParams2);
            i3 = i4;
        }
    }

    public static final void build$lambda$0$1$0(MediaBoard mediaBoard, int i, View view) {
        mediaBoard.onCardClick.invoke(Integer.valueOf(i));
    }

    private final void bindCard(ItemMediaCardBinding itemMediaCardBinding, MediaCard mediaCard, boolean z) {
        MediaCardFace face = mediaCard.getFace();
        Integer num = null;
        if (mediaCard.getState() == MediaCardState.HIDDEN) {
            face = null;
        }
        Context context = itemMediaCardBinding.getRoot().getContext();
        itemMediaCardBinding.cardPaper.setImageResource(face != null ? com.arizonagames.feature.minigames.media.R.drawable.media_card_front : com.arizonagames.feature.minigames.media.R.drawable.media_card_back);
        Integer emblem = face != null ? MediaAssets.INSTANCE.emblem(face.getFactionId()) : null;
        boolean z2 = false;
        itemMediaCardBinding.cardEmblem.setVisibility(emblem != null ? 0 : 8);
        if (emblem != null) {
            ImageView cardEmblem = itemMediaCardBinding.cardEmblem;
            Intrinsics.checkNotNullExpressionValue(cardEmblem, "cardEmblem");
            cardEmblem.setImageResource(emblem.intValue());
        }
        itemMediaCardBinding.cardBadge.setVisibility((face == null || face.getPlace() <= 0) ? 8 : 0);
        TextView textView = itemMediaCardBinding.cardBadgeText;
        String valueOf = face != null ? String.valueOf(face.getPlace()) : null;
        if (valueOf == null) {
            valueOf = "";
        }
        textView.setText(valueOf);
        itemMediaCardBinding.cardMatchedLine.setVisibility(mediaCard.getState() == MediaCardState.MATCHED ? 0 : 8);
        int i = WhenMappings.$EnumSwitchMapping$0[mediaCard.getState().ordinal()];
        if (i == 1) {
            num = Integer.valueOf(com.arizonagames.feature.minigames.media.R.color.media_focus);
        } else if (i == 2) {
            num = Integer.valueOf(com.arizonagames.feature.minigames.media.R.color.media_red);
        }
        itemMediaCardBinding.cardFocus.setVisibility(num != null ? 0 : 8);
        if (num != null) {
            itemMediaCardBinding.cardFocus.setBorder(context.getColor(num.intValue()));
        }
        FrameLayout root = itemMediaCardBinding.getRoot();
        if (mediaCard.getState() == MediaCardState.HIDDEN && !z) {
            z2 = true;
        }
        root.setEnabled(z2);
    }
}

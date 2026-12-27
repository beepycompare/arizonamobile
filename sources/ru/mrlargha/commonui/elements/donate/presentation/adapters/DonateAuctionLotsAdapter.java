package ru.mrlargha.commonui.elements.donate.presentation.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.databinding.DonateAuctionChipBinding;
import ru.mrlargha.commonui.databinding.DonateAuctionLotItemBinding;
import ru.mrlargha.commonui.databinding.DonateAuctionLotItemRowBinding;
import ru.mrlargha.commonui.elements.donate.presentation.adapters.DonateAuctionLotsAdapter;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotCard;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotState;
import ru.mrlargha.commonui.elements.donate.utils.DonateAuctionChipStyle;
import ru.mrlargha.commonui.elements.donate.utils.DonateAuctionUtilsKt;
import ru.mrlargha.commonui.elements.donate.utils.DonateUtilsKt;
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u001f2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u001e\u001fB*\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\u0013\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0006H\u0016J\u001c\u0010\u0017\u001a\u00020\n2\n\u0010\u0018\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J*\u0010\u0017\u001a\u00020\n2\n\u0010\u0018\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\u0006\u0010\u001d\u001a\u00020\nR)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateAuctionLotsAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionLotCard;", "Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateAuctionLotsAdapter$LotViewHolder;", "onInfoClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "lotId", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "serverOffsetMs", "", "getServerOffsetMs", "()J", "setServerOffsetMs", "(J)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "payloads", "", "", DonateAuctionLotsAdapter.PAYLOAD_TICK, "LotViewHolder", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionLotsAdapter extends ListAdapter<DonateAuctionLotCard, LotViewHolder> {
    @Deprecated
    public static final float DIMMED_ALPHA = 0.35f;
    @Deprecated
    public static final String PAYLOAD_TICK = "tick";
    private final Function1<Integer, Unit> onInfoClick;
    private long serverOffsetMs;
    private static final Companion Companion = new Companion(null);
    private static final int BORDER = Color.parseColor("#14FFFFFF");
    private static final int WON_BORDER = Color.parseColor("#7BE33A");
    private static final int GREEN = Color.parseColor("#7BE33A");
    private static final int GOLD = Color.parseColor("#FFC21A");
    private static final int MUTED = Color.parseColor("#CCFFFFFF");
    private static final DiffUtil.ItemCallback<DonateAuctionLotCard> diffCallback = new DiffUtil.ItemCallback<DonateAuctionLotCard>() {
        @Override
        public boolean areItemsTheSame(DonateAuctionLotCard oldItem, DonateAuctionLotCard newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId() && oldItem.getState() == newItem.getState();
        }

        @Override
        public boolean areContentsTheSame(DonateAuctionLotCard oldItem, DonateAuctionLotCard newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    };

    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((LotViewHolder) viewHolder, i, (List<Object>) list);
    }

    public DonateAuctionLotsAdapter(Function1<? super Integer, Unit> onInfoClick) {
        super(diffCallback);
        Intrinsics.checkNotNullParameter(onInfoClick, "onInfoClick");
        this.onInfoClick = onInfoClick;
    }

    public final long getServerOffsetMs() {
        return this.serverOffsetMs;
    }

    public final void setServerOffsetMs(long j) {
        this.serverOffsetMs = j;
    }

    @Override
    public LotViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DonateAuctionLotItemBinding inflate = DonateAuctionLotItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new LotViewHolder(this, inflate);
    }

    @Override
    public void onBindViewHolder(LotViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        DonateAuctionLotCard item = getItem(i);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        holder.bind(item);
    }

    public void onBindViewHolder(LotViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.contains(PAYLOAD_TICK)) {
            DonateAuctionLotCard item = getItem(i);
            Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
            holder.bindChip(item);
            return;
        }
        super.onBindViewHolder((DonateAuctionLotsAdapter) holder, i, payloads);
    }

    public final void tick() {
        List<DonateAuctionLotCard> currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        int i = 0;
        for (Object obj : currentList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            DonateAuctionLotCard donateAuctionLotCard = (DonateAuctionLotCard) obj;
            if (donateAuctionLotCard.isNext() && donateAuctionLotCard.getStartUnix() > 0) {
                notifyItemChanged(i, PAYLOAD_TICK);
            }
            i = i2;
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJA\u0010\u0006\u001a\u00020\u0007*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateAuctionLotsAdapter$LotViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lru/mrlargha/commonui/databinding/DonateAuctionLotItemBinding;", "<init>", "(Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateAuctionLotsAdapter;Lru/mrlargha/commonui/databinding/DonateAuctionLotItemBinding;)V", "bind", "", "lot", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionLotCard;", "bindChip", "Lru/mrlargha/commonui/databinding/DonateAuctionLotItemRowBinding;", Constants.ScionAnalytics.PARAM_LABEL, "", "value", "valueColor", "", "showCrown", "", "currencyIcon", "(Lru/mrlargha/commonui/databinding/DonateAuctionLotItemRowBinding;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/Integer;)V", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public final class LotViewHolder extends RecyclerView.ViewHolder {
        private final DonateAuctionLotItemBinding binding;
        final DonateAuctionLotsAdapter this$0;

        @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DonateAuctionLotState.values().length];
                try {
                    iArr[DonateAuctionLotState.SOLD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DonateAuctionLotState.UNSOLD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DonateAuctionLotState.CANCELED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public LotViewHolder(DonateAuctionLotsAdapter donateAuctionLotsAdapter, DonateAuctionLotItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = donateAuctionLotsAdapter;
            this.binding = binding;
        }

        public final void bind(final DonateAuctionLotCard lot) {
            String string;
            Intrinsics.checkNotNullParameter(lot, "lot");
            DonateAuctionLotItemBinding donateAuctionLotItemBinding = this.binding;
            final DonateAuctionLotsAdapter donateAuctionLotsAdapter = this.this$0;
            Context context = donateAuctionLotItemBinding.getRoot().getContext();
            donateAuctionLotItemBinding.getRoot().setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    DonateAuctionLotsAdapter.LotViewHolder.bind$lambda$0$0(DonateAuctionLotsAdapter.this, lot, view);
                }
            });
            donateAuctionLotItemBinding.lotItemName.setText(lot.getName());
            ImageView lotItemImage = donateAuctionLotItemBinding.lotItemImage;
            Intrinsics.checkNotNullExpressionValue(lotItemImage, "lotItemImage");
            DonateAuctionUtilsKt.setAuctionLotImage(lotItemImage, lot.getImage());
            donateAuctionLotItemBinding.lotItemImage.setAlpha(lot.getState() == DonateAuctionLotState.UNSOLD || lot.getState() == DonateAuctionLotState.CANCELED ? 0.35f : 1.0f);
            donateAuctionLotItemBinding.lotItemCard.setBorder(lot.getYouWinner() ? DonateAuctionLotsAdapter.Companion.getWON_BORDER() : DonateAuctionLotsAdapter.Companion.getBORDER());
            bindChip(lot);
            int auctionCurrencyIcon = DonateAuctionUtilsKt.auctionCurrencyIcon(lot.getCurrency());
            String quantityString = context.getResources().getQuantityString(R.plurals.donate_auction_bids_count, lot.getBetsCount(), Integer.valueOf(lot.getBetsCount()));
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            String[] strArr = {DonateAuctionUtilsKt.formatAuctionDate(lot.getFinishedUnix()), quantityString};
            ArrayList arrayList = new ArrayList();
            for (Object obj : CollectionsKt.listOf((Object[]) strArr)) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            String joinToString$default = CollectionsKt.joinToString$default(arrayList, " · ", null, null, 0, null, null, 62, null);
            int i = WhenMappings.$EnumSwitchMapping$0[lot.getState().ordinal()];
            if (i == 1) {
                DonateAuctionLotItemRowBinding lotItemRowFirst = donateAuctionLotItemBinding.lotItemRowFirst;
                Intrinsics.checkNotNullExpressionValue(lotItemRowFirst, "lotItemRowFirst");
                String string2 = context.getString(R.string.donate_auction_winner);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                bind$default(this, lotItemRowFirst, string2, lot.getWinner(), lot.getYouWinner() ? DonateAuctionLotsAdapter.Companion.getGREEN() : DonateAuctionLotsAdapter.Companion.getGOLD(), true, null, 16, null);
                DonateAuctionLotItemRowBinding lotItemRowSecond = donateAuctionLotItemBinding.lotItemRowSecond;
                Intrinsics.checkNotNullExpressionValue(lotItemRowSecond, "lotItemRowSecond");
                String string3 = context.getString(R.string.donate_auction_lot_bet);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                bind$default(this, lotItemRowSecond, string3, DonateUtilsKt.formatWithSpaces(lot.getBet()), 0, false, Integer.valueOf(auctionCurrencyIcon), 12, null);
                DonateAuctionLotItemRowBinding lotItemRowThird = donateAuctionLotItemBinding.lotItemRowThird;
                Intrinsics.checkNotNullExpressionValue(lotItemRowThird, "lotItemRowThird");
                String string4 = context.getString(R.string.donate_auction_lot_finished_at);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                bind$default(this, lotItemRowThird, string4, joinToString$default, 0, false, null, 28, null);
            } else if (i == 2) {
                DonateAuctionLotItemRowBinding lotItemRowFirst2 = donateAuctionLotItemBinding.lotItemRowFirst;
                Intrinsics.checkNotNullExpressionValue(lotItemRowFirst2, "lotItemRowFirst");
                String string5 = context.getString(R.string.donate_auction_lot_status);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                String string6 = context.getString(R.string.donate_auction_lot_unsold);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                bind$default(this, lotItemRowFirst2, string5, string6, DonateAuctionLotsAdapter.Companion.getMUTED(), false, null, 24, null);
                DonateAuctionLotItemRowBinding lotItemRowSecond2 = donateAuctionLotItemBinding.lotItemRowSecond;
                Intrinsics.checkNotNullExpressionValue(lotItemRowSecond2, "lotItemRowSecond");
                String string7 = context.getString(R.string.donate_auction_lot_start_price);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                bind$default(this, lotItemRowSecond2, string7, DonateUtilsKt.formatWithSpaces(lot.getStartPrice()), DonateAuctionLotsAdapter.Companion.getMUTED(), false, Integer.valueOf(auctionCurrencyIcon), 8, null);
                DonateAuctionLotItemRowBinding lotItemRowThird2 = donateAuctionLotItemBinding.lotItemRowThird;
                Intrinsics.checkNotNullExpressionValue(lotItemRowThird2, "lotItemRowThird");
                String string8 = context.getString(R.string.donate_auction_lot_finished_at);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                bind$default(this, lotItemRowThird2, string8, joinToString$default, 0, false, null, 28, null);
            } else if (i == 3) {
                DonateAuctionLotItemRowBinding lotItemRowFirst3 = donateAuctionLotItemBinding.lotItemRowFirst;
                Intrinsics.checkNotNullExpressionValue(lotItemRowFirst3, "lotItemRowFirst");
                String string9 = context.getString(R.string.donate_auction_lot_status);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                String string10 = context.getString(R.string.donate_auction_result_canceled);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                bind$default(this, lotItemRowFirst3, string9, string10, DonateAuctionLotsAdapter.Companion.getMUTED(), false, null, 24, null);
                DonateAuctionLotItemRowBinding lotItemRowSecond3 = donateAuctionLotItemBinding.lotItemRowSecond;
                Intrinsics.checkNotNullExpressionValue(lotItemRowSecond3, "lotItemRowSecond");
                String string11 = context.getString(R.string.donate_auction_lot_bids_label);
                Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                String string12 = context.getString(R.string.donate_auction_lot_refunded);
                Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                bind$default(this, lotItemRowSecond3, string11, string12, DonateAuctionLotsAdapter.Companion.getGREEN(), false, null, 24, null);
                DonateAuctionLotItemRowBinding lotItemRowThird3 = donateAuctionLotItemBinding.lotItemRowThird;
                Intrinsics.checkNotNullExpressionValue(lotItemRowThird3, "lotItemRowThird");
                String string13 = context.getString(R.string.donate_auction_lot_finished_at);
                Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                bind$default(this, lotItemRowThird3, string13, joinToString$default, 0, false, null, 28, null);
            } else {
                DonateAuctionLotItemRowBinding lotItemRowFirst4 = donateAuctionLotItemBinding.lotItemRowFirst;
                Intrinsics.checkNotNullExpressionValue(lotItemRowFirst4, "lotItemRowFirst");
                String string14 = context.getString(R.string.donate_auction_lot_start);
                Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                if (lot.getStartUnix() > 0) {
                    string = context.getString(R.string.donate_auction_lot_approx, DonateAuctionUtilsKt.formatAuctionDate(lot.getStartUnix()));
                } else {
                    string = context.getString(R.string.donate_auction_lot_not_set);
                }
                Intrinsics.checkNotNull(string);
                bind$default(this, lotItemRowFirst4, string14, string, 0, false, null, 28, null);
                DonateAuctionLotItemRowBinding lotItemRowSecond4 = donateAuctionLotItemBinding.lotItemRowSecond;
                Intrinsics.checkNotNullExpressionValue(lotItemRowSecond4, "lotItemRowSecond");
                String string15 = context.getString(R.string.donate_auction_lot_start_price);
                Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                bind$default(this, lotItemRowSecond4, string15, DonateUtilsKt.formatWithSpaces(lot.getStartPrice()), 0, false, Integer.valueOf(auctionCurrencyIcon), 12, null);
                DonateAuctionLotItemRowBinding lotItemRowThird4 = donateAuctionLotItemBinding.lotItemRowThird;
                Intrinsics.checkNotNullExpressionValue(lotItemRowThird4, "lotItemRowThird");
                String string16 = context.getString(R.string.donate_auction_lot_step);
                Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
                bind$default(this, lotItemRowThird4, string16, DonateUtilsKt.formatWithSpaces(lot.getBetStep()), 0, false, Integer.valueOf(auctionCurrencyIcon), 12, null);
            }
        }

        public static final void bind$lambda$0$0(DonateAuctionLotsAdapter donateAuctionLotsAdapter, DonateAuctionLotCard donateAuctionLotCard, View view) {
            donateAuctionLotsAdapter.onInfoClick.invoke(Integer.valueOf(donateAuctionLotCard.getId()));
        }

        public final void bindChip(DonateAuctionLotCard lot) {
            Intrinsics.checkNotNullParameter(lot, "lot");
            DonateAuctionLotItemBinding donateAuctionLotItemBinding = this.binding;
            DonateAuctionLotsAdapter donateAuctionLotsAdapter = this.this$0;
            Context context = donateAuctionLotItemBinding.getRoot().getContext();
            int i = WhenMappings.$EnumSwitchMapping$0[lot.getState().ordinal()];
            if (i == 1) {
                if (lot.getYouWinner()) {
                    DonateAuctionChipBinding lotItemChip = donateAuctionLotItemBinding.lotItemChip;
                    Intrinsics.checkNotNullExpressionValue(lotItemChip, "lotItemChip");
                    DonateAuctionChipStyle donateAuctionChipStyle = DonateAuctionChipStyle.GREEN;
                    String string = context.getString(R.string.donate_auction_status_won);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    DonateAuctionUtilsKt.applyStyle(lotItemChip, donateAuctionChipStyle, string);
                    return;
                }
                DonateAuctionChipBinding lotItemChip2 = donateAuctionLotItemBinding.lotItemChip;
                Intrinsics.checkNotNullExpressionValue(lotItemChip2, "lotItemChip");
                DonateAuctionChipStyle donateAuctionChipStyle2 = DonateAuctionChipStyle.GRAY;
                String string2 = context.getString(R.string.donate_auction_status_sold);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                DonateAuctionUtilsKt.applyStyle(lotItemChip2, donateAuctionChipStyle2, string2);
            } else if (i == 2) {
                DonateAuctionChipBinding lotItemChip3 = donateAuctionLotItemBinding.lotItemChip;
                Intrinsics.checkNotNullExpressionValue(lotItemChip3, "lotItemChip");
                DonateAuctionChipStyle donateAuctionChipStyle3 = DonateAuctionChipStyle.RED;
                String string3 = context.getString(R.string.donate_auction_status_not_sold);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                DonateAuctionUtilsKt.applyStyle(lotItemChip3, donateAuctionChipStyle3, string3);
            } else if (i == 3) {
                DonateAuctionChipBinding lotItemChip4 = donateAuctionLotItemBinding.lotItemChip;
                Intrinsics.checkNotNullExpressionValue(lotItemChip4, "lotItemChip");
                DonateAuctionChipStyle donateAuctionChipStyle4 = DonateAuctionChipStyle.GRAY;
                String string4 = context.getString(R.string.donate_auction_status_cancelled);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                DonateAuctionUtilsKt.applyStyle(lotItemChip4, donateAuctionChipStyle4, string4);
            } else if (lot.getStartUnix() <= 0) {
                DonateAuctionChipBinding lotItemChip5 = donateAuctionLotItemBinding.lotItemChip;
                Intrinsics.checkNotNullExpressionValue(lotItemChip5, "lotItemChip");
                DonateAuctionChipStyle donateAuctionChipStyle5 = DonateAuctionChipStyle.GRAY;
                String string5 = context.getString(R.string.donate_auction_lot_not_scheduled);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                DonateAuctionUtilsKt.applyStyle(lotItemChip5, donateAuctionChipStyle5, string5);
            } else if (lot.isNext()) {
                DonateAuctionChipBinding lotItemChip6 = donateAuctionLotItemBinding.lotItemChip;
                Intrinsics.checkNotNullExpressionValue(lotItemChip6, "lotItemChip");
                DonateAuctionChipStyle donateAuctionChipStyle6 = DonateAuctionChipStyle.TIMER_BLUE;
                int i2 = R.string.donate_auction_lot_starts_in;
                Intrinsics.checkNotNull(context);
                String string6 = context.getString(i2, DonateAuctionUtilsKt.formatAuctionStartCountdown(context, DonateAuctionUtilsKt.auctionRemainingMs(lot.getStartUnix(), donateAuctionLotsAdapter.getServerOffsetMs())));
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                DonateAuctionUtilsKt.applyStyle(lotItemChip6, donateAuctionChipStyle6, string6);
            } else {
                DonateAuctionChipBinding lotItemChip7 = donateAuctionLotItemBinding.lotItemChip;
                Intrinsics.checkNotNullExpressionValue(lotItemChip7, "lotItemChip");
                DonateAuctionChipStyle donateAuctionChipStyle7 = DonateAuctionChipStyle.SOON;
                String string7 = context.getString(R.string.donate_auction_lot_approx, DonateAuctionUtilsKt.formatAuctionDate(lot.getStartUnix()));
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                DonateAuctionUtilsKt.applyStyle(lotItemChip7, donateAuctionChipStyle7, string7);
            }
        }

        static void bind$default(LotViewHolder lotViewHolder, DonateAuctionLotItemRowBinding donateAuctionLotItemRowBinding, String str, String str2, int i, boolean z, Integer num, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                i = -1;
            }
            int i3 = i;
            if ((i2 & 8) != 0) {
                z = false;
            }
            boolean z2 = z;
            if ((i2 & 16) != 0) {
                num = null;
            }
            lotViewHolder.bind(donateAuctionLotItemRowBinding, str, str2, i3, z2, num);
        }

        private final void bind(DonateAuctionLotItemRowBinding donateAuctionLotItemRowBinding, String str, String str2, int i, boolean z, Integer num) {
            donateAuctionLotItemRowBinding.lotRowLabel.setText(str);
            donateAuctionLotItemRowBinding.lotRowValue.setText(str2);
            donateAuctionLotItemRowBinding.lotRowValue.setTextColor(i);
            ImageView lotRowIcon = donateAuctionLotItemRowBinding.lotRowIcon;
            Intrinsics.checkNotNullExpressionValue(lotRowIcon, "lotRowIcon");
            lotRowIcon.setVisibility(z ? 0 : 8);
            ImageView lotRowCurrency = donateAuctionLotItemRowBinding.lotRowCurrency;
            Intrinsics.checkNotNullExpressionValue(lotRowCurrency, "lotRowCurrency");
            lotRowCurrency.setVisibility(num != null ? 0 : 8);
            if (num != null) {
                ImageView lotRowCurrency2 = donateAuctionLotItemRowBinding.lotRowCurrency;
                Intrinsics.checkNotNullExpressionValue(lotRowCurrency2, "lotRowCurrency");
                lotRowCurrency2.setImageResource(num.intValue());
            }
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0012\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateAuctionLotsAdapter$Companion;", "", "<init>", "()V", "PAYLOAD_TICK", "", "DIMMED_ALPHA", "", "BORDER", "", "getBORDER", "()I", "WON_BORDER", "getWON_BORDER", "GREEN", "getGREEN", "GOLD", "getGOLD", "MUTED", "getMUTED", "diffCallback", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionLotCard;", "getDiffCallback", "()Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getBORDER() {
            return DonateAuctionLotsAdapter.BORDER;
        }

        public final int getWON_BORDER() {
            return DonateAuctionLotsAdapter.WON_BORDER;
        }

        public final int getGREEN() {
            return DonateAuctionLotsAdapter.GREEN;
        }

        public final int getGOLD() {
            return DonateAuctionLotsAdapter.GOLD;
        }

        public final int getMUTED() {
            return DonateAuctionLotsAdapter.MUTED;
        }

        public final DiffUtil.ItemCallback<DonateAuctionLotCard> getDiffCallback() {
            return DonateAuctionLotsAdapter.diffCallback;
        }
    }
}

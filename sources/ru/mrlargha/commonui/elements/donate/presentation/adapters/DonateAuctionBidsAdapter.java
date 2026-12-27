package ru.mrlargha.commonui.elements.donate.presentation.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.databinding.DonateAuctionBidItemBinding;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionBid;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionCurrency;
import ru.mrlargha.commonui.elements.donate.utils.DonateAuctionUtilsKt;
import ru.mrlargha.commonui.elements.donate.utils.DonateUtilsKt;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0016\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\r\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001c\u0010\u0012\u001a\u00020\u00132\n\u0010\u0014\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0011H\u0016R$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateAuctionBidsAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionBid;", "Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateAuctionBidsAdapter$BidViewHolder;", "<init>", "()V", "value", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCurrency;", FirebaseAnalytics.Param.CURRENCY, "getCurrency", "()Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCurrency;", "setCurrency", "(Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCurrency;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "BidViewHolder", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionBidsAdapter extends ListAdapter<DonateAuctionBid, BidViewHolder> {
    private DonateAuctionCurrency currency;
    private static final Companion Companion = new Companion(null);
    private static final int ROW_BACKGROUND = Color.parseColor("#0FFFFFFF");
    private static final int OWN_ROW_BACKGROUND = Color.parseColor("#267BE33A");
    private static final int OWN_ROW_BORDER = Color.parseColor("#7BE33A");
    private static final DiffUtil.ItemCallback<DonateAuctionBid> diffCallback = new DiffUtil.ItemCallback<DonateAuctionBid>() {
        @Override
        public boolean areItemsTheSame(DonateAuctionBid oldItem, DonateAuctionBid newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getName(), newItem.getName()) && oldItem.getTimeUnix() == newItem.getTimeUnix() && oldItem.getAmount() == newItem.getAmount();
        }

        @Override
        public boolean areContentsTheSame(DonateAuctionBid oldItem, DonateAuctionBid newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    };

    public DonateAuctionBidsAdapter() {
        super(diffCallback);
        this.currency = DonateAuctionCurrency.AZ_COINS;
    }

    public final DonateAuctionCurrency getCurrency() {
        return this.currency;
    }

    public final void setCurrency(DonateAuctionCurrency value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.currency == value) {
            return;
        }
        this.currency = value;
        notifyItemRangeChanged(0, getItemCount());
    }

    @Override
    public BidViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DonateAuctionBidItemBinding inflate = DonateAuctionBidItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new BidViewHolder(this, inflate);
    }

    @Override
    public void onBindViewHolder(BidViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        DonateAuctionBid item = getItem(i);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateAuctionBidsAdapter$BidViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lru/mrlargha/commonui/databinding/DonateAuctionBidItemBinding;", "<init>", "(Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateAuctionBidsAdapter;Lru/mrlargha/commonui/databinding/DonateAuctionBidItemBinding;)V", "bind", "", "bid", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionBid;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public final class BidViewHolder extends RecyclerView.ViewHolder {
        private final DonateAuctionBidItemBinding binding;
        final DonateAuctionBidsAdapter this$0;

        public BidViewHolder(DonateAuctionBidsAdapter donateAuctionBidsAdapter, DonateAuctionBidItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = donateAuctionBidsAdapter;
            this.binding = binding;
        }

        public final void bind(DonateAuctionBid bid) {
            Intrinsics.checkNotNullParameter(bid, "bid");
            DonateAuctionBidItemBinding donateAuctionBidItemBinding = this.binding;
            DonateAuctionBidsAdapter donateAuctionBidsAdapter = this.this$0;
            donateAuctionBidItemBinding.bidPlace.setText(donateAuctionBidItemBinding.getRoot().getContext().getString(R.string.donate_auction_place, Integer.valueOf(bid.getPlace())));
            donateAuctionBidItemBinding.bidName.setText(bid.getName());
            donateAuctionBidItemBinding.bidAmount.setText(DonateUtilsKt.formatWithSpaces(bid.getAmount()));
            donateAuctionBidItemBinding.bidCurrency.setImageResource(DonateAuctionUtilsKt.auctionCurrencyIcon(donateAuctionBidsAdapter.getCurrency()));
            donateAuctionBidItemBinding.bidTime.setText(DonateAuctionUtilsKt.formatAuctionClock(bid.getTimeUnix()));
            if (bid.isMe()) {
                donateAuctionBidItemBinding.bidRowCard.setBackground(DonateAuctionBidsAdapter.Companion.getOWN_ROW_BACKGROUND());
                donateAuctionBidItemBinding.bidRowCard.setBorder(DonateAuctionBidsAdapter.Companion.getOWN_ROW_BORDER());
                donateAuctionBidItemBinding.bidName.setTextColor(DonateAuctionBidsAdapter.Companion.getOWN_ROW_BORDER());
                return;
            }
            donateAuctionBidItemBinding.bidRowCard.setBackground(DonateAuctionBidsAdapter.Companion.getROW_BACKGROUND());
            donateAuctionBidItemBinding.bidRowCard.setBorder(0);
            donateAuctionBidItemBinding.bidName.setTextColor(-1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateAuctionBidsAdapter$Companion;", "", "<init>", "()V", "ROW_BACKGROUND", "", "getROW_BACKGROUND", "()I", "OWN_ROW_BACKGROUND", "getOWN_ROW_BACKGROUND", "OWN_ROW_BORDER", "getOWN_ROW_BORDER", "diffCallback", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionBid;", "getDiffCallback", "()Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getROW_BACKGROUND() {
            return DonateAuctionBidsAdapter.ROW_BACKGROUND;
        }

        public final int getOWN_ROW_BACKGROUND() {
            return DonateAuctionBidsAdapter.OWN_ROW_BACKGROUND;
        }

        public final int getOWN_ROW_BORDER() {
            return DonateAuctionBidsAdapter.OWN_ROW_BORDER;
        }

        public final DiffUtil.ItemCallback<DonateAuctionBid> getDiffCallback() {
            return DonateAuctionBidsAdapter.diffCallback;
        }
    }
}

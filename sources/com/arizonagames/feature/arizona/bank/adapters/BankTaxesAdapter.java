package com.arizonagames.feature.arizona.bank.adapters;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.arizona.bank.BankTaxInfo;
import com.arizonagames.feature.arizona.bank.R;
import com.arizonagames.feature.arizona.bank.adapters.BankTaxesAdapter;
import com.arizonagames.feature.arizona.bank.databinding.BankTaxPayAllItemBinding;
import com.arizonagames.feature.arizona.bank.databinding.BankTaxTransportItemBinding;
import com.arizonagames.feature.arizona.bank.ui.BankClickAnimationKt;
import com.arizonagames.feature.arizona.bank.ui.BankUiFormatterKt;
import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003!\"#B)\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005H\u0016J\u0018\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0005H\u0016J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0016J\b\u0010\u001c\u001a\u00020\u0005H\u0016J\u001c\u0010\u001d\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005J\u0010\u0010 \u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0005H\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006$"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/adapters/BankTaxesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onTaxClick", "Lkotlin/Function1;", "", "", "onPayAllClick", "Lkotlin/Function0;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "items", "", "Lcom/arizonagames/feature/arizona/bank/BankTaxInfo;", "totalCost", "", "hasPayAllButton", "", "getHasPayAllButton", "()Z", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "getItemViewType", "getItemCount", "submitList", "data", "getSpanSize", "isPayAllPosition", "Companion", "BankTaxViewHolder", "BankPayAllViewHolder", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BankTaxesAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final Companion Companion = new Companion(null);
    private static final int PAY_ALL_SPAN_SIZE = 2;
    private static final int TAX_SPAN_SIZE = 1;
    private static final int VIEW_TYPE_PAY_ALL = 1;
    private static final int VIEW_TYPE_TAX = 0;
    private List<BankTaxInfo> items;
    private final Function0<Unit> onPayAllClick;
    private final Function1<Integer, Unit> onTaxClick;
    private long totalCost;

    public BankTaxesAdapter(Function1<? super Integer, Unit> onTaxClick, Function0<Unit> onPayAllClick) {
        Intrinsics.checkNotNullParameter(onTaxClick, "onTaxClick");
        Intrinsics.checkNotNullParameter(onPayAllClick, "onPayAllClick");
        this.onTaxClick = onTaxClick;
        this.onPayAllClick = onPayAllClick;
        this.items = CollectionsKt.emptyList();
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/adapters/BankTaxesAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE_TAX", "", "VIEW_TYPE_PAY_ALL", "TAX_SPAN_SIZE", "PAY_ALL_SPAN_SIZE", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final boolean getHasPayAllButton() {
        return this.totalCost > 0;
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (i == 1) {
            BankTaxPayAllItemBinding inflate = BankTaxPayAllItemBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new BankPayAllViewHolder(inflate);
        }
        BankTaxTransportItemBinding inflate2 = BankTaxTransportItemBinding.inflate(from, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        return new BankTaxViewHolder(inflate2);
    }

    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof BankTaxViewHolder) {
            ((BankTaxViewHolder) holder).bind(this.items.get(i), this.onTaxClick);
        } else if (holder instanceof BankPayAllViewHolder) {
            ((BankPayAllViewHolder) holder).bind(this.totalCost, this.onPayAllClick);
        }
    }

    @Override
    public int getItemViewType(int i) {
        return isPayAllPosition(i) ? 1 : 0;
    }

    @Override
    public int getItemCount() {
        return this.items.size() + (getHasPayAllButton() ? 1 : 0);
    }

    public final void submitList(List<BankTaxInfo> data, long j) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.items = BankTaxesAdapterKt.sortedForDisplay(data);
        this.totalCost = j;
        notifyDataSetChanged();
    }

    public final int getSpanSize(int i) {
        return isPayAllPosition(i) ? 2 : 1;
    }

    private final boolean isPayAllPosition(int i) {
        return getHasPayAllButton() && i == this.items.size();
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/adapters/BankTaxesAdapter$BankTaxViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/arizonagames/feature/arizona/bank/databinding/BankTaxTransportItemBinding;", "<init>", "(Lcom/arizonagames/feature/arizona/bank/databinding/BankTaxTransportItemBinding;)V", "bind", "", FishingGameProtocol.CATCH_TYPE_ITEM, "Lcom/arizonagames/feature/arizona/bank/BankTaxInfo;", "onClick", "Lkotlin/Function1;", "", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class BankTaxViewHolder extends RecyclerView.ViewHolder {
        private final BankTaxTransportItemBinding binding;

        public BankTaxViewHolder(BankTaxTransportItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void bind(final com.arizonagames.feature.arizona.bank.BankTaxInfo r10, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r11) {
            /*
                r9 = this;
                java.lang.String r0 = "item"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                java.lang.String r0 = "onClick"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                com.arizonagames.feature.arizona.bank.databinding.BankTaxTransportItemBinding r9 = r9.binding
                android.widget.TextView r0 = r9.bankTaxTransportTitle
                java.lang.String r1 = r10.getTitle()
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                r0.setText(r1)
                android.widget.TextView r0 = r9.bankTaxTransportPrice
                java.lang.String r1 = r10.getTag()
                r2 = 0
                if (r1 == 0) goto L3a
                r3 = r1
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                boolean r3 = kotlin.text.StringsKt.isBlank(r3)
                r3 = r3 ^ 1
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                boolean r3 = r3.booleanValue()
                if (r3 == 0) goto L34
                goto L35
            L34:
                r1 = r2
            L35:
                if (r1 == 0) goto L3a
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                goto L4f
            L3a:
                long r3 = r10.getTax()
                android.widget.FrameLayout r1 = r9.getRoot()
                android.content.Context r1 = r1.getContext()
                java.lang.String r5 = "getContext(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
                java.lang.CharSequence r1 = com.arizonagames.feature.arizona.bank.ui.BankUiFormatterKt.toBankMoneyText(r3, r1)
            L4f:
                r0.setText(r1)
                android.widget.ImageView r3 = r9.bankTaxImage
                java.lang.String r0 = "bankTaxImage"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                java.lang.String r4 = com.arizonagames.feature.arizona.bank.adapters.BankTaxesAdapterKt.resolveTaxImagePath(r10)
                r7 = 2
                r8 = 0
                r5 = 0
                r6 = 1
                com.arizonagames.feature.arizona.bank.ui.BankImageLoaderKt.loadBankImage$default(r3, r4, r5, r6, r7, r8)
                android.widget.FrameLayout r0 = r9.bankTaxTransportItem
                boolean r1 = r10.getDisabled()
                r1 = r1 ^ 1
                r0.setEnabled(r1)
                android.widget.FrameLayout r0 = r9.bankTaxTransportContent
                boolean r1 = r10.getDisabled()
                if (r1 == 0) goto L7b
                r1 = 1059984507(0x3f2e147b, float:0.68)
                goto L7d
            L7b:
                r1 = 1065353216(0x3f800000, float:1.0)
            L7d:
                r0.setAlpha(r1)
                ru.mrlargha.commonui.utils.ui.CustomCardView r0 = r9.bankTaxTransportDisabledOverlay
                boolean r1 = r10.getDisabled()
                r3 = 0
                r4 = 8
                if (r1 == 0) goto L8d
                r1 = r3
                goto L8e
            L8d:
                r1 = r4
            L8e:
                r0.setVisibility(r1)
                ru.mrlargha.commonui.utils.ui.CustomCardView r0 = r9.bankTaxTransportLock
                boolean r1 = r10.getDisabled()
                if (r1 == 0) goto L9a
                goto L9b
            L9a:
                r3 = r4
            L9b:
                r0.setVisibility(r3)
                android.widget.FrameLayout r0 = r9.bankTaxTransportItem
                java.lang.String r1 = "bankTaxTransportItem"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                android.view.View r0 = (android.view.View) r0
                com.arizonagames.feature.arizona.bank.ui.BankClickAnimationKt.setAnimatedClickListener(r0, r2)
                boolean r0 = r10.getDisabled()
                if (r0 != 0) goto Lbf
                android.widget.FrameLayout r9 = r9.bankTaxTransportItem
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r1)
                android.view.View r9 = (android.view.View) r9
                com.arizonagames.feature.arizona.bank.adapters.BankTaxesAdapter$BankTaxViewHolder$$ExternalSyntheticLambda0 r0 = new com.arizonagames.feature.arizona.bank.adapters.BankTaxesAdapter$BankTaxViewHolder$$ExternalSyntheticLambda0
                r0.<init>()
                com.arizonagames.feature.arizona.bank.ui.BankClickAnimationKt.setAnimatedClickListener(r9, r0)
            Lbf:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.bank.adapters.BankTaxesAdapter.BankTaxViewHolder.bind(com.arizonagames.feature.arizona.bank.BankTaxInfo, kotlin.jvm.functions.Function1):void");
        }

        public static final Unit bind$lambda$0$1(Function1 function1, BankTaxInfo bankTaxInfo) {
            function1.invoke(Integer.valueOf(bankTaxInfo.getId()));
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/adapters/BankTaxesAdapter$BankPayAllViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/arizonagames/feature/arizona/bank/databinding/BankTaxPayAllItemBinding;", "<init>", "(Lcom/arizonagames/feature/arizona/bank/databinding/BankTaxPayAllItemBinding;)V", "bind", "", "totalCost", "", "onClick", "Lkotlin/Function0;", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class BankPayAllViewHolder extends RecyclerView.ViewHolder {
        private final BankTaxPayAllItemBinding binding;

        public BankPayAllViewHolder(BankTaxPayAllItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final void bind(long j, final Function0<Unit> onClick) {
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            BankTaxPayAllItemBinding bankTaxPayAllItemBinding = this.binding;
            TextView textView = bankTaxPayAllItemBinding.bankTaxPayAllText;
            SpannableStringBuilder append = new SpannableStringBuilder(bankTaxPayAllItemBinding.getRoot().getContext().getString(R.string.bank_pay_all_taxes)).append((CharSequence) "  ");
            Context context = bankTaxPayAllItemBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setText(append.append(BankUiFormatterKt.toBankMoneyText(j, context)));
            CustomCardView bankTaxPayAllItem = bankTaxPayAllItemBinding.bankTaxPayAllItem;
            Intrinsics.checkNotNullExpressionValue(bankTaxPayAllItem, "bankTaxPayAllItem");
            BankClickAnimationKt.setAnimatedClickListener(bankTaxPayAllItem, new Function0() {
                @Override
                public final Object invoke() {
                    Unit bind$lambda$0$0;
                    bind$lambda$0$0 = BankTaxesAdapter.BankPayAllViewHolder.bind$lambda$0$0(Function0.this);
                    return bind$lambda$0$0;
                }
            });
        }

        public static final Unit bind$lambda$0$0(Function0 function0) {
            function0.invoke();
            return Unit.INSTANCE;
        }
    }
}

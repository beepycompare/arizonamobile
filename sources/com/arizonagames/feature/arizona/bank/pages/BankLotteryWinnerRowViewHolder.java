package com.arizonagames.feature.arizona.bank.pages;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.arizona.bank.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/pages/BankLotteryWinnerRowViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "placeCard", "Lru/mrlargha/commonui/utils/ui/CustomCardView;", "place", "Landroid/widget/TextView;", "winnerName", "icon", "Landroid/widget/ImageView;", "prize", "enchant", "rowCard", "stripe", "bind", "", "reward", "Lcom/arizonagames/feature/arizona/bank/BankLotteryRewardInfo;", "position", "", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
final class BankLotteryWinnerRowViewHolder extends RecyclerView.ViewHolder {
    private final TextView enchant;
    private final ImageView icon;
    private final TextView place;
    private final CustomCardView placeCard;
    private final TextView prize;
    private final CustomCardView rowCard;
    private final View stripe;
    private final TextView winnerName;

    public BankLotteryWinnerRowViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.bank_lottery_winner_row_place_card);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.placeCard = (CustomCardView) findViewById;
        View findViewById2 = itemView.findViewById(R.id.bank_lottery_winner_row_place);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.place = (TextView) findViewById2;
        View findViewById3 = itemView.findViewById(R.id.bank_lottery_winner_row_name);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.winnerName = (TextView) findViewById3;
        View findViewById4 = itemView.findViewById(R.id.bank_lottery_winner_row_icon);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.icon = (ImageView) findViewById4;
        View findViewById5 = itemView.findViewById(R.id.bank_lottery_winner_row_prize);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        this.prize = (TextView) findViewById5;
        View findViewById6 = itemView.findViewById(R.id.bank_lottery_winner_row_enchant);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
        this.enchant = (TextView) findViewById6;
        View findViewById7 = itemView.findViewById(R.id.bank_lottery_winner_row_card);
        Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
        this.rowCard = (CustomCardView) findViewById7;
        View findViewById8 = itemView.findViewById(R.id.bank_lottery_winner_row_stripe);
        Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(...)");
        this.stripe = findViewById8;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.arizonagames.feature.arizona.bank.BankLotteryRewardInfo r13, int r14) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.bank.pages.BankLotteryWinnerRowViewHolder.bind(com.arizonagames.feature.arizona.bank.BankLotteryRewardInfo, int):void");
    }
}

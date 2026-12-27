package ru.mrlargha.commonui.elements.dice;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.databinding.DiceGamerItemBinding;
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\fH\u0016J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0007J\u0006\u0010\u0014\u001a\u00020\u000fJ\u000e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u000fR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lru/mrlargha/commonui/elements/dice/DicePlayerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lru/mrlargha/commonui/elements/dice/DicePlayerAdapter$DiceGamerViewHolder;", "<init>", "()V", "gamers", "", "Lru/mrlargha/commonui/elements/dice/DicePlayerData;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemCount", "onBindViewHolder", "", "holder", "position", "addGamer", "gamer", "sortGamers", "updateGamer", "Lru/mrlargha/commonui/elements/dice/DiceUpdatePlayerData;", "deleteGamer", "Lru/mrlargha/commonui/elements/dice/DiceDeletePlayerData;", "removeAllPlayers", "DiceGamerViewHolder", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DicePlayerAdapter extends RecyclerView.Adapter<DiceGamerViewHolder> {
    private final List<DicePlayerData> gamers = new ArrayList();

    @Override
    public DiceGamerViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dice_gamer_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new DiceGamerViewHolder(inflate);
    }

    @Override
    public int getItemCount() {
        return this.gamers.size();
    }

    @Override
    public void onBindViewHolder(DiceGamerViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        DicePlayerData dicePlayerData = this.gamers.get(i);
        DiceGamerItemBinding binding = holder.getBinding();
        binding.gamerNickname.setText(dicePlayerData.getName() + StringUtils.PROCESS_POSTFIX_DELIMITER);
        if (dicePlayerData.isCurrent() == 0) {
            binding.gamerNickname.setTextColor(Color.parseColor("#70FFFFFF"));
        }
        if (dicePlayerData.getStatus() != null) {
            if (Intrinsics.areEqual("0", dicePlayerData.getStatus()) || Intrinsics.areEqual("1", dicePlayerData.getStatus())) {
                binding.gamerIcon.setVisibility(4);
                binding.diceScoreBg.setVisibility(4);
                return;
            }
            binding.gamerIcon.setVisibility(0);
            binding.diceScoreBg.setVisibility(0);
            if (Intrinsics.areEqual(ExifInterface.GPS_MEASUREMENT_2D, dicePlayerData.getStatus())) {
                binding.gamerIcon.setImageResource(R.drawable.dice_host_ic);
            } else if (Intrinsics.areEqual(ExifInterface.GPS_MEASUREMENT_3D, dicePlayerData.getStatus())) {
                binding.gamerIcon.setImageResource(R.drawable.dice_gogame);
            } else if (Intrinsics.areEqual("4", dicePlayerData.getStatus())) {
                binding.gamerIcon.setImageResource(R.drawable.dice_complete);
            }
            if (dicePlayerData.getScore() == 0) {
                binding.diceScoreBg.setVisibility(4);
                return;
            }
            binding.diceScoreBg.setVisibility(0);
            binding.diceScore.setText(String.valueOf(dicePlayerData.getScore()));
        }
    }

    public final void addGamer(DicePlayerData gamer) {
        Intrinsics.checkNotNullParameter(gamer, "gamer");
        this.gamers.add(gamer);
        notifyDataSetChanged();
    }

    public final void sortGamers() {
        List sortedWith = CollectionsKt.sortedWith(this.gamers, new Comparator() {
            @Override
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final int compare(T r8, T r9) {
                /*
                    r7 = this;
                    ru.mrlargha.commonui.elements.dice.DicePlayerData r8 = (ru.mrlargha.commonui.elements.dice.DicePlayerData) r8
                    java.lang.String r7 = r8.getStatus()
                    r8 = 2
                    r0 = 1
                    r1 = 0
                    java.lang.String r2 = "4"
                    java.lang.String r3 = "3"
                    java.lang.String r4 = "2"
                    r5 = 3
                    if (r7 == 0) goto L35
                    int r6 = r7.hashCode()
                    switch(r6) {
                        case 50: goto L2c;
                        case 51: goto L23;
                        case 52: goto L1a;
                        default: goto L19;
                    }
                L19:
                    goto L35
                L1a:
                    boolean r7 = r7.equals(r2)
                    if (r7 != 0) goto L21
                    goto L35
                L21:
                    r7 = r8
                    goto L36
                L23:
                    boolean r7 = r7.equals(r3)
                    if (r7 != 0) goto L2a
                    goto L35
                L2a:
                    r7 = r0
                    goto L36
                L2c:
                    boolean r7 = r7.equals(r4)
                    if (r7 != 0) goto L33
                    goto L35
                L33:
                    r7 = r1
                    goto L36
                L35:
                    r7 = r5
                L36:
                    java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
                    java.lang.Comparable r7 = (java.lang.Comparable) r7
                    ru.mrlargha.commonui.elements.dice.DicePlayerData r9 = (ru.mrlargha.commonui.elements.dice.DicePlayerData) r9
                    java.lang.String r9 = r9.getStatus()
                    if (r9 == 0) goto L65
                    int r6 = r9.hashCode()
                    switch(r6) {
                        case 50: goto L5c;
                        case 51: goto L53;
                        case 52: goto L4c;
                        default: goto L4b;
                    }
                L4b:
                    goto L65
                L4c:
                    boolean r9 = r9.equals(r2)
                    if (r9 != 0) goto L66
                    goto L65
                L53:
                    boolean r8 = r9.equals(r3)
                    if (r8 != 0) goto L5a
                    goto L65
                L5a:
                    r8 = r0
                    goto L66
                L5c:
                    boolean r8 = r9.equals(r4)
                    if (r8 != 0) goto L63
                    goto L65
                L63:
                    r8 = r1
                    goto L66
                L65:
                    r8 = r5
                L66:
                    java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
                    java.lang.Comparable r8 = (java.lang.Comparable) r8
                    int r7 = kotlin.comparisons.ComparisonsKt.compareValues(r7, r8)
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.dice.DicePlayerAdapter$sortGamers$$inlined$sortedBy$1.compare(java.lang.Object, java.lang.Object):int");
            }
        });
        this.gamers.clear();
        this.gamers.addAll(sortedWith);
        notifyDataSetChanged();
    }

    public final void updateGamer(DiceUpdatePlayerData gamer) {
        Intrinsics.checkNotNullParameter(gamer, "gamer");
        for (DicePlayerData dicePlayerData : this.gamers) {
            if (dicePlayerData.getId() == gamer.getId()) {
                dicePlayerData.setScore(gamer.getScore());
                if (gamer.getStatus() != null) {
                    dicePlayerData.setStatus(gamer.getStatus());
                }
                notifyDataSetChanged();
                return;
            }
        }
    }

    public final void deleteGamer(DiceDeletePlayerData gamer) {
        Intrinsics.checkNotNullParameter(gamer, "gamer");
        ListIterator<DicePlayerData> listIterator = this.gamers.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.next().getId() == gamer.getId()) {
                listIterator.remove();
                notifyDataSetChanged();
                return;
            }
        }
    }

    public final void removeAllPlayers() {
        this.gamers.clear();
        notifyDataSetChanged();
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lru/mrlargha/commonui/elements/dice/DicePlayerAdapter$DiceGamerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "binding", "Lru/mrlargha/commonui/databinding/DiceGamerItemBinding;", "getBinding", "()Lru/mrlargha/commonui/databinding/DiceGamerItemBinding;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class DiceGamerViewHolder extends RecyclerView.ViewHolder {
        private final DiceGamerItemBinding binding;

        public DiceGamerViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            DiceGamerItemBinding bind = DiceGamerItemBinding.bind(view);
            Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
            this.binding = bind;
        }

        public final DiceGamerItemBinding getBinding() {
            return this.binding;
        }
    }
}

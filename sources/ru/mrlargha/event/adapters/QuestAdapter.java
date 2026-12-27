package ru.mrlargha.event.adapters;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.arizona.newyearmail.ui.MailCardAdapter;
import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.event.data.QuestData;
import ru.mrlargha.event.data.QuestDataKt;
import ru.mrlargha.feature.event.R;
import ru.mrlargha.feature.event.databinding.EventTaskItemBinding;
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 .2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002-.B=\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0004H\u0016J\u001c\u0010\u0015\u001a\u00020\b2\n\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0004H\u0016J\u0014\u0010\u0018\u001a\u00020\b2\n\u0010\u0016\u001a\u00060\u0002R\u00020\u0000H\u0016J\b\u0010\u0019\u001a\u00020\u0004H\u0016J\u0014\u0010\u001a\u001a\u00020\b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001cJ\u000e\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0007J\u0006\u0010\u001f\u001a\u00020\bJ\u0018\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020#H\u0002J\u0014\u0010$\u001a\u00020\b*\u00020%2\u0006\u0010&\u001a\u00020\u0004H\u0002J\u0016\u0010'\u001a\u00020\b*\u00020%2\b\u0010(\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u000bH\u0002J\u0017\u0010*\u001a\u0004\u0018\u00010\u00042\u0006\u0010+\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010,R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lru/mrlargha/event/adapters/QuestAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lru/mrlargha/event/adapters/QuestAdapter$PiratesTaskViewHolder;", "completeColor", "", "onClick", "Lkotlin/Function1;", "Lru/mrlargha/event/data/QuestData;", "", "onClickPrise", "Lkotlin/Function2;", "", "Landroid/view/View;", "<init>", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "itemsList", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "onViewRecycled", "getItemCount", "addAllItems", "items", "", "putItem", FishingGameProtocol.CATCH_TYPE_ITEM, "clearList", "formatSeconds", "seconds", "context", "Landroid/content/Context;", "setButtonContentColor", "Lru/mrlargha/feature/event/databinding/EventTaskItemBinding;", "color", "bindTaskType", "type", "getEverydayColor", "questBackground", "image", "(Ljava/lang/String;)Ljava/lang/Integer;", "PiratesTaskViewHolder", "Companion", "event"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class QuestAdapter extends RecyclerView.Adapter<PiratesTaskViewHolder> {
    private final int completeColor;
    private final List<QuestData> itemsList;
    private final Function1<QuestData, Unit> onClick;
    private final Function2<String, View, Unit> onClickPrise;
    private static final Companion Companion = new Companion(null);
    private static final List<Integer> questBackgrounds = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.event_quest_bg_1), Integer.valueOf(R.drawable.event_quest_bg_2), Integer.valueOf(R.drawable.event_quest_bg_3), Integer.valueOf(R.drawable.event_quest_bg_4), Integer.valueOf(R.drawable.event_quest_bg_5), Integer.valueOf(R.drawable.event_quest_bg_6), Integer.valueOf(R.drawable.event_quest_bg_7), Integer.valueOf(R.drawable.event_quest_bg_8), Integer.valueOf(R.drawable.event_quest_bg_9), Integer.valueOf(R.drawable.event_quest_bg_10), Integer.valueOf(R.drawable.event_quest_bg_11), Integer.valueOf(R.drawable.event_quest_bg_12), Integer.valueOf(R.drawable.event_quest_bg_13), Integer.valueOf(R.drawable.event_quest_bg_14), Integer.valueOf(R.drawable.event_quest_bg_15)});
    private static final int buttonTextColor = Color.parseColor("#3A0E20");
    private static final int everydayDefaultColor = Color.parseColor("#FFD500");
    private static final int everydayGreenColor = Color.parseColor("#2AA903");
    private static final int everydayYellowColor = Color.parseColor("#EEEB23");
    private static final int everydayRedColor = Color.parseColor("#FA130F");

    public QuestAdapter(int i, Function1<? super QuestData, Unit> onClick, Function2<? super String, ? super View, Unit> onClickPrise) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onClickPrise, "onClickPrise");
        this.completeColor = i;
        this.onClick = onClick;
        this.onClickPrise = onClickPrise;
        this.itemsList = new ArrayList();
    }

    @Override
    public PiratesTaskViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.event_task_item, parent, false);
        Intrinsics.checkNotNull(inflate);
        return new PiratesTaskViewHolder(this, inflate, this.onClickPrise);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindViewHolder(ru.mrlargha.event.adapters.QuestAdapter.PiratesTaskViewHolder r16, int r17) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.event.adapters.QuestAdapter.onBindViewHolder(ru.mrlargha.event.adapters.QuestAdapter$PiratesTaskViewHolder, int):void");
    }

    public static final void onBindViewHolder$lambda$0$6(QuestAdapter questAdapter, QuestData questData, View view) {
        questAdapter.onClick.invoke(questData);
    }

    @Override
    public void onViewRecycled(PiratesTaskViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        CountDownTimer timer = holder.getTimer();
        if (timer != null) {
            timer.cancel();
        }
        holder.setTimer(null);
        super.onViewRecycled((QuestAdapter) holder);
    }

    @Override
    public int getItemCount() {
        return this.itemsList.size();
    }

    public final void addAllItems(List<QuestData> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.itemsList.clear();
        this.itemsList.addAll(items);
        notifyDataSetChanged();
    }

    public final void putItem(QuestData item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int size = this.itemsList.size();
        int putQuest = QuestDataKt.putQuest(this.itemsList, item);
        if (putQuest < size) {
            notifyItemChanged(putQuest);
        } else {
            notifyItemInserted(putQuest);
        }
    }

    public final void clearList() {
        this.itemsList.clear();
        notifyDataSetChanged();
    }

    public final String formatSeconds(int i, Context context) {
        int i2 = i / 86400;
        int i3 = (i % 86400) / 3600;
        int i4 = (i % 3600) / 60;
        int i5 = i % 60;
        ArrayList arrayList = new ArrayList();
        if (i2 > 0) {
            String string = context.getString(R.string.event_time_day_short, Integer.valueOf(i2));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(string);
        }
        if (i3 > 0) {
            String string2 = context.getString(R.string.event_time_hour_short, Integer.valueOf(i3));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayList.add(string2);
        }
        if (i4 > 0) {
            String string3 = context.getString(R.string.event_time_minute_short, Integer.valueOf(i4));
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            arrayList.add(string3);
        }
        if (i2 == 0 && i5 > 0) {
            String string4 = context.getString(R.string.event_time_second_short, Integer.valueOf(i5));
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            arrayList.add(string4);
        }
        if (arrayList.isEmpty()) {
            String string5 = context.getString(R.string.event_time_zero);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            arrayList.add(string5);
        }
        return CollectionsKt.joinToString$default(arrayList, " ", null, null, 0, null, null, 62, null);
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lru/mrlargha/event/adapters/QuestAdapter$PiratesTaskViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "onClick", "Lkotlin/Function2;", "", "", "<init>", "(Lru/mrlargha/event/adapters/QuestAdapter;Landroid/view/View;Lkotlin/jvm/functions/Function2;)V", MailCardAdapter.PAYLOAD_TIMER, "Landroid/os/CountDownTimer;", "getTimer", "()Landroid/os/CountDownTimer;", "setTimer", "(Landroid/os/CountDownTimer;)V", "binding", "Lru/mrlargha/feature/event/databinding/EventTaskItemBinding;", "getBinding", "()Lru/mrlargha/feature/event/databinding/EventTaskItemBinding;", "adapter", "Lru/mrlargha/event/adapters/PriseAdapter;", "getAdapter", "()Lru/mrlargha/event/adapters/PriseAdapter;", "event"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public final class PiratesTaskViewHolder extends RecyclerView.ViewHolder {
        private final PriseAdapter adapter;
        private final EventTaskItemBinding binding;
        final QuestAdapter this$0;
        private CountDownTimer timer;

        public PiratesTaskViewHolder(QuestAdapter questAdapter, View view, Function2<? super String, ? super View, Unit> onClick) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            this.this$0 = questAdapter;
            EventTaskItemBinding bind = EventTaskItemBinding.bind(view);
            Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
            this.binding = bind;
            this.adapter = new PriseAdapter(onClick);
        }

        public final CountDownTimer getTimer() {
            return this.timer;
        }

        public final void setTimer(CountDownTimer countDownTimer) {
            this.timer = countDownTimer;
        }

        public final EventTaskItemBinding getBinding() {
            return this.binding;
        }

        public final PriseAdapter getAdapter() {
            return this.adapter;
        }
    }

    private final void setButtonContentColor(EventTaskItemBinding eventTaskItemBinding, int i) {
        eventTaskItemBinding.tvBtnGet.setTextColor(i);
        eventTaskItemBinding.ivCheckMark.setImageTintList(ColorStateList.valueOf(i));
    }

    private final void bindTaskType(EventTaskItemBinding eventTaskItemBinding, String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -2120848539:
                    if (!str.equals("everyday-red")) {
                        return;
                    }
                    break;
                case 109770997:
                    if (str.equals("story")) {
                        eventTaskItemBinding.typeStory.setVisibility(0);
                        return;
                    }
                    return;
                case 281966241:
                    if (str.equals("everyday")) {
                        eventTaskItemBinding.typeEveryday.setVisibility(0);
                        return;
                    }
                    return;
                case 1265815840:
                    if (!str.equals("everyday-yellow")) {
                        return;
                    }
                    break;
                case 1846305245:
                    if (str.equals("newyear")) {
                        eventTaskItemBinding.typeNewyear.setVisibility(0);
                        return;
                    }
                    return;
                case 1964252375:
                    if (!str.equals("everyday-green")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            if (UtilsKt.isArizonaType()) {
                eventTaskItemBinding.typeEveryday.setVisibility(0);
                eventTaskItemBinding.typeEveryday.setCardBackgroundColor(getEverydayColor(str));
            }
        }
    }

    private final int getEverydayColor(String str) {
        int hashCode = str.hashCode();
        if (hashCode != -2120848539) {
            if (hashCode != 1265815840) {
                if (hashCode == 1964252375 && str.equals("everyday-green")) {
                    return everydayGreenColor;
                }
            } else if (str.equals("everyday-yellow")) {
                return everydayYellowColor;
            }
        } else if (str.equals("everyday-red")) {
            return everydayRedColor;
        }
        return everydayDefaultColor;
    }

    private final Integer questBackground(String str) {
        Integer intOrNull;
        if (UtilsKt.isArizonaType() && (intOrNull = StringsKt.toIntOrNull(StringsKt.removePrefix(str, (CharSequence) "quest"))) != null) {
            int intValue = intOrNull.intValue();
            List<Integer> list = questBackgrounds;
            int size = list.size();
            int i = (intValue - 1) % size;
            return list.get(i + (size & (((i ^ size) & ((-i) | i)) >> 31)));
        }
        return null;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u000e\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0012\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, d2 = {"Lru/mrlargha/event/adapters/QuestAdapter$Companion;", "", "<init>", "()V", "questBackgrounds", "", "", "getQuestBackgrounds", "()Ljava/util/List;", "buttonTextColor", "getButtonTextColor", "()I", "everydayDefaultColor", "getEverydayDefaultColor", "everydayGreenColor", "getEverydayGreenColor", "everydayYellowColor", "getEverydayYellowColor", "everydayRedColor", "getEverydayRedColor", "event"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<Integer> getQuestBackgrounds() {
            return QuestAdapter.questBackgrounds;
        }

        public final int getButtonTextColor() {
            return QuestAdapter.buttonTextColor;
        }

        public final int getEverydayDefaultColor() {
            return QuestAdapter.everydayDefaultColor;
        }

        public final int getEverydayGreenColor() {
            return QuestAdapter.everydayGreenColor;
        }

        public final int getEverydayYellowColor() {
            return QuestAdapter.everydayYellowColor;
        }

        public final int getEverydayRedColor() {
            return QuestAdapter.everydayRedColor;
        }
    }
}

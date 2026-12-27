package ru.mrlargha.commonui.elements.keyboard.inGameKeyboard;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.arizona.common.ui.KeyboardButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.elements.binder.BinderSlot;
import ru.mrlargha.commonui.elements.binder.CommandBinder;
import ru.mrlargha.commonui.elements.keyboard.inGameKeyboard.models.BinderData;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u000e\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016J\u0018\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lru/mrlargha/commonui/elements/keyboard/inGameKeyboard/BindersAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lru/mrlargha/commonui/elements/binder/BinderSlot;", "host", "Lru/mrlargha/commonui/elements/binder/CommandBinder$BinderListener;", "items", "", "Lru/mrlargha/commonui/elements/keyboard/inGameKeyboard/models/BinderData;", "click", "Lkotlin/Function1;", "", "", "<init>", "(Lru/mrlargha/commonui/elements/binder/CommandBinder$BinderListener;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getItemCount", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BindersAdapter extends RecyclerView.Adapter<BinderSlot> {
    private final Function1<Integer, Unit> click;
    private final CommandBinder.BinderListener host;
    private final List<BinderData> items;

    public BindersAdapter(CommandBinder.BinderListener host, List<BinderData> items, Function1<? super Integer, Unit> click) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(click, "click");
        this.host = host;
        this.items = items;
        this.click = click;
    }

    @Override
    public int getItemCount() {
        return this.items.size();
    }

    @Override
    public BinderSlot onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new BinderSlot(parent, R.layout.binder_buttoin_item_view, true);
    }

    @Override
    public void onBindViewHolder(BinderSlot holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final BinderData binderData = this.items.get(i);
        View button = holder.getButton();
        Intrinsics.checkNotNull(button, "null cannot be cast to non-null type com.arizona.common.ui.KeyboardButton");
        final KeyboardButton keyboardButton = (KeyboardButton) button;
        keyboardButton.setText(binderData.getBinderName());
        keyboardButton.setBinderButtonType(binderData.getBinderType());
        keyboardButton.onActionUp();
        keyboardButton.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return BindersAdapter.onBindViewHolder$lambda$0(KeyboardButton.this, this, binderData, view, motionEvent);
            }
        });
        holder.bindPin(this.host, binderData.getId());
    }

    static final boolean onBindViewHolder$lambda$0(KeyboardButton keyboardButton, BindersAdapter bindersAdapter, BinderData binderData, View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            keyboardButton.onActionDown();
        } else if (actionMasked == 1) {
            keyboardButton.onActionUp();
            bindersAdapter.click.invoke(Integer.valueOf(binderData.getId()));
        } else if (actionMasked == 3) {
            keyboardButton.onActionUp();
        }
        return true;
    }
}

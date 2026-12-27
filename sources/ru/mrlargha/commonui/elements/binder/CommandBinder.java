package ru.mrlargha.commonui.elements.binder;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.core.SAMPUIElement;
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0002\u0016\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0005R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lru/mrlargha/commonui/elements/binder/CommandBinder;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "activity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "host", "Lru/mrlargha/commonui/elements/binder/CommandBinder$BinderListener;", "bindsList", "", "Lru/mrlargha/commonui/elements/binder/BindData;", "adapter", "Lru/mrlargha/commonui/elements/binder/BinderAdapter;", "refreshPins", "", "setVisibility", "visible", "", "refreshBinder", TtmlNode.ATTR_ID, "BinderListener", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CommandBinder extends SAMPUIElement {
    public static final Companion Companion = new Companion(null);
    public static final int SLOT_COUNT = 30;
    private final BinderAdapter adapter;
    private final List<BindData> bindsList;
    private final BinderListener host;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0003H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lru/mrlargha/commonui/elements/binder/CommandBinder$BinderListener;", "", "b_getBinderPins", "", "b_editBinder", "", FirebaseAnalytics.Param.INDEX, "b_setBinderLayout", "b_getBinderState", "", "b_getBinderName", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface BinderListener {
        void b_editBinder(int i);

        String b_getBinderName(int i);

        int b_getBinderPins();

        boolean b_getBinderState(int i);

        void b_setBinderLayout();
    }

    public CommandBinder(Activity activity, final int i) {
        super(activity, i);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.host = (BinderListener) activity;
        ArrayList arrayList = new ArrayList(30);
        for (int i2 = 0; i2 < 30; i2++) {
            arrayList.add(new BindData(i2, this.host.b_getBinderName(i2), this.host.b_getBinderState(i2)));
        }
        ArrayList arrayList2 = arrayList;
        this.bindsList = arrayList2;
        BinderAdapter binderAdapter = new BinderAdapter(this.host, arrayList2, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return CommandBinder.adapter$lambda$0(CommandBinder.this, i, ((Integer) obj).intValue());
            }
        });
        this.adapter = binderAdapter;
        View inflate = activity.getLayoutInflater().inflate(R.layout.binder_game_render, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.bind_recycler);
        recyclerView.setAdapter(binderAdapter);
        recyclerView.setLayoutManager(new GridLayoutManager((Context) activity, 2, 0, false));
        inflate.findViewById(R.id.imageButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                CommandBinder.this.getNotifier().clickedWrapper(i, 30, -1);
            }
        });
        inflate.findViewById(R.id.back_keyboard).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                CommandBinder._init_$lambda$1(CommandBinder.this, view);
            }
        });
        Intrinsics.checkNotNull(inflate);
        SAMPUIElement.addViewToConstraintLayout$default(this, inflate, -1, -1, false, 8, null);
        setVisibility(false);
    }

    static final Unit adapter$lambda$0(CommandBinder commandBinder, int i, int i2) {
        commandBinder.getNotifier().clickedWrapper(i, i2, -1);
        return Unit.INSTANCE;
    }

    static final void _init_$lambda$1(CommandBinder commandBinder, View view) {
        commandBinder.setVisibility(false);
        commandBinder.host.b_setBinderLayout();
    }

    public final void refreshPins() {
        BinderAdapter binderAdapter = this.adapter;
        binderAdapter.notifyItemRangeChanged(0, binderAdapter.getItemCount());
    }

    @Override
    public void setVisibility(boolean z) {
        if (z) {
            refreshPins();
        }
        super.setVisibility(z);
    }

    public final void refreshBinder(int i) {
        this.bindsList.get(i).setBinderName(this.host.b_getBinderName(i));
        this.bindsList.get(i).setBinderState(this.host.b_getBinderState(i));
        this.adapter.notifyItemChanged(i);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lru/mrlargha/commonui/elements/binder/CommandBinder$Companion;", "", "<init>", "()V", "SLOT_COUNT", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

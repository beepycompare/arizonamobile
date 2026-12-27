package ru.mrlargha.cars;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.feature.cars.R;
import ru.mrlargha.feature.cars.databinding.CarsSecondScreenCarParamItemBinding;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013\u0014B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bH\u0016J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lru/mrlargha/cars/CarInfoSecondScreenListAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lru/mrlargha/cars/CarInfoSecondScreen;", "Lru/mrlargha/cars/CarInfoSecondScreenListAdapter$ViewHolder;", "activity", "Landroid/app/Activity;", "onQuality", "Lkotlin/Function1;", "", "", "<init>", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "Companion", "ViewHolder", "cars"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CarInfoSecondScreenListAdapter extends ListAdapter<CarInfoSecondScreen, ViewHolder> {
    private final Activity activity;
    private final Function1<Integer, Unit> onQuality;
    public static final Companion Companion = new Companion(null);
    private static final CarInfoSecondScreenListAdapter$Companion$COMPARATOR$1 COMPARATOR = new DiffUtil.ItemCallback<CarInfoSecondScreen>() {
        @Override
        public boolean areItemsTheSame(CarInfoSecondScreen oldItem, CarInfoSecondScreen newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getTitle(), newItem.getTitle());
        }

        @Override
        public boolean areContentsTheSame(CarInfoSecondScreen oldItem, CarInfoSecondScreen newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    };

    public CarInfoSecondScreenListAdapter(Activity activity, Function1<? super Integer, Unit> onQuality) {
        super(COMPARATOR);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onQuality, "onQuality");
        this.activity = activity;
        this.onQuality = onQuality;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.cars_second_screen_car_param_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(inflate);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindViewHolder(ru.mrlargha.cars.CarInfoSecondScreenListAdapter.ViewHolder r12, int r13) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.cars.CarInfoSecondScreenListAdapter.onBindViewHolder(ru.mrlargha.cars.CarInfoSecondScreenListAdapter$ViewHolder, int):void");
    }

    public static final void onBindViewHolder$lambda$0$0(CarInfoSecondScreenListAdapter carInfoSecondScreenListAdapter, CarInfoSecondScreen carInfoSecondScreen, View view) {
        Function1<Integer, Unit> function1 = carInfoSecondScreenListAdapter.onQuality;
        CarsRarity rarity = carInfoSecondScreen.getRarity();
        function1.invoke(Integer.valueOf(rarity != null ? rarity.getRarity() : 1));
    }

    @Metadata(d1 = {"\u0000\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lru/mrlargha/cars/CarInfoSecondScreenListAdapter$Companion;", "", "<init>", "()V", "COMPARATOR", "ru/mrlargha/cars/CarInfoSecondScreenListAdapter$Companion$COMPARATOR$1", "Lru/mrlargha/cars/CarInfoSecondScreenListAdapter$Companion$COMPARATOR$1;", "cars"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lru/mrlargha/cars/CarInfoSecondScreenListAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "binding", "Lru/mrlargha/feature/cars/databinding/CarsSecondScreenCarParamItemBinding;", "getBinding", "()Lru/mrlargha/feature/cars/databinding/CarsSecondScreenCarParamItemBinding;", "cars"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        private final CarsSecondScreenCarParamItemBinding binding;

        public ViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            CarsSecondScreenCarParamItemBinding bind = CarsSecondScreenCarParamItemBinding.bind(view);
            Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
            this.binding = bind;
        }

        public final CarsSecondScreenCarParamItemBinding getBinding() {
            return this.binding;
        }
    }
}

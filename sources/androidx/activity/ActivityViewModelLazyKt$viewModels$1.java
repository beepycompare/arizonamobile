package androidx.activity;

import androidx.lifecycle.ViewModelStore;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class ActivityViewModelLazyKt$viewModels$1 implements Function0<ViewModelStore> {
    final ComponentActivity $this_viewModels;

    public ActivityViewModelLazyKt$viewModels$1(ComponentActivity componentActivity) {
        this.$this_viewModels = componentActivity;
    }

    @Override
    public final ViewModelStore invoke() {
        return this.$this_viewModels.getViewModelStore();
    }
}

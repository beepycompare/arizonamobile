package androidx.activity;

import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class ActivityViewModelLazyKt$viewModels$2 implements Function0<CreationExtras> {
    final ComponentActivity $this_viewModels;

    public ActivityViewModelLazyKt$viewModels$2(ComponentActivity componentActivity) {
        this.$this_viewModels = componentActivity;
    }

    @Override
    public final CreationExtras invoke() {
        return this.$this_viewModels.getDefaultViewModelCreationExtras();
    }
}

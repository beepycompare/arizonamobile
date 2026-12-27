package androidx.navigation;

import androidx.lifecycle.ViewModelStore;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2 implements Function0<ViewModelStore> {
    final Lazy<NavBackStackEntry> $backStackEntry$delegate;

    public NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$2(Lazy<NavBackStackEntry> lazy) {
        this.$backStackEntry$delegate = lazy;
    }

    @Override
    public final ViewModelStore invoke() {
        NavBackStackEntry m9048navGraphViewModels$lambda1;
        m9048navGraphViewModels$lambda1 = NavGraphViewModelLazyKt.m9048navGraphViewModels$lambda1(this.$backStackEntry$delegate);
        return m9048navGraphViewModels$lambda1.getViewModelStore();
    }
}

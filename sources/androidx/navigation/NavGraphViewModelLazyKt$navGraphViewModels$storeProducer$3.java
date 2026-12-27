package androidx.navigation;

import androidx.lifecycle.ViewModelStore;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$3 implements Function0<ViewModelStore> {
    final Lazy<NavBackStackEntry> $backStackEntry$delegate;

    public NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$3(Lazy<NavBackStackEntry> lazy) {
        this.$backStackEntry$delegate = lazy;
    }

    @Override
    public final ViewModelStore invoke() {
        NavBackStackEntry m9049navGraphViewModels$lambda2;
        m9049navGraphViewModels$lambda2 = NavGraphViewModelLazyKt.m9049navGraphViewModels$lambda2(this.$backStackEntry$delegate);
        return m9049navGraphViewModels$lambda2.getViewModelStore();
    }
}

package androidx.navigation;

import androidx.lifecycle.ViewModelStore;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1 implements Function0<ViewModelStore> {
    final Lazy<NavBackStackEntry> $backStackEntry$delegate;

    public NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1(Lazy<NavBackStackEntry> lazy) {
        this.$backStackEntry$delegate = lazy;
    }

    @Override
    public final ViewModelStore invoke() {
        NavBackStackEntry m9047navGraphViewModels$lambda0;
        m9047navGraphViewModels$lambda0 = NavGraphViewModelLazyKt.m9047navGraphViewModels$lambda0(this.$backStackEntry$delegate);
        return m9047navGraphViewModels$lambda0.getViewModelStore();
    }
}

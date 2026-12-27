package androidx.navigation;

import androidx.lifecycle.ViewModelProvider;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class NavGraphViewModelLazyKt$navGraphViewModels$2 implements Function0<ViewModelProvider.Factory> {
    final Lazy<NavBackStackEntry> $backStackEntry$delegate;

    public NavGraphViewModelLazyKt$navGraphViewModels$2(Lazy<NavBackStackEntry> lazy) {
        this.$backStackEntry$delegate = lazy;
    }

    @Override
    public final ViewModelProvider.Factory invoke() {
        NavBackStackEntry m9047navGraphViewModels$lambda0;
        m9047navGraphViewModels$lambda0 = NavGraphViewModelLazyKt.m9047navGraphViewModels$lambda0(this.$backStackEntry$delegate);
        return m9047navGraphViewModels$lambda0.getDefaultViewModelProviderFactory();
    }
}

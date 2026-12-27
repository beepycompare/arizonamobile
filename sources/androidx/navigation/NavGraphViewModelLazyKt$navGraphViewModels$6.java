package androidx.navigation;

import androidx.lifecycle.ViewModelProvider;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class NavGraphViewModelLazyKt$navGraphViewModels$6 implements Function0<ViewModelProvider.Factory> {
    final Lazy<NavBackStackEntry> $backStackEntry$delegate;

    public NavGraphViewModelLazyKt$navGraphViewModels$6(Lazy<NavBackStackEntry> lazy) {
        this.$backStackEntry$delegate = lazy;
    }

    @Override
    public final ViewModelProvider.Factory invoke() {
        NavBackStackEntry m9049navGraphViewModels$lambda2;
        m9049navGraphViewModels$lambda2 = NavGraphViewModelLazyKt.m9049navGraphViewModels$lambda2(this.$backStackEntry$delegate);
        return m9049navGraphViewModels$lambda2.getDefaultViewModelProviderFactory();
    }
}

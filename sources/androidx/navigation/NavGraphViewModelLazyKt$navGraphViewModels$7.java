package androidx.navigation;

import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class NavGraphViewModelLazyKt$navGraphViewModels$7 implements Function0<CreationExtras> {
    final Lazy<NavBackStackEntry> $backStackEntry$delegate;
    final Function0<CreationExtras> $extrasProducer;

    public NavGraphViewModelLazyKt$navGraphViewModels$7(Function0<? extends CreationExtras> function0, Lazy<NavBackStackEntry> lazy) {
        this.$extrasProducer = function0;
        this.$backStackEntry$delegate = lazy;
    }

    @Override
    public final CreationExtras invoke() {
        NavBackStackEntry m9050navGraphViewModels$lambda3;
        CreationExtras invoke;
        Function0<CreationExtras> function0 = this.$extrasProducer;
        if (function0 == null || (invoke = function0.invoke()) == null) {
            m9050navGraphViewModels$lambda3 = NavGraphViewModelLazyKt.m9050navGraphViewModels$lambda3(this.$backStackEntry$delegate);
            return m9050navGraphViewModels$lambda3.getDefaultViewModelCreationExtras();
        }
        return invoke;
    }
}

package androidx.compose.foundation.text;

import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.foundation.contextmenu.ContextMenuStateKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class CommonContextMenuAreaKt$TextItem$2 implements Function0<Unit> {
    final Function0<Unit> $operation;
    final ContextMenuState $state;

    public CommonContextMenuAreaKt$TextItem$2(Function0<Unit> function0, ContextMenuState contextMenuState) {
        this.$operation = function0;
        this.$state = contextMenuState;
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final void invoke2() {
        this.$operation.invoke();
        ContextMenuStateKt.close(this.$state);
    }
}

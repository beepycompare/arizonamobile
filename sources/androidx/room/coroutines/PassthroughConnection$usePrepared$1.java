package androidx.room.coroutines;

import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import ru.mrlargha.commonui.elements.hud.presentation.hud_screens.chicken_charge.ExpressTestRenderer;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.room.coroutines.PassthroughConnection", f = "PassthroughConnectionPool.kt", i = {0, 0}, l = {TsExtractor.TS_STREAM_TYPE_DVBSUBS, ExpressTestRenderer.CLICK_STOP}, m = "usePrepared", n = {"sql", "block"}, s = {"L$0", "L$1"})
final class PassthroughConnection$usePrepared$1<R> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final PassthroughConnection this$0;

    PassthroughConnection$usePrepared$1(PassthroughConnection passthroughConnection, Continuation<? super PassthroughConnection$usePrepared$1> continuation) {
        super(continuation);
        this.this$0 = passthroughConnection;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.usePrepared(null, null, this);
    }
}

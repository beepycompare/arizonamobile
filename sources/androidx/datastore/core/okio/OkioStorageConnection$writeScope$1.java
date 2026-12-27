package androidx.datastore.core.okio;

import com.arizonagames.feature.arizona.santachase.SantaChaseIntroScreen;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.datastore.core.okio.OkioStorageConnection", f = "OkioStorage.kt", i = {0, 0, 0, 1, 1, 1}, l = {SantaChaseIntroScreen.SHADE_BOTTOM_ALPHA, 131}, m = "writeScope", n = {"block", "parentDir", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "scratchPath", "$this$use$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 1)
final class OkioStorageConnection$writeScope$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final OkioStorageConnection<T> this$0;

    OkioStorageConnection$writeScope$1(OkioStorageConnection<T> okioStorageConnection, Continuation<? super OkioStorageConnection$writeScope$1> continuation) {
        super(continuation);
        this.this$0 = okioStorageConnection;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.writeScope(null, this);
    }
}

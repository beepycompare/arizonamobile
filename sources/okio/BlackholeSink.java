package okio;

import com.arizonagames.feature.arizona.giftnote.GiftNoteProtocol;
import com.arizonagames.feature.minigames.cupgame.CupGameProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016¨\u0006\u000e"}, d2 = {"Lokio/BlackholeSink;", "Lokio/Sink;", "<init>", "()V", "write", "", "source", "Lokio/Buffer;", "byteCount", "", "flush", CupGameProtocol.REASON_TIMEOUT, "Lokio/Timeout;", GiftNoteProtocol.ACTION_CLOSE, "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class BlackholeSink implements Sink {
    @Override
    public void close() {
    }

    @Override
    public void flush() {
    }

    @Override
    public void write(Buffer source, long j) {
        Intrinsics.checkNotNullParameter(source, "source");
        source.skip(j);
    }

    @Override
    public Timeout timeout() {
        return Timeout.NONE;
    }
}

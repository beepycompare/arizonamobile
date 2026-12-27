package androidx.media3.extractor;

import com.google.common.base.Preconditions;
public final class StartOffsetExtractorInput extends ForwardingExtractorInput {
    private final long startOffset;

    public StartOffsetExtractorInput(ExtractorInput extractorInput, long j) {
        super(extractorInput);
        Preconditions.checkArgument(extractorInput.getPosition() >= j);
        this.startOffset = j;
    }

    @Override
    public long getPosition() {
        return super.getPosition() - this.startOffset;
    }

    @Override
    public long getPeekPosition() {
        return super.getPeekPosition() - this.startOffset;
    }

    @Override
    public long getLength() {
        return super.getLength() - this.startOffset;
    }

    @Override
    public <E extends Throwable> void setRetryPosition(long j, E e) throws Throwable {
        super.setRetryPosition(j + this.startOffset, e);
    }
}

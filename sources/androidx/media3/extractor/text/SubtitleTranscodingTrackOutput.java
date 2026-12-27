package androidx.media3.extractor.text;

import androidx.media3.common.C;
import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.SubtitleParser;
import com.google.common.base.Preconditions;
import java.io.EOFException;
import java.io.IOException;
final class SubtitleTranscodingTrackOutput implements TrackOutput {
    private static final String TAG = "SubtitleTranscodingTO";
    private Format currentFormat;
    private SubtitleParser currentSubtitleParser;
    private final TrackOutput delegate;
    private boolean shouldSuppressParsingErrors;
    private final SubtitleParser.Factory subtitleParserFactory;
    private final CueEncoder cueEncoder = new CueEncoder();
    private int sampleDataStart = 0;
    private int sampleDataEnd = 0;
    private byte[] sampleData = Util.EMPTY_BYTE_ARRAY;
    private final ParsableByteArray parsableScratch = new ParsableByteArray();

    public SubtitleTranscodingTrackOutput(TrackOutput trackOutput, SubtitleParser.Factory factory) {
        this.delegate = trackOutput;
        this.subtitleParserFactory = factory;
    }

    public void resetSubtitleParser() {
        SubtitleParser subtitleParser = this.currentSubtitleParser;
        if (subtitleParser != null) {
            subtitleParser.reset();
        }
    }

    public void shouldSuppressParsingErrors(boolean z) {
        this.shouldSuppressParsingErrors = z;
    }

    @Override
    public void format(Format format) {
        Preconditions.checkNotNull(format.sampleMimeType);
        Preconditions.checkArgument(MimeTypes.getTrackType(format.sampleMimeType) == 3);
        if (!format.equals(this.currentFormat)) {
            this.currentFormat = format;
            this.currentSubtitleParser = this.subtitleParserFactory.supportsFormat(format) ? this.subtitleParserFactory.create(format) : null;
        }
        SubtitleParser subtitleParser = this.currentSubtitleParser;
        TrackOutput trackOutput = this.delegate;
        if (subtitleParser == null) {
            trackOutput.format(format);
        } else {
            trackOutput.format(format.buildUpon().setSampleMimeType(MimeTypes.APPLICATION_MEDIA3_CUES).setCodecs(format.sampleMimeType).setSubsampleOffsetUs(Long.MAX_VALUE).setCueReplacementBehavior(this.subtitleParserFactory.getCueReplacementBehavior(format)).build());
        }
    }

    @Override
    public int sampleData(DataReader dataReader, int i, boolean z, int i2) throws IOException {
        if (this.currentSubtitleParser == null) {
            return this.delegate.sampleData(dataReader, i, z, i2);
        }
        ensureSampleDataCapacity(i);
        int read = dataReader.read(this.sampleData, this.sampleDataEnd, i);
        if (read != -1) {
            this.sampleDataEnd += read;
            return read;
        } else if (z) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    @Override
    public void sampleData(ParsableByteArray parsableByteArray, int i, int i2) {
        if (this.currentSubtitleParser == null) {
            this.delegate.sampleData(parsableByteArray, i, i2);
            return;
        }
        ensureSampleDataCapacity(i);
        parsableByteArray.readBytes(this.sampleData, this.sampleDataEnd, i);
        this.sampleDataEnd += i;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void sampleMetadata(final long r5, final int r7, int r8, int r9, androidx.media3.extractor.TrackOutput.CryptoData r10) {
        /*
            r4 = this;
            androidx.media3.extractor.text.SubtitleParser r0 = r4.currentSubtitleParser
            if (r0 != 0) goto La
            androidx.media3.extractor.TrackOutput r4 = r4.delegate
            r4.sampleMetadata(r5, r7, r8, r9, r10)
            return
        La:
            r1 = 0
            if (r10 != 0) goto Lf
            r10 = 1
            goto L10
        Lf:
            r10 = r1
        L10:
            java.lang.String r0 = "DRM on subtitles is not supported"
            com.google.common.base.Preconditions.checkArgument(r10, r0)
            int r10 = r4.sampleDataEnd
            int r10 = r10 - r9
            int r10 = r10 - r8
            r2 = r5
            androidx.media3.extractor.text.SubtitleParser r5 = r4.currentSubtitleParser     // Catch: java.lang.RuntimeException -> L2f
            byte[] r6 = r4.sampleData     // Catch: java.lang.RuntimeException -> L2f
            androidx.media3.extractor.text.SubtitleParser$OutputOptions r9 = androidx.media3.extractor.text.SubtitleParser.OutputOptions.allCues()     // Catch: java.lang.RuntimeException -> L2f
            r0 = r7
            r7 = r10
            androidx.media3.extractor.text.SubtitleTranscodingTrackOutput$$ExternalSyntheticLambda0 r10 = new androidx.media3.extractor.text.SubtitleTranscodingTrackOutput$$ExternalSyntheticLambda0     // Catch: java.lang.RuntimeException -> L2d
            r10.<init>()     // Catch: java.lang.RuntimeException -> L2d
            r5.parse(r6, r7, r8, r9, r10)     // Catch: java.lang.RuntimeException -> L2d
            goto L3d
        L2d:
            r0 = move-exception
            goto L31
        L2f:
            r0 = move-exception
            r7 = r10
        L31:
            r5 = r0
            boolean r6 = r4.shouldSuppressParsingErrors
            if (r6 == 0) goto L4a
            java.lang.String r6 = "SubtitleTranscodingTO"
            java.lang.String r9 = "Parsing subtitles failed, ignoring sample."
            androidx.media3.common.util.Log.w(r6, r9, r5)
        L3d:
            int r10 = r7 + r8
            r4.sampleDataStart = r10
            int r5 = r4.sampleDataEnd
            if (r10 != r5) goto L49
            r4.sampleDataStart = r1
            r4.sampleDataEnd = r1
        L49:
            return
        L4a:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.SubtitleTranscodingTrackOutput.sampleMetadata(long, int, int, int, androidx.media3.extractor.TrackOutput$CryptoData):void");
    }

    public void m9020xa18018cd(CuesWithTiming cuesWithTiming, long j, int i) {
        Preconditions.checkNotNull(this.currentFormat);
        byte[] encode = this.cueEncoder.encode(cuesWithTiming.cues, cuesWithTiming.durationUs);
        this.parsableScratch.reset(encode);
        this.delegate.sampleData(this.parsableScratch, encode.length);
        int i2 = (cuesWithTiming.startTimeUs > C.TIME_UNSET ? 1 : (cuesWithTiming.startTimeUs == C.TIME_UNSET ? 0 : -1));
        Format format = this.currentFormat;
        if (i2 == 0) {
            Preconditions.checkState(format.subsampleOffsetUs == Long.MAX_VALUE);
        } else if (format.subsampleOffsetUs == Long.MAX_VALUE) {
            j += cuesWithTiming.startTimeUs;
        } else {
            j = cuesWithTiming.startTimeUs + this.currentFormat.subsampleOffsetUs;
        }
        this.delegate.sampleMetadata(j, i | 1, encode.length, 0, null);
    }

    private void ensureSampleDataCapacity(int i) {
        int length = this.sampleData.length;
        int i2 = this.sampleDataEnd;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.sampleDataStart;
        int max = Math.max(i3 * 2, i + i3);
        byte[] bArr = this.sampleData;
        byte[] bArr2 = max <= bArr.length ? bArr : new byte[max];
        System.arraycopy(bArr, this.sampleDataStart, bArr2, 0, i3);
        this.sampleDataStart = 0;
        this.sampleDataEnd = i3;
        this.sampleData = bArr2;
    }
}

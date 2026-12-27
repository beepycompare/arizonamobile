package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.exoplayer.source.chunk.Chunk;
import androidx.media3.exoplayer.source.chunk.MediaChunk;
import androidx.media3.exoplayer.source.chunk.MediaChunkIterator;
import java.util.List;
public class ForwardingTrackSelection implements ExoTrackSelection {
    private final ExoTrackSelection trackSelection;

    public ForwardingTrackSelection(ExoTrackSelection exoTrackSelection) {
        this.trackSelection = exoTrackSelection;
    }

    public ExoTrackSelection getWrappedInstance() {
        return this.trackSelection;
    }

    @Override
    public void enable() {
        this.trackSelection.enable();
    }

    @Override
    public void disable() {
        this.trackSelection.disable();
    }

    @Override
    public Format getSelectedFormat() {
        return this.trackSelection.getSelectedFormat();
    }

    @Override
    public int getSelectedIndexInTrackGroup() {
        return this.trackSelection.getSelectedIndexInTrackGroup();
    }

    @Override
    public int getSelectedIndex() {
        return this.trackSelection.getSelectedIndex();
    }

    @Override
    public int getSelectionReason() {
        return this.trackSelection.getSelectionReason();
    }

    @Override
    public Object getSelectionData() {
        return this.trackSelection.getSelectionData();
    }

    @Override
    public void onPlaybackSpeed(float f) {
        this.trackSelection.onPlaybackSpeed(f);
    }

    @Override
    public void onDiscontinuity() {
        this.trackSelection.onDiscontinuity();
    }

    @Override
    public void onRebuffer() {
        this.trackSelection.onRebuffer();
    }

    @Override
    public void onPlayWhenReadyChanged(boolean z) {
        this.trackSelection.onPlayWhenReadyChanged(z);
    }

    @Override
    public void updateSelectedTrack(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] mediaChunkIteratorArr) {
        this.trackSelection.updateSelectedTrack(j, j2, j3, list, mediaChunkIteratorArr);
    }

    @Override
    public int evaluateQueueSize(long j, List<? extends MediaChunk> list) {
        return this.trackSelection.evaluateQueueSize(j, list);
    }

    @Override
    public boolean shouldCancelChunkLoad(long j, Chunk chunk, List<? extends MediaChunk> list) {
        return this.trackSelection.shouldCancelChunkLoad(j, chunk, list);
    }

    @Override
    public boolean excludeTrack(int i, long j) {
        return this.trackSelection.excludeTrack(i, j);
    }

    @Override
    public boolean isTrackExcluded(int i, long j) {
        return this.trackSelection.isTrackExcluded(i, j);
    }

    @Override
    public long getLatestBitrateEstimate() {
        return this.trackSelection.getLatestBitrateEstimate();
    }

    @Override
    public int getType() {
        return this.trackSelection.getType();
    }

    @Override
    public TrackGroup getTrackGroup() {
        return this.trackSelection.getTrackGroup();
    }

    @Override
    public int length() {
        return this.trackSelection.length();
    }

    @Override
    public Format getFormat(int i) {
        return this.trackSelection.getFormat(i);
    }

    @Override
    public int getIndexInTrackGroup(int i) {
        return this.trackSelection.getIndexInTrackGroup(i);
    }

    @Override
    public int indexOf(Format format) {
        return this.trackSelection.indexOf(format);
    }

    @Override
    public int indexOf(int i) {
        return this.trackSelection.indexOf(i);
    }

    public int hashCode() {
        return this.trackSelection.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ForwardingTrackSelection) {
            return this.trackSelection.equals(((ForwardingTrackSelection) obj).trackSelection);
        }
        return false;
    }
}

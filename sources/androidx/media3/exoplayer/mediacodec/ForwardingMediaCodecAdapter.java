package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.view.Surface;
import androidx.media3.decoder.CryptoInfo;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import java.nio.ByteBuffer;
import java.util.List;
public class ForwardingMediaCodecAdapter implements MediaCodecAdapter {
    private final MediaCodecAdapter delegate;

    public ForwardingMediaCodecAdapter(MediaCodecAdapter mediaCodecAdapter) {
        this.delegate = mediaCodecAdapter;
    }

    @Override
    public int dequeueInputBufferIndex() {
        return this.delegate.dequeueInputBufferIndex();
    }

    @Override
    public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        return this.delegate.dequeueOutputBufferIndex(bufferInfo);
    }

    @Override
    public MediaFormat getOutputFormat() {
        return this.delegate.getOutputFormat();
    }

    @Override
    public ByteBuffer getInputBuffer(int i) {
        return this.delegate.getInputBuffer(i);
    }

    @Override
    public void useInputBuffer(Runnable runnable) {
        this.delegate.useInputBuffer(runnable);
    }

    @Override
    public ByteBuffer getOutputBuffer(int i) {
        return this.delegate.getOutputBuffer(i);
    }

    @Override
    public void queueInputBuffer(int i, int i2, int i3, long j, int i4) {
        this.delegate.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override
    public void queueSecureInputBuffer(int i, int i2, CryptoInfo cryptoInfo, long j, int i3) {
        this.delegate.queueSecureInputBuffer(i, i2, cryptoInfo, j, i3);
    }

    @Override
    public void releaseOutputBuffer(int i, boolean z) {
        this.delegate.releaseOutputBuffer(i, z);
    }

    @Override
    public void releaseOutputBuffer(int i, long j) {
        this.delegate.releaseOutputBuffer(i, j);
    }

    @Override
    public void flush() {
        this.delegate.flush();
    }

    @Override
    public void release() {
        this.delegate.release();
    }

    @Override
    public void setOnFrameRenderedListener(MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, Handler handler) {
        this.delegate.setOnFrameRenderedListener(onFrameRenderedListener, handler);
    }

    @Override
    public boolean registerOnBufferAvailableListener(MediaCodecAdapter.OnBufferAvailableListener onBufferAvailableListener) {
        return this.delegate.registerOnBufferAvailableListener(onBufferAvailableListener);
    }

    @Override
    public void setOutputSurface(Surface surface) {
        this.delegate.setOutputSurface(surface);
    }

    @Override
    public void detachOutputSurface() {
        this.delegate.detachOutputSurface();
    }

    @Override
    public void setParameters(Bundle bundle) {
        this.delegate.setParameters(bundle);
    }

    @Override
    public void setVideoScalingMode(int i) {
        this.delegate.setVideoScalingMode(i);
    }

    @Override
    public boolean needsReconfiguration() {
        return this.delegate.needsReconfiguration();
    }

    @Override
    public PersistableBundle getMetrics() {
        return this.delegate.getMetrics();
    }

    @Override
    public void subscribeToVendorParameters(List<String> list) {
        this.delegate.subscribeToVendorParameters(list);
    }

    @Override
    public void unsubscribeFromVendorParameters(List<String> list) {
        this.delegate.unsubscribeFromVendorParameters(list);
    }
}

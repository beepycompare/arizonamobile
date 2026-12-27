package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Clock;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.AudioSink;
import java.nio.ByteBuffer;
public class ForwardingAudioSink implements AudioSink {
    private final AudioSink sink;

    public ForwardingAudioSink(AudioSink audioSink) {
        this.sink = audioSink;
    }

    @Override
    public void setListener(AudioSink.Listener listener) {
        this.sink.setListener(listener);
    }

    @Override
    public void setPlayerId(PlayerId playerId) {
        this.sink.setPlayerId(playerId);
    }

    @Override
    public void setClock(Clock clock) {
        this.sink.setClock(clock);
    }

    @Override
    public boolean supportsFormat(Format format) {
        return this.sink.supportsFormat(format);
    }

    @Override
    public int getFormatSupport(Format format) {
        return this.sink.getFormatSupport(format);
    }

    @Override
    public AudioOffloadSupport getFormatOffloadSupport(Format format) {
        return this.sink.getFormatOffloadSupport(format);
    }

    @Override
    public long getCurrentPositionUs(boolean z) {
        return this.sink.getCurrentPositionUs(z);
    }

    @Override
    public void configure(Format format, int i, int[] iArr) throws AudioSink.ConfigurationException {
        this.sink.configure(format, i, iArr);
    }

    @Override
    public void play() {
        this.sink.play();
    }

    @Override
    public void handleDiscontinuity() {
        this.sink.handleDiscontinuity();
    }

    @Override
    public boolean handleBuffer(ByteBuffer byteBuffer, long j, int i) throws AudioSink.InitializationException, AudioSink.WriteException {
        return this.sink.handleBuffer(byteBuffer, j, i);
    }

    @Override
    public void playToEndOfStream() throws AudioSink.WriteException {
        this.sink.playToEndOfStream();
    }

    @Override
    public boolean isEnded() {
        return this.sink.isEnded();
    }

    @Override
    public boolean hasPendingData() {
        return this.sink.hasPendingData();
    }

    @Override
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        this.sink.setPlaybackParameters(playbackParameters);
    }

    @Override
    public PlaybackParameters getPlaybackParameters() {
        return this.sink.getPlaybackParameters();
    }

    @Override
    public void setSkipSilenceEnabled(boolean z) {
        this.sink.setSkipSilenceEnabled(z);
    }

    @Override
    public boolean getSkipSilenceEnabled() {
        return this.sink.getSkipSilenceEnabled();
    }

    @Override
    public void setAudioAttributes(AudioAttributes audioAttributes) {
        this.sink.setAudioAttributes(audioAttributes);
    }

    @Override
    public AudioAttributes getAudioAttributes() {
        return this.sink.getAudioAttributes();
    }

    @Override
    public AudioCapabilities getAudioCapabilities() {
        return this.sink.getAudioCapabilities();
    }

    @Override
    public void setAudioSessionId(int i) {
        this.sink.setAudioSessionId(i);
    }

    @Override
    public void setAuxEffectInfo(AuxEffectInfo auxEffectInfo) {
        this.sink.setAuxEffectInfo(auxEffectInfo);
    }

    @Override
    public void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        this.sink.setPreferredDevice(audioDeviceInfo);
    }

    @Override
    public void setVirtualDeviceId(int i) {
        this.sink.setVirtualDeviceId(i);
    }

    @Override
    public void setOutputStreamOffsetUs(long j) {
        this.sink.setOutputStreamOffsetUs(j);
    }

    @Override
    public long getAudioTrackBufferSizeUs() {
        return this.sink.getAudioTrackBufferSizeUs();
    }

    @Override
    public void enableTunnelingV21() {
        this.sink.enableTunnelingV21();
    }

    @Override
    public void disableTunneling() {
        this.sink.disableTunneling();
    }

    @Override
    public void setOffloadMode(int i) {
        this.sink.setOffloadMode(i);
    }

    @Override
    public void setOffloadDelayPadding(int i, int i2) {
        this.sink.setOffloadDelayPadding(i, i2);
    }

    @Override
    public void setAudioOutputProvider(AudioOutputProvider audioOutputProvider) {
        this.sink.setAudioOutputProvider(audioOutputProvider);
    }

    @Override
    public void setVolume(float f) {
        this.sink.setVolume(f);
    }

    @Override
    public void pause() {
        this.sink.pause();
    }

    @Override
    public void flush() {
        this.sink.flush();
    }

    @Override
    public void reset() {
        this.sink.reset();
    }

    @Override
    public void release() {
        this.sink.release();
    }
}

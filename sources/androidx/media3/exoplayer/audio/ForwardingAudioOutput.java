package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.AudioOutput;
import androidx.media3.exoplayer.audio.AudioOutputProvider;
import java.nio.ByteBuffer;
public class ForwardingAudioOutput implements AudioOutput {
    private final AudioOutput audioOutput;

    public ForwardingAudioOutput(AudioOutput audioOutput) {
        this.audioOutput = audioOutput;
    }

    @Override
    public void addListener(AudioOutput.Listener listener) {
        this.audioOutput.addListener(listener);
    }

    @Override
    public void play() {
        this.audioOutput.play();
    }

    @Override
    public void pause() {
        this.audioOutput.pause();
    }

    @Override
    public boolean write(ByteBuffer byteBuffer, int i, long j) throws AudioOutput.WriteException {
        return this.audioOutput.write(byteBuffer, i, j);
    }

    @Override
    public void flush() {
        this.audioOutput.flush();
    }

    @Override
    public void stop() {
        this.audioOutput.stop();
    }

    @Override
    public void release() {
        this.audioOutput.release();
    }

    @Override
    public void setVolume(float f) {
        this.audioOutput.setVolume(f);
    }

    @Override
    public boolean isOffloadedPlayback() {
        return this.audioOutput.isOffloadedPlayback();
    }

    @Override
    public int getAudioSessionId() {
        return this.audioOutput.getAudioSessionId();
    }

    @Override
    public int getSampleRate() {
        return this.audioOutput.getSampleRate();
    }

    @Override
    public long getBufferSizeInFrames() {
        return this.audioOutput.getBufferSizeInFrames();
    }

    @Override
    public long getPositionUs() {
        return this.audioOutput.getPositionUs();
    }

    @Override
    public PlaybackParameters getPlaybackParameters() {
        return this.audioOutput.getPlaybackParameters();
    }

    @Override
    public boolean isStalled() {
        return this.audioOutput.isStalled();
    }

    @Override
    public void removeListener(AudioOutput.Listener listener) {
        this.audioOutput.removeListener(listener);
    }

    @Override
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        this.audioOutput.setPlaybackParameters(playbackParameters);
    }

    @Override
    public void setOffloadDelayPadding(int i, int i2) {
        this.audioOutput.setOffloadDelayPadding(i, i2);
    }

    @Override
    public void setOffloadEndOfStream() {
        this.audioOutput.setOffloadEndOfStream();
    }

    @Override
    public void setPlayerId(PlayerId playerId) {
        this.audioOutput.setPlayerId(playerId);
    }

    @Override
    public void attachAuxEffect(int i) {
        this.audioOutput.attachAuxEffect(i);
    }

    @Override
    public void setAuxEffectSendLevel(float f) {
        this.audioOutput.setAuxEffectSendLevel(f);
    }

    @Override
    public void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        this.audioOutput.setPreferredDevice(audioDeviceInfo);
    }

    @Override
    public boolean canReuseAudioOutput(AudioOutputProvider.OutputConfig outputConfig, AudioOutputProvider.FormatConfig formatConfig, AudioOutputProvider.OutputConfig outputConfig2) {
        return this.audioOutput.canReuseAudioOutput(outputConfig, formatConfig, outputConfig2);
    }
}

package androidx.media3.exoplayer.drm;

import androidx.media3.common.C;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import com.google.common.base.Preconditions;
import java.util.Map;
import java.util.UUID;
public final class ErrorStateDrmSession implements DrmSession {
    private final DrmSession.DrmSessionException error;

    @Override
    public void acquire(DrmSessionEventListener.EventDispatcher eventDispatcher) {
    }

    @Override
    public CryptoConfig getCryptoConfig() {
        return null;
    }

    @Override
    public byte[] getOfflineLicenseKeySetId() {
        return null;
    }

    @Override
    public int getState() {
        return 1;
    }

    @Override
    public boolean playClearSamplesWithoutKeys() {
        return false;
    }

    @Override
    public Map<String, String> queryKeyStatus() {
        return null;
    }

    @Override
    public void release(DrmSessionEventListener.EventDispatcher eventDispatcher) {
    }

    @Override
    public boolean requiresSecureDecoder(String str) {
        return false;
    }

    public ErrorStateDrmSession(DrmSession.DrmSessionException drmSessionException) {
        this.error = (DrmSession.DrmSessionException) Preconditions.checkNotNull(drmSessionException);
    }

    @Override
    public DrmSession.DrmSessionException getError() {
        return this.error;
    }

    @Override
    public final UUID getSchemeUuid() {
        return C.UUID_NIL;
    }
}

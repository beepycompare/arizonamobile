package ru.mrlargha.commonui.elements.binder;

import android.app.Activity;
import android.widget.Toast;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizonagames.feature.arizona.giftnote.GiftNoteProtocol;
import com.google.common.net.HttpHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.core.SAMPUIElement;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fJ\"\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0006\u0010\u0014\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lru/mrlargha/commonui/elements/binder/BinderPlacement;", "", "activity", "Landroid/app/Activity;", "host", "Lru/mrlargha/commonui/elements/binder/BinderPlacement$Host;", "<init>", "(Landroid/app/Activity;Lru/mrlargha/commonui/elements/binder/BinderPlacement$Host;)V", "menu", "Lru/mrlargha/commonui/core/SAMPUIElement;", "input", "setMenuVisibility", "", TtmlNode.ATTR_ID, "", "visible", TtmlNode.START, "", "slot", "binder", "cancel", GiftNoteProtocol.ACTION_CLOSE, "failed", HttpHeaders.HOST, "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BinderPlacement {
    private final Activity activity;
    private final Host host;
    private SAMPUIElement input;
    private SAMPUIElement menu;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lru/mrlargha/commonui/elements/binder/BinderPlacement$Host;", "", "beginBinderPlacement", "", "slot", "", "cancelBinderPlacement", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface Host {
        void beginBinderPlacement(int i);

        void cancelBinderPlacement();
    }

    public BinderPlacement(Activity activity, Host host) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(host, "host");
        this.activity = activity;
        this.host = host;
    }

    public final boolean setMenuVisibility(int i, boolean z) {
        SAMPUIElement sAMPUIElement = this.menu;
        if (sAMPUIElement != null) {
            if (sAMPUIElement.getBackendID() != i) {
                sAMPUIElement = null;
            }
            if (sAMPUIElement == null) {
                return false;
            }
            sAMPUIElement.applyStoreVisibilitySilently$CommonUI(z);
            SAMPUIElement sAMPUIElement2 = this.input;
            if (sAMPUIElement2 != null) {
                sAMPUIElement2.applyStoreVisibilitySilently$CommonUI(z);
                return true;
            }
            return true;
        }
        return false;
    }

    public final void start(int i, SAMPUIElement sAMPUIElement, SAMPUIElement sAMPUIElement2) {
        if (this.menu == null && sAMPUIElement != null && sAMPUIElement.isOnScreen()) {
            try {
                this.host.beginBinderPlacement(i);
                this.menu = sAMPUIElement;
                if (sAMPUIElement2 == null || !sAMPUIElement2.isOnScreen()) {
                    sAMPUIElement2 = null;
                }
                this.input = sAMPUIElement2;
            } catch (UnsatisfiedLinkError unused) {
                Toast.makeText(this.activity, R.string.binder_unavailable, 0).show();
            }
        }
    }

    public final boolean cancel() {
        if (this.menu == null) {
            return false;
        }
        this.host.cancelBinderPlacement();
        return true;
    }

    public final void close(boolean z) {
        if (this.menu == null) {
            return;
        }
        this.menu = null;
        this.input = null;
        if (z) {
            Toast.makeText(this.activity, R.string.binder_save_failed, 0).show();
        }
    }
}

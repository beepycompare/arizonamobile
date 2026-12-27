package ru.mrlargha.commonui.elements.hud.presentation.extension;

import android.widget.FrameLayout;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import ru.mrlargha.commonui.core.IBackendNotifier;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/extension/HudExtensionSpawner;", "", "create", "Lru/mrlargha/commonui/elements/hud/presentation/extension/HudExtension;", TtmlNode.RUBY_CONTAINER, "Landroid/widget/FrameLayout;", "backendId", "", "notifier", "Lru/mrlargha/commonui/core/IBackendNotifier;", "host", "Lru/mrlargha/commonui/elements/hud/presentation/extension/HudExtensionHost;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface HudExtensionSpawner {
    HudExtension create(FrameLayout frameLayout, int i, IBackendNotifier iBackendNotifier, HudExtensionHost hudExtensionHost);
}

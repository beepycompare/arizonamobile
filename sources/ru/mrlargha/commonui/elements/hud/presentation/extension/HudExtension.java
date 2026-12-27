package ru.mrlargha.commonui.elements.hud.presentation.extension;

import java.util.Set;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\bH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/extension/HudExtension;", "", "subIds", "", "", "getSubIds", "()Ljava/util/Set;", "onBackendMessage", "", "subId", "data", "", "dispose", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface HudExtension {
    void dispose();

    Set<Integer> getSubIds();

    void onBackendMessage(int i, String str);
}

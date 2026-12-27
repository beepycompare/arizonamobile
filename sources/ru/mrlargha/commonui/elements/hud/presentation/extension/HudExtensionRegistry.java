package ru.mrlargha.commonui.elements.hud.presentation.extension;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0000¢\u0006\u0002\b\u000bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/extension/HudExtensionRegistry;", "", "<init>", "()V", "spawners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lru/mrlargha/commonui/elements/hud/presentation/extension/HudExtensionSpawner;", "register", "", "spawner", "", "spawners$CommonUI", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class HudExtensionRegistry {
    public static final HudExtensionRegistry INSTANCE = new HudExtensionRegistry();
    private static final CopyOnWriteArrayList<HudExtensionSpawner> spawners = new CopyOnWriteArrayList<>();

    private HudExtensionRegistry() {
    }

    public final synchronized void register(HudExtensionSpawner spawner) {
        Intrinsics.checkNotNullParameter(spawner, "spawner");
        CopyOnWriteArrayList<HudExtensionSpawner> copyOnWriteArrayList = spawners;
        if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
            for (HudExtensionSpawner hudExtensionSpawner : copyOnWriteArrayList) {
                if (hudExtensionSpawner.getClass() == spawner.getClass()) {
                    break;
                }
            }
        }
        spawners.add(spawner);
    }

    public final List<HudExtensionSpawner> spawners$CommonUI() {
        return CollectionsKt.toList(spawners);
    }
}

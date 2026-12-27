package com.miami.game.core.connection.resolver;

import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"TAG", "", "EXPECTED_PING_HASH", "REMOTE_CONFIG_FETCH_TIMEOUT_SECONDS", "", "REMOTE_CONFIG_TASK_TIMEOUT_SECONDS", "REMOTE_CONFIG_FETCH_ATTEMPTS", "", "REMOTE_CONFIG_RETRY_DELAY_MS", "LAUNCHER_RESOURCE_GENERATION_ARIZONA", "LAUNCHER_RESOURCE_GENERATION_RODINA", "LAUNCHER_RESOURCE_GENERATION_BRAZIL", "LINK_KEYS", "", "VITAL_LINKS", "Lcom/miami/game/core/connection/resolver/FirebaseConfigLinks;", "connection-resolver"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class FirebaseServerHandlerKt {
    private static final String EXPECTED_PING_HASH = "5aa4731d5d84e09e2f7e7141e560104f";
    private static final String LAUNCHER_RESOURCE_GENERATION_ARIZONA = "launcher_resource_generation_arizona";
    private static final String LAUNCHER_RESOURCE_GENERATION_BRAZIL = "launcher_resource_generation_brazil";
    private static final String LAUNCHER_RESOURCE_GENERATION_RODINA = "launcher_resource_generation_rodina";
    private static final Set<String> LINK_KEYS;
    private static final int REMOTE_CONFIG_FETCH_ATTEMPTS = 2;
    private static final long REMOTE_CONFIG_FETCH_TIMEOUT_SECONDS = 15;
    private static final long REMOTE_CONFIG_RETRY_DELAY_MS = 1000;
    private static final long REMOTE_CONFIG_TASK_TIMEOUT_SECONDS = 20;
    private static final String TAG = "FirebaseSrvHandler";
    private static final Set<FirebaseConfigLinks> VITAL_LINKS;

    public static final Set access$getVITAL_LINKS$p() {
        return VITAL_LINKS;
    }

    static {
        EnumEntries<FirebaseConfigLinks> entries = FirebaseConfigLinks.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (FirebaseConfigLinks firebaseConfigLinks : entries) {
            arrayList.add(firebaseConfigLinks.getKey());
        }
        LINK_KEYS = CollectionsKt.toSet(arrayList);
        VITAL_LINKS = SetsKt.setOf((Object[]) new FirebaseConfigLinks[]{FirebaseConfigLinks.MAIN_RESOURCE, FirebaseConfigLinks.SERVER_API});
    }
}

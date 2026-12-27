package com.arizonagames.feature.minigames.fishcutting.model;

import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/FishKeys;", "", "<init>", "()V", "FALLBACK", "", "ALL", "", "getALL", "()Ljava/util/Set;", "normalize", "key", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishKeys {
    public static final FishKeys INSTANCE = new FishKeys();
    public static final String FALLBACK = "golavl";
    private static final Set<String> ALL = SetsKt.setOf((Object[]) new String[]{"ersh", "belorybitsa", FALLBACK, "gustera", "kaluga", "koryushka", "krasnoperka", "kumzha", "lenok", "leshch", "malma", "muksun", "nelma", "omul", "paliya", "pelyad", "konor", "meyson", "otboynik", "farmila", "cheater", "ryapushka", "sakhalinskiy_taymen", "tugun", "chekhon"});

    private FishKeys() {
    }

    public final Set<String> getALL() {
        return ALL;
    }

    public final String normalize(String str) {
        String obj;
        if (str == null || (obj = StringsKt.trim((CharSequence) str).toString()) == null) {
            return FALLBACK;
        }
        String lowerCase = obj.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase != null) {
            if (!ALL.contains(lowerCase)) {
                lowerCase = null;
            }
            return lowerCase == null ? FALLBACK : lowerCase;
        }
        return FALLBACK;
    }
}

package ru.mrlargha.feature.battlepassWinter2025.data;

import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import kotlin.Metadata;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¨\u0006\u0003"}, d2 = {"arizonaBattlePassImageUrl", "", "image", "battle-pass"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class ArizonaBattlePassContractKt {
    public static final String arizonaBattlePassImageUrl(String str) {
        String obj;
        String trimStart;
        if (str != null && (obj = StringsKt.trim((CharSequence) str).toString()) != null && (trimStart = StringsKt.trimStart(obj, '/')) != null) {
            if (trimStart.length() <= 0) {
                trimStart = null;
            }
            if (trimStart != null) {
                String trimEnd = StringsKt.trimEnd(FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null), '/');
                return (StringsKt.contains$default((CharSequence) trimStart, '/', false, 2, (Object) null) ? new StringBuilder().append(trimEnd).append("/").append(trimStart) : new StringBuilder().append(trimEnd).append("/assets/images/donate/").append(trimStart).append(".webp")).toString();
            }
        }
        return null;
    }
}

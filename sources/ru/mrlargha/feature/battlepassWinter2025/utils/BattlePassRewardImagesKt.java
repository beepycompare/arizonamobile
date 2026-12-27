package ru.mrlargha.feature.battlepassWinter2025.utils;

import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"RODINA_REWARD_IMAGES_PATH", "", "NO_IMAGE_SYS_NAME", "rodinaRewardImageUrl", "sysName", "battle-pass"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class BattlePassRewardImagesKt {
    private static final String NO_IMAGE_SYS_NAME = "-1";
    private static final String RODINA_REWARD_IMAGES_PATH = "systems/battlepass/images/";

    public static final String rodinaRewardImageUrl(String str) {
        String obj;
        if (str != null && (obj = StringsKt.trim((CharSequence) str).toString()) != null) {
            if (obj.length() <= 0 || Intrinsics.areEqual(obj, NO_IMAGE_SYS_NAME)) {
                obj = null;
            }
            if (obj != null) {
                if (!StringsKt.contains$default((CharSequence) obj, '.', false, 2, (Object) null)) {
                    obj = obj + ".webp";
                }
                return StringsKt.trimEnd(FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null), '/') + "/systems/battlepass/images/" + obj;
            }
        }
        return null;
    }
}

package ru.mrlargha.commonui.elements.quest;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"DEFAULT_QUEST_IMAGE_EXTENSION", "", "buildQuestImageUrl", "projectResourceUrl", "image", "CommonUI"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class QuestImageUrlKt {
    private static final String DEFAULT_QUEST_IMAGE_EXTENSION = ".webp";

    public static final String buildQuestImageUrl(String projectResourceUrl, String str) {
        String obj;
        Intrinsics.checkNotNullParameter(projectResourceUrl, "projectResourceUrl");
        if (str != null && (obj = StringsKt.trim((CharSequence) str).toString()) != null) {
            if (obj.length() <= 0) {
                obj = null;
            }
            if (obj != null) {
                if (StringsKt.startsWith(obj, "http://", true) || StringsKt.startsWith(obj, "https://", true)) {
                    return obj;
                }
                if (!StringsKt.contains$default((CharSequence) StringsKt.substringAfterLast$default(obj, '/', (String) null, 2, (Object) null), '.', false, 2, (Object) null)) {
                    obj = obj + DEFAULT_QUEST_IMAGE_EXTENSION;
                }
                return StringsKt.trimEnd(projectResourceUrl, '/') + "/" + StringsKt.trimStart(obj, '/');
            }
        }
        return null;
    }
}

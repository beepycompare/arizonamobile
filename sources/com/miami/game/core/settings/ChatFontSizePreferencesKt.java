package com.miami.game.core.settings;

import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a*\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tH\u0007b\u0002\b\n\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000e\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"CHAT_FONT_SIZES", "", "getChatFontSizeIndex", "", "Landroid/content/SharedPreferences;", "key", "", "defaultValue", "migrate", "", "Lkotlin/jvm/JvmOverloads;", "chatFontSizeIndexOf", "size", "", "(F)Ljava/lang/Integer;", "settings"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class ChatFontSizePreferencesKt {
    private static final float[] CHAT_FONT_SIZES = {0.5f, 1.0f, 1.5f, 2.0f};

    public static final int getChatFontSizeIndex(SharedPreferences sharedPreferences, String key, int i) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return getChatFontSizeIndex$default(sharedPreferences, key, i, false, 4, null);
    }

    public static int getChatFontSizeIndex$default(SharedPreferences sharedPreferences, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        return getChatFontSizeIndex(sharedPreferences, str, i, z);
    }

    public static final int getChatFontSizeIndex(SharedPreferences sharedPreferences, String key, int i, boolean z) {
        Integer chatFontSizeIndexOf;
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = sharedPreferences.getAll().get(key);
        if (obj == null) {
            return i;
        }
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        if ((obj instanceof Float) && (chatFontSizeIndexOf = chatFontSizeIndexOf(((Number) obj).floatValue())) != null) {
            i = chatFontSizeIndexOf.intValue();
        }
        if (z) {
            sharedPreferences.edit().putInt(key, i).apply();
        }
        return i;
    }

    public static final Integer chatFontSizeIndexOf(float f) {
        if (Math.abs(f) <= Float.MAX_VALUE) {
            float[] fArr = CHAT_FONT_SIZES;
            Iterator<Integer> it = ArraysKt.getIndices(fArr).iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Integer next = it.next();
            if (it.hasNext()) {
                float abs = Math.abs(fArr[next.intValue()] - f);
                do {
                    Integer next2 = it.next();
                    float abs2 = Math.abs(CHAT_FONT_SIZES[next2.intValue()] - f);
                    if (Float.compare(abs, abs2) > 0) {
                        next = next2;
                        abs = abs2;
                    }
                } while (it.hasNext());
                return next;
            }
            return next;
        }
        return null;
    }
}

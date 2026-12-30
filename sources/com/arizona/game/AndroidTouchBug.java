package com.arizona.game;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u00060\nj\u0002`\u000bH\u0007b\u0002\b\fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\r"}, d2 = {"Lcom/arizona/game/AndroidTouchBug;", "", "<init>", "()V", "SOURCES", "", "", "matches", "", "error", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Lkotlin/jvm/JvmStatic;", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AndroidTouchBug {
    public static final int $stable = 0;
    public static final AndroidTouchBug INSTANCE = new AndroidTouchBug();
    private static final Set<String> SOURCES = SetsKt.setOf((Object[]) new String[]{"android.view.ViewGroup", "android.text.SpannableStringBuilder"});

    private AndroidTouchBug() {
    }

    @JvmStatic
    public static final boolean matches(RuntimeException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Set<String> set = SOURCES;
        StackTraceElement[] stackTrace = error.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt.firstOrNull(stackTrace);
        return CollectionsKt.contains(set, stackTraceElement != null ? stackTraceElement.getClassName() : null);
    }
}

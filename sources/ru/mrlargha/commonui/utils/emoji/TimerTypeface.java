package ru.mrlargha.commonui.utils.emoji;

import android.content.Context;
import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import ru.mrlargha.commonui.R;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lru/mrlargha/commonui/utils/emoji/TimerTypeface;", "", "<init>", "()V", "loaded", "", "typeface", "Landroid/graphics/Typeface;", "get", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
final class TimerTypeface {
    public static final TimerTypeface INSTANCE = new TimerTypeface();
    private static boolean loaded;
    private static Typeface typeface;

    private TimerTypeface() {
    }

    public final Typeface get() {
        Object m9987constructorimpl;
        if (!loaded) {
            Context context$CommonUI = ChatEmoji.INSTANCE.getContext$CommonUI();
            if (context$CommonUI == null) {
                return null;
            }
            try {
                Result.Companion companion = Result.Companion;
                TimerTypeface timerTypeface = this;
                m9987constructorimpl = Result.m9987constructorimpl(ResourcesCompat.getFont(context$CommonUI, R.font.heading_now_65_medium));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
            }
            typeface = Result.m9993isFailureimpl(m9987constructorimpl) ? null : m9987constructorimpl;
            loaded = true;
        }
        return typeface;
    }
}

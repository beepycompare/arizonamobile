package ru.mrlargha.commonui.utils;

import android.content.Context;
import com.bumptech.glide.Glide;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.utils.ui.LazyBitmapDrawable;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\b¨\u0006\t"}, d2 = {"Lru/mrlargha/commonui/utils/HiddenUiMemory;", "", "<init>", "()V", "release", "", "context", "Landroid/content/Context;", "Landroidx/annotation/MainThread;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class HiddenUiMemory {
    public static final HiddenUiMemory INSTANCE = new HiddenUiMemory();

    private HiddenUiMemory() {
    }

    public final void release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LazyBitmapDrawable.Companion.releaseHidden();
        UtilsKt.clearIconBitmapCaches();
        Picasso.Companion.clearMemoryCache();
        Glide.get(context).clearMemory();
    }
}

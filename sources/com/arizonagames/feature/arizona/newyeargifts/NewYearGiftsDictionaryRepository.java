package com.arizonagames.feature.arizona.newyeargifts;

import android.content.Context;
import com.arizona.launcher.UpdateServiceContract;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import ru.mrlargha.commonui.utils.TokenManagerKt;
import ru.mrlargha.commonui.utils.ui.ArizonaRetrofit;
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007J,\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0014\u0010\u001a\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00100\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\r\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00100\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionaryRepository;", "", "<init>", "()V", "TAG", "", "value", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionary;", "cached", "getCached", "()Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionary;", "isLoading", "", "callbacks", "", "Lkotlin/Function1;", "", UpdateServiceContract.BundleKey.CURRENT, "ref", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionaryRefDto;", "currentServerCache", "load", "context", "Landroid/content/Context;", "backendID", "", "onResult", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsDictionaryRepository {
    private static final String TAG = "NewYearGiftsDictionary";
    private static volatile NewYearGiftsDictionary cached;
    private static boolean isLoading;
    public static final NewYearGiftsDictionaryRepository INSTANCE = new NewYearGiftsDictionaryRepository();
    private static final List<Function1<NewYearGiftsDictionary, Unit>> callbacks = new ArrayList();

    private NewYearGiftsDictionaryRepository() {
    }

    public final NewYearGiftsDictionary getCached() {
        return cached;
    }

    public final NewYearGiftsDictionary current(NewYearGiftsDictionaryRefDto newYearGiftsDictionaryRefDto) {
        NewYearGiftsDictionary currentServerCache = currentServerCache();
        if (currentServerCache == null || !currentServerCache.matches(newYearGiftsDictionaryRefDto)) {
            return null;
        }
        return currentServerCache;
    }

    public final NewYearGiftsDictionary currentServerCache() {
        NewYearGiftsDictionary newYearGiftsDictionary = cached;
        if (newYearGiftsDictionary == null || newYearGiftsDictionary.getServerId() != TokenManagerKt.getServerId()) {
            return null;
        }
        return newYearGiftsDictionary;
    }

    public final void load(Context context, int i, Function1<? super NewYearGiftsDictionary, Unit> onResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        callbacks.add(onResult);
        if (isLoading) {
            return;
        }
        isLoading = true;
        ArizonaRetrofit arizonaRetrofit = new ArizonaRetrofit(context, i);
        BuildersKt__Builders_commonKt.launch$default(arizonaRetrofit.getScope(), null, null, new NewYearGiftsDictionaryRepository$load$1((NewYearGiftsDictionaryApi) ArizonaRetrofit.create$default(arizonaRetrofit, NewYearGiftsDictionaryApi.class, false, null, null, 14, null), TokenManagerKt.getServerId(), null), 3, null);
    }
}

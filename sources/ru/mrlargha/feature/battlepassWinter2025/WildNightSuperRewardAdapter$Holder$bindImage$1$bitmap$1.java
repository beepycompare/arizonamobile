package ru.mrlargha.feature.battlepassWinter2025;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.commonui.utils.UtilsKt;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.WildNightSuperRewardAdapter$Holder$bindImage$1$bitmap$1", f = "WildNightBattlePassViews.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class WildNightSuperRewardAdapter$Holder$bindImage$1$bitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final String $sysName;
    int label;

    WildNightSuperRewardAdapter$Holder$bindImage$1$bitmap$1(String str, Continuation<? super WildNightSuperRewardAdapter$Holder$bindImage$1$bitmap$1> continuation) {
        super(2, continuation);
        this.$sysName = str;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WildNightSuperRewardAdapter$Holder$bindImage$1$bitmap$1(this.$sysName, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((WildNightSuperRewardAdapter$Holder$bindImage$1$bitmap$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean contains$default = StringsKt.contains$default((CharSequence) StringsKt.substringAfterLast$default(this.$sysName, '/', (String) null, 2, (Object) null), '.', false, 2, (Object) null);
        String str = this.$sysName;
        if (contains$default) {
            return UtilsKt.getIconFromArchiveWithFormat("battlepass", str);
        }
        return UtilsKt.getIconFromArchive("battlepass", str);
    }
}

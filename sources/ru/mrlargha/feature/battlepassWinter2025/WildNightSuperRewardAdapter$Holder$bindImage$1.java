package ru.mrlargha.feature.battlepassWinter2025;

import android.graphics.Bitmap;
import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.feature.battlepassWinter2025.WildNightSuperRewardAdapter;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.WildNightSuperRewardAdapter$Holder$bindImage$1", f = "WildNightBattlePassViews.kt", i = {}, l = {795}, m = "invokeSuspend", n = {}, nl = {802}, s = {}, v = 2)
final class WildNightSuperRewardAdapter$Holder$bindImage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final String $sysName;
    int label;
    final WildNightSuperRewardAdapter.Holder this$0;

    WildNightSuperRewardAdapter$Holder$bindImage$1(String str, WildNightSuperRewardAdapter.Holder holder, Continuation<? super WildNightSuperRewardAdapter$Holder$bindImage$1> continuation) {
        super(2, continuation);
        this.$sysName = str;
        this.this$0 = holder;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WildNightSuperRewardAdapter$Holder$bindImage$1(this.$sysName, this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WildNightSuperRewardAdapter$Holder$bindImage$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        ImageView imageView;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new WildNightSuperRewardAdapter$Holder$bindImage$1$bitmap$1(this.$sysName, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            imageView = this.this$0.image;
            UtilsKt.setImage(imageView, bitmap);
        }
        return Unit.INSTANCE;
    }
}

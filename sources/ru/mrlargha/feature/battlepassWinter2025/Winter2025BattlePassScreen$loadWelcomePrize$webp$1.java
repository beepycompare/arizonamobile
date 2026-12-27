package ru.mrlargha.feature.battlepassWinter2025;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.commonui.utils.ArchiveEntryBytes;
import ru.mrlargha.commonui.utils.UtilsKt;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$loadWelcomePrize$webp$1", f = "Winter2025BattlePass.kt", i = {}, l = {1761}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class Winter2025BattlePassScreen$loadWelcomePrize$webp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
    final String $name;
    int label;

    Winter2025BattlePassScreen$loadWelcomePrize$webp$1(String str, Continuation<? super Winter2025BattlePassScreen$loadWelcomePrize$webp$1> continuation) {
        super(2, continuation);
        this.$name = str;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Winter2025BattlePassScreen$loadWelcomePrize$webp$1(this.$name, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
        return ((Winter2025BattlePassScreen$loadWelcomePrize$webp$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$name;
            this.label = 1;
            obj = UtilsKt.getArchiveEntryBytesWithFormat("battlepass", str + ".webp", this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return ((ArchiveEntryBytes) obj).getBytes();
    }
}

package com.arizona.launcher;

import android.util.Log;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.arizona.launcher.UpdateService;
import com.miami.game.core.settings.GameSeason;
import com.miami.game.core.settings.GameSeasonSettings;
import com.miami.game.core.settings.SettingsMenuDefaults;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/arizona/launcher/UpdateService$ViceCityRequestResult;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.UpdateService$selectSeason$1", f = "UpdateService.kt", i = {}, l = {1016}, m = "invokeSuspend", n = {}, nl = {AnalyticsListener.EVENT_RENDERER_READY_CHANGED}, s = {}, v = 2)
final class UpdateService$selectSeason$1 extends SuspendLambda implements Function1<Continuation<? super UpdateService.ViceCityRequestResult>, Object> {
    final String $seasonTag;
    int label;
    final UpdateService this$0;

    UpdateService$selectSeason$1(UpdateService updateService, String str, Continuation<? super UpdateService$selectSeason$1> continuation) {
        super(1, continuation);
        this.this$0 = updateService;
        this.$seasonTag = str;
    }

    @Override
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UpdateService$selectSeason$1(this.this$0, this.$seasonTag, continuation);
    }

    @Override
    public final Object invoke(Continuation<? super UpdateService.ViceCityRequestResult> continuation) {
        return ((UpdateService$selectSeason$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object withViceCityArchiveLock;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        final UpdateService updateService = this.this$0;
        final String str = this.$seasonTag;
        this.label = 1;
        withViceCityArchiveLock = updateService.withViceCityArchiveLock(new Function0() {
            @Override
            public final Object invoke() {
                return UpdateService$selectSeason$1.invokeSuspend$lambda$0(str, updateService);
            }
        }, this);
        return withViceCityArchiveLock == coroutine_suspended ? coroutine_suspended : withViceCityArchiveLock;
    }

    static final UpdateService.ViceCityRequestResult invokeSuspend$lambda$0(String str, UpdateService updateService) {
        GameSeason fromTag = GameSeason.Companion.fromTag(str);
        if (fromTag == null) {
            return new UpdateService.ViceCityRequestResult(false, 0L, "Unknown season '" + str + "'", null, false, 26, null);
        }
        if (GameSeasonSettings.INSTANCE.select(SettingsMenuDefaults.prefs(updateService), fromTag)) {
            Log.i("UPDATE_SERVICE", "Season changed to " + fromTag.getTag() + "; re-checking game files");
            return new UpdateService.ViceCityRequestResult(true, 0L, null, null, true, 14, null);
        }
        return new UpdateService.ViceCityRequestResult(false, 0L, "Unable to persist the season setting", null, false, 26, null);
    }
}

package androidx.window.embedding;

import android.app.Activity;
import androidx.core.util.Consumer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Landroidx/window/embedding/EmbeddedActivityWindowInfo;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.window.embedding.ActivityEmbeddingController$embeddedActivityWindowInfo$1", f = "ActivityEmbeddingController.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
final class ActivityEmbeddingController$embeddedActivityWindowInfo$1 extends SuspendLambda implements Function2<ProducerScope<? super EmbeddedActivityWindowInfo>, Continuation<? super Unit>, Object> {
    final Activity $activity;
    private Object L$0;
    int label;
    final ActivityEmbeddingController this$0;

    ActivityEmbeddingController$embeddedActivityWindowInfo$1(ActivityEmbeddingController activityEmbeddingController, Activity activity, Continuation<? super ActivityEmbeddingController$embeddedActivityWindowInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = activityEmbeddingController;
        this.$activity = activity;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ActivityEmbeddingController$embeddedActivityWindowInfo$1 activityEmbeddingController$embeddedActivityWindowInfo$1 = new ActivityEmbeddingController$embeddedActivityWindowInfo$1(this.this$0, this.$activity, continuation);
        activityEmbeddingController$embeddedActivityWindowInfo$1.L$0 = obj;
        return activityEmbeddingController$embeddedActivityWindowInfo$1;
    }

    @Override
    public final Object invoke(ProducerScope<? super EmbeddedActivityWindowInfo> producerScope, Continuation<? super Unit> continuation) {
        return ((ActivityEmbeddingController$embeddedActivityWindowInfo$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        EmbeddingBackend embeddingBackend;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            final Consumer<EmbeddedActivityWindowInfo> consumer = new Consumer() {
                @Override
                public final void accept(Object obj2) {
                    ProducerScope.this.mo9057trySendJP2dKIU((EmbeddedActivityWindowInfo) obj2);
                }
            };
            embeddingBackend = this.this$0.backend;
            embeddingBackend.addEmbeddedActivityWindowInfoCallbackForActivity(this.$activity, consumer);
            final ActivityEmbeddingController activityEmbeddingController = this.this$0;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, new Function0() {
                @Override
                public final Object invoke() {
                    return ActivityEmbeddingController$embeddedActivityWindowInfo$1.invokeSuspend$lambda$1(ActivityEmbeddingController.this, consumer);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$1(ActivityEmbeddingController activityEmbeddingController, Consumer consumer) {
        EmbeddingBackend embeddingBackend;
        embeddingBackend = activityEmbeddingController.backend;
        embeddingBackend.removeEmbeddedActivityWindowInfoCallbackForActivity(consumer);
        return Unit.INSTANCE;
    }
}

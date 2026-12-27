package coil3.network;

import androidx.exifinterface.media.ExifInterface;
import com.arizona.launcher.updater.archive.download.ArchiveResumableHttpEngine;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
@Metadata(d1 = {"\u0000\b\n\u0002\b\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "response", "Lcoil3/network/NetworkResponse;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "coil3.network.NetworkFetcher$executeNetworkRequest$2", f = "NetworkFetcher.kt", i = {0}, l = {ArchiveResumableHttpEngine.HTTP_RESET_CONTENT}, m = "invokeSuspend", n = {"response"}, s = {"L$0"})
final class NetworkFetcher$executeNetworkRequest$2<T> extends SuspendLambda implements Function2<NetworkResponse, Continuation<? super T>, Object> {
    final Function2<NetworkResponse, Continuation<? super T>, Object> $block;
    Object L$0;
    int label;

    NetworkFetcher$executeNetworkRequest$2(Function2<? super NetworkResponse, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super NetworkFetcher$executeNetworkRequest$2> continuation) {
        super(2, continuation);
        this.$block = function2;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NetworkFetcher$executeNetworkRequest$2 networkFetcher$executeNetworkRequest$2 = new NetworkFetcher$executeNetworkRequest$2(this.$block, continuation);
        networkFetcher$executeNetworkRequest$2.L$0 = obj;
        return networkFetcher$executeNetworkRequest$2;
    }

    public final Object invoke(NetworkResponse networkResponse, Continuation<? super T> continuation) {
        return ((NetworkFetcher$executeNetworkRequest$2) create(networkResponse, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public Object invoke(NetworkResponse networkResponse, Object obj) {
        return invoke(networkResponse, (Continuation) ((Continuation) obj));
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        NetworkResponse networkResponse = (NetworkResponse) this.L$0;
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
        int code = networkResponse.getCode();
        if ((200 > code || code >= 300) && networkResponse.getCode() != 304) {
            throw new HttpException(networkResponse);
        }
        Function2<NetworkResponse, Continuation<? super T>, Object> function2 = this.$block;
        this.L$0 = SpillingKt.nullOutSpilledVariable(networkResponse);
        this.label = 1;
        Object invoke = function2.invoke(networkResponse, this);
        return invoke == coroutine_suspended ? coroutine_suspended : invoke;
    }
}

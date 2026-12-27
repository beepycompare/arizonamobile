package ru.mrlargha.commonui.utils;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006\u001a\u0006\u0010!\u001a\u00020\u001d\"\u001a\u0010\u0000\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0000\u0010\u0002\"\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\"\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\"\u0011\u0010\u0011\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000e\"\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0019\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006\""}, d2 = {"isViceCity", "", "()Z", "setViceCity", "(Z)V", "serverId", "", "getServerId", "()I", "setServerId", "(I)V", "_token", "", "get_token", "()Ljava/lang/String;", "set_token", "(Ljava/lang/String;)V", "token", "getToken", "liveSessionRevision", "Ljava/util/concurrent/atomic/AtomicLong;", "_liveSession", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lru/mrlargha/commonui/utils/LiveSessionSnapshot;", "liveSession", "Lkotlinx/coroutines/flow/StateFlow;", "getLiveSession", "()Lkotlinx/coroutines/flow/StateFlow;", "publishLiveSession", "", "tokenValue", "server", "accountId", "resetLiveSession", "CommonUI"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class TokenManagerKt {
    private static final MutableStateFlow<LiveSessionSnapshot> _liveSession;
    private static String _token = "";
    private static boolean isViceCity;
    private static final StateFlow<LiveSessionSnapshot> liveSession;
    private static final AtomicLong liveSessionRevision = new AtomicLong(0);
    private static int serverId;

    public static final boolean isViceCity() {
        return isViceCity;
    }

    public static final void setViceCity(boolean z) {
        isViceCity = z;
    }

    public static final int getServerId() {
        return serverId;
    }

    public static final void setServerId(int i) {
        serverId = i;
    }

    public static final String get_token() {
        return _token;
    }

    public static final void set_token(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        _token = str;
    }

    public static final String getToken() {
        return "Bearer " + _token;
    }

    static {
        MutableStateFlow<LiveSessionSnapshot> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        _liveSession = MutableStateFlow;
        liveSession = FlowKt.asStateFlow(MutableStateFlow);
    }

    public static final StateFlow<LiveSessionSnapshot> getLiveSession() {
        return liveSession;
    }

    public static final void publishLiveSession(String tokenValue, int i, int i2) {
        Intrinsics.checkNotNullParameter(tokenValue, "tokenValue");
        MutableStateFlow<LiveSessionSnapshot> mutableStateFlow = _liveSession;
        LiveSessionSnapshot value = mutableStateFlow.getValue();
        if (Intrinsics.areEqual(value != null ? value.getToken() : null, tokenValue) && value.getServer() == i && value.getAccountId() == i2) {
            return;
        }
        mutableStateFlow.setValue(new LiveSessionSnapshot(tokenValue, i, i2, liveSessionRevision.incrementAndGet()));
    }

    public static final void resetLiveSession() {
        liveSessionRevision.incrementAndGet();
        _liveSession.setValue(null);
    }
}

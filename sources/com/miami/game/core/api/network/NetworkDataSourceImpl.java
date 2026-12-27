package com.miami.game.core.api.network;

import androidx.exifinterface.media.ExifInterface;
import com.miami.game.core.api.model.response.HwVersion;
import com.miami.game.core.api.network.retrofit.NetworkApi;
import com.miami.game.core.connection.resolver.api.ConnectionResolver;
import com.miami.game.core.network.error_handler.CoroutineErrorHandlerRetrofitFactory;
import java.util.concurrent.atomic.AtomicIntegerArray;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001*B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\tH\u0002J>\u0010\u0016\u001a\u0004\u0018\u0001H\u0017\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u001e\u0010\u001a\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00170\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001bH\u0082@¢\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 H\u0096@¢\u0006\u0002\u0010\"J\u0016\u0010#\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 H\u0096@¢\u0006\u0002\u0010\"J\u0016\u0010$\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 H\u0096@¢\u0006\u0002\u0010\"J\u0016\u0010%\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010 H\u0096@¢\u0006\u0002\u0010\"J\u000e\u0010'\u001a\u00020(H\u0096@¢\u0006\u0002\u0010\"J\b\u0010)\u001a\u00020(H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/miami/game/core/api/network/NetworkDataSourceImpl;", "Lcom/miami/game/core/api/network/NetworkDataSource;", "connectionResolver", "Lcom/miami/game/core/connection/resolver/api/ConnectionResolver;", "retrofitFactory", "Lcom/miami/game/core/network/error_handler/CoroutineErrorHandlerRetrofitFactory;", "<init>", "(Lcom/miami/game/core/connection/resolver/api/ConnectionResolver;Lcom/miami/game/core/network/error_handler/CoroutineErrorHandlerRetrofitFactory;)V", "maxConnectionTrying", "", "tag", "", "apiService", "Lcom/miami/game/core/api/network/retrofit/NetworkApi;", "serverChannels", "Ljava/util/concurrent/atomic/AtomicIntegerArray;", "retryGetFromServer", "retryBaseDelayMs", "", "retryMaxDelayMs", "backoffFor", "attempt", "retryOrReturnNull", ExifInterface.GPS_DIRECTION_TRUE, "channelType", "Lcom/miami/game/core/api/network/NetworkDataSourceImpl$ChannelType;", "fetcher", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/miami/game/core/api/network/NetworkDataSourceImpl$ChannelType;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getServersMobile", "", "Lcom/miami/game/core/api/model/response/servers/ServersApiModelItem;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getServersDesktop", "getServersVc", "getNews", "Lcom/miami/game/core/api/model/response/news/NewsApiModelItem;", "getHwVersion", "Lcom/miami/game/core/api/model/response/HwVersion;", "createDefaultHwVersion", "ChannelType", "api-network"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NetworkDataSourceImpl implements NetworkDataSource {
    private final NetworkApi apiService;
    private final ConnectionResolver connectionResolver;
    private final int maxConnectionTrying;
    private final long retryBaseDelayMs;
    private final AtomicIntegerArray retryGetFromServer;
    private final long retryMaxDelayMs;
    private final AtomicIntegerArray serverChannels;
    private final String tag;

    public NetworkDataSourceImpl(ConnectionResolver connectionResolver, CoroutineErrorHandlerRetrofitFactory retrofitFactory) {
        Intrinsics.checkNotNullParameter(connectionResolver, "connectionResolver");
        Intrinsics.checkNotNullParameter(retrofitFactory, "retrofitFactory");
        this.connectionResolver = connectionResolver;
        this.maxConnectionTrying = 10;
        this.tag = "NetworkDataSourceImpl";
        Object create = retrofitFactory.createRetrofit().create(NetworkApi.class);
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        this.apiService = (NetworkApi) create;
        int size = ChannelType.getEntries().size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = -1;
        }
        this.serverChannels = new AtomicIntegerArray(iArr);
        this.retryGetFromServer = new AtomicIntegerArray(ChannelType.getEntries().size());
        this.retryBaseDelayMs = 500L;
        this.retryMaxDelayMs = 5000L;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/miami/game/core/api/network/NetworkDataSourceImpl$ChannelType;", "", "<init>", "(Ljava/lang/String;I)V", "MOBILE", "PC", "NEWS", "VC", "api-network"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class ChannelType {
        private static final EnumEntries $ENTRIES;
        private static final ChannelType[] $VALUES;
        public static final ChannelType MOBILE = new ChannelType("MOBILE", 0);
        public static final ChannelType PC = new ChannelType("PC", 1);
        public static final ChannelType NEWS = new ChannelType("NEWS", 2);
        public static final ChannelType VC = new ChannelType("VC", 3);

        private static final ChannelType[] $values() {
            return new ChannelType[]{MOBILE, PC, NEWS, VC};
        }

        public static EnumEntries<ChannelType> getEntries() {
            return $ENTRIES;
        }

        public static ChannelType valueOf(String str) {
            return (ChannelType) Enum.valueOf(ChannelType.class, str);
        }

        public static ChannelType[] values() {
            return (ChannelType[]) $VALUES.clone();
        }

        private ChannelType(String str, int i) {
        }

        static {
            ChannelType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    private final long backoffFor(int i) {
        return RangesKt.coerceAtMost(this.retryBaseDelayMs << RangesKt.coerceAtMost(i, 4), this.retryMaxDelayMs);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object retryOrReturnNull(com.miami.game.core.api.network.NetworkDataSourceImpl.ChannelType r8, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r9, kotlin.coroutines.Continuation<? super T> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.miami.game.core.api.network.NetworkDataSourceImpl$retryOrReturnNull$1
            if (r0 == 0) goto L14
            r0 = r10
            com.miami.game.core.api.network.NetworkDataSourceImpl$retryOrReturnNull$1 r0 = (com.miami.game.core.api.network.NetworkDataSourceImpl$retryOrReturnNull$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 - r2
            r0.label = r10
            goto L19
        L14:
            com.miami.game.core.api.network.NetworkDataSourceImpl$retryOrReturnNull$1 r0 = new com.miami.game.core.api.network.NetworkDataSourceImpl$retryOrReturnNull$1
            r0.<init>(r7, r10)
        L19:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L53
            if (r2 == r4) goto L41
            if (r2 != r3) goto L39
            int r7 = r0.I$1
            int r7 = r0.I$0
            java.lang.Object r7 = r0.L$1
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.Object r7 = r0.L$0
            com.miami.game.core.api.network.NetworkDataSourceImpl$ChannelType r7 = (com.miami.game.core.api.network.NetworkDataSourceImpl.ChannelType) r7
            kotlin.ResultKt.throwOnFailure(r10)
            return r10
        L39:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L41:
            int r7 = r0.I$1
            int r8 = r0.I$0
            java.lang.Object r9 = r0.L$1
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            java.lang.Object r2 = r0.L$0
            com.miami.game.core.api.network.NetworkDataSourceImpl$ChannelType r2 = (com.miami.game.core.api.network.NetworkDataSourceImpl.ChannelType) r2
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r8
            r8 = r2
            goto L8a
        L53:
            kotlin.ResultKt.throwOnFailure(r10)
            int r10 = r8.ordinal()
            java.util.concurrent.atomic.AtomicIntegerArray r2 = r7.retryGetFromServer
            int r2 = r2.get(r10)
            int r5 = r7.maxConnectionTrying
            if (r2 >= r5) goto La4
            java.util.concurrent.atomic.AtomicIntegerArray r5 = r7.retryGetFromServer
            int r6 = r2 + 1
            r5.set(r10, r6)
            java.util.concurrent.atomic.AtomicIntegerArray r5 = r7.serverChannels
            r5.incrementAndGet(r10)
            long r5 = r7.backoffFor(r2)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r7
            r0.L$1 = r9
            r0.I$0 = r10
            r0.I$1 = r2
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r5, r0)
            if (r7 != r1) goto L89
            goto La2
        L89:
            r7 = r2
        L8a:
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r8
            r0.I$0 = r10
            r0.I$1 = r7
            r0.label = r3
            java.lang.Object r7 = r9.invoke(r0)
            if (r7 != r1) goto La3
        La2:
            return r1
        La3:
            return r7
        La4:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.api.network.NetworkDataSourceImpl.retryOrReturnNull(com.miami.game.core.api.network.NetworkDataSourceImpl$ChannelType, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getServersMobile(kotlin.coroutines.Continuation<? super java.util.List<com.miami.game.core.api.model.response.servers.ServersApiModelItem>> r11) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.api.network.NetworkDataSourceImpl.getServersMobile(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getServersDesktop(kotlin.coroutines.Continuation<? super java.util.List<com.miami.game.core.api.model.response.servers.ServersApiModelItem>> r11) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.api.network.NetworkDataSourceImpl.getServersDesktop(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getServersVc(kotlin.coroutines.Continuation<? super java.util.List<com.miami.game.core.api.model.response.servers.ServersApiModelItem>> r11) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.api.network.NetworkDataSourceImpl.getServersVc(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getNews(kotlin.coroutines.Continuation<? super java.util.List<com.miami.game.core.api.model.response.news.NewsApiModelItem>> r11) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.api.network.NetworkDataSourceImpl.getNews(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getHwVersion(kotlin.coroutines.Continuation<? super com.miami.game.core.api.model.response.HwVersion> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.miami.game.core.api.network.NetworkDataSourceImpl$getHwVersion$1
            if (r0 == 0) goto L14
            r0 = r5
            com.miami.game.core.api.network.NetworkDataSourceImpl$getHwVersion$1 r0 = (com.miami.game.core.api.network.NetworkDataSourceImpl$getHwVersion$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.miami.game.core.api.network.NetworkDataSourceImpl$getHwVersion$1 r0 = new com.miami.game.core.api.network.NetworkDataSourceImpl$getHwVersion$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L2a
            goto L44
        L2a:
            r5 = move-exception
            goto L47
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.throwOnFailure(r5)
            com.miami.game.core.api.network.retrofit.NetworkApi r5 = r4.apiService     // Catch: java.lang.Exception -> L2a
            java.lang.String r2 = "https://pc.az-ins.com/mobile.json"
            r0.label = r3     // Catch: java.lang.Exception -> L2a
            java.lang.Object r5 = r5.getHwVersion(r2, r0)     // Catch: java.lang.Exception -> L2a
            if (r5 != r1) goto L44
            return r1
        L44:
            com.miami.game.core.api.model.response.HwVersion r5 = (com.miami.game.core.api.model.response.HwVersion) r5     // Catch: java.lang.Exception -> L2a
            return r5
        L47:
            java.lang.String r0 = r4.tag
            java.lang.String r5 = r5.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "getHwVersion: Unexpected error while fetching HW version: "
            r1.<init>(r2)
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.String r5 = r5.toString()
            android.util.Log.e(r0, r5)
            com.miami.game.core.api.model.response.HwVersion r4 = r4.createDefaultHwVersion()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.api.network.NetworkDataSourceImpl.getHwVersion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final HwVersion createDefaultHwVersion() {
        return new HwVersion(1, "1.0.0");
    }
}

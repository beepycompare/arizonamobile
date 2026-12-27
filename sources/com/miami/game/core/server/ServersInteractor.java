package com.miami.game.core.server;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.miami.game.core.api.model.response.servers.ServersApiModelItem;
import com.miami.game.core.api.network.NetworkDataSource;
import com.miami.game.core.build.config.BuildConfigRepository;
import com.miami.game.core.design.system.component.background.LauncherBackgroundWriter;
import com.miami.game.core.local.repository.common.LocalRepository;
import com.miami.game.core.privacy.privacyInteractor;
import com.miami.game.core.server.data.FavoriteServerDatabase;
import com.miami.game.core.server.data.FavoriteServerEntity;
import com.miami.game.core.server.data.FavoriteServerEntityKt;
import com.miami.game.core.server.model.ServerModel;
import com.miami.game.core.server.model.ServerStateCategory;
import com.miami.game.core.server.model.ServersState;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
@Singleton
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\b\u0007\u0018\u0000 62\u00020\u0001:\u00016B-\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u001a\u0002\b\f¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u0006\u0010\u0018\u001a\u00020\u0017J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u0017H\u0002J\u000e\u0010\u001f\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010 J\u000e\u0010!\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010 J\u0016\u0010\"\u001a\u00020\u00172\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u001aH\u0002J\u0016\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u001aH\u0002J\u000e\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020(J\u0016\u0010+\u001a\u00020\u00172\u0006\u0010*\u001a\u00020(H\u0082@¢\u0006\u0002\u0010,J\u000e\u0010-\u001a\u00020\u00172\u0006\u0010*\u001a\u00020(J\u000e\u0010.\u001a\u00020\u00172\u0006\u0010*\u001a\u00020(J\u000e\u0010/\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010 J\u0006\u00100\u001a\u00020\u0017J\u0006\u00101\u001a\u00020\u0017J\u0006\u00102\u001a\u00020\u0017J\u000e\u00103\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010 J\u000e\u00104\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010 J\u000e\u00105\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015Ê\u0001\u0002\b8¨\u00067"}, d2 = {"Lcom/miami/game/core/server/ServersInteractor;", "", "buildConfig", "Lcom/miami/game/core/build/config/BuildConfigRepository;", "dataSource", "Lcom/miami/game/core/api/network/NetworkDataSource;", "localRepository", "Lcom/miami/game/core/local/repository/common/LocalRepository;", "favoriteServerDatabase", "Lcom/miami/game/core/server/data/FavoriteServerDatabase;", "<init>", "(Lcom/miami/game/core/build/config/BuildConfigRepository;Lcom/miami/game/core/api/network/NetworkDataSource;Lcom/miami/game/core/local/repository/common/LocalRepository;Lcom/miami/game/core/server/data/FavoriteServerDatabase;)V", "Ljavax/inject/Inject;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "stateStore", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/miami/game/core/server/model/ServersState;", "interactorStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getInteractorStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "initial", "", "retry", "readDataAssets", "", "Lcom/miami/game/core/api/model/response/servers/ServersApiModelItem;", "fileName", "", "observeFavorite", "checkFavorite", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", privacyInteractor.FIRST_LAUNCH_KEY, "updateFavorites", "favoritesList", "Lcom/miami/game/core/server/data/FavoriteServerEntity;", "getDonateMultiple", "", "list", "Lcom/miami/game/core/server/model/ServerModel;", "selectServer", "serverModel", "selectServerInternal", "(Lcom/miami/game/core/server/model/ServerModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "favoriteServer", "favoriteServerStartGame", "getCurrentServer", "filterMobileList", "filterDesktopList", "filterFavoriteList", "getServersMobileList", "getServersDesktopList", "getServersVcList", "Companion", "server", "Ljavax/inject/Singleton;"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ServersInteractor {
    public static final String CURRENT_SERVER_KEY = "CURRENT_SERVER";
    public static final Companion Companion = new Companion(null);
    public static final String DESKTOP_LIST_KEY = "DESKTOP_SERVER_LIST";
    public static final String MOBILE_LIST_KEY = "MOBILE_SERVER_LIST";
    public static final String VC_LIST_KEY = "VC_SERVER_LIST";
    private final BuildConfigRepository buildConfig;
    private final NetworkDataSource dataSource;
    private final FavoriteServerDatabase favoriteServerDatabase;
    private final StateFlow<ServersState> interactorStateFlow;
    private final LocalRepository localRepository;
    private final CoroutineScope scope;
    private final MutableStateFlow<ServersState> stateStore;

    @Inject
    public ServersInteractor(BuildConfigRepository buildConfig, NetworkDataSource dataSource, LocalRepository localRepository, FavoriteServerDatabase favoriteServerDatabase) {
        Intrinsics.checkNotNullParameter(buildConfig, "buildConfig");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(favoriteServerDatabase, "favoriteServerDatabase");
        this.buildConfig = buildConfig;
        this.dataSource = dataSource;
        this.localRepository = localRepository;
        this.favoriteServerDatabase = favoriteServerDatabase;
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        MutableStateFlow<ServersState> MutableStateFlow = StateFlowKt.MutableStateFlow(new ServersState(null, null, null, null, null, ServerStateCategory.Desktop, false, 0, 223, null));
        this.stateStore = MutableStateFlow;
        this.interactorStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        initial();
        observeFavorite();
    }

    public final StateFlow<ServersState> getInteractorStateFlow() {
        return this.interactorStateFlow;
    }

    private final void initial() {
        LauncherBackgroundWriter.INSTANCE.setParams(this.localRepository.getContext(), this.buildConfig.isArizona());
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new ServersInteractor$initial$1(this, null), 2, null);
    }

    public final void retry() {
        initial();
    }

    private final List<ServersApiModelItem> readDataAssets(String str) {
        try {
            InputStream open = this.localRepository.getContext().getAssets().open(str);
            Intrinsics.checkNotNullExpressionValue(open, "open(...)");
            InputStreamReader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            String readText = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            return (List) new Gson().fromJson(readText, new TypeToken<List<? extends ServersApiModelItem>>() {
            }.getType());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private final void observeFavorite() {
        FlowKt.launchIn(FlowKt.onEach(this.favoriteServerDatabase.favoriteServerDAO().getAllFlowFavoriteServers(), new ServersInteractor$observeFavorite$1(this, null)), this.scope);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object checkFavorite(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.miami.game.core.server.ServersInteractor$checkFavorite$1
            if (r0 == 0) goto L14
            r0 = r5
            com.miami.game.core.server.ServersInteractor$checkFavorite$1 r0 = (com.miami.game.core.server.ServersInteractor$checkFavorite$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.miami.game.core.server.ServersInteractor$checkFavorite$1 r0 = new com.miami.game.core.server.ServersInteractor$checkFavorite$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)
            goto L44
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.miami.game.core.server.data.FavoriteServerDatabase r5 = r4.favoriteServerDatabase
            com.miami.game.core.server.data.FavoriteServerDao r5 = r5.favoriteServerDAO()
            r0.label = r3
            java.lang.Object r5 = r5.getAllFavoriteServers(r0)
            if (r5 != r1) goto L44
            return r1
        L44:
            java.util.List r5 = (java.util.List) r5
            r4.updateFavorites(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.server.ServersInteractor.checkFavorite(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object firstLaunch(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.miami.game.core.server.ServersInteractor$firstLaunch$1
            if (r0 == 0) goto L14
            r0 = r5
            com.miami.game.core.server.ServersInteractor$firstLaunch$1 r0 = (com.miami.game.core.server.ServersInteractor$firstLaunch$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.miami.game.core.server.ServersInteractor$firstLaunch$1 r0 = new com.miami.game.core.server.ServersInteractor$firstLaunch$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)
            goto L44
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.miami.game.core.server.data.FavoriteServerDatabase r5 = r4.favoriteServerDatabase
            com.miami.game.core.server.data.FavoriteServerDao r5 = r5.favoriteServerDAO()
            r0.label = r3
            java.lang.Object r5 = r5.getAllFavoriteServers(r0)
            if (r5 != r1) goto L44
            return r1
        L44:
            java.util.List r5 = (java.util.List) r5
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L51
            r4.filterFavoriteList()
        L51:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.server.ServersInteractor.firstLaunch(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void updateFavorites(List<FavoriteServerEntity> list) {
        ServersState value;
        ServersState serversState;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        MutableStateFlow<ServersState> mutableStateFlow = this.stateStore;
        do {
            value = mutableStateFlow.getValue();
            serversState = value;
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
            for (ServerModel serverModel : serversState.getServerListMobile()) {
                ServerModel copy$default = ServerModel.copy$default(serverModel, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, list.contains(FavoriteServerEntityKt.toFavoriteEntity(serverModel)), false, false, 1835007, null);
                arrayList.add(copy$default);
                if (copy$default.isFavorite()) {
                    arrayList2.add(copy$default);
                }
            }
            arrayList3 = new ArrayList();
            for (ServerModel serverModel2 : serversState.getServerListDesktop()) {
                ServerModel copy$default2 = ServerModel.copy$default(serverModel2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, list.contains(FavoriteServerEntityKt.toFavoriteEntity(serverModel2)), false, false, 1835007, null);
                arrayList3.add(copy$default2);
                if (copy$default2.isFavorite()) {
                    arrayList2.add(copy$default2);
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, ServersState.copy$default(serversState, null, CollectionsKt.toList(arrayList), CollectionsKt.toList(arrayList3), null, CollectionsKt.toList(arrayList2), null, false, getDonateMultiple(arrayList2), 105, null)));
    }

    private final int getDonateMultiple(List<ServerModel> list) {
        int i = 0;
        for (ServerModel serverModel : list) {
            Integer xdonate = serverModel.getXdonate();
            i = Math.max(i, xdonate != null ? xdonate.intValue() : 0);
        }
        return i;
    }

    public final void selectServer(ServerModel serverModel) {
        Intrinsics.checkNotNullParameter(serverModel, "serverModel");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ServersInteractor$selectServer$1(this, serverModel, null), 3, null);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object selectServerInternal(com.miami.game.core.server.model.ServerModel r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.miami.game.core.server.ServersInteractor$selectServerInternal$1
            if (r0 == 0) goto L14
            r0 = r15
            com.miami.game.core.server.ServersInteractor$selectServerInternal$1 r0 = (com.miami.game.core.server.ServersInteractor$selectServerInternal$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r15 = r0.label
            int r15 = r15 - r2
            r0.label = r15
            goto L19
        L14:
            com.miami.game.core.server.ServersInteractor$selectServerInternal$1 r0 = new com.miami.game.core.server.ServersInteractor$selectServerInternal$1
            r0.<init>(r13, r15)
        L19:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r14 = r0.L$0
            com.miami.game.core.server.model.ServerModel r14 = (com.miami.game.core.server.model.ServerModel) r14
            kotlin.ResultKt.throwOnFailure(r15)
            goto L48
        L2e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L36:
            kotlin.ResultKt.throwOnFailure(r15)
            com.miami.game.core.local.repository.common.LocalRepository r15 = r13.localRepository
            r0.L$0 = r14
            r0.label = r3
            java.lang.String r2 = "CURRENT_SERVER"
            java.lang.Object r15 = r15.save2(r2, r14, r0)
            if (r15 != r1) goto L48
            return r1
        L48:
            r3 = r14
            kotlinx.coroutines.flow.MutableStateFlow<com.miami.game.core.server.model.ServersState> r13 = r13.stateStore
        L4b:
            java.lang.Object r14 = r13.getValue()
            r2 = r14
            com.miami.game.core.server.model.ServersState r2 = (com.miami.game.core.server.model.ServersState) r2
            r11 = 254(0xfe, float:3.56E-43)
            r12 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            com.miami.game.core.server.model.ServersState r15 = com.miami.game.core.server.model.ServersState.copy$default(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            boolean r14 = r13.compareAndSet(r14, r15)
            if (r14 == 0) goto L4b
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.server.ServersInteractor.selectServerInternal(com.miami.game.core.server.model.ServerModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void favoriteServer(ServerModel serverModel) {
        Intrinsics.checkNotNullParameter(serverModel, "serverModel");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ServersInteractor$favoriteServer$1(serverModel, this, null), 3, null);
    }

    public final void favoriteServerStartGame(ServerModel serverModel) {
        Intrinsics.checkNotNullParameter(serverModel, "serverModel");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ServersInteractor$favoriteServerStartGame$1(serverModel, this, null), 3, null);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getCurrentServer(kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r1 instanceof com.miami.game.core.server.ServersInteractor$getCurrentServer$1
            if (r2 == 0) goto L18
            r2 = r1
            com.miami.game.core.server.ServersInteractor$getCurrentServer$1 r2 = (com.miami.game.core.server.ServersInteractor$getCurrentServer$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r4
            if (r3 == 0) goto L18
            int r1 = r2.label
            int r1 = r1 - r4
            r2.label = r1
            goto L1d
        L18:
            com.miami.game.core.server.ServersInteractor$getCurrentServer$1 r2 = new com.miami.game.core.server.ServersInteractor$getCurrentServer$1
            r2.<init>(r0, r1)
        L1d:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L4e
            if (r4 == r6) goto L42
            if (r4 != r5) goto L3a
            java.lang.Object r0 = r2.L$1
            com.miami.game.core.server.model.ServerModel r0 = (com.miami.game.core.server.model.ServerModel) r0
            java.lang.Object r0 = r2.L$0
            com.miami.game.core.server.model.ServerModel r0 = (com.miami.game.core.server.model.ServerModel) r0
            kotlin.ResultKt.throwOnFailure(r1)
            goto Lc4
        L3a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L42:
            java.lang.Object r4 = r2.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r4 = r2.L$0
            com.miami.game.core.local.repository.common.IKeyValueRepository r4 = (com.miami.game.core.local.repository.common.IKeyValueRepository) r4
            kotlin.ResultKt.throwOnFailure(r1)
            goto L7a
        L4e:
            kotlin.ResultKt.throwOnFailure(r1)
            com.miami.game.core.local.repository.common.LocalRepository r1 = r0.localRepository
            com.miami.game.core.local.repository.common.IKeyValueRepository r1 = (com.miami.game.core.local.repository.common.IKeyValueRepository) r1
            kotlinx.coroutines.CoroutineDispatcher r4 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
            com.miami.game.core.server.ServersInteractor$getCurrentServer$$inlined$getSuspend$1 r7 = new com.miami.game.core.server.ServersInteractor$getCurrentServer$$inlined$getSuspend$1
            r8 = 0
            java.lang.String r9 = "CURRENT_SERVER"
            r7.<init>(r1, r9, r8)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r2.L$0 = r1
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r2.L$1 = r1
            r2.label = r6
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r4, r7, r2)
            if (r1 != r3) goto L7a
            goto La7
        L7a:
            r7 = r1
            com.miami.game.core.server.model.ServerModel r7 = (com.miami.game.core.server.model.ServerModel) r7
            kotlinx.coroutines.flow.MutableStateFlow<com.miami.game.core.server.model.ServersState> r1 = r0.stateStore
            if (r7 != 0) goto La8
            java.lang.Object r1 = r1.getValue()
            com.miami.game.core.server.model.ServersState r1 = (com.miami.game.core.server.model.ServersState) r1
            java.util.List r1 = r1.getServerListMobile()
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            com.miami.game.core.server.model.ServerModel r1 = (com.miami.game.core.server.model.ServerModel) r1
            if (r1 == 0) goto Lc4
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r2.L$0 = r4
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r2.L$1 = r4
            r2.label = r5
            java.lang.Object r0 = r0.selectServerInternal(r1, r2)
            if (r0 != r3) goto Lc4
        La7:
            return r3
        La8:
            java.lang.Object r0 = r1.getValue()
            r6 = r0
            com.miami.game.core.server.model.ServersState r6 = (com.miami.game.core.server.model.ServersState) r6
            r15 = 254(0xfe, float:3.56E-43)
            r16 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            com.miami.game.core.server.model.ServersState r2 = com.miami.game.core.server.model.ServersState.copy$default(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            boolean r0 = r1.compareAndSet(r0, r2)
            if (r0 == 0) goto La8
        Lc4:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.server.ServersInteractor.getCurrentServer(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void filterMobileList() {
        ServersState value;
        MutableStateFlow<ServersState> mutableStateFlow = this.stateStore;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, ServersState.copy$default(value, null, null, null, null, null, ServerStateCategory.Mobile, false, 0, 223, null)));
    }

    public final void filterDesktopList() {
        ServersState value;
        MutableStateFlow<ServersState> mutableStateFlow = this.stateStore;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, ServersState.copy$default(value, null, null, null, null, null, ServerStateCategory.Desktop, false, 0, 223, null)));
    }

    public final void filterFavoriteList() {
        ServersState value;
        MutableStateFlow<ServersState> mutableStateFlow = this.stateStore;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, ServersState.copy$default(value, null, null, null, null, null, ServerStateCategory.Favorite, false, 0, 223, null)));
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getServersMobileList(kotlin.coroutines.Continuation<? super kotlin.Unit> r29) {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.server.ServersInteractor.getServersMobileList(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getServersDesktopList(kotlin.coroutines.Continuation<? super kotlin.Unit> r30) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.server.ServersInteractor.getServersDesktopList(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getServersVcList(kotlin.coroutines.Continuation<? super kotlin.Unit> r30) {
        /*
            Method dump skipped, instructions count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.server.ServersInteractor.getServersVcList(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/miami/game/core/server/ServersInteractor$Companion;", "", "<init>", "()V", "CURRENT_SERVER_KEY", "", "MOBILE_LIST_KEY", "DESKTOP_LIST_KEY", "VC_LIST_KEY", "server"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

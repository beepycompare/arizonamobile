package com.miami.game.core.local.repository.common;

import android.content.Context;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesFactory;
import androidx.exifinterface.media.ExifInterface;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\u0013\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u00152\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u0001H\u0015H\u0096@¢\u0006\u0002\u0010\u0018J*\u0010\u0019\u001a\u0004\u0018\u0001H\u0015\"\b\b\u0000\u0010\u0015*\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\u001fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f*\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/miami/game/core/local/repository/common/LocalRepository;", "Lcom/miami/game/core/local/repository/common/IKeyValueRepository;", "", "context", "Landroid/content/Context;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Landroid/content/Context;Lcom/google/gson/Gson;)V", "getContext", "()Landroid/content/Context;", "appDataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "getAppDataStore", "(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", "appDataStore$delegate", "Lkotlin/properties/ReadOnlyProperty;", "dataStorePreferences", "save", "", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "key", "value", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "", "t", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/reflect/Type;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remove", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "has", "", "local-repository"}, k = 1, mv = {2, 4, 0}, xi = 48)
public class LocalRepository implements IKeyValueRepository<String> {
    static final KProperty<Object>[] $$delegatedProperties = {new PropertyReference2Impl(LocalRepository.class, "appDataStore", "getAppDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0)};
    private final ReadOnlyProperty appDataStore$delegate;
    private final Context context;
    private final DataStore<Preferences> dataStorePreferences;
    private final Gson gson;

    @Override
    public <V> Object get(String str, Type type, Continuation<? super V> continuation) {
        return get$suspendImpl(this, str, type, continuation);
    }

    public Object has2(String str, Continuation<? super Boolean> continuation) {
        return has$suspendImpl(this, str, continuation);
    }

    public Object remove2(String str, Continuation<? super Unit> continuation) {
        return remove$suspendImpl(this, str, continuation);
    }

    public <V> Object save2(String str, V v, Continuation<? super Unit> continuation) {
        return save$suspendImpl(this, str, v, continuation);
    }

    public LocalRepository(Context context, Gson gson) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.context = context;
        this.gson = gson;
        this.appDataStore$delegate = PreferenceDataStoreDelegateKt.preferencesDataStore$default("prefs", new ReplaceFileCorruptionHandler(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return LocalRepository.appDataStore_delegate$lambda$0((CorruptionException) obj);
            }
        }), null, null, 12, null);
        this.dataStorePreferences = getAppDataStore(context);
    }

    @Override
    public Object has(String str, Continuation continuation) {
        return has2(str, (Continuation<? super Boolean>) continuation);
    }

    @Override
    public Object remove(String str, Continuation continuation) {
        return remove2(str, (Continuation<? super Unit>) continuation);
    }

    @Override
    public Object save(String str, Object obj, Continuation continuation) {
        return save2(str, (String) obj, (Continuation<? super Unit>) continuation);
    }

    public final Context getContext() {
        return this.context;
    }

    public final DataStore<Preferences> getAppDataStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return (DataStore) this.appDataStore$delegate.getValue(context, $$delegatedProperties[0]);
    }

    static final Preferences appDataStore_delegate$lambda$0(CorruptionException it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return PreferencesFactory.createEmpty();
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static <V> java.lang.Object save$suspendImpl(com.miami.game.core.local.repository.common.LocalRepository r5, java.lang.String r6, V r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            boolean r0 = r8 instanceof com.miami.game.core.local.repository.common.LocalRepository$save$1
            if (r0 == 0) goto L14
            r0 = r8
            com.miami.game.core.local.repository.common.LocalRepository$save$1 r0 = (com.miami.game.core.local.repository.common.LocalRepository$save$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            com.miami.game.core.local.repository.common.LocalRepository$save$1 r0 = new com.miami.game.core.local.repository.common.LocalRepository$save$1
            r0.<init>(r5, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r5 = r0.L$2
            java.lang.Object r5 = r0.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.L$0
            com.miami.game.core.local.repository.common.LocalRepository r5 = (com.miami.game.core.local.repository.common.LocalRepository) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L68
        L34:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            com.miami.game.core.local.repository.common.LocalRepository$save$2 r2 = new com.miami.game.core.local.repository.common.LocalRepository$save$2
            r4 = 0
            r2.<init>(r5, r7, r6, r4)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r5 != r1) goto L68
            return r1
        L68:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.local.repository.common.LocalRepository.save$suspendImpl(com.miami.game.core.local.repository.common.LocalRepository, java.lang.String, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static <V> Object get$suspendImpl(LocalRepository localRepository, String str, Type type, Continuation<? super V> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new LocalRepository$get$2(localRepository, str, type, null), continuation);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static java.lang.Object remove$suspendImpl(com.miami.game.core.local.repository.common.LocalRepository r5, java.lang.String r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof com.miami.game.core.local.repository.common.LocalRepository$remove$1
            if (r0 == 0) goto L14
            r0 = r7
            com.miami.game.core.local.repository.common.LocalRepository$remove$1 r0 = (com.miami.game.core.local.repository.common.LocalRepository$remove$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.miami.game.core.local.repository.common.LocalRepository$remove$1 r0 = new com.miami.game.core.local.repository.common.LocalRepository$remove$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r5 = r0.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.L$0
            com.miami.game.core.local.repository.common.LocalRepository r5 = (com.miami.game.core.local.repository.common.LocalRepository) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L60
        L32:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3a:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.CoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7
            com.miami.game.core.local.repository.common.LocalRepository$remove$2 r2 = new com.miami.game.core.local.repository.common.LocalRepository$remove$2
            r4 = 0
            r2.<init>(r5, r6, r4)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r5 != r1) goto L60
            return r1
        L60:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.local.repository.common.LocalRepository.remove$suspendImpl(com.miami.game.core.local.repository.common.LocalRepository, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static Object has$suspendImpl(LocalRepository localRepository, String str, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new LocalRepository$has$2(localRepository, str, null), continuation);
    }
}

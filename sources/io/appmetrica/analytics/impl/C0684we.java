package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.coreutils.internal.executors.BlockingExecutor;
import io.appmetrica.analytics.coreutils.internal.executors.SynchronizedBlockingExecutor;
import io.appmetrica.analytics.coreutils.internal.network.UserAgent;
import io.appmetrica.analytics.networktasks.internal.AESRSARequestBodyEncrypter;
import io.appmetrica.analytics.networktasks.internal.AllHostsExponentialBackoffPolicy;
import io.appmetrica.analytics.networktasks.internal.DefaultResponseValidityChecker;
import io.appmetrica.analytics.networktasks.internal.ExponentialBackoffDataHolder;
import io.appmetrica.analytics.networktasks.internal.FinalConfigProvider;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
public final class C0684we {
    public static final C0684we f1270a = new C0684we();
    public static final LinkedHashMap b = new LinkedHashMap();
    public static final String c = UserAgent.getFor(BuildConfig.LIBRARY_PACKAGE_NAME, "8.2.0", "50163623");

    public static final NetworkTask a(C0442n5 c0442n5) {
        ExponentialBackoffDataHolder exponentialBackoffDataHolder;
        AESRSARequestBodyEncrypter aESRSARequestBodyEncrypter = new AESRSARequestBodyEncrypter();
        C0609th c0609th = new C0609th(aESRSARequestBodyEncrypter);
        C0113ac c0113ac = new C0113ac(c0442n5);
        BlockingExecutor blockingExecutor = new BlockingExecutor();
        F5 f5 = new F5(c0442n5.f1113a);
        C0684we c0684we = f1270a;
        EnumC0632ue enumC0632ue = EnumC0632ue.f1236a;
        synchronized (c0684we) {
            LinkedHashMap linkedHashMap = b;
            Object obj = linkedHashMap.get(enumC0632ue);
            if (obj == null) {
                obj = new ExponentialBackoffDataHolder(new Za(Na.I.y(), enumC0632ue), "REPORT");
                linkedHashMap.put(enumC0632ue, obj);
            }
            exponentialBackoffDataHolder = (ExponentialBackoffDataHolder) obj;
        }
        return new NetworkTask(blockingExecutor, f5, new AllHostsExponentialBackoffPolicy(exponentialBackoffDataHolder), new Nh(c0442n5, c0609th, c0113ac, new FullUrlFormer(c0609th, c0113ac), new RequestDataHolder(), new ResponseDataHolder(new DefaultResponseValidityChecker()), aESRSARequestBodyEncrypter), CollectionsKt.listOf(new No()), c);
    }

    public static final NetworkTask a(C0176cn c0176cn, Dm dm) {
        ExponentialBackoffDataHolder exponentialBackoffDataHolder;
        C0770zm c0770zm = new C0770zm(new Ie(), Na.I.p());
        FinalConfigProvider finalConfigProvider = new FinalConfigProvider(dm);
        SynchronizedBlockingExecutor synchronizedBlockingExecutor = new SynchronizedBlockingExecutor();
        F5 f5 = new F5(c0176cn.f937a.f954a);
        C0684we c0684we = f1270a;
        EnumC0632ue enumC0632ue = EnumC0632ue.b;
        synchronized (c0684we) {
            LinkedHashMap linkedHashMap = b;
            Object obj = linkedHashMap.get(enumC0632ue);
            if (obj == null) {
                obj = new ExponentialBackoffDataHolder(new Za(Na.I.y(), enumC0632ue), "STARTUP");
                linkedHashMap.put(enumC0632ue, obj);
            }
            exponentialBackoffDataHolder = (ExponentialBackoffDataHolder) obj;
        }
        return new NetworkTask(synchronizedBlockingExecutor, f5, new AllHostsExponentialBackoffPolicy(exponentialBackoffDataHolder), new C0124an(c0176cn, new C0614tm(), new FullUrlFormer(c0770zm, finalConfigProvider), new RequestDataHolder(), new ResponseDataHolder(new DefaultResponseValidityChecker()), finalConfigProvider), CollectionsKt.emptyList(), c);
    }
}

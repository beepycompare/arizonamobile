package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
import io.appmetrica.analytics.coreutils.internal.io.GZIPCompressor;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.networktasks.internal.DefaultNetworkResponseHandler;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.RequestBodyEncrypter;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import io.appmetrica.analytics.networktasks.internal.SendingDataTaskHelper;
import io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.SSLSocketFactory;
import kotlin.collections.ArraysKt;
import kotlin.ranges.IntRange;
import org.json.JSONObject;
public final class Nh implements UnderlyingNetworkTask {
    public final C0442n5 f691a;
    public C7 c;
    public final Oh d;
    public Vf e;
    public final C0583sh f;
    public final PublicLogger g;
    public final C0609th h;
    public final FullUrlFormer i;
    public final C0113ac j;
    public final RequestDataHolder k;
    public final ResponseDataHolder l;
    public final SendingDataTaskHelper m;
    public int n;
    public final LinkedHashMap b = new LinkedHashMap();
    public boolean o = false;

    public Nh(C0442n5 c0442n5, C0609th c0609th, C0113ac c0113ac, FullUrlFormer<Eh> fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, RequestBodyEncrypter requestBodyEncrypter) {
        this.m = new SendingDataTaskHelper(requestBodyEncrypter, new GZIPCompressor(), requestDataHolder, responseDataHolder, new DefaultNetworkResponseHandler());
        this.h = c0609th;
        this.f691a = c0442n5;
        Oh oh = new Oh(c0442n5);
        this.d = oh;
        PublicLogger p = c0442n5.p();
        this.g = p;
        this.j = c0113ac;
        this.k = requestDataHolder;
        this.l = responseDataHolder;
        this.i = fullUrlFormer;
        this.f = new C0583sh(oh, new C0492p3(1024000, "event value in ReportTask", p), AbstractC0749z1.a(), Na.k().C());
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        Oh oh = this.d;
        Vf vf = this.e;
        A9[] a9Arr = vf.f814a.f514a;
        List list = vf.b;
        int i4 = this.n;
        ap apVar = oh.c;
        synchronized (apVar) {
            JSONObject a2 = apVar.f898a.a();
            if (a2.optInt("report_request_id", -1) != i4) {
                apVar.f898a.a(a2.put("report_request_id", i4));
            }
            bp bpVar = apVar.f898a;
            bp.a(bpVar.f918a);
            bp.a(bpVar.b);
        }
        ArrayList arrayList = new ArrayList(a9Arr.length);
        int length = a9Arr.length;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            Long l = null;
            if (i6 >= length) {
                break;
            }
            A9 a9 = a9Arr[i6];
            int i8 = i7 + 1;
            long longValue = ((Number) list.get(i7)).longValue();
            Al al = (Al) AbstractC0531qg.b.get(a9.b.c);
            if (al == null) {
                al = Al.FOREGROUND;
            }
            C0731y9[] c0731y9Arr = a9.c;
            if (c0731y9Arr.length == 0) {
                i2 = i5;
                i3 = i6;
            } else {
                i2 = i5;
                i3 = i6;
                Long valueOf = Long.valueOf(c0731y9Arr[i5].f1295a);
                ?? it = new IntRange(1, ArraysKt.getLastIndex(c0731y9Arr)).iterator();
                l = valueOf;
                while (it.hasNext()) {
                    List list2 = list;
                    A9[] a9Arr2 = a9Arr;
                    Long valueOf2 = Long.valueOf(c0731y9Arr[it.nextInt()].f1295a);
                    if (l.compareTo(valueOf2) < 0) {
                        l = valueOf2;
                    }
                    a9Arr = a9Arr2;
                    list = list2;
                }
            }
            List list3 = list;
            A9[] a9Arr3 = a9Arr;
            long longValue2 = l != null ? l.longValue() : 0L;
            C0731y9[] c0731y9Arr2 = a9.c;
            if (c0731y9Arr2 != null) {
                int length2 = c0731y9Arr2.length;
                for (int i9 = i2; i9 < length2; i9++) {
                    C0731y9 c0731y9 = c0731y9Arr2[i9];
                }
            }
            arrayList.add(new C0380kl(longValue, al.f467a, longValue2, z));
            i6 = i3 + 1;
            a9Arr = a9Arr3;
            i7 = i8;
            i5 = i2;
            list = list3;
        }
        int i10 = i5;
        C0160c7 c0160c7 = oh.f708a;
        long a3 = oh.b.a();
        c0160c7.getClass();
        ArrayList arrayList2 = new ArrayList();
        String format = String.format(Locale.US, "%1$s = ? AND %2$s = ? AND %3$s <= ?", "session_id", "session_type", "number_in_session");
        c0160c7.b.lock();
        try {
            SQLiteDatabase writableDatabase = c0160c7.c.getWritableDatabase();
            if (writableDatabase != null) {
                if (M5.f662a.booleanValue()) {
                    c0160c7.c();
                }
                writableDatabase.beginTransaction();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(c0160c7.a(writableDatabase, format, (C0380kl) it2.next()));
                }
                String str = K5.c;
                String[] strArr = new String[1];
                strArr[i10] = String.valueOf(a3);
                writableDatabase.delete("sessions", str, strArr);
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            }
        } catch (Throwable unused) {
        }
        c0160c7.b.unlock();
        Iterator it3 = arrayList2.iterator();
        int i11 = i10;
        while (it3.hasNext()) {
            X6 x6 = (X6) it3.next();
            if (x6.f841a != null) {
                ArrayList arrayList3 = new ArrayList();
                for (ContentValues contentValues : x6.f841a) {
                    arrayList3.add(Integer.valueOf(contentValues.getAsInteger(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY).intValue()));
                }
                Iterator it4 = c0160c7.g.iterator();
                while (it4.hasNext()) {
                    ((InterfaceC0420m9) it4.next()).b(arrayList3);
                }
                List list4 = x6.f841a;
                int i12 = i10;
                while (i12 < list4.size()) {
                    ContentValues contentValues2 = (ContentValues) list4.get(i12);
                    Integer asInteger = contentValues2.getAsInteger(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                    if (Q9.d.contains(Db.a(asInteger != null ? asInteger.intValue() : -1))) {
                        C0651v7 model = new C0677w7(null, 1, null).toModel(contentValues2);
                        PublicLogger publicLogger = c0160c7.e.m;
                        Db db = model.d;
                        C0625u7 c0625u7 = model.g;
                        String a4 = AbstractC0556rg.a("Event removed from db", db, c0625u7.b, c0625u7.c);
                        i = i10;
                        publicLogger.info(a4, new Object[i]);
                    } else {
                        i = i10;
                    }
                    i12++;
                    i10 = i;
                }
            }
            i11 += x6.b;
            i10 = i10;
        }
        c0160c7.f.addAndGet(-i11);
    }

    @Override
    public final String description() {
        return "ReportTask_" + ApiKeyUtils.createPartialApiKey(this.f691a.b.b);
    }

    @Override
    public final FullUrlFormer<?> getFullUrlFormer() {
        return this.i;
    }

    @Override
    public final RequestDataHolder getRequestDataHolder() {
        return this.k;
    }

    @Override
    public final ResponseDataHolder getResponseDataHolder() {
        return this.l;
    }

    @Override
    public final RetryPolicyConfig getRetryPolicyConfig() {
        return ((Eh) this.f691a.k.a()).getRetryPolicyConfig();
    }

    @Override
    public final SSLSocketFactory getSslSocketFactory() {
        ((C0175cm) Na.I.z()).getClass();
        return null;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onCreateTask() {
        /*
            Method dump skipped, instructions count: 1236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Nh.onCreateTask():boolean");
    }

    @Override
    public final void onPerformRequest() {
        this.m.onPerformRequest();
    }

    @Override
    public final void onPostRequestComplete(boolean z) {
        C0731y9[] c0731y9Arr;
        String a2;
        if (z) {
            a(false);
        } else if (this.l.getResponseCode() == 400) {
            a(true);
        }
        if (z) {
            for (A9 a9 : this.e.f814a.f514a) {
                for (C0731y9 c0731y9 : a9.c) {
                    if (c0731y9 != null && (a2 = AbstractC0556rg.a(c0731y9)) != null) {
                        this.g.info(a2, new Object[0]);
                    }
                }
            }
        }
    }

    @Override
    public final boolean onRequestComplete() {
        return this.m.isResponseValid();
    }

    @Override
    public final void onRequestError(Throwable th) {
    }

    @Override
    public final void onShouldNotExecute() {
        this.o = true;
    }

    @Override
    public final void onSuccessfulTaskFinished() {
        this.o = true;
    }

    @Override
    public final void onTaskAdded() {
        ((A5) this.f691a.p).d.set(false);
    }

    @Override
    public final void onTaskFinished() {
    }

    @Override
    public final void onTaskRemoved() {
        ((A5) this.f691a.p).d.set(true);
        if (this.o) {
            ((A5) this.f691a.p).f();
        }
    }

    @Override
    public final void onUnsuccessfulTaskFinished() {
    }
}

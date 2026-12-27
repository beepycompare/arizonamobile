package io.appmetrica.analytics.networktasks.internal;

import io.appmetrica.analytics.coreapi.internal.io.IExecutionPolicy;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import javax.net.ssl.SSLSocketFactory;
public class NetworkTask {
    private int f1405a = 1;
    private final Executor b;
    private final IExecutionPolicy c;
    private final ExponentialBackoffPolicy d;
    private final UnderlyingNetworkTask e;
    private final List f;
    private final String g;

    public enum Method {
        GET,
        POST
    }

    public interface ShouldTryNextHostCondition {
        boolean shouldTryNextHost(int i);
    }

    public NetworkTask(Executor executor, IExecutionPolicy iExecutionPolicy, ExponentialBackoffPolicy exponentialBackoffPolicy, UnderlyingNetworkTask underlyingNetworkTask, List<ShouldTryNextHostCondition> list, String str) {
        this.b = executor;
        this.c = iExecutionPolicy;
        this.d = exponentialBackoffPolicy;
        this.e = underlyingNetworkTask;
        this.f = list;
        this.g = str;
    }

    private synchronized boolean a(int i) {
        if (a(i)) {
            this.f1405a = i;
            return true;
        }
        return false;
    }

    public String description() {
        return this.e.description();
    }

    public IExecutionPolicy getConnectionExecutionPolicy() {
        return this.c;
    }

    public Executor getExecutor() {
        return this.b;
    }

    public ExponentialBackoffPolicy getExponentialBackoffPolicy() {
        return this.d;
    }

    public RequestDataHolder getRequestDataHolder() {
        return this.e.getRequestDataHolder();
    }

    public ResponseDataHolder getResponseDataHolder() {
        return this.e.getResponseDataHolder();
    }

    public RetryPolicyConfig getRetryPolicyConfig() {
        return this.e.getRetryPolicyConfig();
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.e.getSslSocketFactory();
    }

    public UnderlyingNetworkTask getUnderlyingTask() {
        return this.e;
    }

    public String getUrl() {
        return this.e.getFullUrlFormer().getUrl();
    }

    public String getUserAgent() {
        return this.g;
    }

    public boolean isRemoved() {
        return this.f1405a == 9;
    }

    public boolean onCreateNetworkTask() {
        if (a(3)) {
            return this.e.onCreateTask();
        }
        return false;
    }

    public boolean onPerformRequest() {
        boolean a2 = a(4);
        if (a2) {
            this.e.getFullUrlFormer().incrementAttemptNumber();
            this.e.getFullUrlFormer().buildAndSetFullHostUrl();
            this.e.onPerformRequest();
        }
        return a2;
    }

    public boolean onRequestComplete() {
        boolean z;
        boolean z2;
        synchronized (this) {
            if (a(5, 6)) {
                z = this.e.onRequestComplete();
                if (z) {
                    this.f1405a = 5;
                } else {
                    this.f1405a = 6;
                }
                z2 = true;
            } else {
                z = false;
                z2 = false;
            }
        }
        if (z2) {
            this.e.onPostRequestComplete(z);
        }
        return z;
    }

    public void onRequestError(Throwable th) {
        if (a(6)) {
            this.e.onRequestError(th);
        }
    }

    public void onShouldNotExecute() {
        if (a(7)) {
            this.e.onShouldNotExecute();
        }
    }

    public boolean onTaskAdded() {
        boolean a2 = a(2);
        if (a2) {
            this.e.onTaskAdded();
        }
        return a2;
    }

    public void onTaskFinished() {
        int i;
        boolean a2;
        synchronized (this) {
            i = this.f1405a;
            a2 = a(8);
        }
        if (a2) {
            this.e.onTaskFinished();
            if (i == 5) {
                this.e.onSuccessfulTaskFinished();
            } else if (i == 6 || i == 7) {
                this.e.onUnsuccessfulTaskFinished();
            }
        }
    }

    public void onTaskRemoved() {
        if (a(9)) {
            this.e.onTaskRemoved();
        }
    }

    public synchronized boolean shouldTryNextHost() {
        boolean z;
        boolean z2;
        boolean hasMoreHosts = this.e.getFullUrlFormer().hasMoreHosts();
        int responseCode = this.e.getResponseDataHolder().getResponseCode();
        Iterator it = this.f.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                z2 = true;
                break;
            } else if (!((ShouldTryNextHostCondition) it.next()).shouldTryNextHost(responseCode)) {
                z2 = false;
                break;
            }
        }
        int i = this.f1405a;
        if (i != 9 && i != 8 && hasMoreHosts && z2) {
            z = true;
        }
        return z;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized boolean a(int... r14) {
        /*
            r13 = this;
            monitor-enter(r13)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L8c
            int r1 = r13.f1405a     // Catch: java.lang.Throwable -> L8c
            int r2 = r14.length     // Catch: java.lang.Throwable -> L8c
            r3 = 0
            r4 = r3
        L8:
            if (r4 >= r2) goto L81
            r5 = r14[r4]     // Catch: java.lang.Throwable -> L8c
            int r5 = io.appmetrica.analytics.networktasks.impl.e.a(r5)     // Catch: java.lang.Throwable -> L8c
            r6 = 6
            r7 = 5
            r8 = 4
            r9 = 2
            r10 = 3
            r11 = 9
            r12 = 1
            switch(r5) {
                case 0: goto L73;
                case 1: goto L6a;
                case 2: goto L60;
                case 3: goto L51;
                case 4: goto L47;
                case 5: goto L47;
                case 6: goto L42;
                case 7: goto L2c;
                case 8: goto L1f;
                default: goto L1b;
            }     // Catch: java.lang.Throwable -> L8c
        L1b:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L8c
            goto L74
        L1f:
            if (r1 != r12) goto L23
            goto L73
        L23:
            if (r1 == r11) goto L26
            goto L27
        L26:
            r12 = r3
        L27:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r12)     // Catch: java.lang.Throwable -> L8c
            goto L74
        L2c:
            if (r1 == r7) goto L3f
            if (r1 == r6) goto L3f
            r5 = 7
            if (r1 == r5) goto L3f
            if (r1 == r9) goto L3f
            if (r1 == r10) goto L3f
            if (r1 != r8) goto L3a
            goto L3f
        L3a:
            if (r1 != r11) goto L73
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L8c
            goto L74
        L3f:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L8c
            goto L74
        L42:
            if (r1 != r10) goto L60
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L8c
            goto L74
        L47:
            if (r1 != r8) goto L4c
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L8c
            goto L74
        L4c:
            if (r1 != r11) goto L73
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L8c
            goto L74
        L51:
            if (r1 == r10) goto L5d
            if (r1 == r7) goto L5d
            if (r1 != r6) goto L58
            goto L5d
        L58:
            if (r1 != r11) goto L73
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L8c
            goto L74
        L5d:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L8c
            goto L74
        L60:
            if (r1 != r9) goto L65
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L8c
            goto L74
        L65:
            if (r1 != r11) goto L73
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L8c
            goto L74
        L6a:
            if (r1 != r12) goto L6d
            goto L6e
        L6d:
            r12 = r3
        L6e:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r12)     // Catch: java.lang.Throwable -> L8c
            goto L74
        L73:
            r5 = 0
        L74:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L8c
            boolean r6 = r6.equals(r5)     // Catch: java.lang.Throwable -> L8c
            if (r6 != 0) goto L7e
            r0 = r5
            goto L81
        L7e:
            int r4 = r4 + 1
            goto L8
        L81:
            java.lang.Boolean r14 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L8c
            r14.equals(r0)     // Catch: java.lang.Throwable -> L8c
            boolean r14 = r14.equals(r0)     // Catch: java.lang.Throwable -> L8c
            monitor-exit(r13)
            return r14
        L8c:
            r14 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L8c
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.networktasks.internal.NetworkTask.a(int[]):boolean");
    }
}

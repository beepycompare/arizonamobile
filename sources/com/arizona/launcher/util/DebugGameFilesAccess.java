package com.arizona.launcher.util;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizona.launcher.UpdateActivity;
import java.io.File;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J'\u0010\u001b\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\u001fJ\u0017\u0010 \u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001c\u001a\u00020\u001aH\u0002¢\u0006\u0002\u0010!J\u0018\u0010\"\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0002¨\u0006$"}, d2 = {"Lcom/arizona/launcher/util/DebugGameFilesAccess;", "", "<init>", "()V", "TAG", "", "FILE_MODE", "", "DIRECTORY_MODE", "REFRESH_SECONDS", "", "executor", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "scheduled", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isEnabled", "", "install", "", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "openGameFiles", "openGameTree", "openTree", "root", "Ljava/io/File;", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, coil3.util.UtilsKt.SCHEME_FILE, "currentMode", "targetMode", "(Ljava/io/File;II)Ljava/lang/Boolean;", "lstatMode", "(Ljava/io/File;)Ljava/lang/Integer;", "chmod", UpdateActivity.UPDATE_MODE, "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DebugGameFilesAccess {
    public static final int $stable = 0;
    private static final int DIRECTORY_MODE = 511;
    private static final int FILE_MODE = 438;
    private static final long REFRESH_SECONDS = 30;
    private static final String TAG = "DebugGameFilesAccess";
    public static final DebugGameFilesAccess INSTANCE = new DebugGameFilesAccess();
    private static final ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() {
        @Override
        public final Thread newThread(Runnable runnable) {
            return DebugGameFilesAccess.executor$lambda$0(runnable);
        }
    });
    private static final AtomicBoolean scheduled = new AtomicBoolean(false);

    private DebugGameFilesAccess() {
    }

    static final Thread executor$lambda$0(Runnable runnable) {
        Thread thread = new Thread(runnable, TAG);
        thread.setPriority(1);
        thread.setDaemon(true);
        return thread;
    }

    public final boolean isEnabled() {
        return FlavorUtilKt.isDebug() || FlavorUtilKt.isStaging();
    }

    public final void install(final Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        executor.scheduleWithFixedDelay(new Runnable() {
            @Override
            public final void run() {
                DebugGameFilesAccess.INSTANCE.openGameTree(application);
            }
        }, 0L, 30L, TimeUnit.SECONDS);
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() {
            private int startedActivities;

            @Override
            public void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override
            public void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override
            public void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override
            public void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override
            public void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.startedActivities++;
            }

            @Override
            public void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                int i = this.startedActivities - 1;
                this.startedActivities = i;
                if (i == 0) {
                    DebugGameFilesAccess.INSTANCE.openGameFiles(application);
                }
            }
        });
    }

    public final void openGameFiles(final Application application) {
        if (scheduled.compareAndSet(false, true)) {
            executor.execute(new Runnable() {
                @Override
                public final void run() {
                    DebugGameFilesAccess.openGameFiles$lambda$0(application);
                }
            });
        }
    }

    static final void openGameFiles$lambda$0(Application application) {
        scheduled.set(false);
        INSTANCE.openGameTree(application);
    }

    public final void openGameTree(Application application) {
        try {
            File externalFilesDir = application.getExternalFilesDir(null);
            if (externalFilesDir != null) {
                openTree(externalFilesDir);
            }
        } catch (Exception e) {
            Log.w(TAG, "Unable to open game files", e);
        }
    }

    private final void openTree(File file) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.addLast(file);
        int i = 0;
        int i2 = 0;
        while (!arrayDeque.isEmpty()) {
            File file2 = (File) arrayDeque.removeLast();
            Integer lstatMode = lstatMode(file2);
            if (lstatMode != null) {
                int intValue = lstatMode.intValue();
                if (OsConstants.S_ISDIR(intValue)) {
                    Boolean open = open(file2, intValue, 511);
                    if (Intrinsics.areEqual((Object) open, (Object) true)) {
                        i++;
                    } else if (Intrinsics.areEqual((Object) open, (Object) false)) {
                        i2++;
                    } else if (open != null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    File[] listFiles = file2.listFiles();
                    if (listFiles != null) {
                        for (File file3 : listFiles) {
                            DebugGameFilesAccess debugGameFilesAccess = INSTANCE;
                            Intrinsics.checkNotNull(file3);
                            Integer lstatMode2 = debugGameFilesAccess.lstatMode(file3);
                            if (lstatMode2 != null) {
                                int intValue2 = lstatMode2.intValue();
                                if (OsConstants.S_ISDIR(intValue2)) {
                                    arrayDeque.addLast(file3);
                                } else if (OsConstants.S_ISREG(intValue2)) {
                                    Boolean open2 = debugGameFilesAccess.open(file3, intValue2, FILE_MODE);
                                    if (Intrinsics.areEqual((Object) open2, (Object) true)) {
                                        i++;
                                    } else if (Intrinsics.areEqual((Object) open2, (Object) false)) {
                                        i2++;
                                    } else if (open2 != null) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        continue;
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        if (i > 0 || i2 > 0) {
            Log.i(TAG, "Opened " + i + " game entries, failed " + i2);
        }
    }

    private final Boolean open(File file, int i, int i2) {
        if ((i & i2) == i2) {
            return null;
        }
        return Boolean.valueOf(chmod(file, i2));
    }

    private final Integer lstatMode(File file) {
        try {
            return Integer.valueOf(Os.lstat(file.getPath()).st_mode);
        } catch (Exception unused) {
            return null;
        }
    }

    private final boolean chmod(File file, int i) {
        try {
            Os.chmod(file.getPath(), i);
            return true;
        } catch (Exception e) {
            String path = file.getPath();
            Log.w(TAG, "Unable to open " + path + ": " + e.getMessage());
            return false;
        }
    }
}

package com.arizona.game;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.miami.game.core.settings.mods.ModsDocuments;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/arizona/game/ModsErrorLog;", "", "<init>", "()V", "worker", "Ljava/util/concurrent/ThreadPoolExecutor;", TtmlNode.START, "", "context", "Landroid/content/Context;", "source", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ModsErrorLog {
    public static final int $stable = 0;
    public static final ModsErrorLog INSTANCE = new ModsErrorLog();
    private static final ThreadPoolExecutor worker = new ThreadPoolExecutor(0, 1, 1, TimeUnit.SECONDS, new ArrayBlockingQueue(128), new ThreadFactory() {
        @Override
        public final Thread newThread(Runnable runnable) {
            return ModsErrorLog.worker$lambda$0(runnable);
        }
    }, new ThreadPoolExecutor.DiscardPolicy());

    private ModsErrorLog() {
    }

    static final Thread worker$lambda$0(Runnable runnable) {
        return new Thread(runnable, "Mods error log");
    }

    public final void start(Context context, final String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            natives.setModErrorHandler(null);
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        natives.setModErrorHandler(new Consumer() {
            @Override
            public final void accept(Object obj) {
                ModsErrorLog.start$lambda$0(applicationContext, str, (String) obj);
            }
        });
    }

    static final void start$lambda$0(final Context context, final String str, final String str2) {
        final String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS Z", Locale.ROOT).format(new Date());
        worker.execute(new Runnable() {
            @Override
            public final void run() {
                ModsErrorLog.start$lambda$0$0(context, str, format, str2);
            }
        });
    }

    public static final void start$lambda$0$0(Context context, String str, String str2, String str3) {
        try {
            Intrinsics.checkNotNull(context);
            Uri parse = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
            new ModsDocuments(context, parse).appendErrorLog(str2 + " " + str3);
        } catch (Exception e) {
            Log.e("Mods", "Cannot write mod_errors.log: " + str3, e);
        }
    }
}

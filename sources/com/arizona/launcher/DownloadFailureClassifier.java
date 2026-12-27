package com.arizona.launcher;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/arizona/launcher/DownloadFailureClassifier;", "", "<init>", "()V", "MAX_CAUSE_DEPTH", "", "classify", "Lcom/arizona/launcher/DownloadFailureDetails;", "cause", "", "causeChain", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DownloadFailureClassifier {
    public static final int $stable = 0;
    public static final DownloadFailureClassifier INSTANCE = new DownloadFailureClassifier();
    private static final int MAX_CAUSE_DEPTH = 8;

    private DownloadFailureClassifier() {
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.arizona.launcher.DownloadFailureDetails classify(java.lang.Throwable r9) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.DownloadFailureClassifier.classify(java.lang.Throwable):com.arizona.launcher.DownloadFailureDetails");
    }

    private final List<Throwable> causeChain(Throwable th) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8 && th != null; i++) {
            ArrayList<Throwable> arrayList2 = arrayList;
            if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                for (Throwable th2 : arrayList2) {
                    if (th2 == th) {
                        return arrayList;
                    }
                }
                continue;
            }
            arrayList.add(th);
            th = th.getCause();
        }
        return arrayList;
    }
}

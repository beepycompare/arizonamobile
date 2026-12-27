package com.arizonagames.feature.minigames.firematch;

import android.os.SystemClock;
import com.arizonagames.feature.minigames.firematch.FireMatchView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/arizonagames/feature/minigames/firematch/FireMatchView$FireMatchBoardView$scorePopupRunnable$1", "Ljava/lang/Runnable;", "run", "", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FireMatchView$FireMatchBoardView$scorePopupRunnable$1 implements Runnable {
    final FireMatchView.FireMatchBoardView this$0;

    FireMatchView$FireMatchBoardView$scorePopupRunnable$1(FireMatchView.FireMatchBoardView fireMatchBoardView) {
        this.this$0 = fireMatchBoardView;
    }

    @Override
    public void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        final long uptimeMillis = SystemClock.uptimeMillis();
        arrayList = this.this$0.scorePopups;
        CollectionsKt.removeAll((List) arrayList, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FireMatchView$FireMatchBoardView$scorePopupRunnable$1.run$lambda$0(uptimeMillis, (FireMatchView.ScorePopup) obj));
            }
        });
        this.this$0.invalidate();
        arrayList2 = this.this$0.scorePopups;
        if (arrayList2.isEmpty()) {
            return;
        }
        this.this$0.postDelayed(this, 16L);
    }

    static final boolean run$lambda$0(long j, FireMatchView.ScorePopup it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return j - it.getStartedAt() >= 800;
    }
}

package com.arizonagames.feature.minigames.fishinggame;

import android.os.SystemClock;
import android.view.Choreographer;
import com.arizonagames.feature.minigames.fishinggame.FishingGameScreen;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"com/arizonagames/feature/minigames/fishinggame/FishingGameScreen$frame$1", "Landroid/view/Choreographer$FrameCallback;", "gen", "", "getGen", "()I", "setGen", "(I)V", "doFrame", "", "frameTimeNanos", "", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingGameScreen$frame$1 implements Choreographer.FrameCallback {
    private int gen;
    final FishingGameScreen this$0;

    FishingGameScreen$frame$1(FishingGameScreen fishingGameScreen) {
        this.this$0 = fishingGameScreen;
    }

    public final int getGen() {
        return this.gen;
    }

    public final void setGen(int i) {
        this.gen = i;
    }

    @Override
    public void doFrame(long j) {
        int i;
        int i2;
        FishingGameScreen.State state;
        Choreographer choreographer;
        FishingGameScreen.State state2;
        int i3 = this.gen;
        i = this.this$0.generation;
        if (i3 != i) {
            return;
        }
        this.this$0.onFrame(SystemClock.uptimeMillis());
        int i4 = this.gen;
        i2 = this.this$0.generation;
        if (i4 == i2) {
            state = this.this$0.state;
            if (state != FishingGameScreen.State.BITE) {
                state2 = this.this$0.state;
                if (state2 != FishingGameScreen.State.PLAYING) {
                    return;
                }
            }
            choreographer = this.this$0.choreographer;
            choreographer.postFrameCallback(this);
        }
    }
}

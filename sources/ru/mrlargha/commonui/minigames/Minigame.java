package ru.mrlargha.commonui.minigames;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0014\u001a\u00020\tH&J\b\u0010\u0015\u001a\u00020\tH&J\b\u0010\u0016\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R&\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lru/mrlargha/commonui/minigames/Minigame;", "", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "onFinished", "Lkotlin/Function1;", "", "", "getOnFinished", "()Lkotlin/jvm/functions/Function1;", "setOnFinished", "(Lkotlin/jvm/functions/Function1;)V", "onCloseRequested", "Lkotlin/Function0;", "getOnCloseRequested", "()Lkotlin/jvm/functions/Function0;", "setOnCloseRequested", "(Lkotlin/jvm/functions/Function0;)V", "restart", "pauseGame", "resumeGame", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface Minigame {
    Function0<Unit> getOnCloseRequested();

    Function1<Boolean, Unit> getOnFinished();

    View getView();

    void pauseGame();

    void restart();

    void resumeGame();

    void setOnCloseRequested(Function0<Unit> function0);

    void setOnFinished(Function1<? super Boolean, Unit> function1);
}

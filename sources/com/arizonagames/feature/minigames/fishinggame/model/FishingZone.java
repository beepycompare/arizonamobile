package com.arizonagames.feature.minigames.fishinggame.model;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.miami.game.core.firebase.notification.NotificationStatsPayloadFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u0011@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingZone;", "", TtmlNode.CENTER, "", "width", "born", "expires", "<init>", "(DDDD)V", "getCenter", "()D", "getBorn", "getExpires", "value", "getWidth", "setWidth$fishing_game", "(D)V", "", NotificationStatsPayloadFactory.API_EVENT_ENTERED, "getEntered", "()Z", "setEntered$fishing_game", "(Z)V", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingZone {
    private final double born;
    private final double center;
    private boolean entered;
    private final double expires;
    private double width;

    public FishingZone(double d, double d2, double d3, double d4) {
        this.center = d;
        this.born = d3;
        this.expires = d4;
        this.width = d2;
    }

    public FishingZone(double d, double d2, double d3, double d4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, d3, (i & 8) != 0 ? Double.POSITIVE_INFINITY : d4);
    }

    public final double getCenter() {
        return this.center;
    }

    public final double getBorn() {
        return this.born;
    }

    public final double getExpires() {
        return this.expires;
    }

    public final double getWidth() {
        return this.width;
    }

    public final void setWidth$fishing_game(double d) {
        this.width = d;
    }

    public final boolean getEntered() {
        return this.entered;
    }

    public final void setEntered$fishing_game(boolean z) {
        this.entered = z;
    }
}

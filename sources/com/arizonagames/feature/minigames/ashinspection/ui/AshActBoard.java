package com.arizonagames.feature.minigames.ashinspection.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizonagames.feature.minigames.ashinspection.databinding.AshInspectionCardBinding;
import com.arizonagames.feature.minigames.ashinspection.databinding.AshInspectionEntryBinding;
import com.arizonagames.feature.minigames.ashinspection.model.AshColumn;
import com.arizonagames.feature.minigames.ashinspection.model.AshFinding;
import com.arizonagames.feature.minigames.ashinspection.ui.AshActBoard;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 N2\u00020\u0001:\u0004KLMNB;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0014\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00180*J\u0010\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020\u0018J\u000e\u0010.\u001a\u00020(2\u0006\u0010/\u001a\u00020!J\u000e\u00100\u001a\u00020(2\u0006\u0010-\u001a\u00020\u0018J\u0006\u00101\u001a\u00020(J*\u00102\u001a\u00020(2\u0006\u00103\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\u0018H\u0003b\u0010\b4\u0012\f\b5\u0012\b\b\fJ\u0004\b\b(6J \u00107\u001a\u00020(2\u0006\u00103\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\u00182\u0006\u00108\u001a\u000209H\u0002J\u0018\u0010:\u001a\u00020(2\u0006\u0010;\u001a\u00020\u001c2\u0006\u00108\u001a\u000209H\u0002J\u0018\u0010<\u001a\u00020(2\u0006\u0010;\u001a\u00020\u001c2\u0006\u00108\u001a\u000209H\u0002J\u0018\u0010=\u001a\u00020(2\u0006\u0010;\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020\u000bH\u0002J\u0018\u0010?\u001a\u00020(2\u0006\u0010>\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u0018H\u0002J\u0018\u0010@\u001a\u00020(2\u0006\u0010;\u001a\u00020\u001c2\u0006\u0010A\u001a\u00020\u0011H\u0002J\u001a\u0010B\u001a\u0004\u0018\u00010C2\u0006\u0010D\u001a\u00020!2\u0006\u0010E\u001a\u00020!H\u0002J\u0018\u0010F\u001a\u00020,2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017j\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006O"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/ui/AshActBoard;", "", "inflater", "Landroid/view/LayoutInflater;", "cardsColumn", "Landroid/widget/LinearLayout;", "dragLayer", "Landroid/widget/FrameLayout;", "zones", "", "Lcom/arizonagames/feature/minigames/ashinspection/model/AshColumn;", "Lcom/arizonagames/feature/minigames/ashinspection/ui/AshActBoard$Zone;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/arizonagames/feature/minigames/ashinspection/ui/AshActBoard$Listener;", "<init>", "(Landroid/view/LayoutInflater;Landroid/widget/LinearLayout;Landroid/widget/FrameLayout;Ljava/util/Map;Lcom/arizonagames/feature/minigames/ashinspection/ui/AshActBoard$Listener;)V", "inputEnabled", "", "getInputEnabled", "()Z", "setInputEnabled", "(Z)V", "cards", "Ljava/util/LinkedHashMap;", "Lcom/arizonagames/feature/minigames/ashinspection/model/AshFinding;", "Lcom/arizonagames/feature/minigames/ashinspection/databinding/AshInspectionCardBinding;", "Lkotlin/collections/LinkedHashMap;", "drag", "Lcom/arizonagames/feature/minigames/ashinspection/ui/AshActBoard$DragState;", "resources", "Landroid/content/res/Resources;", "kotlin.jvm.PlatformType", "shakeAmplitude", "", "entryShift", "placedCount", "", "getPlacedCount", "()I", "setup", "", "findings", "", "cardIconRect", "Landroid/graphics/Rect;", "finding", "setCardsAlpha", "alpha", "revealCard", "cancelDrag", "bindTouch", "card", "Landroid/annotation/SuppressLint;", "value", "ClickableViewAccessibility", "startDrag", "event", "Landroid/view/MotionEvent;", "moveDrag", RemoteConfigConstants.ResponseFieldKey.STATE, "drop", "placeCorrect", "zone", "addEntry", "returnBack", "error", "zoneAt", "Lcom/arizonagames/feature/minigames/ashinspection/ui/AshDropZoneView;", "rawX", "rawY", "rectIn", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "view", "Landroid/view/View;", "Zone", "Listener", "DragState", "Companion", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AshActBoard {
    @Deprecated
    public static final float DRAG_ROTATION = 5.0f;
    @Deprecated
    public static final long ENTRY_MS = 200;
    @Deprecated
    public static final float GHOST_ALPHA = 0.35f;
    @Deprecated
    public static final long PLACE_MS = 250;
    @Deprecated
    public static final long RETURN_MS = 200;
    @Deprecated
    public static final long SHAKE_MS = 300;
    @Deprecated
    public static final long WRONG_FLASH_MS = 550;
    private final LinkedHashMap<AshFinding, AshInspectionCardBinding> cards;
    private final LinearLayout cardsColumn;
    private DragState drag;
    private final FrameLayout dragLayer;
    private final float entryShift;
    private final LayoutInflater inflater;
    private boolean inputEnabled;
    private final Listener listener;
    private final Resources resources;
    private final float shakeAmplitude;
    private final Map<AshColumn, Zone> zones;
    private static final Companion Companion = new Companion(null);
    private static final int COLOR_DRAG_BORDER = Color.rgb(255, 163, 72);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/ui/AshActBoard$Listener;", "", "onDroppedCorrectly", "", "onPlacedCorrectly", "finding", "Lcom/arizonagames/feature/minigames/ashinspection/model/AshFinding;", "placedCount", "", "onPlacedWrong", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface Listener {
        void onDroppedCorrectly();

        void onPlacedCorrectly(AshFinding ashFinding, int i);

        void onPlacedWrong(AshFinding ashFinding);
    }

    public AshActBoard(LayoutInflater inflater, LinearLayout cardsColumn, FrameLayout dragLayer, Map<AshColumn, Zone> zones, Listener listener) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(cardsColumn, "cardsColumn");
        Intrinsics.checkNotNullParameter(dragLayer, "dragLayer");
        Intrinsics.checkNotNullParameter(zones, "zones");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.inflater = inflater;
        this.cardsColumn = cardsColumn;
        this.dragLayer = dragLayer;
        this.zones = zones;
        this.listener = listener;
        this.cards = new LinkedHashMap<>();
        Resources resources = cardsColumn.getResources();
        this.resources = resources;
        this.shakeAmplitude = resources.getDimension(R.dimen._5sdp);
        this.entryShift = resources.getDimension(R.dimen._4sdp);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/ui/AshActBoard$Zone;", "", "view", "Lcom/arizonagames/feature/minigames/ashinspection/ui/AshDropZoneView;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "Landroid/widget/LinearLayout;", "hint", "Landroid/widget/TextView;", "<init>", "(Lcom/arizonagames/feature/minigames/ashinspection/ui/AshDropZoneView;Landroid/widget/LinearLayout;Landroid/widget/TextView;)V", "getView", "()Lcom/arizonagames/feature/minigames/ashinspection/ui/AshDropZoneView;", "getEntries", "()Landroid/widget/LinearLayout;", "getHint", "()Landroid/widget/TextView;", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Zone {
        private final LinearLayout entries;
        private final TextView hint;
        private final AshDropZoneView view;

        public Zone(AshDropZoneView view, LinearLayout entries, TextView hint) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(entries, "entries");
            Intrinsics.checkNotNullParameter(hint, "hint");
            this.view = view;
            this.entries = entries;
            this.hint = hint;
        }

        public final LinearLayout getEntries() {
            return this.entries;
        }

        public final TextView getHint() {
            return this.hint;
        }

        public final AshDropZoneView getView() {
            return this.view;
        }
    }

    public final boolean getInputEnabled() {
        return this.inputEnabled;
    }

    public final void setInputEnabled(boolean z) {
        this.inputEnabled = z;
    }

    public final int getPlacedCount() {
        int i = 0;
        for (Zone zone : this.zones.values()) {
            i += zone.getEntries().getChildCount();
        }
        return i;
    }

    public final void setup(List<? extends AshFinding> findings) {
        Intrinsics.checkNotNullParameter(findings, "findings");
        cancelDrag();
        this.cardsColumn.removeAllViews();
        this.cards.clear();
        for (Zone zone : this.zones.values()) {
            zone.getEntries().removeAllViews();
            zone.getHint().setVisibility(0);
            zone.getView().resetState();
        }
        int i = 0;
        for (Object obj : findings) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            AshFinding ashFinding = (AshFinding) obj;
            AshInspectionCardBinding inflate = AshInspectionCardBinding.inflate(this.inflater, this.cardsColumn, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            inflate.ashCardIcon.setImageResource(ashFinding.getCardIcon());
            inflate.ashCardLabel.setText(ashFinding.getTitle());
            ViewGroup.LayoutParams layoutParams = inflate.getRoot().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams).topMargin = i == 0 ? 0 : this.resources.getDimensionPixelSize(R.dimen._7sdp);
            bindTouch(inflate, ashFinding);
            this.cardsColumn.addView(inflate.getRoot());
            this.cards.put(ashFinding, inflate);
            i = i2;
        }
    }

    public final Rect cardIconRect(AshFinding finding) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(finding, "finding");
        AshInspectionCardBinding ashInspectionCardBinding = this.cards.get(finding);
        if (ashInspectionCardBinding == null || (imageView = ashInspectionCardBinding.ashCardIcon) == null) {
            return null;
        }
        return rectIn(this.dragLayer, imageView);
    }

    public final void setCardsAlpha(float f) {
        Collection<AshInspectionCardBinding> values = this.cards.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        for (AshInspectionCardBinding ashInspectionCardBinding : values) {
            ashInspectionCardBinding.getRoot().setAlpha(f);
        }
    }

    public final void revealCard(AshFinding finding) {
        CustomCardView root;
        ViewPropertyAnimator animate;
        ViewPropertyAnimator alpha;
        ViewPropertyAnimator duration;
        Intrinsics.checkNotNullParameter(finding, "finding");
        AshInspectionCardBinding ashInspectionCardBinding = this.cards.get(finding);
        if (ashInspectionCardBinding == null || (root = ashInspectionCardBinding.getRoot()) == null || (animate = root.animate()) == null || (alpha = animate.alpha(1.0f)) == null || (duration = alpha.setDuration(150L)) == null) {
            return;
        }
        duration.start();
    }

    public final void cancelDrag() {
        DragState dragState = this.drag;
        if (dragState != null) {
            dragState.getCopy().animate().cancel();
            this.dragLayer.removeView(dragState.getCopy());
            dragState.getCard().getRoot().setAlpha(1.0f);
        }
        this.drag = null;
        for (Zone zone : this.zones.values()) {
            zone.getView().setHover(false);
        }
    }

    private final void bindTouch(final AshInspectionCardBinding ashInspectionCardBinding, final AshFinding ashFinding) {
        ashInspectionCardBinding.getRoot().setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return AshActBoard.bindTouch$lambda$0(AshActBoard.this, ashInspectionCardBinding, ashFinding, view, motionEvent);
            }
        });
    }

    static final boolean bindTouch$lambda$0(AshActBoard ashActBoard, AshInspectionCardBinding ashInspectionCardBinding, AshFinding ashFinding, View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (ashActBoard.inputEnabled && ashActBoard.drag == null) {
                Intrinsics.checkNotNull(motionEvent);
                ashActBoard.startDrag(ashInspectionCardBinding, ashFinding, motionEvent);
                return true;
            }
            return false;
        }
        DragState dragState = null;
        if (actionMasked == 1) {
            DragState dragState2 = ashActBoard.drag;
            if (dragState2 != null) {
                if (dragState2.getCard() == ashInspectionCardBinding && !dragState2.getSettling()) {
                    dragState = dragState2;
                }
                if (dragState != null) {
                    Intrinsics.checkNotNull(motionEvent);
                    ashActBoard.drop(dragState, motionEvent);
                }
            }
            return true;
        } else if (actionMasked == 2) {
            DragState dragState3 = ashActBoard.drag;
            if (dragState3 != null) {
                if (dragState3.getCard() == ashInspectionCardBinding && !dragState3.getSettling()) {
                    dragState = dragState3;
                }
                if (dragState != null) {
                    Intrinsics.checkNotNull(motionEvent);
                    ashActBoard.moveDrag(dragState, motionEvent);
                }
            }
            return true;
        } else if (actionMasked != 3) {
            return false;
        } else {
            DragState dragState4 = ashActBoard.drag;
            if (dragState4 != null) {
                if (dragState4.getCard() == ashInspectionCardBinding && !dragState4.getSettling()) {
                    dragState = dragState4;
                }
                if (dragState != null) {
                    ashActBoard.returnBack(dragState, false);
                }
            }
            return true;
        }
    }

    private final void startDrag(AshInspectionCardBinding ashInspectionCardBinding, AshFinding ashFinding, MotionEvent motionEvent) {
        CustomCardView root = ashInspectionCardBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Rect rectIn = rectIn(this.dragLayer, root);
        AshInspectionCardBinding inflate = AshInspectionCardBinding.inflate(this.inflater, this.dragLayer, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        inflate.ashCardIcon.setImageResource(ashFinding.getCardIcon());
        inflate.ashCardLabel.setText(ashFinding.getTitle());
        inflate.getRoot().setBorder(COLOR_DRAG_BORDER);
        inflate.getRoot().setLayoutParams(new FrameLayout.LayoutParams(rectIn.width(), rectIn.height()));
        inflate.getRoot().setTranslationX(rectIn.left);
        inflate.getRoot().setTranslationY(rectIn.top);
        inflate.getRoot().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        inflate.getRoot().setElevation(this.resources.getDimension(R.dimen._8sdp));
        this.dragLayer.addView(inflate.getRoot());
        inflate.getRoot().animate().rotation(5.0f).scaleX(1.03f).scaleY(1.03f).setDuration(120L).start();
        int[] iArr = new int[2];
        this.dragLayer.getLocationOnScreen(iArr);
        CustomCardView root2 = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        this.drag = new DragState(ashInspectionCardBinding, ashFinding, root2, rectIn.left, rectIn.top, (motionEvent.getRawX() - iArr[0]) - rectIn.left, (motionEvent.getRawY() - iArr[1]) - rectIn.top, iArr[0], iArr[1]);
        ashInspectionCardBinding.getRoot().setAlpha(0.35f);
    }

    private final void moveDrag(DragState dragState, MotionEvent motionEvent) {
        dragState.getCopy().setTranslationX((motionEvent.getRawX() - dragState.getLayerX()) - dragState.getGrabX());
        dragState.getCopy().setTranslationY((motionEvent.getRawY() - dragState.getLayerY()) - dragState.getGrabY());
        AshDropZoneView zoneAt = zoneAt(motionEvent.getRawX(), motionEvent.getRawY());
        for (Zone zone : this.zones.values()) {
            zone.getView().setHover(zone.getView() == zoneAt);
        }
    }

    private final void drop(DragState dragState, MotionEvent motionEvent) {
        Object obj;
        moveDrag(dragState, motionEvent);
        AshDropZoneView zoneAt = zoneAt(motionEvent.getRawX(), motionEvent.getRawY());
        Iterator<T> it = this.zones.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((Zone) ((Map.Entry) obj).getValue()).getView() == zoneAt) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        for (Zone zone : this.zones.values()) {
            zone.getView().setHover(false);
        }
        if (entry == null) {
            returnBack(dragState, false);
        } else if (entry.getKey() == dragState.getFinding().getColumn()) {
            placeCorrect(dragState, (Zone) entry.getValue());
        } else {
            ((Zone) entry.getValue()).getView().flashError(550L);
            returnBack(dragState, true);
        }
    }

    private final void placeCorrect(final DragState dragState, final Zone zone) {
        dragState.setSettling(true);
        this.listener.onDroppedCorrectly();
        Rect rectIn = rectIn(this.dragLayer, zone.getEntries());
        dragState.getCopy().animate().translationX(rectIn.left).translationY((rectIn.top + (zone.getEntries().getChildCount() * this.resources.getDimension(R.dimen._8sdp))) - (dragState.getCopy().getHeight() * 0.35f)).rotation(0.0f).scaleX(0.55f).scaleY(0.55f).alpha(0.0f).setDuration(250L).setInterpolator(new DecelerateInterpolator()).withEndAction(new Runnable() {
            @Override
            public final void run() {
                AshActBoard.placeCorrect$lambda$0(AshActBoard.this, dragState, zone);
            }
        }).start();
    }

    static final void placeCorrect$lambda$0(AshActBoard ashActBoard, DragState dragState, Zone zone) {
        ashActBoard.dragLayer.removeView(dragState.getCopy());
        ashActBoard.cardsColumn.removeView(dragState.getCard().getRoot());
        ashActBoard.cards.remove(dragState.getFinding());
        Collection<AshInspectionCardBinding> values = ashActBoard.cards.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        AshInspectionCardBinding ashInspectionCardBinding = (AshInspectionCardBinding) CollectionsKt.firstOrNull(values);
        if (ashInspectionCardBinding != null) {
            ViewGroup.LayoutParams layoutParams = ashInspectionCardBinding.getRoot().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams).topMargin = 0;
            ashInspectionCardBinding.getRoot().requestLayout();
        }
        ashActBoard.addEntry(zone, dragState.getFinding());
        ashActBoard.drag = null;
        ashActBoard.listener.onPlacedCorrectly(dragState.getFinding(), ashActBoard.getPlacedCount());
    }

    private final void addEntry(Zone zone, AshFinding ashFinding) {
        AshInspectionEntryBinding inflate = AshInspectionEntryBinding.inflate(this.inflater, zone.getEntries(), false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        inflate.ashEntryIcon.setImageResource(ashFinding.getCardIcon());
        inflate.ashEntryLabel.setText(ashFinding.getTitle());
        zone.getEntries().addView(inflate.getRoot());
        zone.getHint().setVisibility(8);
        inflate.getRoot().setAlpha(0.0f);
        inflate.getRoot().setTranslationX(-this.entryShift);
        inflate.getRoot().animate().alpha(1.0f).translationX(0.0f).setDuration(200L).start();
    }

    private final void returnBack(final DragState dragState, boolean z) {
        dragState.setSettling(true);
        final Function0 function0 = new Function0() {
            @Override
            public final Object invoke() {
                return AshActBoard.returnBack$lambda$0(AshActBoard.DragState.this, this);
            }
        };
        if (!z) {
            function0.invoke();
            return;
        }
        this.listener.onPlacedWrong(dragState.getFinding());
        float translationX = dragState.getCopy().getTranslationX();
        View copy = dragState.getCopy();
        Property property = View.TRANSLATION_X;
        float f = this.shakeAmplitude;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(copy, property, translationX, translationX - f, translationX + f, translationX - (f * 0.7f), (0.7f * f) + translationX, translationX - (f * 0.3f), translationX);
        ofFloat.setDuration(300L);
        ofFloat.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                function0.invoke();
            }
        });
        ofFloat.start();
    }

    static final Unit returnBack$lambda$0(final DragState dragState, final AshActBoard ashActBoard) {
        dragState.getCopy().animate().translationX(dragState.getOriginX()).translationY(dragState.getOriginY()).rotation(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(new DecelerateInterpolator()).withEndAction(new Runnable() {
            @Override
            public final void run() {
                AshActBoard.returnBack$lambda$0$0(AshActBoard.this, dragState);
            }
        }).start();
        return Unit.INSTANCE;
    }

    public static final void returnBack$lambda$0$0(AshActBoard ashActBoard, DragState dragState) {
        ashActBoard.dragLayer.removeView(dragState.getCopy());
        dragState.getCard().getRoot().setAlpha(1.0f);
        ashActBoard.drag = null;
    }

    private final AshDropZoneView zoneAt(float f, float f2) {
        Object obj;
        int[] iArr = new int[2];
        Collection<Zone> values = this.zones.values();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(values, 10));
        for (Zone zone : values) {
            arrayList.add(zone.getView());
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            AshDropZoneView ashDropZoneView = (AshDropZoneView) obj;
            ashDropZoneView.getLocationOnScreen(iArr);
            if (ashDropZoneView.isShown()) {
                int i = iArr[0];
                if (f >= i && f <= i + ashDropZoneView.getWidth()) {
                    int i2 = iArr[1];
                    if (f2 >= i2 && f2 <= i2 + ashDropZoneView.getHeight()) {
                        break;
                    }
                }
            }
        }
        return (AshDropZoneView) obj;
    }

    private final Rect rectIn(ViewGroup viewGroup, View view) {
        int[] iArr = new int[2];
        viewGroup.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        view.getLocationInWindow(iArr2);
        int i = iArr2[0] - iArr[0];
        int i2 = iArr2[1] - iArr[1];
        return new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2);
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/ui/AshActBoard$DragState;", "", "card", "Lcom/arizonagames/feature/minigames/ashinspection/databinding/AshInspectionCardBinding;", "finding", "Lcom/arizonagames/feature/minigames/ashinspection/model/AshFinding;", "copy", "Landroid/view/View;", "originX", "", "originY", "grabX", "grabY", "layerX", "", "layerY", "<init>", "(Lcom/arizonagames/feature/minigames/ashinspection/databinding/AshInspectionCardBinding;Lcom/arizonagames/feature/minigames/ashinspection/model/AshFinding;Landroid/view/View;FFFFII)V", "getCard", "()Lcom/arizonagames/feature/minigames/ashinspection/databinding/AshInspectionCardBinding;", "getFinding", "()Lcom/arizonagames/feature/minigames/ashinspection/model/AshFinding;", "getCopy", "()Landroid/view/View;", "getOriginX", "()F", "getOriginY", "getGrabX", "getGrabY", "getLayerX", "()I", "getLayerY", "settling", "", "getSettling", "()Z", "setSettling", "(Z)V", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class DragState {
        private final AshInspectionCardBinding card;
        private final View copy;
        private final AshFinding finding;
        private final float grabX;
        private final float grabY;
        private final int layerX;
        private final int layerY;
        private final float originX;
        private final float originY;
        private boolean settling;

        public DragState(AshInspectionCardBinding card, AshFinding finding, View copy, float f, float f2, float f3, float f4, int i, int i2) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(finding, "finding");
            Intrinsics.checkNotNullParameter(copy, "copy");
            this.card = card;
            this.finding = finding;
            this.copy = copy;
            this.originX = f;
            this.originY = f2;
            this.grabX = f3;
            this.grabY = f4;
            this.layerX = i;
            this.layerY = i2;
        }

        public final AshInspectionCardBinding getCard() {
            return this.card;
        }

        public final AshFinding getFinding() {
            return this.finding;
        }

        public final View getCopy() {
            return this.copy;
        }

        public final float getOriginX() {
            return this.originX;
        }

        public final float getOriginY() {
            return this.originY;
        }

        public final float getGrabX() {
            return this.grabX;
        }

        public final float getGrabY() {
            return this.grabY;
        }

        public final int getLayerX() {
            return this.layerX;
        }

        public final int getLayerY() {
            return this.layerY;
        }

        public final boolean getSettling() {
            return this.settling;
        }

        public final void setSettling(boolean z) {
            this.settling = z;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/ui/AshActBoard$Companion;", "", "<init>", "()V", "DRAG_ROTATION", "", "GHOST_ALPHA", "PLACE_MS", "", "ENTRY_MS", "SHAKE_MS", "RETURN_MS", "WRONG_FLASH_MS", "COLOR_DRAG_BORDER", "", "getCOLOR_DRAG_BORDER", "()I", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getCOLOR_DRAG_BORDER() {
            return AshActBoard.COLOR_DRAG_BORDER;
        }
    }
}

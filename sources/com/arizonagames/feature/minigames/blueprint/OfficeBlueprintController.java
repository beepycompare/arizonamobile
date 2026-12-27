package com.arizonagames.feature.minigames.blueprint;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizonagames.feature.minigames.blueprint.databinding.BlueprintOfficeBinding;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 !2\u00020\u0001:\u0001!B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0018\u001a\u00020\u0007J\u0014\u0010\u0019\u001a\u00020\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\rJ\u0014\u0010\u001b\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\rJ\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0006H\u0002J\b\u0010\u001e\u001a\u00020\u0007H\u0002J\b\u0010\u001f\u001a\u00020\u0007H\u0002J\b\u0010 \u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\f\u001a\r\u0012\t\u0012\u00070\u000e¢\u0006\u0002\b\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0010\u001a\r\u0012\t\u0012\u00070\u0011¢\u0006\u0002\b\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0012\u001a\r\u0012\t\u0012\u00070\u000e¢\u0006\u0002\b\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/arizonagames/feature/minigames/blueprint/OfficeBlueprintController;", "", "binding", "Lcom/arizonagames/feature/minigames/blueprint/databinding/BlueprintOfficeBinding;", "onFragmentClick", "Lkotlin/Function1;", "", "", "onComplete", "Lkotlin/Function0;", "<init>", "(Lcom/arizonagames/feature/minigames/blueprint/databinding/BlueprintOfficeBinding;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "cells", "", "Landroid/widget/FrameLayout;", "Lkotlin/jvm/internal/EnhancedNullability;", "images", "Landroid/widget/ImageView;", "targets", "revealed", "", "nextTarget", "completionSent", "", TtmlNode.START, "applySelectedItems", "ids", "isCompleteSnapshot", "reveal", FirebaseAnalytics.Param.INDEX, "complete", "render", "randomUnrevealedIndex", "Companion", "blueprint"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class OfficeBlueprintController {
    @Deprecated
    public static final float ACTIVE_ALPHA = 0.1f;
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final float INACTIVE_ALPHA = 0.05f;
    private final BlueprintOfficeBinding binding;
    private final List<FrameLayout> cells;
    private boolean completionSent;
    private final List<ImageView> images;
    private int nextTarget;
    private final Function0<Unit> onComplete;
    private final Function1<Integer, Unit> onFragmentClick;
    private final boolean[] revealed;
    private final List<FrameLayout> targets;

    static final int applySelectedItems$lambda$0(int i) {
        return i - 1;
    }

    public OfficeBlueprintController(BlueprintOfficeBinding binding, Function1<? super Integer, Unit> onFragmentClick, Function0<Unit> onComplete) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onFragmentClick, "onFragmentClick");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        this.binding = binding;
        this.onFragmentClick = onFragmentClick;
        this.onComplete = onComplete;
        final int i = 0;
        List<FrameLayout> listOf = CollectionsKt.listOf((Object[]) new FrameLayout[]{binding.officeFragmentOne, binding.officeFragmentTwo, binding.officeFragmentThree, binding.officeFragmentFour, binding.officeFragmentFive, binding.officeFragmentSix});
        this.cells = listOf;
        this.images = CollectionsKt.listOf((Object[]) new ImageView[]{binding.officeFragmentImageOne, binding.officeFragmentImageTwo, binding.officeFragmentImageThree, binding.officeFragmentImageFour, binding.officeFragmentImageFive, binding.officeFragmentImageSix});
        this.targets = CollectionsKt.listOf((Object[]) new FrameLayout[]{binding.officeFragmentTargetOne.getRoot(), binding.officeFragmentTargetTwo.getRoot(), binding.officeFragmentTargetThree.getRoot(), binding.officeFragmentTargetFour.getRoot(), binding.officeFragmentTargetFive.getRoot(), binding.officeFragmentTargetSix.getRoot()});
        this.revealed = new boolean[listOf.size()];
        this.nextTarget = -1;
        for (Object obj : listOf) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((FrameLayout) obj).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    OfficeBlueprintController.lambda$0$0(i, this, view);
                }
            });
            i = i2;
        }
    }

    static final void lambda$0$0(int i, OfficeBlueprintController officeBlueprintController, View view) {
        if (i != officeBlueprintController.nextTarget || officeBlueprintController.revealed[i]) {
            return;
        }
        officeBlueprintController.reveal(i);
    }

    public final void start() {
        ArraysKt.fill$default(this.revealed, false, 0, 0, 6, (Object) null);
        this.completionSent = false;
        this.binding.officeInfoMessage.setText(R.string.blueprint_office_info_initial);
        this.nextTarget = randomUnrevealedIndex();
        render();
    }

    public final void applySelectedItems(List<Integer> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        ArraysKt.fill$default(this.revealed, false, 0, 0, 6, (Object) null);
        for (Number number : SequencesKt.filter(SequencesKt.map(CollectionsKt.asSequence(ids), new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return Integer.valueOf(OfficeBlueprintController.applySelectedItems$lambda$0(((Integer) obj).intValue()));
            }
        }), new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OfficeBlueprintController.applySelectedItems$lambda$1(OfficeBlueprintController.this, ((Integer) obj).intValue()));
            }
        })) {
            this.revealed[number.intValue()] = true;
        }
        for (boolean z : this.revealed) {
            if (!z) {
                this.completionSent = false;
                this.binding.officeInfoMessage.setText(R.string.blueprint_office_info_initial);
                this.nextTarget = randomUnrevealedIndex();
                render();
                return;
            }
        }
        complete();
    }

    static final boolean applySelectedItems$lambda$1(OfficeBlueprintController officeBlueprintController, int i) {
        return i >= 0 && i < officeBlueprintController.revealed.length;
    }

    public final boolean isCompleteSnapshot(List<Integer> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        IntRange indices = CollectionsKt.getIndices(this.cells);
        if ((indices instanceof Collection) && ((Collection) indices).isEmpty()) {
            return true;
        }
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            if (!ids.contains(Integer.valueOf(((IntIterator) it).nextInt() + 1))) {
                return false;
            }
        }
        return true;
    }

    private final void reveal(int i) {
        this.revealed[i] = true;
        this.onFragmentClick.invoke(Integer.valueOf(i + 1));
        for (boolean z : this.revealed) {
            if (!z) {
                this.nextTarget = randomUnrevealedIndex();
                render();
                return;
            }
        }
        complete();
    }

    private final void complete() {
        this.nextTarget = -1;
        this.binding.officeInfoMessage.setText(R.string.blueprint_office_info_completed);
        render();
        if (this.completionSent) {
            return;
        }
        this.completionSent = true;
        this.onComplete.invoke();
    }

    private final void render() {
        float f;
        int i = 0;
        for (Object obj : this.images) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ImageView imageView = (ImageView) obj;
            if (this.revealed[i]) {
                f = 1.0f;
            } else {
                f = i == this.nextTarget ? 0.1f : 0.05f;
            }
            imageView.setAlpha(f);
            i = i2;
        }
        Iterator<T> it = this.targets.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            FrameLayout frameLayout = (FrameLayout) next;
            Intrinsics.checkNotNull(frameLayout);
            frameLayout.setVisibility(i3 == this.nextTarget ? 0 : 8);
            i3 = i4;
        }
        int i5 = 0;
        for (Object obj2 : this.cells) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            FrameLayout frameLayout2 = (FrameLayout) obj2;
            boolean z = i5 == this.nextTarget;
            if (!z && frameLayout2.hasFocus()) {
                frameLayout2.clearFocus();
            }
            Intrinsics.checkNotNull(frameLayout2);
            frameLayout2.setVisibility(0);
            frameLayout2.setClickable(z);
            frameLayout2.setFocusable(z);
            frameLayout2.setImportantForAccessibility(z ? 1 : 4);
            frameLayout2.setContentDescription(z ? this.binding.getRoot().getContext().getString(R.string.blueprint_office_fragment_action) : null);
            i5 = i6;
        }
    }

    private final int randomUnrevealedIndex() {
        ArrayList arrayList = new ArrayList();
        for (Integer num : ArraysKt.getIndices(this.revealed)) {
            if (!this.revealed[num.intValue()]) {
                arrayList.add(num);
            }
        }
        Integer num2 = (Integer) CollectionsKt.randomOrNull(arrayList, Random.Default);
        if (num2 != null) {
            return num2.intValue();
        }
        return -1;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/arizonagames/feature/minigames/blueprint/OfficeBlueprintController$Companion;", "", "<init>", "()V", "ACTIVE_ALPHA", "", "INACTIVE_ALPHA", "blueprint"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

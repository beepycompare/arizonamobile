package ru.mrlargha.commonui.elements.azvoice;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.elements.azvoice.adapter.SliderVoiceAdapter;
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0014J\u0018\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lru/mrlargha/commonui/elements/azvoice/AzVoiceUserSettings;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "formLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "recycler", "Landroidx/recyclerview/widget/RecyclerView;", "closeButton", "Landroidx/appcompat/widget/AppCompatImageView;", "sliderAdapter", "Lru/mrlargha/commonui/elements/azvoice/adapter/SliderVoiceAdapter;", "sliders", "", "Lru/mrlargha/commonui/elements/azvoice/SoundSliderData;", "addSlider", "", "newSlider", "clearSliders", "valueChanged", "sliderId", "newValue", "Spawner", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AzVoiceUserSettings extends SAMPUIElement {
    private final AppCompatImageView closeButton;
    private final ConstraintLayout formLayout;
    private final RecyclerView recycler;
    private final SliderVoiceAdapter sliderAdapter;
    private final List<SoundSliderData> sliders;

    public AzVoiceUserSettings(Activity targetActivity, final int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        View inflate = targetActivity.getLayoutInflater().inflate(R.layout.az_voice_user_settings, (ViewGroup) null);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
        this.formLayout = constraintLayout;
        View findViewById = constraintLayout.findViewById(R.id.users_sound_sliders_recycler);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        this.recycler = recyclerView;
        View findViewById2 = constraintLayout.findViewById(R.id.closeButton);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById2;
        this.closeButton = appCompatImageView;
        SliderVoiceAdapter sliderVoiceAdapter = new SliderVoiceAdapter(new Function3() {
            @Override
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AzVoiceUserSettings.sliderAdapter$lambda$0(AzVoiceUserSettings.this, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
        this.sliderAdapter = sliderVoiceAdapter;
        this.sliders = new ArrayList();
        SAMPUIElement.addViewToConstraintLayout$default(this, constraintLayout, -1, -1, false, 8, null);
        recyclerView.setLayoutManager(new GridLayoutManager(targetActivity, 2));
        recyclerView.setAdapter(sliderVoiceAdapter);
        appCompatImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AzVoiceUserSettings._init_$lambda$0(AzVoiceUserSettings.this, i, view);
            }
        });
        setVisibility(false);
    }

    static final Unit sliderAdapter$lambda$0(AzVoiceUserSettings azVoiceUserSettings, int i, int i2, int i3) {
        azVoiceUserSettings.valueChanged(i, i3);
        return Unit.INSTANCE;
    }

    static final void _init_$lambda$0(AzVoiceUserSettings azVoiceUserSettings, int i, View view) {
        azVoiceUserSettings.getNotifier().clickedWrapper(i, 1, -1);
        azVoiceUserSettings.setVisibility(false);
        azVoiceUserSettings.clearSliders();
    }

    public final void addSlider(SoundSliderData newSlider) {
        Intrinsics.checkNotNullParameter(newSlider, "newSlider");
        this.sliders.add(newSlider);
        this.sliderAdapter.submitList(CollectionsKt.toList(this.sliders));
    }

    public final void clearSliders() {
        this.sliders.clear();
        this.sliderAdapter.submitList(CollectionsKt.emptyList());
    }

    private final void valueChanged(int i, int i2) {
        getNotifier().sliderValueChangedWrapper(getBackendID(), i, i2);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lru/mrlargha/commonui/elements/azvoice/AzVoiceUserSettings$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.VOICE_PLAYERS_SETTINGS);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new AzVoiceUserSettings(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }
}

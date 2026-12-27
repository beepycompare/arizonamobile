package com.arizonagames.feature.minigames.fishing;

import android.app.Activity;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizona.common.utils.EasyAnimation;
import com.arizona.common.utils.GridItemDecoration;
import com.arizonagames.feature.minigames.fishing.FishingAdapter;
import com.arizonagames.feature.minigames.fishing.databinding.FishingLayoutBinding;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.core.cache.UIElementEvictionReason;
import ru.mrlargha.commonui.utils.MapperKt;
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 @2\u00020\u0001:\u0002@AB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u0017H\u0002J\b\u0010 \u001a\u00020\u0005H\u0002J\b\u0010!\u001a\u00020\u0005H\u0002J\b\u0010\"\u001a\u00020\u0005H\u0002J\b\u0010#\u001a\u00020\u0005H\u0002J\b\u0010$\u001a\u00020\u0005H\u0002J\b\u0010%\u001a\u00020\u0005H\u0002J\b\u0010&\u001a\u00020\u0005H\u0002J\b\u0010'\u001a\u00020\u0005H\u0002J\b\u0010(\u001a\u00020\u0005H\u0002J\b\u0010)\u001a\u00020\u0005H\u0002J\b\u0010*\u001a\u00020\u0005H\u0002J\b\u0010+\u001a\u00020\u0005H\u0002J\b\u0010,\u001a\u00020\u0005H\u0002J\b\u0010-\u001a\u00020\u0005H\u0002J\b\u0010.\u001a\u00020\u0005H\u0002J\b\u0010/\u001a\u00020\u0005H\u0002J\b\u00100\u001a\u00020\u0005H\u0002J\b\u00101\u001a\u00020\u0005H\u0002J\b\u00102\u001a\u00020\u0005H\u0002J\b\u00103\u001a\u00020\u0005H\u0002J\b\u00104\u001a\u00020\u0005H\u0002J\b\u00105\u001a\u00020\u0005H\u0002J\u0018\u00106\u001a\u00020\u001b2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u0005H\u0016J\u0010\u0010:\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020\u0005H\u0002J\u0010\u0010<\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020>H\u0016J\b\u0010?\u001a\u00020\u001bH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/arizonagames/feature/minigames/fishing/FishingScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "layout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "binding", "Lcom/arizonagames/feature/minigames/fishing/databinding/FishingLayoutBinding;", "fishingAdapter", "Lcom/arizonagames/feature/minigames/fishing/FishingAdapter;", "defaultGridContainerLayoutParams", "Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;", "totalFishCount", "successIds", "", "soundPool", "Landroid/media/SoundPool;", "kotlin.jvm.PlatformType", "isSoundPoolReleased", "", "correctSoundId", "wrongSoundId", "setItems", "", "info", "Lcom/arizonagames/feature/minigames/fishing/FishingScreen$Companion$ScreenInfo;", "configureGrid", "isComputerFolderMode", "getRandomTrashImage", "getRandomFishImage", "getRandomFactoryTrashImage", "getRandomFactoryDetailsImage", "getRandomFarmHayImage", "getRandomFarmTrashImage", "getRandomSearchDocsImage", "getRandomSearchDocsTrashImage", "getRandomRoadRepairImage", "getRandomRoadRepairTrashImage", "getRandomRanchImage", "getRandomRanchTrashImage", "getRandomSpaceImage", "getRandomHalloweenImage", "getRandomHalloweenTrashIImage", "getRandomSpaceTrashImage", "getRandomNewYearItem", "getRandomNewYearTrash", "getComputerClosedFolderImage", "getRandomMailItem", "getNewYearMailItem", "getRandomMailTrash", "onBackendMessageHandled", "data", "", "subId", "playSound", "soundId", "onRemovedFromStore", "reason", "Lru/mrlargha/commonui/core/cache/UIElementEvictionReason;", "releaseSoundPool", "Companion", "Spawner", "fishing"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingScreen extends SAMPUIElement {
    private static final String COMPUTER_GRID_ASPECT_RATIO = "W,1615:1080";
    private static final float COMPUTER_GRID_HEIGHT_PERCENT = 0.81f;
    private static final float COMPUTER_GRID_VERTICAL_BIAS = 0.45f;
    public static final Companion Companion = new Companion(null);
    private static final String EMPTY_ELEMENT = "empty";
    private static final String RIGHT_ELEMENT = "fish";
    private static final String TRASH_ELEMENT = "trash";
    private final FishingLayoutBinding binding;
    private int correctSoundId;
    private final ConstraintLayout.LayoutParams defaultGridContainerLayoutParams;
    private final FishingAdapter fishingAdapter;
    private boolean isSoundPoolReleased;
    private final ConstraintLayout layout;
    private final SoundPool soundPool;
    private final Set<Integer> successIds;
    private int totalFishCount;
    private int wrongSoundId;

    public FishingScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        View inflate = targetActivity.getLayoutInflater().inflate(R.layout.fishing_layout, (ViewGroup) null);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
        this.layout = constraintLayout;
        FishingLayoutBinding bind = FishingLayoutBinding.bind(constraintLayout);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        FishingAdapter fishingAdapter = new FishingAdapter();
        this.fishingAdapter = fishingAdapter;
        ViewGroup.LayoutParams layoutParams = bind.rcContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        this.defaultGridContainerLayoutParams = new ConstraintLayout.LayoutParams((ConstraintLayout.LayoutParams) layoutParams);
        this.successIds = new LinkedHashSet();
        SoundPool build = new SoundPool.Builder().setMaxStreams(1).setAudioAttributes(new AudioAttributes.Builder().setContentType(4).setUsage(14).build()).build();
        this.soundPool = build;
        Activity activity = targetActivity;
        this.correctSoundId = build.load(activity, R.raw.fishing_correct_click, 1);
        this.wrongSoundId = build.load(activity, R.raw.fishing_wrong_click, 1);
        constraintLayout.setClickable(true);
        SAMPUIElement.addViewToConstraintLayout$default(this, constraintLayout, -1, -1, false, 8, null);
        bind.fishingRc.setAdapter(fishingAdapter);
        bind.fishingRc.addItemDecoration(new GridItemDecoration(0.132f, 0.22566f, 0.0f, 0.0f, 0.026f));
        EasyAnimation easyAnimation = EasyAnimation.INSTANCE;
        ImageView exitButton = bind.exitButton;
        Intrinsics.checkNotNullExpressionValue(exitButton, "exitButton");
        EasyAnimation.animateClick$default(easyAnimation, exitButton, 0L, new Function0() {
            @Override
            public final Object invoke() {
                return FishingScreen.lambda$0$0(FishingScreen.this);
            }
        }, null, 5, null);
        fishingAdapter.setOnItemClickListener(new FishingAdapter.OnItemClickListener() {
            @Override
            public void callback(int i2, String type, boolean z) {
                int i3;
                Set set;
                int i4;
                Set set2;
                int i5;
                Intrinsics.checkNotNullParameter(type, "type");
                if (Intrinsics.areEqual(type, "fish") && z) {
                    set2 = FishingScreen.this.successIds;
                    set2.add(Integer.valueOf(i2));
                    FishingScreen fishingScreen = FishingScreen.this;
                    i5 = fishingScreen.correctSoundId;
                    fishingScreen.playSound(i5);
                } else {
                    FishingScreen fishingScreen2 = FishingScreen.this;
                    i3 = fishingScreen2.wrongSoundId;
                    fishingScreen2.playSound(i3);
                }
                set = FishingScreen.this.successIds;
                int size = set.size();
                i4 = FishingScreen.this.totalFishCount;
                if (size == i4) {
                    SAMPUIElement.notifyClick$default(FishingScreen.this, 0, 0, null, 4, null);
                    Log.e("note", "callback: ");
                }
            }
        });
    }

    static final Unit lambda$0$0(FishingScreen fishingScreen) {
        SAMPUIElement.notifyClick$default(fishingScreen, 0, 1, null, 4, null);
        return Unit.INSTANCE;
    }

    private final void setItems(Companion.ScreenInfo screenInfo) {
        int i;
        boolean z = true;
        boolean z2 = screenInfo.getType() == Companion.FishingId.COMPUTER.getId();
        boolean z3 = screenInfo.getType() == Companion.FishingId.NEW_YEAR_MAIL.getId();
        if (screenInfo.getType() != Companion.FishingId.MAIL.getId() && !z3) {
            z = false;
        }
        configureGrid(z2);
        this.fishingAdapter.setComputerFolderMode(z2);
        FishingAdapter fishingAdapter = this.fishingAdapter;
        if (z3) {
            i = R.drawable.fishing_new_year_mail_item;
        } else {
            i = z ? R.drawable.fishing_mail_item : 0;
        }
        fishingAdapter.setHideMode(z, i);
        int type = screenInfo.getType();
        if (type == Companion.FishingId.FISH.getId()) {
            this.binding.fishingLayout.setBackgroundResource(R.drawable.fishing_bg);
        } else if (type == Companion.FishingId.FACTORY.getId()) {
            this.binding.fishingLayout.setBackgroundResource(R.drawable.fishing_factory_bg);
        } else if (type == Companion.FishingId.FARM.getId()) {
            this.binding.fishingLayout.setBackgroundResource(R.drawable.fishing_farm_bg);
        } else if (type == Companion.FishingId.SEARCH_DOCS.getId()) {
            this.binding.fishingLayout.setBackgroundResource(R.drawable.fishing_search_docs_bg);
        } else if (type == Companion.FishingId.ROAD_REPAIR.getId()) {
            this.binding.fishingLayout.setBackgroundResource(R.drawable.fishing_road_repair_bg);
        } else if (type == Companion.FishingId.RANCH.getId()) {
            this.binding.fishingLayout.setBackgroundResource(R.drawable.fishing_ranch_bg);
        } else if (type == Companion.FishingId.SPACE.getId()) {
            this.binding.fishingLayout.setBackgroundResource(R.drawable.fishing_space_bg);
        } else if (type == Companion.FishingId.HALLOWEEN.getId()) {
            this.binding.fishingLayout.setBackgroundResource(R.drawable.fishing_halloween_bg);
        } else if (type == Companion.FishingId.NEW_YEAR.getId()) {
            this.binding.fishingLayout.setBackgroundResource(R.drawable.fishing_new_year_bg);
        } else if (type == Companion.FishingId.COMPUTER.getId()) {
            this.binding.fishingLayout.setBackgroundResource(R.drawable.fishing_computer_bg);
        } else if (type == Companion.FishingId.MAIL.getId()) {
            this.binding.fishingLayout.setBackgroundResource(R.drawable.fishing_mail_bg);
        } else if (type == Companion.FishingId.NEW_YEAR_MAIL.getId()) {
            this.binding.fishingLayout.setBackgroundResource(R.drawable.fishing_new_year_mail_bg);
        }
        this.binding.mainTitle.setText(screenInfo.getName());
        this.binding.description.setText(screenInfo.getDesc());
        this.successIds.clear();
        this.totalFishCount = screenInfo.getItemsCount();
        int itemsCount = (int) (screenInfo.getItemsCount() * 1.2f);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 != screenInfo.getItemsCount()) {
            int type2 = screenInfo.getType();
            if (type2 == Companion.FishingId.FISH.getId()) {
                arrayList.add(new Companion.FishInfo(i2, RIGHT_ELEMENT, getRandomFishImage(), false));
            } else if (type2 == Companion.FishingId.FACTORY.getId()) {
                arrayList.add(new Companion.FishInfo(i2, RIGHT_ELEMENT, getRandomFactoryDetailsImage(), false));
            } else if (type2 == Companion.FishingId.FARM.getId()) {
                arrayList.add(new Companion.FishInfo(i2, RIGHT_ELEMENT, getRandomFarmHayImage(), false));
            } else if (type2 == Companion.FishingId.SEARCH_DOCS.getId()) {
                arrayList.add(new Companion.FishInfo(i2, RIGHT_ELEMENT, getRandomSearchDocsImage(), false));
            } else if (type2 == Companion.FishingId.ROAD_REPAIR.getId()) {
                arrayList.add(new Companion.FishInfo(i2, RIGHT_ELEMENT, getRandomRoadRepairImage(), false));
            } else if (type2 == Companion.FishingId.RANCH.getId()) {
                arrayList.add(new Companion.FishInfo(i2, RIGHT_ELEMENT, getRandomRanchImage(), false));
            } else if (type2 == Companion.FishingId.SPACE.getId()) {
                arrayList.add(new Companion.FishInfo(i2, RIGHT_ELEMENT, getRandomSpaceImage(), false));
            } else if (type2 == Companion.FishingId.HALLOWEEN.getId()) {
                arrayList.add(new Companion.FishInfo(i2, RIGHT_ELEMENT, getRandomHalloweenImage(), false));
            } else if (type2 == Companion.FishingId.NEW_YEAR.getId()) {
                arrayList.add(new Companion.FishInfo(i2, RIGHT_ELEMENT, getRandomNewYearItem(), false));
            } else if (type2 == Companion.FishingId.COMPUTER.getId()) {
                arrayList.add(new Companion.FishInfo(i2, RIGHT_ELEMENT, getComputerClosedFolderImage(), false));
            } else if (type2 == Companion.FishingId.MAIL.getId()) {
                arrayList.add(new Companion.FishInfo(i2, RIGHT_ELEMENT, getRandomMailItem(), false));
            } else if (type2 == Companion.FishingId.NEW_YEAR_MAIL.getId()) {
                arrayList.add(new Companion.FishInfo(i2, RIGHT_ELEMENT, getNewYearMailItem(), false));
            }
            i2++;
        }
        int i3 = 0;
        while (i3 != itemsCount) {
            int type3 = screenInfo.getType();
            if (type3 == Companion.FishingId.FISH.getId()) {
                arrayList.add(new Companion.FishInfo(i2, TRASH_ELEMENT, getRandomTrashImage(), false));
            } else if (type3 == Companion.FishingId.FACTORY.getId()) {
                arrayList.add(new Companion.FishInfo(i2, TRASH_ELEMENT, getRandomFactoryTrashImage(), false));
            } else if (type3 == Companion.FishingId.FARM.getId()) {
                arrayList.add(new Companion.FishInfo(i2, TRASH_ELEMENT, getRandomFarmTrashImage(), false));
            } else if (type3 == Companion.FishingId.SEARCH_DOCS.getId()) {
                arrayList.add(new Companion.FishInfo(i2, TRASH_ELEMENT, getRandomSearchDocsTrashImage(), false));
            } else if (type3 == Companion.FishingId.ROAD_REPAIR.getId()) {
                arrayList.add(new Companion.FishInfo(i2, TRASH_ELEMENT, getRandomRoadRepairTrashImage(), false));
            } else if (type3 == Companion.FishingId.RANCH.getId()) {
                arrayList.add(new Companion.FishInfo(i2, TRASH_ELEMENT, getRandomRanchTrashImage(), false));
            } else if (type3 == Companion.FishingId.SPACE.getId()) {
                arrayList.add(new Companion.FishInfo(i2, TRASH_ELEMENT, getRandomSpaceTrashImage(), false));
            } else if (type3 == Companion.FishingId.HALLOWEEN.getId()) {
                arrayList.add(new Companion.FishInfo(i2, TRASH_ELEMENT, getRandomHalloweenTrashIImage(), false));
            } else if (type3 == Companion.FishingId.NEW_YEAR.getId()) {
                arrayList.add(new Companion.FishInfo(i2, TRASH_ELEMENT, getRandomNewYearTrash(), false));
            } else if (type3 == Companion.FishingId.COMPUTER.getId()) {
                arrayList.add(new Companion.FishInfo(i2, TRASH_ELEMENT, getComputerClosedFolderImage(), false));
            } else if (type3 == Companion.FishingId.MAIL.getId() || type3 == Companion.FishingId.NEW_YEAR_MAIL.getId()) {
                arrayList.add(new Companion.FishInfo(i2, TRASH_ELEMENT, getRandomMailTrash(), false));
            }
            i3++;
            i2++;
        }
        while (arrayList.size() < 28) {
            if (z2) {
                arrayList.add(new Companion.FishInfo(i2, TRASH_ELEMENT, getComputerClosedFolderImage(), false));
            } else if (z) {
                arrayList.add(new Companion.FishInfo(i2, TRASH_ELEMENT, getRandomMailTrash(), false));
            } else {
                arrayList.add(new Companion.FishInfo(i2, EMPTY_ELEMENT, 0, false));
            }
            i2++;
        }
        Collections.shuffle(arrayList);
        this.fishingAdapter.addItems(arrayList);
    }

    private final void configureGrid(boolean z) {
        ConstraintLayout constraintLayout = this.binding.rcContainer;
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(this.defaultGridContainerLayoutParams);
        if (z) {
            layoutParams.height = 0;
            layoutParams.topToTop = 0;
            layoutParams.matchConstraintDefaultHeight = 2;
            layoutParams.matchConstraintPercentHeight = COMPUTER_GRID_HEIGHT_PERCENT;
            layoutParams.matchConstraintDefaultWidth = 0;
            layoutParams.matchConstraintPercentWidth = 1.0f;
            layoutParams.dimensionRatio = COMPUTER_GRID_ASPECT_RATIO;
            layoutParams.verticalBias = 0.45f;
        }
        constraintLayout.setLayoutParams(layoutParams);
    }

    private final int getRandomTrashImage() {
        Integer[] numArr = {Integer.valueOf(R.drawable.fishing_trash_1), Integer.valueOf(R.drawable.fishing_trash_2), Integer.valueOf(R.drawable.fishing_trash_3), Integer.valueOf(R.drawable.fishing_trash_4), Integer.valueOf(R.drawable.fishing_trash_5)};
        return numArr[RangesKt.random(ArraysKt.getIndices(numArr), Random.Default)].intValue();
    }

    private final int getRandomFishImage() {
        Integer[] numArr = {Integer.valueOf(R.drawable.fishing_fish_1), Integer.valueOf(R.drawable.fishing_fish_2), Integer.valueOf(R.drawable.fishing_fish_3), Integer.valueOf(R.drawable.fishing_fish_4)};
        return numArr[RangesKt.random(ArraysKt.getIndices(numArr), Random.Default)].intValue();
    }

    private final int getRandomFactoryTrashImage() {
        Integer[] numArr = {Integer.valueOf(R.drawable.fishing_factory_trash_1), Integer.valueOf(R.drawable.fishing_factory_trash_2)};
        return numArr[RangesKt.random(ArraysKt.getIndices(numArr), Random.Default)].intValue();
    }

    private final int getRandomFactoryDetailsImage() {
        Integer[] numArr = {Integer.valueOf(R.drawable.fishing_factory_detail_1)};
        return numArr[RangesKt.random(ArraysKt.getIndices(numArr), Random.Default)].intValue();
    }

    private final int getRandomFarmHayImage() {
        Integer[] numArr = {Integer.valueOf(R.drawable.fishing_farm_hay_1)};
        return numArr[RangesKt.random(ArraysKt.getIndices(numArr), Random.Default)].intValue();
    }

    private final int getRandomFarmTrashImage() {
        Integer[] numArr = {Integer.valueOf(R.drawable.fishing_farm_trash_1), Integer.valueOf(R.drawable.fishing_farm_trash_2)};
        return numArr[RangesKt.random(ArraysKt.getIndices(numArr), Random.Default)].intValue();
    }

    private final int getRandomSearchDocsImage() {
        Integer[] numArr = {Integer.valueOf(R.drawable.fishing_search_docs)};
        return numArr[RangesKt.random(ArraysKt.getIndices(numArr), Random.Default)].intValue();
    }

    private final int getRandomSearchDocsTrashImage() {
        Integer[] numArr = {Integer.valueOf(R.drawable.fishing_search_docs_trash_1), Integer.valueOf(R.drawable.fishing_search_docs_trash_2)};
        return numArr[RangesKt.random(ArraysKt.getIndices(numArr), Random.Default)].intValue();
    }

    private final int getRandomRoadRepairImage() {
        Integer[] numArr = {Integer.valueOf(R.drawable.fishing_road_repair_trash)};
        return numArr[RangesKt.random(ArraysKt.getIndices(numArr), Random.Default)].intValue();
    }

    private final int getRandomRoadRepairTrashImage() {
        Integer[] numArr = {Integer.valueOf(R.drawable.fishing_road_repair)};
        return numArr[RangesKt.random(ArraysKt.getIndices(numArr), Random.Default)].intValue();
    }

    private final int getRandomRanchImage() {
        Integer[] numArr = {Integer.valueOf(R.drawable.fishing_ranch_1)};
        return numArr[RangesKt.random(ArraysKt.getIndices(numArr), Random.Default)].intValue();
    }

    private final int getRandomRanchTrashImage() {
        Integer[] numArr = {Integer.valueOf(R.drawable.fishing_ranch_trash_1), Integer.valueOf(R.drawable.fishing_ranch_trash_2)};
        return numArr[RangesKt.random(ArraysKt.getIndices(numArr), Random.Default)].intValue();
    }

    private final int getRandomSpaceImage() {
        Integer[] numArr = {Integer.valueOf(R.drawable.fishing_space_one)};
        return numArr[RangesKt.random(ArraysKt.getIndices(numArr), Random.Default)].intValue();
    }

    private final int getRandomHalloweenImage() {
        Integer[] numArr = {Integer.valueOf(R.drawable.fishing_halloween1), Integer.valueOf(R.drawable.fishing_halloween2), Integer.valueOf(R.drawable.fishing_halloween8), Integer.valueOf(R.drawable.fishing_halloween9), Integer.valueOf(R.drawable.fishing_halloween10)};
        return numArr[RangesKt.random(ArraysKt.getIndices(numArr), Random.Default)].intValue();
    }

    private final int getRandomHalloweenTrashIImage() {
        Integer[] numArr = {Integer.valueOf(R.drawable.fishing_halloween3), Integer.valueOf(R.drawable.fishing_halloween4), Integer.valueOf(R.drawable.fishing_halloween5), Integer.valueOf(R.drawable.fishing_halloween6), Integer.valueOf(R.drawable.fishing_halloween7)};
        return numArr[RangesKt.random(ArraysKt.getIndices(numArr), Random.Default)].intValue();
    }

    private final int getRandomSpaceTrashImage() {
        Integer[] numArr = {Integer.valueOf(R.drawable.fishing_space_trash_one), Integer.valueOf(R.drawable.fishing_space_trash_two)};
        return numArr[RangesKt.random(ArraysKt.getIndices(numArr), Random.Default)].intValue();
    }

    private final int getRandomNewYearItem() {
        Integer[] numArr = {Integer.valueOf(R.drawable.fishing_new_year1)};
        return numArr[RangesKt.random(ArraysKt.getIndices(numArr), Random.Default)].intValue();
    }

    private final int getRandomNewYearTrash() {
        Integer[] numArr = {Integer.valueOf(R.drawable.fishing_new_year_trash1), Integer.valueOf(R.drawable.fishing_new_year_trash2)};
        return numArr[RangesKt.random(ArraysKt.getIndices(numArr), Random.Default)].intValue();
    }

    private final int getComputerClosedFolderImage() {
        return R.drawable.fishing_computer_element_two;
    }

    private final int getRandomMailItem() {
        return R.drawable.fishing_mail_document;
    }

    private final int getNewYearMailItem() {
        return R.drawable.fishing_new_year_mail_document;
    }

    private final int getRandomMailTrash() {
        return R.drawable.fishing_mail_trash;
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (i == 0) {
            setItems((Companion.ScreenInfo) MapperKt.toModel(data, Companion.ScreenInfo.class));
        }
    }

    public final void playSound(int i) {
        this.soundPool.play(i, 1.0f, 1.0f, 0, 0, 1.0f);
    }

    @Override
    public void onRemovedFromStore(UIElementEvictionReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        releaseSoundPool();
        super.onRemovedFromStore(reason);
    }

    private final void releaseSoundPool() {
        if (this.isSoundPoolReleased) {
            return;
        }
        this.isSoundPoolReleased = true;
        this.soundPool.release();
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0003\f\r\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/minigames/fishing/FishingScreen$Companion;", "", "<init>", "()V", "RIGHT_ELEMENT", "", "TRASH_ELEMENT", "EMPTY_ELEMENT", "COMPUTER_GRID_HEIGHT_PERCENT", "", "COMPUTER_GRID_ASPECT_RATIO", "COMPUTER_GRID_VERTICAL_BIAS", "FishingId", "FishInfo", "ScreenInfo", "fishing"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/arizonagames/feature/minigames/fishing/FishingScreen$Companion$FishingId;", "", TtmlNode.ATTR_ID, "", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "FISH", "FACTORY", "FARM", "SEARCH_DOCS", "ROAD_REPAIR", "RANCH", "SPACE", "HALLOWEEN", "NEW_YEAR", "COMPUTER", "MAIL", "NEW_YEAR_MAIL", "fishing"}, k = 1, mv = {2, 4, 0}, xi = 48)
        private static final class FishingId {
            private static final EnumEntries $ENTRIES;
            private static final FishingId[] $VALUES;
            private final int id;
            public static final FishingId FISH = new FishingId("FISH", 0, 0);
            public static final FishingId FACTORY = new FishingId("FACTORY", 1, 1);
            public static final FishingId FARM = new FishingId("FARM", 2, 2);
            public static final FishingId SEARCH_DOCS = new FishingId("SEARCH_DOCS", 3, 3);
            public static final FishingId ROAD_REPAIR = new FishingId("ROAD_REPAIR", 4, 4);
            public static final FishingId RANCH = new FishingId("RANCH", 5, 5);
            public static final FishingId SPACE = new FishingId("SPACE", 6, 6);
            public static final FishingId HALLOWEEN = new FishingId("HALLOWEEN", 7, 7);
            public static final FishingId NEW_YEAR = new FishingId("NEW_YEAR", 8, 8);
            public static final FishingId COMPUTER = new FishingId("COMPUTER", 9, 9);
            public static final FishingId MAIL = new FishingId("MAIL", 10, 10);
            public static final FishingId NEW_YEAR_MAIL = new FishingId("NEW_YEAR_MAIL", 11, 11);

            private static final FishingId[] $values() {
                return new FishingId[]{FISH, FACTORY, FARM, SEARCH_DOCS, ROAD_REPAIR, RANCH, SPACE, HALLOWEEN, NEW_YEAR, COMPUTER, MAIL, NEW_YEAR_MAIL};
            }

            public static EnumEntries<FishingId> getEntries() {
                return $ENTRIES;
            }

            public static FishingId valueOf(String str) {
                return (FishingId) Enum.valueOf(FishingId.class, str);
            }

            public static FishingId[] values() {
                return (FishingId[]) $VALUES.clone();
            }

            private FishingId(String str, int i, int i2) {
                this.id = i2;
            }

            public final int getId() {
                return this.id;
            }

            static {
                FishingId[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J1\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006 "}, d2 = {"Lcom/arizonagames/feature/minigames/fishing/FishingScreen$Companion$FishInfo;", "", TtmlNode.ATTR_ID, "", "type", "", "img", "isPressed", "", "<init>", "(ILjava/lang/String;IZ)V", "getId", "()I", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getImg", "setImg", "(I)V", "()Z", "setPressed", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "fishing"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class FishInfo {
            private final int id;
            private int img;
            private boolean isPressed;
            private String type;

            public static FishInfo copy$default(FishInfo fishInfo, int i, String str, int i2, boolean z, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i = fishInfo.id;
                }
                if ((i3 & 2) != 0) {
                    str = fishInfo.type;
                }
                if ((i3 & 4) != 0) {
                    i2 = fishInfo.img;
                }
                if ((i3 & 8) != 0) {
                    z = fishInfo.isPressed;
                }
                return fishInfo.copy(i, str, i2, z);
            }

            public final int component1() {
                return this.id;
            }

            public final String component2() {
                return this.type;
            }

            public final int component3() {
                return this.img;
            }

            public final boolean component4() {
                return this.isPressed;
            }

            public final FishInfo copy(int i, String type, int i2, boolean z) {
                Intrinsics.checkNotNullParameter(type, "type");
                return new FishInfo(i, type, i2, z);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof FishInfo) {
                    FishInfo fishInfo = (FishInfo) obj;
                    return this.id == fishInfo.id && Intrinsics.areEqual(this.type, fishInfo.type) && this.img == fishInfo.img && this.isPressed == fishInfo.isPressed;
                }
                return false;
            }

            public int hashCode() {
                return (((((Integer.hashCode(this.id) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.img)) * 31) + Boolean.hashCode(this.isPressed);
            }

            public String toString() {
                int i = this.id;
                String str = this.type;
                int i2 = this.img;
                return "FishInfo(id=" + i + ", type=" + str + ", img=" + i2 + ", isPressed=" + this.isPressed + ")";
            }

            public FishInfo(int i, String type, int i2, boolean z) {
                Intrinsics.checkNotNullParameter(type, "type");
                this.id = i;
                this.type = type;
                this.img = i2;
                this.isPressed = z;
            }

            public FishInfo(int i, String str, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this(i, str, i2, (i3 & 8) != 0 ? false : z);
            }

            public final int getId() {
                return this.id;
            }

            public final String getType() {
                return this.type;
            }

            public final void setType(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.type = str;
            }

            public final int getImg() {
                return this.img;
            }

            public final void setImg(int i) {
                this.img = i;
            }

            public final boolean isPressed() {
                return this.isPressed;
            }

            public final void setPressed(boolean z) {
                this.isPressed = z;
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/arizonagames/feature/minigames/fishing/FishingScreen$Companion$ScreenInfo;", "", "name", "", "desc", "itemsCount", "", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "getName", "()Ljava/lang/String;", "getDesc", "getItemsCount", "()I", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "fishing"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class ScreenInfo {
            private final String desc;
            private final int itemsCount;
            private final String name;
            private final int type;

            public static ScreenInfo copy$default(ScreenInfo screenInfo, String str, String str2, int i, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = screenInfo.name;
                }
                if ((i3 & 2) != 0) {
                    str2 = screenInfo.desc;
                }
                if ((i3 & 4) != 0) {
                    i = screenInfo.itemsCount;
                }
                if ((i3 & 8) != 0) {
                    i2 = screenInfo.type;
                }
                return screenInfo.copy(str, str2, i, i2);
            }

            public final String component1() {
                return this.name;
            }

            public final String component2() {
                return this.desc;
            }

            public final int component3() {
                return this.itemsCount;
            }

            public final int component4() {
                return this.type;
            }

            public final ScreenInfo copy(String name, String desc, int i, int i2) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(desc, "desc");
                return new ScreenInfo(name, desc, i, i2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof ScreenInfo) {
                    ScreenInfo screenInfo = (ScreenInfo) obj;
                    return Intrinsics.areEqual(this.name, screenInfo.name) && Intrinsics.areEqual(this.desc, screenInfo.desc) && this.itemsCount == screenInfo.itemsCount && this.type == screenInfo.type;
                }
                return false;
            }

            public int hashCode() {
                return (((((this.name.hashCode() * 31) + this.desc.hashCode()) * 31) + Integer.hashCode(this.itemsCount)) * 31) + Integer.hashCode(this.type);
            }

            public String toString() {
                String str = this.name;
                String str2 = this.desc;
                int i = this.itemsCount;
                return "ScreenInfo(name=" + str + ", desc=" + str2 + ", itemsCount=" + i + ", type=" + this.type + ")";
            }

            public ScreenInfo(String name, String desc, int i, int i2) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(desc, "desc");
                this.name = name;
                this.desc = desc;
                this.itemsCount = i;
                this.type = i2;
            }

            public final String getDesc() {
                return this.desc;
            }

            public final int getItemsCount() {
                return this.itemsCount;
            }

            public final String getName() {
                return this.name;
            }

            public final int getType() {
                return this.type;
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/minigames/fishing/FishingScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "fishing"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.ARIZONA_FISHING);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new FishingScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }
}

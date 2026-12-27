package com.arizonagames.feature.arizona.santachase;

import android.app.Activity;
import android.content.Context;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import com.arizonagames.feature.arizona.santachase.databinding.SantaChaseIntroScreenBinding;
import io.appmetrica.analytics.impl.M2;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\u0018\u0000 !2\u00020\u0001:\u0003\u001f !B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u0016J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\u0016\u0010\u0016\u001a\u00020\u00052\f\b\u0001\u0010\u0017\u001a\u00020\u0005:\u0002\b\u0018H\u0002J\u0016\u0010\u0019\u001a\u00020\u001a2\f\b\u0001\u0010\u0017\u001a\u00020\u0005:\u0002\b\u001bH\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/arizonagames/feature/arizona/santachase/SantaChaseIntroScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "binding", "Lcom/arizonagames/feature/arizona/santachase/databinding/SantaChaseIntroScreenBinding;", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "onBackendMessageHandled", "", "data", "", "subId", "bindRole", "role", "Lcom/arizonagames/feature/arizona/santachase/SantaChaseRole;", "placeMoonBlock", "color", "res", "Landroidx/annotation/ColorRes;", "dimen", "", "Landroidx/annotation/DimenRes;", "highlightAccents", "", "source", "RoleStyle", "Spawner", "Companion", "santa-chase-intro"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SantaChaseIntroScreen extends SAMPUIElement {
    @Deprecated
    public static final String ANNOTATION_ACCENT = "accent";
    @Deprecated
    public static final String ANNOTATION_KEY = "type";
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final int HORIZONTAL = 0;
    @Deprecated
    public static final float MOON_BG_HEIGHT = 924.0f;
    @Deprecated
    public static final float MOON_BG_WIDTH = 2000.0f;
    @Deprecated
    public static final float MOON_PANEL_BOTTOM = 880.0f;
    @Deprecated
    public static final float MOON_PANEL_LEFT = 111.0f;
    @Deprecated
    public static final float MOON_PANEL_RIGHT = 1889.0f;
    @Deprecated
    public static final float MOON_PANEL_TOP = 677.0f;
    @Deprecated
    public static final int SHADE_BOTTOM_ALPHA = 242;
    @Deprecated
    public static final int SHADE_MIDDLE_ALPHA = 179;
    @Deprecated
    public static final int VERTICAL = 90;
    private final SantaChaseIntroScreenBinding binding;
    private final Context context;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SantaChaseRole.values().length];
            try {
                iArr[SantaChaseRole.MOON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SantaChaseRole.SANTA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SantaChaseRole.CATCHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SantaChaseIntroScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        SantaChaseIntroScreenBinding inflate = SantaChaseIntroScreenBinding.inflate(targetActivity.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.context = inflate.getRoot().getContext();
        FrameLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        SAMPUIElement.addViewToConstraintLayout$default(this, root, -1, -1, false, 8, null);
        inflate.santaChaseIntroText.setShadowLayer(dimen(ru.mrlargha.commonui.R.dimen._2sdp), 0.0f, dimen(ru.mrlargha.commonui.R.dimen._0_28sdp), color(R.color.santa_chase_intro_text_shadow));
        inflate.getRoot().addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                SantaChaseIntroScreen._init_$lambda$0(SantaChaseIntroScreen.this, view, i2, i3, i4, i5, i6, i7, i8, i9);
            }
        });
        bindRole(SantaChaseRole.SANTA);
    }

    static final void _init_$lambda$0(final SantaChaseIntroScreen santaChaseIntroScreen, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
            return;
        }
        santaChaseIntroScreen.binding.getRoot().post(new Runnable() {
            @Override
            public final void run() {
                SantaChaseIntroScreen.lambda$0$placeMoonBlock(SantaChaseIntroScreen.this);
            }
        });
    }

    static final void lambda$0$placeMoonBlock(SantaChaseIntroScreen santaChaseIntroScreen) {
        Intrinsics.checkNotNullParameter(santaChaseIntroScreen, "<this>");
        santaChaseIntroScreen.placeMoonBlock();
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        SantaChaseRole fromPayload;
        Intrinsics.checkNotNullParameter(data, "data");
        if (i != 0 || (fromPayload = SantaChaseRole.Companion.fromPayload(data)) == null) {
            return;
        }
        bindRole(fromPayload);
    }

    private final void bindRole(SantaChaseRole santaChaseRole) {
        RoleStyle roleStyle;
        boolean z = santaChaseRole == SantaChaseRole.MOON;
        CustomCardView santaChaseIntroTopShade = this.binding.santaChaseIntroTopShade;
        Intrinsics.checkNotNullExpressionValue(santaChaseIntroTopShade, "santaChaseIntroTopShade");
        santaChaseIntroTopShade.setVisibility(!z ? 0 : 8);
        CustomCardView santaChaseIntroBottomShade = this.binding.santaChaseIntroBottomShade;
        Intrinsics.checkNotNullExpressionValue(santaChaseIntroBottomShade, "santaChaseIntroBottomShade");
        santaChaseIntroBottomShade.setVisibility(!z ? 0 : 8);
        ImageView santaChaseIntroLogo = this.binding.santaChaseIntroLogo;
        Intrinsics.checkNotNullExpressionValue(santaChaseIntroLogo, "santaChaseIntroLogo");
        santaChaseIntroLogo.setVisibility(!z ? 0 : 8);
        LinearLayout santaChaseIntroRoleBlock = this.binding.santaChaseIntroRoleBlock;
        Intrinsics.checkNotNullExpressionValue(santaChaseIntroRoleBlock, "santaChaseIntroRoleBlock");
        santaChaseIntroRoleBlock.setVisibility(!z ? 0 : 8);
        LinearLayout santaChaseIntroMoonBlock = this.binding.santaChaseIntroMoonBlock;
        Intrinsics.checkNotNullExpressionValue(santaChaseIntroMoonBlock, "santaChaseIntroMoonBlock");
        santaChaseIntroMoonBlock.setVisibility(z ? 0 : 8);
        int i = WhenMappings.$EnumSwitchMapping$0[santaChaseRole.ordinal()];
        if (i == 1) {
            this.binding.santaChaseIntroBackground.setImageResource(R.drawable.santa_chase_intro_bg_moon);
            return;
        }
        if (i == 2) {
            roleStyle = new RoleStyle(R.drawable.santa_chase_intro_bg_santa, R.string.santa_chase_intro_santa_title, R.string.santa_chase_intro_santa_text, R.color.santa_chase_intro_santa_accent, R.color.santa_chase_intro_santa_glow, R.color.santa_chase_intro_santa_line_edge, R.color.santa_chase_intro_santa_shade);
        } else if (i != 3) {
            throw new NoWhenBranchMatchedException();
        } else {
            roleStyle = new RoleStyle(R.drawable.santa_chase_intro_bg_catcher, R.string.santa_chase_intro_catcher_title, R.string.santa_chase_intro_catcher_text, R.color.santa_chase_intro_catcher_accent, R.color.santa_chase_intro_catcher_glow, R.color.santa_chase_intro_catcher_line_edge, R.color.santa_chase_intro_catcher_shade);
        }
        int color = color(roleStyle.getAccent());
        int color2 = color(roleStyle.getLineEdge());
        int color3 = color(roleStyle.getShade());
        this.binding.santaChaseIntroBackground.setImageResource(roleStyle.getBackground());
        this.binding.santaChaseIntroTitle.setText(roleStyle.getTitle());
        this.binding.santaChaseIntroTitle.setShadowLayer(dimen(ru.mrlargha.commonui.R.dimen._10sdp), 0.0f, 0.0f, color(roleStyle.getGlow()));
        CustomCardView santaChaseIntroLine = this.binding.santaChaseIntroLine;
        Intrinsics.checkNotNullExpressionValue(santaChaseIntroLine, "santaChaseIntroLine");
        CustomCardView.setBackground$default(santaChaseIntroLine, new int[]{color2, color, color2}, 0, null, 4, null);
        CustomCardView santaChaseIntroBottomShade2 = this.binding.santaChaseIntroBottomShade;
        Intrinsics.checkNotNullExpressionValue(santaChaseIntroBottomShade2, "santaChaseIntroBottomShade");
        CustomCardView.setBackground$default(santaChaseIntroBottomShade2, new int[]{ColorUtils.setAlphaComponent(color3, 0), ColorUtils.setAlphaComponent(color3, 179), ColorUtils.setAlphaComponent(color3, SHADE_BOTTOM_ALPHA)}, 90, null, 4, null);
        TextView textView = this.binding.santaChaseIntroText;
        CharSequence text = this.context.getText(roleStyle.getText());
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        textView.setText(highlightAccents(text, color));
    }

    private final void placeMoonBlock() {
        int width = this.binding.getRoot().getWidth();
        int height = this.binding.getRoot().getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        float f = width;
        float f2 = height;
        float max = Math.max(f / 2000.0f, f2 / 924.0f);
        float f3 = (f - (2000.0f * max)) / 2.0f;
        float f4 = (f2 - (924.0f * max)) / 2.0f;
        float coerceAtLeast = RangesKt.coerceAtLeast((111.0f * max) + f3, 0.0f);
        float coerceAtMost = RangesKt.coerceAtMost(f3 + (1889.0f * max), f);
        LinearLayout santaChaseIntroMoonBlock = this.binding.santaChaseIntroMoonBlock;
        Intrinsics.checkNotNullExpressionValue(santaChaseIntroMoonBlock, "santaChaseIntroMoonBlock");
        LinearLayout linearLayout = santaChaseIntroMoonBlock;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        FrameLayout.LayoutParams layoutParams3 = layoutParams2;
        layoutParams3.width = (int) (coerceAtMost - coerceAtLeast);
        layoutParams3.height = (int) (203.0f * max);
        layoutParams3.leftMargin = (int) coerceAtLeast;
        layoutParams3.topMargin = (int) (f4 + (max * 677.0f));
        linearLayout.setLayoutParams(layoutParams2);
    }

    private final int color(int i) {
        return ContextCompat.getColor(this.context, i);
    }

    private final float dimen(int i) {
        return this.context.getResources().getDimension(i);
    }

    private final CharSequence highlightAccents(CharSequence charSequence, int i) {
        Spanned spanned = charSequence instanceof Spanned ? (Spanned) charSequence : null;
        if (spanned == null) {
            return charSequence;
        }
        SpannableString spannableString = new SpannableString(spanned);
        Object[] spans = spanned.getSpans(0, spanned.length(), Annotation.class);
        Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
        ArrayList<Annotation> arrayList = new ArrayList();
        for (Object obj : spans) {
            Annotation annotation = (Annotation) obj;
            if (Intrinsics.areEqual(annotation.getKey(), "type") && Intrinsics.areEqual(annotation.getValue(), ANNOTATION_ACCENT)) {
                arrayList.add(obj);
            }
        }
        for (Annotation annotation2 : arrayList) {
            spannableString.setSpan(new ForegroundColorSpan(i), spanned.getSpanStart(annotation2), spanned.getSpanEnd(annotation2), 33);
        }
        return spannableString;
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001Bi\u0012\f\b\u0001\u0010\u0002\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0005\u001a\u00020\u0003:\u0002\b\u0006\u0012\f\b\u0001\u0010\u0007\u001a\u00020\u0003:\u0002\b\u0006\u0012\f\b\u0001\u0010\b\u001a\u00020\u0003:\u0002\b\t\u0012\f\b\u0001\u0010\n\u001a\u00020\u0003:\u0002\b\t\u0012\f\b\u0001\u0010\u000b\u001a\u00020\u0003:\u0002\b\t\u0012\f\b\u0001\u0010\f\u001a\u00020\u0003:\u0002\b\t¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003Jk\u0010\u001e\u001a\u00020\u00002\f\b\u0003\u0010\u0002\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0005\u001a\u00020\u0003:\u0002\b\u00062\f\b\u0003\u0010\u0007\u001a\u00020\u0003:\u0002\b\u00062\f\b\u0003\u0010\b\u001a\u00020\u0003:\u0002\b\t2\f\b\u0003\u0010\n\u001a\u00020\u0003:\u0002\b\t2\f\b\u0003\u0010\u000b\u001a\u00020\u0003:\u0002\b\t2\f\b\u0003\u0010\f\u001a\u00020\u0003:\u0002\b\tHÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001b\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u001b\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u001b\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u001b\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u001b\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006%"}, d2 = {"Lcom/arizonagames/feature/arizona/santachase/SantaChaseIntroScreen$RoleStyle;", "", M2.g, "", "Landroidx/annotation/DrawableRes;", "title", "Landroidx/annotation/StringRes;", "text", SantaChaseIntroScreen.ANNOTATION_ACCENT, "Landroidx/annotation/ColorRes;", "glow", "lineEdge", "shade", "<init>", "(IIIIIII)V", "getBackground", "()I", "getTitle", "getText", "getAccent", "getGlow", "getLineEdge", "getShade", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "santa-chase-intro"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class RoleStyle {
        private final int accent;
        private final int background;
        private final int glow;
        private final int lineEdge;
        private final int shade;
        private final int text;
        private final int title;

        public static RoleStyle copy$default(RoleStyle roleStyle, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i = roleStyle.background;
            }
            if ((i8 & 2) != 0) {
                i2 = roleStyle.title;
            }
            if ((i8 & 4) != 0) {
                i3 = roleStyle.text;
            }
            if ((i8 & 8) != 0) {
                i4 = roleStyle.accent;
            }
            if ((i8 & 16) != 0) {
                i5 = roleStyle.glow;
            }
            if ((i8 & 32) != 0) {
                i6 = roleStyle.lineEdge;
            }
            if ((i8 & 64) != 0) {
                i7 = roleStyle.shade;
            }
            int i9 = i6;
            int i10 = i7;
            int i11 = i5;
            int i12 = i3;
            return roleStyle.copy(i, i2, i12, i4, i11, i9, i10);
        }

        public final int component1() {
            return this.background;
        }

        public final int component2() {
            return this.title;
        }

        public final int component3() {
            return this.text;
        }

        public final int component4() {
            return this.accent;
        }

        public final int component5() {
            return this.glow;
        }

        public final int component6() {
            return this.lineEdge;
        }

        public final int component7() {
            return this.shade;
        }

        public final RoleStyle copy(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
            return new RoleStyle(i, i2, i3, i4, i5, i6, i7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof RoleStyle) {
                RoleStyle roleStyle = (RoleStyle) obj;
                return this.background == roleStyle.background && this.title == roleStyle.title && this.text == roleStyle.text && this.accent == roleStyle.accent && this.glow == roleStyle.glow && this.lineEdge == roleStyle.lineEdge && this.shade == roleStyle.shade;
            }
            return false;
        }

        public int hashCode() {
            return (((((((((((Integer.hashCode(this.background) * 31) + Integer.hashCode(this.title)) * 31) + Integer.hashCode(this.text)) * 31) + Integer.hashCode(this.accent)) * 31) + Integer.hashCode(this.glow)) * 31) + Integer.hashCode(this.lineEdge)) * 31) + Integer.hashCode(this.shade);
        }

        public String toString() {
            int i = this.background;
            int i2 = this.title;
            int i3 = this.text;
            int i4 = this.accent;
            int i5 = this.glow;
            int i6 = this.lineEdge;
            return "RoleStyle(background=" + i + ", title=" + i2 + ", text=" + i3 + ", accent=" + i4 + ", glow=" + i5 + ", lineEdge=" + i6 + ", shade=" + this.shade + ")";
        }

        public RoleStyle(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
            this.background = i;
            this.title = i2;
            this.text = i3;
            this.accent = i4;
            this.glow = i5;
            this.lineEdge = i6;
            this.shade = i7;
        }

        public final int getBackground() {
            return this.background;
        }

        public final int getTitle() {
            return this.title;
        }

        public final int getText() {
            return this.text;
        }

        public final int getAccent() {
            return this.accent;
        }

        public final int getGlow() {
            return this.glow;
        }

        public final int getLineEdge() {
            return this.lineEdge;
        }

        public final int getShade() {
            return this.shade;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/arizona/santachase/SantaChaseIntroScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "santa-chase-intro"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.ARIZONA_SANTA_CHASE_INTRO);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new SantaChaseIntroScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/arizonagames/feature/arizona/santachase/SantaChaseIntroScreen$Companion;", "", "<init>", "()V", "ANNOTATION_KEY", "", "ANNOTATION_ACCENT", "MOON_BG_WIDTH", "", "MOON_BG_HEIGHT", "MOON_PANEL_LEFT", "MOON_PANEL_RIGHT", "MOON_PANEL_TOP", "MOON_PANEL_BOTTOM", "HORIZONTAL", "", "VERTICAL", "SHADE_MIDDLE_ALPHA", "SHADE_BOTTOM_ALPHA", "santa-chase-intro"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

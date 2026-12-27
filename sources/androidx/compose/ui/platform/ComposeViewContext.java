package androidx.compose.ui.platform;

import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.HostDefaultProviderKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.runtime.tooling.CompositionData;
import androidx.compose.runtime.tooling.InspectionTablesKt;
import androidx.compose.ui.ComposeUiFlags;
import androidx.compose.ui.MediaQueryKt;
import androidx.compose.ui.R;
import androidx.compose.ui.UiMediaScope;
import androidx.compose.ui.adaptive.MediaQuery_androidKt;
import androidx.compose.ui.graphics.CanvasHolder;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.res.ImageVectorCache;
import androidx.compose.ui.res.ResourceIdCache;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyResolver_androidKt;
import androidx.compose.ui.unit.AndroidDensity_androidKt;
import androidx.compose.ui.unit.IntSize;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.savedstate.compose.LocalSavedStateRegistryOwnerKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
@Metadata(d1 = {"\u0000ß\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001g\b\u0007\u0018\u00002\u00020\u0001BG\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010B;\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0011J\r\u0010i\u001a\u00020jH\u0000¢\u0006\u0002\bkJ\r\u0010l\u001a\u00020jH\u0000¢\u0006\u0002\bmJ\b\u0010n\u001a\u00020jH\u0002J\b\u0010o\u001a\u00020jH\u0002J\u0015\u0010p\u001a\u00020j2\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0002\bqJ:\u0010r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fJ*\u0010s\u001a\u00020j2\u0006\u0010t\u001a\u00020u2\u0011\u0010v\u001a\r\u0012\u0004\u0012\u00020j0d¢\u0006\u0002\bwH\u0001¢\u0006\u0004\bx\u0010yR\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\t\u001a\u00020\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001dX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020!X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020%0'X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020+X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020/X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0014\u00102\u001a\u000203X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0014\u00106\u001a\u000207X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u001a\u0010:\u001a\u00020;X\u0080\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020A0'X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010)R\u0014\u0010C\u001a\u00020DX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0014\u0010G\u001a\u00020HX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0014\u0010K\u001a\u00020LX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0014\u0010O\u001a\u00020PX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u0014\u0010S\u001a\u00020TX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u0010VR \u0010Y\u001a\u00020X2\u0006\u0010W\u001a\u00020X8\u0001@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u001e\u0010\\\u001a\u00020]8\u0001X\u0080\u000e¢\u0006\u0010\n\u0002\u0010b\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u0014\u0010c\u001a\b\u0012\u0004\u0012\u00020e0dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010f\u001a\u00020gX\u0082\u0004¢\u0006\u0004\n\u0002\u0010h¨\u0006z"}, d2 = {"Landroidx/compose/ui/platform/ComposeViewContext;", "", "composeViewContext", "view", "Landroid/view/View;", "compositionContext", "Landroidx/compose/runtime/CompositionContext;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "savedStateRegistryOwner", "Landroidx/savedstate/SavedStateRegistryOwner;", "viewModelStoreOwner", "Landroidx/lifecycle/ViewModelStoreOwner;", "matchesContext", "", "<init>", "(Landroidx/compose/ui/platform/ComposeViewContext;Landroid/view/View;Landroidx/compose/runtime/CompositionContext;Landroidx/lifecycle/LifecycleOwner;Landroidx/savedstate/SavedStateRegistryOwner;Landroidx/lifecycle/ViewModelStoreOwner;Z)V", "(Landroid/view/View;Landroidx/compose/runtime/CompositionContext;Landroidx/lifecycle/LifecycleOwner;Landroidx/savedstate/SavedStateRegistryOwner;Landroidx/lifecycle/ViewModelStoreOwner;)V", "getView$ui", "()Landroid/view/View;", "getCompositionContext$ui", "()Landroidx/compose/runtime/CompositionContext;", "getLifecycleOwner$ui", "()Landroidx/lifecycle/LifecycleOwner;", "getSavedStateRegistryOwner$ui", "()Landroidx/savedstate/SavedStateRegistryOwner;", "getViewModelStoreOwner$ui", "()Landroidx/lifecycle/ViewModelStoreOwner;", "imageVectorCache", "Landroidx/compose/ui/res/ImageVectorCache;", "getImageVectorCache$ui", "()Landroidx/compose/ui/res/ImageVectorCache;", "resourceIdCache", "Landroidx/compose/ui/res/ResourceIdCache;", "getResourceIdCache$ui", "()Landroidx/compose/ui/res/ResourceIdCache;", "currentConfiguration", "Landroid/content/res/Configuration;", "configuration", "Landroidx/compose/runtime/MutableState;", "getConfiguration$ui", "()Landroidx/compose/runtime/MutableState;", "accessibilityManager", "Landroidx/compose/ui/platform/AndroidAccessibilityManager;", "getAccessibilityManager$ui", "()Landroidx/compose/ui/platform/AndroidAccessibilityManager;", "uriHandler", "Landroidx/compose/ui/platform/AndroidUriHandler;", "getUriHandler$ui", "()Landroidx/compose/ui/platform/AndroidUriHandler;", "clipboardManager", "Landroidx/compose/ui/platform/AndroidClipboardManager;", "getClipboardManager$ui", "()Landroidx/compose/ui/platform/AndroidClipboardManager;", "clipboard", "Landroidx/compose/ui/platform/AndroidClipboard;", "getClipboard$ui", "()Landroidx/compose/ui/platform/AndroidClipboard;", "fontLoader", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "getFontLoader$ui$annotations", "()V", "getFontLoader$ui", "()Landroidx/compose/ui/text/font/Font$ResourceLoader;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "getFontFamilyResolver$ui", "hapticFeedback", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "getHapticFeedback$ui", "()Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "viewConfiguration", "Landroidx/compose/ui/platform/AndroidViewConfiguration;", "getViewConfiguration$ui", "()Landroidx/compose/ui/platform/AndroidViewConfiguration;", "sharedDrawScope", "Landroidx/compose/ui/node/LayoutNodeDrawScope;", "getSharedDrawScope$ui", "()Landroidx/compose/ui/node/LayoutNodeDrawScope;", "windowInfo", "Landroidx/compose/ui/platform/LazyWindowInfo;", "getWindowInfo$ui", "()Landroidx/compose/ui/platform/LazyWindowInfo;", "canvasHolder", "Landroidx/compose/ui/graphics/CanvasHolder;", "getCanvasHolder$ui", "()Landroidx/compose/ui/graphics/CanvasHolder;", "value", "", "viewCount", "getViewCount$ui", "()I", "testWindowSize", "Landroidx/compose/ui/unit/IntSize;", "getTestWindowSize-YbymL2g$ui", "()J", "setTestWindowSize-ozmzZPI$ui", "(J)V", "J", "calculateWindowSizeLambda", "Lkotlin/Function0;", "Landroidx/compose/ui/platform/DerivedSize;", "callback", "androidx/compose/ui/platform/ComposeViewContext$callback$1", "Landroidx/compose/ui/platform/ComposeViewContext$callback$1;", "incrementViewCount", "", "incrementViewCount$ui", "decrementViewCount", "decrementViewCount$ui", "startObserving", "stopObserving", "onConfigurationChanged", "onConfigurationChanged$ui", "copy", "ProvideCompositionLocals", "owner", "Landroidx/compose/ui/platform/AndroidComposeView;", FirebaseAnalytics.Param.CONTENT, "Landroidx/compose/runtime/Composable;", "ProvideCompositionLocals$ui", "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ComposeViewContext {
    public static final int $stable = 8;
    private final AndroidAccessibilityManager accessibilityManager;
    private final Function0<DerivedSize> calculateWindowSizeLambda;
    private final ComposeViewContext$callback$1 callback;
    private final CanvasHolder canvasHolder;
    private final AndroidClipboard clipboard;
    private final AndroidClipboardManager clipboardManager;
    private final CompositionContext compositionContext;
    private final MutableState<Configuration> configuration;
    private final Configuration currentConfiguration;
    private final MutableState<FontFamily.Resolver> fontFamilyResolver;
    private final Font.ResourceLoader fontLoader;
    private final HapticFeedback hapticFeedback;
    private final ImageVectorCache imageVectorCache;
    private final LifecycleOwner lifecycleOwner;
    private final ResourceIdCache resourceIdCache;
    private final SavedStateRegistryOwner savedStateRegistryOwner;
    private final LayoutNodeDrawScope sharedDrawScope;
    private long testWindowSize;
    private final AndroidUriHandler uriHandler;
    private final View view;
    private final AndroidViewConfiguration viewConfiguration;
    private int viewCount;
    private final ViewModelStoreOwner viewModelStoreOwner;
    private final LazyWindowInfo windowInfo;

    public static void getFontLoader$ui$annotations() {
    }

    private ComposeViewContext(ComposeViewContext composeViewContext, View view, CompositionContext compositionContext, LifecycleOwner lifecycleOwner, SavedStateRegistryOwner savedStateRegistryOwner, ViewModelStoreOwner viewModelStoreOwner, boolean z) {
        ImageVectorCache imageVectorCache;
        ResourceIdCache resourceIdCache;
        Configuration configuration;
        MutableState<Configuration> mutableStateOf$default;
        AndroidAccessibilityManager androidAccessibilityManager;
        AndroidUriHandler androidUriHandler;
        AndroidClipboardManager androidClipboardManager;
        AndroidClipboard androidClipboard;
        AndroidFontResourceLoader androidFontResourceLoader;
        MutableState<FontFamily.Resolver> mutableStateOf;
        PlatformHapticFeedback platformHapticFeedback;
        AndroidViewConfiguration androidViewConfiguration;
        LayoutNodeDrawScope layoutNodeDrawScope;
        CanvasHolder canvasHolder;
        this.view = view;
        this.compositionContext = compositionContext;
        this.lifecycleOwner = lifecycleOwner;
        this.savedStateRegistryOwner = savedStateRegistryOwner;
        this.viewModelStoreOwner = viewModelStoreOwner;
        if (z) {
            Intrinsics.checkNotNull(composeViewContext);
            imageVectorCache = composeViewContext.imageVectorCache;
        } else {
            imageVectorCache = new ImageVectorCache();
        }
        this.imageVectorCache = imageVectorCache;
        this.resourceIdCache = (composeViewContext == null || (resourceIdCache = composeViewContext.resourceIdCache) == null) ? new ResourceIdCache() : resourceIdCache;
        if (z) {
            Intrinsics.checkNotNull(composeViewContext);
            configuration = composeViewContext.currentConfiguration;
        } else {
            configuration = new Configuration(view.getContext().getResources().getConfiguration());
        }
        this.currentConfiguration = configuration;
        if (!z) {
            mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new Configuration(configuration), null, 2, null);
        } else {
            Intrinsics.checkNotNull(composeViewContext);
            mutableStateOf$default = composeViewContext.configuration;
        }
        this.configuration = mutableStateOf$default;
        if (z) {
            Intrinsics.checkNotNull(composeViewContext);
            androidAccessibilityManager = composeViewContext.accessibilityManager;
        } else {
            androidAccessibilityManager = new AndroidAccessibilityManager(view.getContext());
        }
        this.accessibilityManager = androidAccessibilityManager;
        if (z) {
            Intrinsics.checkNotNull(composeViewContext);
            androidUriHandler = composeViewContext.uriHandler;
        } else {
            androidUriHandler = new AndroidUriHandler(view.getContext());
        }
        this.uriHandler = androidUriHandler;
        if (z) {
            Intrinsics.checkNotNull(composeViewContext);
            androidClipboardManager = composeViewContext.clipboardManager;
        } else {
            androidClipboardManager = new AndroidClipboardManager(view.getContext());
        }
        this.clipboardManager = androidClipboardManager;
        if (z) {
            Intrinsics.checkNotNull(composeViewContext);
            androidClipboard = composeViewContext.clipboard;
        } else {
            androidClipboard = new AndroidClipboard(androidClipboardManager);
        }
        this.clipboard = androidClipboard;
        if (z) {
            Intrinsics.checkNotNull(composeViewContext);
            androidFontResourceLoader = composeViewContext.fontLoader;
        } else {
            androidFontResourceLoader = new AndroidFontResourceLoader(view.getContext());
        }
        this.fontLoader = androidFontResourceLoader;
        if (z) {
            Intrinsics.checkNotNull(composeViewContext);
            mutableStateOf = composeViewContext.fontFamilyResolver;
        } else {
            mutableStateOf = SnapshotStateKt.mutableStateOf(FontFamilyResolver_androidKt.createFontFamilyResolver(view.getContext()), SnapshotStateKt.referentialEqualityPolicy());
        }
        this.fontFamilyResolver = mutableStateOf;
        if (view == (composeViewContext != null ? composeViewContext.view : null)) {
            platformHapticFeedback = composeViewContext.hapticFeedback;
        } else {
            platformHapticFeedback = new PlatformHapticFeedback(view);
        }
        this.hapticFeedback = platformHapticFeedback;
        if (z) {
            Intrinsics.checkNotNull(composeViewContext);
            androidViewConfiguration = composeViewContext.viewConfiguration;
        } else {
            androidViewConfiguration = new AndroidViewConfiguration(android.view.ViewConfiguration.get(view.getContext()));
        }
        this.viewConfiguration = androidViewConfiguration;
        this.sharedDrawScope = (composeViewContext == null || (layoutNodeDrawScope = composeViewContext.sharedDrawScope) == null) ? new LayoutNodeDrawScope(null, 1, null) : layoutNodeDrawScope;
        this.windowInfo = new LazyWindowInfo();
        this.canvasHolder = (composeViewContext == null || (canvasHolder = composeViewContext.canvasHolder) == null) ? new CanvasHolder() : canvasHolder;
        this.testWindowSize = IntSize.Companion.m8336getZeroYbymL2g();
        this.calculateWindowSizeLambda = new Function0<DerivedSize>() {
            {
                super(0);
            }

            @Override
            public final DerivedSize invoke() {
                if (IntSize.m8329equalsimpl0(ComposeViewContext.this.m7284getTestWindowSizeYbymL2g$ui(), IntSize.Companion.m8336getZeroYbymL2g())) {
                    return AndroidWindowInfo_androidKt.calculateWindowSize(ComposeViewContext.this.getView$ui());
                }
                return DerivedSize.Companion.m7295fromPxSizeviCIZxY(ComposeViewContext.this.m7284getTestWindowSizeYbymL2g$ui(), AndroidDensity_androidKt.Density(ComposeViewContext.this.getView$ui().getContext()));
            }
        };
        this.callback = new ComposeViewContext$callback$1(this);
    }

    public final View getView$ui() {
        return this.view;
    }

    public final CompositionContext getCompositionContext$ui() {
        return this.compositionContext;
    }

    public final LifecycleOwner getLifecycleOwner$ui() {
        return this.lifecycleOwner;
    }

    public final SavedStateRegistryOwner getSavedStateRegistryOwner$ui() {
        return this.savedStateRegistryOwner;
    }

    public final ViewModelStoreOwner getViewModelStoreOwner$ui() {
        return this.viewModelStoreOwner;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    ComposeViewContext(androidx.compose.ui.platform.ComposeViewContext r9, android.view.View r10, androidx.compose.runtime.CompositionContext r11, androidx.lifecycle.LifecycleOwner r12, androidx.savedstate.SavedStateRegistryOwner r13, androidx.lifecycle.ViewModelStoreOwner r14, boolean r15, int r16, kotlin.jvm.internal.DefaultConstructorMarker r17) {
        /*
            r8 = this;
            r0 = r16 & 64
            if (r0 == 0) goto L18
            if (r9 == 0) goto Lf
            android.view.View r15 = r9.view
            if (r15 == 0) goto Lf
            android.content.Context r15 = r15.getContext()
            goto L10
        Lf:
            r15 = 0
        L10:
            android.content.Context r0 = r10.getContext()
            boolean r15 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r0)
        L18:
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.ComposeViewContext.<init>(androidx.compose.ui.platform.ComposeViewContext, android.view.View, androidx.compose.runtime.CompositionContext, androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.lifecycle.ViewModelStoreOwner, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ComposeViewContext(android.view.View r7, androidx.compose.runtime.CompositionContext r8, androidx.lifecycle.LifecycleOwner r9, androidx.savedstate.SavedStateRegistryOwner r10, androidx.lifecycle.ViewModelStoreOwner r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
        /*
            r6 = this;
            r13 = r12 & 2
            if (r13 == 0) goto L10
            androidx.compose.runtime.CompositionContext r8 = androidx.compose.ui.platform.WindowRecomposer_androidKt.findViewTreeCompositionContext(r7)
            if (r8 != 0) goto L10
            androidx.compose.runtime.Recomposer r8 = androidx.compose.ui.platform.WindowRecomposer_androidKt.getWindowRecomposer(r7)
            androidx.compose.runtime.CompositionContext r8 = (androidx.compose.runtime.CompositionContext) r8
        L10:
            r2 = r8
            r8 = r12 & 4
            if (r8 == 0) goto L24
            androidx.lifecycle.LifecycleOwner r9 = androidx.lifecycle.ViewTreeLifecycleOwner.get(r7)
            if (r9 == 0) goto L1c
            goto L24
        L1c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Composed into a View which doesn't propagate ViewTreeLifecycleOwner!"
            r6.<init>(r7)
            throw r6
        L24:
            r3 = r9
            r8 = r12 & 8
            if (r8 == 0) goto L38
            androidx.savedstate.SavedStateRegistryOwner r10 = androidx.savedstate.ViewTreeSavedStateRegistryOwner.get(r7)
            if (r10 == 0) goto L30
            goto L38
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Composed into a View which doesn't propagate ViewTreeSavedStateRegistryOwner!"
            r6.<init>(r7)
            throw r6
        L38:
            r4 = r10
            r8 = r12 & 16
            if (r8 == 0) goto L41
            androidx.lifecycle.ViewModelStoreOwner r11 = androidx.lifecycle.ViewTreeViewModelStoreOwner.get(r7)
        L41:
            r0 = r6
            r1 = r7
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.ComposeViewContext.<init>(android.view.View, androidx.compose.runtime.CompositionContext, androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.lifecycle.ViewModelStoreOwner, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public ComposeViewContext(View view, CompositionContext compositionContext, LifecycleOwner lifecycleOwner, SavedStateRegistryOwner savedStateRegistryOwner, ViewModelStoreOwner viewModelStoreOwner) {
        this(ComposeView_androidKt.findViewTreeComposeViewContext(view), view, compositionContext, lifecycleOwner, savedStateRegistryOwner, viewModelStoreOwner, false, 64, null);
    }

    public final ImageVectorCache getImageVectorCache$ui() {
        return this.imageVectorCache;
    }

    public final ResourceIdCache getResourceIdCache$ui() {
        return this.resourceIdCache;
    }

    public final MutableState<Configuration> getConfiguration$ui() {
        return this.configuration;
    }

    public final AndroidAccessibilityManager getAccessibilityManager$ui() {
        return this.accessibilityManager;
    }

    public final AndroidUriHandler getUriHandler$ui() {
        return this.uriHandler;
    }

    public final AndroidClipboardManager getClipboardManager$ui() {
        return this.clipboardManager;
    }

    public final AndroidClipboard getClipboard$ui() {
        return this.clipboard;
    }

    public final Font.ResourceLoader getFontLoader$ui() {
        return this.fontLoader;
    }

    public final MutableState<FontFamily.Resolver> getFontFamilyResolver$ui() {
        return this.fontFamilyResolver;
    }

    public final HapticFeedback getHapticFeedback$ui() {
        return this.hapticFeedback;
    }

    public final AndroidViewConfiguration getViewConfiguration$ui() {
        return this.viewConfiguration;
    }

    public final LayoutNodeDrawScope getSharedDrawScope$ui() {
        return this.sharedDrawScope;
    }

    public final LazyWindowInfo getWindowInfo$ui() {
        return this.windowInfo;
    }

    public final CanvasHolder getCanvasHolder$ui() {
        return this.canvasHolder;
    }

    public final int getViewCount$ui() {
        return this.viewCount;
    }

    public final long m7284getTestWindowSizeYbymL2g$ui() {
        return this.testWindowSize;
    }

    public final void m7285setTestWindowSizeozmzZPI$ui(long j) {
        this.testWindowSize = j;
    }

    public final void incrementViewCount$ui() {
        int i = this.viewCount + 1;
        this.viewCount = i;
        if (i == 1) {
            startObserving();
        }
    }

    public final void decrementViewCount$ui() {
        int i = this.viewCount - 1;
        this.viewCount = i;
        if (i < 0) {
            Log.e("ComposeViewContext", "View count has dropped below 0");
            this.viewCount = 0;
        }
        if (this.viewCount == 0) {
            stopObserving();
        }
    }

    private final void startObserving() {
        this.view.getContext().registerComponentCallbacks(this.callback);
        onConfigurationChanged$ui(this.view.getResources().getConfiguration());
        this.windowInfo.setWindowFocused(this.view.hasWindowFocus());
        this.windowInfo.setOnInitializeContainerSize(this.calculateWindowSizeLambda);
        LazyWindowInfo lazyWindowInfo = this.windowInfo;
        Function0<DerivedSize> function0 = this.calculateWindowSizeLambda;
        MutableState access$get_containerSize$p = LazyWindowInfo.access$get_containerSize$p(lazyWindowInfo);
        if (access$get_containerSize$p != null) {
            access$get_containerSize$p.setValue(function0.invoke());
        }
        this.view.getViewTreeObserver().addOnWindowFocusChangeListener(this.callback);
    }

    private final void stopObserving() {
        this.view.getContext().unregisterComponentCallbacks(this.callback);
        this.windowInfo.setOnInitializeContainerSize(null);
        this.view.getViewTreeObserver().removeOnWindowFocusChangeListener(this.callback);
    }

    public final void onConfigurationChanged$ui(Configuration configuration) {
        int updateFrom = this.currentConfiguration.updateFrom(configuration);
        if (updateFrom != 0) {
            this.imageVectorCache.prune(updateFrom);
            this.configuration.setValue(new Configuration(configuration));
            this.resourceIdCache.clear();
            if ((268435456 & updateFrom) != 0) {
                this.fontFamilyResolver.setValue(FontFamilyResolver_androidKt.createFontFamilyResolver(this.view.getContext()));
            }
            if (((-1342235264) & updateFrom) != 0) {
                LazyWindowInfo lazyWindowInfo = this.windowInfo;
                Function0<DerivedSize> function0 = this.calculateWindowSizeLambda;
                MutableState access$get_containerSize$p = LazyWindowInfo.access$get_containerSize$p(lazyWindowInfo);
                if (access$get_containerSize$p != null) {
                    access$get_containerSize$p.setValue(function0.invoke());
                }
            }
        }
    }

    public static ComposeViewContext copy$default(ComposeViewContext composeViewContext, View view, CompositionContext compositionContext, LifecycleOwner lifecycleOwner, SavedStateRegistryOwner savedStateRegistryOwner, ViewModelStoreOwner viewModelStoreOwner, int i, Object obj) {
        if ((i & 1) != 0) {
            view = composeViewContext.view;
        }
        if ((i & 2) != 0) {
            compositionContext = composeViewContext.compositionContext;
        }
        if ((i & 4) != 0) {
            lifecycleOwner = composeViewContext.lifecycleOwner;
        }
        if ((i & 8) != 0) {
            savedStateRegistryOwner = composeViewContext.savedStateRegistryOwner;
        }
        if ((i & 16) != 0) {
            viewModelStoreOwner = composeViewContext.viewModelStoreOwner;
        }
        ViewModelStoreOwner viewModelStoreOwner2 = viewModelStoreOwner;
        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        return composeViewContext.copy(view, compositionContext, lifecycleOwner2, savedStateRegistryOwner, viewModelStoreOwner2);
    }

    public final ComposeViewContext copy(View view, CompositionContext compositionContext, LifecycleOwner lifecycleOwner, SavedStateRegistryOwner savedStateRegistryOwner, ViewModelStoreOwner viewModelStoreOwner) {
        return new ComposeViewContext(this, view, compositionContext, lifecycleOwner, savedStateRegistryOwner, viewModelStoreOwner, false, 64, null);
    }

    public final void ProvideCompositionLocals$ui(final AndroidComposeView androidComposeView, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(123858079);
        ComposerKt.sourceInformation(startRestartGroup, "C(ProvideCompositionLocals)N(owner,content)413@17790L96,416@17918L49,416@17895L72,419@18048L7,420@18123L64,435@19025L683,422@18232L1476:ComposeViewContext.android.kt#itgzvw");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(androidComposeView) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= startRestartGroup.changedInstance(this) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(123858079, i2, -1, "androidx.compose.ui.platform.ComposeViewContext.ProvideCompositionLocals (ComposeViewContext.android.kt:403)");
            }
            Object tag = androidComposeView.getTag(R.id.inspection_slot_table_set);
            Set<CompositionData> set = null;
            Set<CompositionData> set2 = TypeIntrinsics.isMutableSet(tag) ? (Set) tag : null;
            if (set2 == null) {
                ViewParent parent = androidComposeView.getParent();
                View view = parent instanceof View ? (View) parent : null;
                Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                if (TypeIntrinsics.isMutableSet(tag2)) {
                    set = tag2;
                }
            } else {
                set = set2;
            }
            if (set != null) {
                set.add(startRestartGroup.getCompositionData());
                startRestartGroup.collectParameterInformation();
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1231450689, "CC(remember):ComposeViewContext.android.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = DisposableSaveableStateRegistry_androidKt.DisposableSaveableStateRegistry(androidComposeView, this.savedStateRegistryOwner);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final DisposableSaveableStateRegistry disposableSaveableStateRegistry = (DisposableSaveableStateRegistry) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1231446640, "CC(remember):ComposeViewContext.android.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(disposableSaveableStateRegistry);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.Companion.getEmpty()) {
                rememberedValue2 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() {
                    {
                        super(1);
                    }

                    @Override
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        final DisposableSaveableStateRegistry disposableSaveableStateRegistry2 = DisposableSaveableStateRegistry.this;
                        return new DisposableEffectResult() {
                            @Override
                            public void dispose() {
                                DisposableSaveableStateRegistry.this.dispose();
                            }
                        };
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.DisposableEffect(unit, (Function1) rememberedValue2, startRestartGroup, 6);
            CompositionLocal<Boolean> localScrollCaptureInProgress = CompositionLocalsKt.getLocalScrollCaptureInProgress();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localScrollCaptureInProgress);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            boolean booleanValue = ((Boolean) consume).booleanValue() | androidComposeView.getScrollCaptureInProgress$ui();
            View view2 = androidComposeView.getView();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1231440065, "CC(remember):ComposeViewContext.android.kt#9igjgp");
            boolean changed = startRestartGroup.changed(view2);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue3 == Composer.Companion.getEmpty()) {
                rememberedValue3 = new ViewTreeHostDefaultProvider(androidComposeView.getView());
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{LocalLifecycleOwnerKt.getLocalLifecycleOwner().provides(this.lifecycleOwner), LocalSavedStateRegistryOwnerKt.getLocalSavedStateRegistryOwner().provides(this.savedStateRegistryOwner), AndroidCompositionLocals_androidKt.getLocalImageVectorCache().provides(this.imageVectorCache), AndroidCompositionLocals_androidKt.getLocalResourceIdCache().provides(this.resourceIdCache), AndroidCompositionLocals_androidKt.getLocalContext().provides(androidComposeView.getContext()), InspectionTablesKt.getLocalInspectionTables().provides(set), AndroidCompositionLocals_androidKt.getLocalConfiguration().provides(androidComposeView.getConfiguration()), SaveableStateRegistryKt.getLocalSaveableStateRegistry().provides(disposableSaveableStateRegistry), AndroidCompositionLocals_androidKt.getLocalView().provides(androidComposeView.getView()), CompositionLocalsKt.getLocalProvidableScrollCaptureInProgress().provides(Boolean.valueOf(booleanValue)), CompositionLocalsKt.getLocalViewConfiguration().provides(androidComposeView.getViewConfiguration()), HostDefaultProviderKt.getLocalHostDefaultProvider().provides((ViewTreeHostDefaultProvider) rememberedValue3)}, ComposableLambdaKt.rememberComposableLambda(1317454175, true, new Function2<Composer, Integer, Unit>() {
                {
                    super(2);
                }

                @Override
                public Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i3) {
                    ComposerKt.sourceInformation(composer2, "C:ComposeViewContext.android.kt#itgzvw");
                    if (!composer2.shouldExecute((i3 & 3) != 2, i3 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1317454175, i3, -1, "androidx.compose.ui.platform.ComposeViewContext.ProvideCompositionLocals.<anonymous> (ComposeViewContext.android.kt:436)");
                    }
                    if (ComposeUiFlags.isMediaQueryIntegrationEnabled) {
                        composer2.startReplaceGroup(866239106);
                        ComposerKt.sourceInformation(composer2, "437@19110L63,438@19254L224,438@19190L288");
                        ProvidedValue<UiMediaScope> provides = MediaQueryKt.getLocalUiMediaScope().provides(MediaQuery_androidKt.obtainUiMediaScope(AndroidComposeView.this.getContext(), AndroidComposeView.this.getView(), AndroidComposeView.this.getWindowInfo(), composer2, 0));
                        final AndroidComposeView androidComposeView2 = AndroidComposeView.this;
                        final ComposeViewContext composeViewContext = this;
                        final Function2<Composer, Integer, Unit> function22 = function2;
                        CompositionLocalKt.CompositionLocalProvider(provides, ComposableLambdaKt.rememberComposableLambda(-1423844166, true, new Function2<Composer, Integer, Unit>() {
                            {
                                super(2);
                            }

                            @Override
                            public Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i4) {
                                ComposerKt.sourceInformation(composer3, "C439@19276L184:ComposeViewContext.android.kt#itgzvw");
                                if (!composer3.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1423844166, i4, -1, "androidx.compose.ui.platform.ComposeViewContext.ProvideCompositionLocals.<anonymous>.<anonymous> (ComposeViewContext.android.kt:439)");
                                }
                                CompositionLocalsKt.ProvideCommonCompositionLocals(AndroidComposeView.this, composeViewContext.getUriHandler$ui(), function22, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(866651995);
                        ComposerKt.sourceInformation(composer2, "446@19516L168");
                        CompositionLocalsKt.ProvideCommonCompositionLocals(AndroidComposeView.this, this.getUriHandler$ui(), function2, composer2, 0);
                        composer2.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, startRestartGroup, 54), startRestartGroup, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() {
                {
                    super(2);
                }

                @Override
                public Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i3) {
                    ComposeViewContext.this.ProvideCompositionLocals$ui(androidComposeView, function2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }
}

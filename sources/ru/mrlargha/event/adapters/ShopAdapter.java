package ru.mrlargha.event.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import ru.mrlargha.commonui.utils.PicassoLoadSafeKt;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.event.UtilKt;
import ru.mrlargha.event.data.ShopItem;
import ru.mrlargha.feature.event.R;
import ru.mrlargha.feature.event.databinding.EventShopItemBinding;
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u001b\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\u0018\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0014\u0010\u0017\u001a\u00020\u0006*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u000fH\u0016J\u0014\u0010\u001c\u001a\u00020\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001eJ\u0006\u0010\u001f\u001a\u00020\u0006R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lru/mrlargha/event/adapters/ShopAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lru/mrlargha/event/adapters/EasterShopViewHolder;", "onClick", "Lkotlin/Function1;", "Lru/mrlargha/event/data/ShopItem;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "itemsList", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "bindProductArt", "view", "Landroid/widget/ImageView;", FishingGameProtocol.CATCH_TYPE_ITEM, "bindCurrency", "Lru/mrlargha/feature/event/databinding/EventShopItemBinding;", FirebaseAnalytics.Param.CURRENCY, "", "getItemCount", "addAllItems", "items", "", "clearList", "Companion", "event"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ShopAdapter extends RecyclerView.Adapter<EasterShopViewHolder> {
    private static final Companion Companion = new Companion(null);
    private static final Regex LIMIT_REGEX = new Regex("^(.+?)\\s+(до\\s+\\d.*)$", RegexOption.IGNORE_CASE);
    private static final List<Integer> cardBackgrounds = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.event_shop_card_1), Integer.valueOf(R.drawable.event_shop_card_2), Integer.valueOf(R.drawable.event_shop_card_3)});
    private static final Map<Integer, Integer> productArt = MapsKt.mapOf(TuplesKt.to(0, Integer.valueOf(R.drawable.event_shop_art_1)), TuplesKt.to(1, Integer.valueOf(R.drawable.event_shop_art_2)), TuplesKt.to(2, Integer.valueOf(R.drawable.event_shop_art_3)));
    private final List<ShopItem> itemsList;
    private final Function1<ShopItem, Unit> onClick;

    public ShopAdapter(Function1<? super ShopItem, Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.onClick = onClick;
        this.itemsList = new ArrayList();
    }

    @Override
    public EasterShopViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.event_shop_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new EasterShopViewHolder(inflate);
    }

    @Override
    public void onBindViewHolder(EasterShopViewHolder holder, int i) {
        String name;
        String str;
        List<String> groupValues;
        List<String> groupValues2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final ShopItem shopItem = (ShopItem) CollectionsKt.getOrNull(this.itemsList, i);
        if (shopItem == null) {
            shopItem = (ShopItem) CollectionsKt.first((List<? extends Object>) this.itemsList);
        }
        Context context = holder.itemView.getContext();
        EventShopItemBinding binding = holder.getBinding();
        ImageView imageView = binding.bg;
        List<Integer> list = cardBackgrounds;
        imageView.setImageResource(list.get(i % list.size()).intValue());
        MatchResult find$default = Regex.find$default(LIMIT_REGEX, shopItem.getName(), 0, 2, null);
        TextView textView = binding.tvTitle;
        if (find$default == null || (groupValues2 = find$default.getGroupValues()) == null || (name = groupValues2.get(1)) == null) {
            name = shopItem.getName();
        }
        textView.setText(name);
        TextView textView2 = binding.tvLimit;
        if (find$default == null || (groupValues = find$default.getGroupValues()) == null || (str = groupValues.get(2)) == null) {
            str = null;
        } else if (str.length() > 0) {
            StringBuilder sb = new StringBuilder();
            String valueOf = String.valueOf(str.charAt(0));
            Intrinsics.checkNotNull(valueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = valueOf.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            StringBuilder append = sb.append((Object) upperCase);
            String substring = str.substring(1);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            str = append.append(substring).toString();
        }
        if (str == null) {
            str = "";
        }
        textView2.setText(str);
        binding.tvLimit.setVisibility(find$default != null ? 0 : 8);
        binding.price.setText(StringsKt.reversed((CharSequence) CollectionsKt.joinToString$default(StringsKt.chunked(StringsKt.reversed((CharSequence) String.valueOf(shopItem.getPrice())).toString(), 3), " ", null, null, 0, null, null, 62, null)).toString());
        bindCurrency(binding, shopItem.getCurrency());
        if (UtilsKt.isArizonaType()) {
            ImageView ivName = binding.ivName;
            Intrinsics.checkNotNullExpressionValue(ivName, "ivName");
            bindProductArt(ivName, shopItem);
        } else {
            Picasso picasso = Picasso.get();
            Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
            PicassoLoadSafeKt.loadSafe(picasso, FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null) + "systems/pirate-event/shop/" + shopItem.getImage() + ".webp").into(binding.ivName);
        }
        boolean z = i % list.size() == 1;
        binding.buyButton.setBackgroundResource(z ? R.drawable.event_task_btn_bg_gold : R.drawable.event_shop_select_button_bg);
        binding.buyButton.setTextColor(ContextCompat.getColor(context, z ? R.color.event_button_text_strong : R.color.event_button_text));
        if (shopItem.getRecived() == 0) {
            binding.btnSelect.setVisibility(0);
            binding.btnUnselect.setVisibility(8);
            binding.buyButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    ShopAdapter.onBindViewHolder$lambda$0$1(ShopAdapter.this, shopItem, view);
                }
            });
            return;
        }
        binding.btnSelect.setVisibility(8);
        binding.btnUnselect.setVisibility(0);
        binding.buyButton.setOnClickListener(null);
    }

    public static final void onBindViewHolder$lambda$0$1(ShopAdapter shopAdapter, ShopItem shopItem, View view) {
        shopAdapter.onClick.invoke(shopItem);
    }

    private final void bindProductArt(ImageView imageView, ShopItem shopItem) {
        Integer num = productArt.get(Integer.valueOf(shopItem.getId()));
        String eventPassArtUrl = UtilKt.eventPassArtUrl(FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null), shopItem.getIcon());
        String eventDonateImageUrl = num == null ? UtilKt.eventDonateImageUrl(String.valueOf(shopItem.getImage())) : null;
        Picasso picasso = Picasso.get();
        Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
        if (eventPassArtUrl == null) {
            eventPassArtUrl = eventDonateImageUrl;
        }
        RequestCreator loadSafe = PicassoLoadSafeKt.loadSafe(picasso, eventPassArtUrl);
        if (num != null) {
            loadSafe.placeholder(num.intValue()).error(num.intValue());
        }
        loadSafe.into(imageView);
    }

    private final void bindCurrency(EventShopItemBinding eventShopItemBinding, String str) {
        boolean z = true;
        if (!StringsKt.equals(str, "ruble", true) && !StringsKt.equals(str, "rub", true)) {
            z = false;
        }
        eventShopItemBinding.tvCurrency.setVisibility(z ? 0 : 8);
        eventShopItemBinding.ivCurrency.setVisibility(z ? 8 : 0);
        if (z) {
            return;
        }
        eventShopItemBinding.ivCurrency.setImageResource(Intrinsics.areEqual(str, "coin") ? R.drawable.event_coin : ru.mrlargha.commonui.R.drawable.ic_az_coins);
    }

    @Override
    public int getItemCount() {
        return this.itemsList.size();
    }

    public final void addAllItems(List<ShopItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (Intrinsics.areEqual(this.itemsList, items)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new ShopAdapter$addAllItems$1(this, items, null), 3, null);
    }

    public final void clearList() {
        this.itemsList.clear();
        notifyDataSetChanged();
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lru/mrlargha/event/adapters/ShopAdapter$Companion;", "", "<init>", "()V", "LIMIT_REGEX", "Lkotlin/text/Regex;", "getLIMIT_REGEX", "()Lkotlin/text/Regex;", "cardBackgrounds", "", "", "getCardBackgrounds", "()Ljava/util/List;", "productArt", "", "getProductArt", "()Ljava/util/Map;", "event"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getLIMIT_REGEX() {
            return ShopAdapter.LIMIT_REGEX;
        }

        public final List<Integer> getCardBackgrounds() {
            return ShopAdapter.cardBackgrounds;
        }

        public final Map<Integer, Integer> getProductArt() {
            return ShopAdapter.productArt;
        }
    }
}

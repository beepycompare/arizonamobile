package ru.mrlargha.feature.mobile.presentation.page.spotify;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.feature.mobile.R;
import ru.mrlargha.feature.mobile.databinding.SpotifyGenreItemBinding;
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001c\u001dB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006J \u0010\u000f\u001a\u00020\b2\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r0\fJ\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0015H\u0016J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001b\u001a\u00020\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyGenreAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyGenreViewHolder;", "<init>", "()V", "onGenreClickListener", "Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyGenreAdapter$OnGenreClickListener;", "setOnGenreClickListener", "", "context", "Landroid/content/Context;", "listGenre", "", "Lkotlin/Pair;", "", "setGenres", "genres", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemCount", "getTitle", "key", "OnGenreClickListener", "Companion", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SpotifyGenreAdapter extends RecyclerView.Adapter<SpotifyGenreViewHolder> {
    private static final String COLOR_FAVORITES = "#FFCB5A";
    private static final String COLOR_GENRE = "#90FFFFFF";
    public static final Companion Companion = new Companion(null);
    private static final List<Pair<String, String>> DEFAULT_GENRES;
    private static final Pair<String, String> GENRE_FAVORITES;
    private static final Pair<String, String> GENRE_TOP;
    private Context context;
    private List<Pair<String, String>> listGenre = DEFAULT_GENRES;
    private OnGenreClickListener onGenreClickListener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyGenreAdapter$OnGenreClickListener;", "", "callback", "", "genre", "", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface OnGenreClickListener {
        void callback(String str);
    }

    public final void setOnGenreClickListener(OnGenreClickListener onGenreClickListener) {
        Intrinsics.checkNotNullParameter(onGenreClickListener, "onGenreClickListener");
        this.onGenreClickListener = onGenreClickListener;
    }

    public final void setGenres(List<Pair<String, String>> genres) {
        Intrinsics.checkNotNullParameter(genres, "genres");
        List listOf = CollectionsKt.listOf(GENRE_TOP);
        ArrayList arrayList = new ArrayList();
        for (Object obj : genres) {
            Pair pair = (Pair) obj;
            if (!Intrinsics.areEqual(pair.getFirst(), GENRE_TOP.getFirst()) && !Intrinsics.areEqual(pair.getFirst(), GENRE_FAVORITES.getFirst())) {
                arrayList.add(obj);
            }
        }
        this.listGenre = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listOf, (Iterable) arrayList), (Iterable) CollectionsKt.listOf(GENRE_FAVORITES));
        notifyDataSetChanged();
    }

    @Override
    public SpotifyGenreViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.context = context;
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.spotify_genre_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new SpotifyGenreViewHolder(inflate);
    }

    @Override
    public void onBindViewHolder(SpotifyGenreViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Pair<String, String> pair = this.listGenre.get(i);
        final String component1 = pair.component1();
        SpotifyGenreItemBinding genreBinding = holder.getGenreBinding();
        genreBinding.spotifyGenreTitle.setText(pair.component2());
        AppCompatImageView appCompatImageView = genreBinding.spotifyGenreIcon;
        Context context = this.context;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Integer num = SpotifyPage.Companion.getMapImage().get(component1);
        appCompatImageView.setImageDrawable(ContextCompat.getDrawable(context, num != null ? num.intValue() : R.drawable.spotify_logo));
        if (Intrinsics.areEqual(component1, GENRE_FAVORITES.getFirst())) {
            genreBinding.spotifyGenreTitle.setTextColor(Color.parseColor(COLOR_FAVORITES));
            genreBinding.spotifyGenreContainer.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(COLOR_FAVORITES)));
            genreBinding.spotifyGenreIcon.setColorFilter(Color.parseColor(COLOR_FAVORITES));
        } else {
            genreBinding.spotifyGenreTitle.setTextColor(-1);
            genreBinding.spotifyGenreContainer.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(COLOR_GENRE)));
            genreBinding.spotifyGenreIcon.clearColorFilter();
        }
        genreBinding.spotifyGenreContainer.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SpotifyGenreAdapter.onBindViewHolder$lambda$0$0(SpotifyGenreAdapter.this, component1, view);
            }
        });
    }

    public static final void onBindViewHolder$lambda$0$0(SpotifyGenreAdapter spotifyGenreAdapter, String str, View view) {
        OnGenreClickListener onGenreClickListener = spotifyGenreAdapter.onGenreClickListener;
        if (onGenreClickListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onGenreClickListener");
            onGenreClickListener = null;
        }
        onGenreClickListener.callback(str);
    }

    @Override
    public int getItemCount() {
        return this.listGenre.size();
    }

    public final String getTitle(String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator<T> it = this.listGenre.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((Pair) obj).getFirst(), key)) {
                break;
            }
        }
        Pair pair = (Pair) obj;
        if (pair != null) {
            return (String) pair.getSecond();
        }
        return null;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyGenreAdapter$Companion;", "", "<init>", "()V", "COLOR_FAVORITES", "", "COLOR_GENRE", "GENRE_TOP", "Lkotlin/Pair;", "GENRE_FAVORITES", "DEFAULT_GENRES", "", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Pair<String, String> pair = new Pair<>("top", "Топ-100");
        GENRE_TOP = pair;
        Pair<String, String> pair2 = new Pair<>("favorites", "Избранное");
        GENRE_FAVORITES = pair2;
        DEFAULT_GENRES = CollectionsKt.listOf((Object[]) new Pair[]{pair, new Pair("pop", "Поп"), new Pair("indie", "Инди"), new Pair("rnb", "RnB"), new Pair("electronic", "Электроника"), new Pair("classic", "Классическая"), new Pair("phonk", "Phonk"), new Pair("rock", "Рок"), new Pair("jazz", "Джаз/Кантри"), new Pair("chanson", "Шансон"), new Pair("rap", "Рэп и хип-хоп"), new Pair("delorenzy", "Delorenzy"), new Pair("nfs", "NFS"), new Pair("radio", "Радио"), pair2});
    }
}

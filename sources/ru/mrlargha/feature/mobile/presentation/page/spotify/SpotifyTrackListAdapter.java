package ru.mrlargha.feature.mobile.presentation.page.spotify;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.feature.mobile.R;
import ru.mrlargha.feature.mobile.databinding.SpotifyTracklistItemBinding;
import ru.mrlargha.feature.mobile.presentation.page.spotify.api.obj.ArizonaSpotifyTrackResponse;
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0007\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003345B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0011H\u0016J\u0018\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0011H\u0016J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001c\u001a\u00020\u0002H\u0002J\u0010\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0002H\u0002J%\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u00112\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0015¢\u0006\u0002\u0010$J\u0017\u0010%\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0002\u0010&J\b\u0010'\u001a\u00020\u0011H\u0016J\u0014\u0010(\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0)J\u0014\u0010*\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110)J\u0014\u0010+\u001a\u00020\b2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0)J\u0014\u0010-\u001a\u00020\b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00110/J\u0006\u00100\u001a\u00020\bJ\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0)J\u0016\u00102\u001a\u0012\u0012\u0004\u0012\u00020\u00110\rj\b\u0012\u0004\u0012\u00020\u0011`\u000fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00110\rj\b\u0012\u0004\u0012\u00020\u0011`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyTrackListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyTrackListViewHolder;", "<init>", "()V", "onPlayTrackClickListener", "Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyTrackListAdapter$OnPlayTrackClickListener;", "setOnPlayTrackClickListener", "", "onFavoriteClickListener", "Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyTrackListAdapter$OnFavoriteClickListener;", "setOnFavoriteClickListener", "trackList", "Ljava/util/ArrayList;", "Lru/mrlargha/feature/mobile/presentation/page/spotify/api/obj/ArizonaSpotifyTrackResponse;", "Lkotlin/collections/ArrayList;", "favoriteList", "", "currentTrackId", "Ljava/lang/Integer;", "isCurrentTrackPlaying", "", "isVenueView", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "trackAt", "changePlayingState", "setPlaybackTrack", "trackId", "isPlaying", "isVenue", "(Ljava/lang/Integer;ZZ)V", "notifyTrackChanged", "(Ljava/lang/Integer;)V", "getItemCount", "addTrackList", "", "setFavorites", "replaceRadioRows", "rows", "retainTracks", "ids", "", "clearTrackList", "getCurrentTrackList", "getFavorites", "OnPlayTrackClickListener", "OnFavoriteClickListener", "Companion", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SpotifyTrackListAdapter extends RecyclerView.Adapter<SpotifyTrackListViewHolder> {
    @Deprecated
    public static final String PAYLOAD_PLAYBACK = "playback";
    private Integer currentTrackId;
    private boolean isCurrentTrackPlaying;
    private boolean isVenueView;
    private OnFavoriteClickListener onFavoriteClickListener;
    private OnPlayTrackClickListener onPlayTrackClickListener;
    private static final Companion Companion = new Companion(null);
    private static final int COLOR_ROW = Color.parseColor("#70FFFFFF");
    private static final int COLOR_ROW_ACTIVE = -1;
    private final ArrayList<ArizonaSpotifyTrackResponse> trackList = new ArrayList<>();
    private final ArrayList<Integer> favoriteList = new ArrayList<>();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyTrackListAdapter$OnFavoriteClickListener;", "", "callback", "", "trackId", "", "isFavoriteExist", "", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface OnFavoriteClickListener {
        void callback(int i, boolean z);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyTrackListAdapter$OnPlayTrackClickListener;", "", "callback", "", "trackId", "", "isTrackChanged", "", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface OnPlayTrackClickListener {
        void callback(int i, boolean z);
    }

    public final void setOnPlayTrackClickListener(OnPlayTrackClickListener onPlayTrackClickListener) {
        Intrinsics.checkNotNullParameter(onPlayTrackClickListener, "onPlayTrackClickListener");
        this.onPlayTrackClickListener = onPlayTrackClickListener;
    }

    public final void setOnFavoriteClickListener(OnFavoriteClickListener onFavoriteClickListener) {
        Intrinsics.checkNotNullParameter(onFavoriteClickListener, "onFavoriteClickListener");
        this.onFavoriteClickListener = onFavoriteClickListener;
    }

    @Override
    public SpotifyTrackListViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.spotify_tracklist_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new SpotifyTrackListViewHolder(inflate);
    }

    @Override
    public void onBindViewHolder(final SpotifyTrackListViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ArizonaSpotifyTrackResponse arizonaSpotifyTrackResponse = this.trackList.get(i);
        Intrinsics.checkNotNullExpressionValue(arizonaSpotifyTrackResponse, "get(...)");
        ArizonaSpotifyTrackResponse arizonaSpotifyTrackResponse2 = arizonaSpotifyTrackResponse;
        SpotifyTracklistItemBinding binding = holder.getBinding();
        binding.spotifyFavorite.setImageResource(ru.mrlargha.commonui.R.drawable.ic_favorites_disabled);
        binding.spotifySingerName.setText(this.trackList.get(i).getArtistName());
        binding.spotifySongName.setText(this.trackList.get(i).getSongName());
        binding.spotifySongTime.setText(this.trackList.get(i).getTime());
        int i2 = 0;
        binding.spotifySongTime.setVisibility(arizonaSpotifyTrackResponse2.getDuration() > 0 ? 0 : 8);
        binding.spotifyFavorite.setVisibility((arizonaSpotifyTrackResponse2.getId() <= 0 || this.isVenueView) ? 8 : 8);
        Integer num = this.currentTrackId;
        int id = this.trackList.get(i).getId();
        if (num != null && num.intValue() == id) {
            if (this.isCurrentTrackPlaying) {
                binding.spotifyPlay.setImageResource(R.drawable.spotify_play_off);
            } else {
                binding.spotifyPlay.setImageResource(R.drawable.spotify_play_on);
            }
        } else {
            binding.spotifyPlay.setImageResource(R.drawable.spotify_play_on);
        }
        ConstraintLayout constraintLayout = binding.spotifyTracklistItem;
        Integer num2 = this.currentTrackId;
        constraintLayout.setBackgroundTintList(ColorStateList.valueOf((num2 != null && num2.intValue() == arizonaSpotifyTrackResponse2.getId()) ? COLOR_ROW_ACTIVE : COLOR_ROW));
        for (Number number : this.favoriteList) {
            if (arizonaSpotifyTrackResponse2.getId() == number.intValue()) {
                binding.spotifyFavorite.setImageResource(R.drawable.ic_favorites_enabled_white);
            }
        }
        binding.spotifyTracklistItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SpotifyTrackListAdapter.this.changePlayingState(holder);
            }
        });
        binding.spotifyPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SpotifyTrackListAdapter.this.changePlayingState(holder);
            }
        });
        binding.spotifyFavorite.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SpotifyTrackListAdapter.onBindViewHolder$lambda$0$3(SpotifyTrackListAdapter.this, holder, view);
            }
        });
    }

    public static final void onBindViewHolder$lambda$0$3(SpotifyTrackListAdapter spotifyTrackListAdapter, SpotifyTrackListViewHolder spotifyTrackListViewHolder, View view) {
        ArizonaSpotifyTrackResponse trackAt = spotifyTrackListAdapter.trackAt(spotifyTrackListViewHolder);
        if (trackAt == null) {
            return;
        }
        OnFavoriteClickListener onFavoriteClickListener = spotifyTrackListAdapter.onFavoriteClickListener;
        if (onFavoriteClickListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onFavoriteClickListener");
            onFavoriteClickListener = null;
        }
        onFavoriteClickListener.callback(trackAt.getId(), spotifyTrackListAdapter.favoriteList.contains(Integer.valueOf(trackAt.getId())));
    }

    private final ArizonaSpotifyTrackResponse trackAt(SpotifyTrackListViewHolder spotifyTrackListViewHolder) {
        return (ArizonaSpotifyTrackResponse) CollectionsKt.getOrNull(this.trackList, spotifyTrackListViewHolder.getBindingAdapterPosition());
    }

    public final void changePlayingState(SpotifyTrackListViewHolder spotifyTrackListViewHolder) {
        ArizonaSpotifyTrackResponse trackAt = trackAt(spotifyTrackListViewHolder);
        if (trackAt == null) {
            return;
        }
        OnPlayTrackClickListener onPlayTrackClickListener = this.onPlayTrackClickListener;
        if (onPlayTrackClickListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPlayTrackClickListener");
            onPlayTrackClickListener = null;
        }
        int id = trackAt.getId();
        Integer num = this.currentTrackId;
        onPlayTrackClickListener.callback(id, num == null || num.intValue() != trackAt.getId());
    }

    public final void setPlaybackTrack(Integer num, boolean z, boolean z2) {
        if (z2 != this.isVenueView) {
            this.isVenueView = z2;
            this.currentTrackId = num;
            this.isCurrentTrackPlaying = z;
            notifyDataSetChanged();
        } else if (Intrinsics.areEqual(num, this.currentTrackId) && z == this.isCurrentTrackPlaying) {
        } else {
            Integer num2 = this.currentTrackId;
            this.currentTrackId = num;
            this.isCurrentTrackPlaying = z;
            notifyTrackChanged(num2);
            if (Intrinsics.areEqual(num, num2)) {
                return;
            }
            notifyTrackChanged(num);
        }
    }

    private final void notifyTrackChanged(Integer num) {
        if (num == null) {
            return;
        }
        int i = 0;
        for (Object obj : this.trackList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int id = ((ArizonaSpotifyTrackResponse) obj).getId();
            if (num != null && id == num.intValue()) {
                notifyItemChanged(i, PAYLOAD_PLAYBACK);
            }
            i = i2;
        }
    }

    @Override
    public int getItemCount() {
        return this.trackList.size();
    }

    public final void addTrackList(List<ArizonaSpotifyTrackResponse> trackList) {
        Intrinsics.checkNotNullParameter(trackList, "trackList");
        int size = this.trackList.size();
        this.trackList.addAll(trackList);
        notifyItemRangeInserted(size, trackList.size());
    }

    public final void setFavorites(List<Integer> favoriteList) {
        Intrinsics.checkNotNullParameter(favoriteList, "favoriteList");
        this.favoriteList.clear();
        this.favoriteList.addAll(CollectionsKt.distinct(favoriteList));
        notifyDataSetChanged();
    }

    static final boolean replaceRadioRows$lambda$0(ArizonaSpotifyTrackResponse it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId() < 0;
    }

    public final void replaceRadioRows(List<ArizonaSpotifyTrackResponse> rows) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        CollectionsKt.removeAll((List) this.trackList, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SpotifyTrackListAdapter.replaceRadioRows$lambda$0((ArizonaSpotifyTrackResponse) obj));
            }
        });
        this.trackList.addAll(0, rows);
        notifyDataSetChanged();
    }

    static final boolean retainTracks$lambda$0(Set set, ArizonaSpotifyTrackResponse it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !set.contains(Integer.valueOf(it.getId()));
    }

    public final void retainTracks(final Set<Integer> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        if (CollectionsKt.removeAll((List) this.trackList, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SpotifyTrackListAdapter.retainTracks$lambda$0(ids, (ArizonaSpotifyTrackResponse) obj));
            }
        })) {
            notifyDataSetChanged();
        }
    }

    public final void clearTrackList() {
        this.trackList.clear();
        notifyDataSetChanged();
    }

    public final List<ArizonaSpotifyTrackResponse> getCurrentTrackList() {
        return this.trackList;
    }

    public final ArrayList<Integer> getFavorites() {
        return this.favoriteList;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyTrackListAdapter$Companion;", "", "<init>", "()V", "PAYLOAD_PLAYBACK", "", "COLOR_ROW", "", "getCOLOR_ROW", "()I", "COLOR_ROW_ACTIVE", "getCOLOR_ROW_ACTIVE", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getCOLOR_ROW() {
            return SpotifyTrackListAdapter.COLOR_ROW;
        }

        public final int getCOLOR_ROW_ACTIVE() {
            return SpotifyTrackListAdapter.COLOR_ROW_ACTIVE;
        }
    }
}

package ru.mrlargha.feature.mobile.presentation.page.spotify.api;

import com.google.android.gms.actions.SearchIntents;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;
import ru.mrlargha.feature.mobile.presentation.page.spotify.api.obj.SpotifyCatalog;
import ru.mrlargha.feature.mobile.presentation.page.spotify.api.obj.SpotifyTrackPage;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0016\b\u0001\u0010\u0005\u001a\u00020\u0006:\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0005H'b\f\b\t\u0012\b\b\b\u0012\u0004\b\b(\nJ|\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0016\b\u0001\u0010\r\u001a\u00020\u000e:\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r2\u0016\b\u0001\u0010\u000f\u001a\u00020\u0010:\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000f2\u0016\b\u0001\u0010\u0011\u001a\u00020\u0010:\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u00112\u0016\b\u0001\u0010\u0005\u001a\u00020\u0006:\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0005H'b\f\b\t\u0012\b\b\b\u0012\u0004\b\b(\u0012J4\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0016\b\u0001\u0010\u0005\u001a\u00020\u0006:\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0005H'b\f\b\t\u0012\b\b\b\u0012\u0004\b\b(\u0014J|\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0016\b\u0001\u0010\u0016\u001a\u00020\u000e:\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u00172\u0016\b\u0001\u0010\u000f\u001a\u00020\u0010:\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000f2\u0016\b\u0001\u0010\u0011\u001a\u00020\u0010:\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u00112\u0016\b\u0001\u0010\u0005\u001a\u00020\u0006:\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0005H'b\f\b\t\u0012\b\b\b\u0012\u0004\b\b(\u0018JL\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0016\b\u0001\u0010\u001a\u001a\u00020\u000e:\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u001a2\u0016\b\u0001\u0010\u0005\u001a\u00020\u0006:\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0005H'b\f\b\t\u0012\b\b\b\u0012\u0004\b\b(\u001b¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lru/mrlargha/feature/mobile/presentation/page/spotify/api/SpotifyApi;", "", "getCatalog", "Lretrofit2/Call;", "Lru/mrlargha/feature/mobile/presentation/page/spotify/api/obj/SpotifyCatalog;", "version", "", "Lretrofit2/http/Query;", "value", "Lretrofit2/http/GET;", "client/azpotify/v4/catalog", "getTracks", "Lru/mrlargha/feature/mobile/presentation/page/spotify/api/obj/SpotifyTrackPage;", "category", "", "page", "", "perPage", "client/azpotify/v4/tracks", "getTop", "client/azpotify/v4/top", FirebaseAnalytics.Event.SEARCH, SearchIntents.EXTRA_QUERY, "q", "client/azpotify/v4/search", "getByIds", "ids", "client/azpotify/v4/tracks/by-ids", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface SpotifyApi {
    @GET("client/azpotify/v4/tracks/by-ids")
    Call<SpotifyTrackPage> getByIds(@Query("ids") String str, @Query("version") long j);

    @GET("client/azpotify/v4/catalog")
    Call<SpotifyCatalog> getCatalog(@Query("version") long j);

    @GET("client/azpotify/v4/top")
    Call<SpotifyTrackPage> getTop(@Query("version") long j);

    @GET("client/azpotify/v4/tracks")
    Call<SpotifyTrackPage> getTracks(@Query("category") String str, @Query("page") int i, @Query("perPage") int i2, @Query("version") long j);

    @GET("client/azpotify/v4/search")
    Call<SpotifyTrackPage> search(@Query("q") String str, @Query("page") int i, @Query("perPage") int i2, @Query("version") long j);
}

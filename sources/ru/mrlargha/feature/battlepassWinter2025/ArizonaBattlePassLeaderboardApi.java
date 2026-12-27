package ru.mrlargha.feature.battlepassWinter2025;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.common.net.HttpHeaders;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardResponse;
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001JÊ\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0016\b\u0001\u0010\u0005\u001a\u00020\u0006:\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t2\u0016\b\u0001\u0010\n\u001a\u00020\u0006:\f\b\u000b\u0012\b\b\b\u0012\u0004\b\b(\n2\u0016\b\u0001\u0010\f\u001a\u00020\r:\f\b\u000b\u0012\b\b\b\u0012\u0004\b\b(\f2\u0016\b\u0001\u0010\u000e\u001a\u00020\u000f:\f\b\u000b\u0012\b\b\b\u0012\u0004\b\b(\u000e2\u0016\b\u0001\u0010\u0010\u001a\u00020\u0006:\f\b\u000b\u0012\b\b\b\u0012\u0004\b\b(\u00102\u0016\b\u0001\u0010\u0011\u001a\u00020\r:\f\b\u000b\u0012\b\b\b\u0012\u0004\b\b(\u00112\u0016\b\u0001\u0010\u0012\u001a\u00020\r:\f\b\u000b\u0012\b\b\b\u0012\u0004\b\b(\u0012H§@b\f\b\u0014\u0012\b\b\b\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u0013¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardApi;", "", "getLeaderboard", "Lretrofit2/Response;", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardResponse;", "authorization", "", "Lretrofit2/http/Header;", "value", HttpHeaders.AUTHORIZATION, "project", "Lretrofit2/http/Query;", "server", "", "endSeason", "", "scope", TypedValues.CycleType.S_WAVE_OFFSET, "limit", "(Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lretrofit2/http/GET;", "/client/battlepass/getLeaderboard", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface ArizonaBattlePassLeaderboardApi {
    @GET("/client/battlepass/getLeaderboard")
    Object getLeaderboard(@Header("Authorization") String str, @Query("project") String str2, @Query("server") int i, @Query("endSeason") long j, @Query("scope") String str3, @Query("offset") int i2, @Query("limit") int i3, Continuation<? super Response<ArizonaLeaderboardResponse>> continuation);
}

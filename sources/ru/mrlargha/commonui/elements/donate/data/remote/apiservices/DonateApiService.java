package ru.mrlargha.commonui.elements.donate.data.remote.apiservices;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Query;
import ru.mrlargha.commonui.elements.donate.domain.models.DonateBoostModel;
import ru.mrlargha.commonui.elements.donate.domain.models.DonateCategoryModel;
import ru.mrlargha.commonui.elements.donate.domain.models.DonateItemModel;
import ru.mrlargha.commonui.elements.donate.domain.models.DonatePayPassLevelModel;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionCatalogModel;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionQueueModel;
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J@\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0016\b\u0003\u0010\u0006\u001a\u00020\u0007:\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0006H§@b\f\b\u000b\u0012\b\b\t\u0012\u0004\b\b(\f¢\u0006\u0002\u0010\nJ@\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00040\u00032\u0016\b\u0003\u0010\u0006\u001a\u00020\u0007:\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0006H§@b\f\b\u000b\u0012\b\b\t\u0012\u0004\b\b(\f¢\u0006\u0002\u0010\nJ@\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00040\u00032\u0016\b\u0003\u0010\u0006\u001a\u00020\u0007:\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0006H§@b\f\b\u000b\u0012\b\b\t\u0012\u0004\b\b(\f¢\u0006\u0002\u0010\nJ@\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00040\u00032\u0016\b\u0003\u0010\u0006\u001a\u00020\u0007:\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0006H§@b\f\b\u000b\u0012\b\b\t\u0012\u0004\b\b(\f¢\u0006\u0002\u0010\nJ@\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00040\u00032\u0016\b\u0003\u0010\u0006\u001a\u00020\u0007:\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0006H§@b\f\b\u000b\u0012\b\b\t\u0012\u0004\b\b(\f¢\u0006\u0002\u0010\nJ(\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00040\u0003H§@b\f\b\u000b\u0012\b\b\t\u0012\u0004\b\b(\u0018¢\u0006\u0002\u0010\u0017¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lru/mrlargha/commonui/elements/donate/data/remote/apiservices/DonateApiService;", "", "getCategories", "Lretrofit2/Response;", "", "Lru/mrlargha/commonui/elements/donate/domain/models/DonateCategoryModel;", "key", "", "Lretrofit2/http/Query;", "value", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lretrofit2/http/GET;", "client/json/table/get", "getItems", "Lru/mrlargha/commonui/elements/donate/domain/models/DonateItemModel;", "getBoost", "Lru/mrlargha/commonui/elements/donate/domain/models/DonateBoostModel;", "getPayPassLevels", "Lru/mrlargha/commonui/elements/donate/domain/models/DonatePayPassLevelModel;", "getAuctionCatalog", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCatalogModel;", "getAuctionLots", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionQueueModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "client/donate-auction/getLots", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface DonateApiService {
    @GET("client/json/table/get")
    Object getAuctionCatalog(@Query("key") String str, Continuation<? super Response<List<DonateAuctionCatalogModel>>> continuation);

    @GET("client/donate-auction/getLots")
    Object getAuctionLots(Continuation<? super Response<List<DonateAuctionQueueModel>>> continuation);

    @GET("client/json/table/get")
    Object getBoost(@Query("key") String str, Continuation<? super Response<List<DonateBoostModel>>> continuation);

    @GET("client/json/table/get")
    Object getCategories(@Query("key") String str, Continuation<? super Response<List<DonateCategoryModel>>> continuation);

    @GET("client/json/table/get")
    Object getItems(@Query("key") String str, Continuation<? super Response<List<DonateItemModel>>> continuation);

    @GET("client/json/table/get")
    Object getPayPassLevels(@Query("key") String str, Continuation<? super Response<List<DonatePayPassLevelModel>>> continuation);

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static Object getCategories$default(DonateApiService donateApiService, String str, Continuation continuation, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = "donate_category";
            }
            return donateApiService.getCategories(str, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCategories");
    }

    static Object getItems$default(DonateApiService donateApiService, String str, Continuation continuation, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = "donate_items";
            }
            return donateApiService.getItems(str, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getItems");
    }

    static Object getBoost$default(DonateApiService donateApiService, String str, Continuation continuation, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = "donate_settings";
            }
            return donateApiService.getBoost(str, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBoost");
    }

    static Object getPayPassLevels$default(DonateApiService donateApiService, String str, Continuation continuation, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = "paypass_level";
            }
            return donateApiService.getPayPassLevels(str, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPayPassLevels");
    }

    static Object getAuctionCatalog$default(DonateApiService donateApiService, String str, Continuation continuation, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = "donate_auction_lots";
            }
            return donateApiService.getAuctionCatalog(str, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAuctionCatalog");
    }
}

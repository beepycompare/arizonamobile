package ru.mrlargha.commonui.elements.donate.presentation.models;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\bA\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B³\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\f\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u000b\u0010P\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u000b\u0010S\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010T\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010U\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010V\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010W\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010X\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010[\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010\\\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010]\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010^\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010`\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u000b\u0010c\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&Jö\u0002\u0010g\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010hJ\u0014\u0010i\u001a\u00020j2\b\u0010k\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010l\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010m\u001a\u00020\fHÖ\u0081\u0004R)\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u0002¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R)\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u0004¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R)\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u0006¢\u0006\n\n\u0002\u0010'\u001a\u0004\b-\u0010&R)\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u0007¢\u0006\n\n\u0002\u0010'\u001a\u0004\b.\u0010&R)\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\b¢\u0006\n\n\u0002\u0010'\u001a\u0004\b/\u0010&R)\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\t¢\u0006\n\n\u0002\u0010'\u001a\u0004\b0\u0010&R)\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\n¢\u0006\n\n\u0002\u0010'\u001a\u0004\b1\u0010&R'\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u000b¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R'\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\r¢\u0006\b\n\u0000\u001a\u0004\b4\u00103R)\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u000e¢\u0006\n\n\u0002\u0010'\u001a\u0004\b5\u0010&R'\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u000f¢\u0006\b\n\u0000\u001a\u0004\b6\u00103R)\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u0010¢\u0006\n\n\u0002\u0010,\u001a\u0004\b7\u0010+R)\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u0011¢\u0006\n\n\u0002\u0010,\u001a\u0004\b8\u0010+R)\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u0012¢\u0006\n\n\u0002\u0010,\u001a\u0004\b9\u0010+R)\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u0013¢\u0006\n\n\u0002\u0010,\u001a\u0004\b:\u0010+R)\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u0014¢\u0006\n\n\u0002\u0010,\u001a\u0004\b;\u0010+R)\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u0015¢\u0006\n\n\u0002\u0010'\u001a\u0004\b<\u0010&R)\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u0016¢\u0006\n\n\u0002\u0010'\u001a\u0004\b=\u0010&R)\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u0017¢\u0006\n\n\u0002\u0010,\u001a\u0004\b>\u0010+R)\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u0018¢\u0006\n\n\u0002\u0010,\u001a\u0004\b?\u0010+R)\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u0019¢\u0006\n\n\u0002\u0010,\u001a\u0004\b@\u0010+R'\u0010\u001a\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u001a¢\u0006\b\n\u0000\u001a\u0004\bA\u00103R)\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u001b¢\u0006\n\n\u0002\u0010'\u001a\u0004\bB\u0010&R)\u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u001c¢\u0006\n\n\u0002\u0010,\u001a\u0004\bC\u0010+R)\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u001d¢\u0006\n\n\u0002\u0010'\u001a\u0004\bD\u0010&R)\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u001e¢\u0006\n\n\u0002\u0010'\u001a\u0004\bE\u0010&R'\u0010\u001f\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\u001f¢\u0006\b\n\u0000\u001a\u0004\bF\u00103R)\u0010 \u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b( ¢\u0006\n\n\u0002\u0010,\u001a\u0004\bG\u0010+R)\u0010!\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(!¢\u0006\n\n\u0002\u0010,\u001a\u0004\bH\u0010+R)\u0010\"\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b(\u0012\b\b)\u0012\u0004\b\b(\"¢\u0006\n\n\u0002\u0010'\u001a\u0004\b\"\u0010&¨\u0006n"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionStateModel;", "", "available", "", "serverUnix", "", TtmlNode.ATTR_ID, "itemId", CommonUrlParts.MODEL, "imageId", "count", "name", "", "tag", FirebaseAnalytics.Param.CURRENCY, RemoteConfigConstants.ResponseFieldKey.STATE, "startPrice", FirebaseAnalytics.Param.PRICE, "betStep", "minimumBet", "maxBet", "currentLot", "totalLots", "startUnix", "endUnix", "finishedUnix", "leaderName", "leaderId", "leaderMoney", "betsCount", "nextId", "nextName", "nextStartUnix", "balance", "isLeader", "<init>", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "getAvailable", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "Lcom/google/gson/annotations/SerializedName;", "value", "getServerUnix", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getId", "getItemId", "getModel", "getImageId", "getCount", "getName", "()Ljava/lang/String;", "getTag", "getCurrency", "getState", "getStartPrice", "getPrice", "getBetStep", "getMinimumBet", "getMaxBet", "getCurrentLot", "getTotalLots", "getStartUnix", "getEndUnix", "getFinishedUnix", "getLeaderName", "getLeaderId", "getLeaderMoney", "getBetsCount", "getNextId", "getNextName", "getNextStartUnix", "getBalance", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "copy", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionStateModel;", "equals", "", "other", "hashCode", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionStateModel {
    @SerializedName("available")
    private final Integer available;
    @SerializedName("balance")
    private final Long balance;
    @SerializedName("betStep")
    private final Long betStep;
    @SerializedName("betsCount")
    private final Integer betsCount;
    @SerializedName("count")
    private final Integer count;
    @SerializedName(FirebaseAnalytics.Param.CURRENCY)
    private final Integer currency;
    @SerializedName("currentLot")
    private final Integer currentLot;
    @SerializedName("endUnix")
    private final Long endUnix;
    @SerializedName("finishedUnix")
    private final Long finishedUnix;
    @SerializedName(TtmlNode.ATTR_ID)
    private final Integer id;
    @SerializedName("imageId")
    private final Integer imageId;
    @SerializedName("isLeader")
    private final Integer isLeader;
    @SerializedName("itemId")
    private final Integer itemId;
    @SerializedName("leaderId")
    private final Integer leaderId;
    @SerializedName("leaderMoney")
    private final Long leaderMoney;
    @SerializedName("leaderName")
    private final String leaderName;
    @SerializedName("maxBet")
    private final Long maxBet;
    @SerializedName("minimumBet")
    private final Long minimumBet;
    @SerializedName(CommonUrlParts.MODEL)
    private final Integer model;
    @SerializedName("name")
    private final String name;
    @SerializedName("nextId")
    private final Integer nextId;
    @SerializedName("nextName")
    private final String nextName;
    @SerializedName("nextStartUnix")
    private final Long nextStartUnix;
    @SerializedName(FirebaseAnalytics.Param.PRICE)
    private final Long price;
    @SerializedName("serverUnix")
    private final Long serverUnix;
    @SerializedName("startPrice")
    private final Long startPrice;
    @SerializedName("startUnix")
    private final Long startUnix;
    @SerializedName(RemoteConfigConstants.ResponseFieldKey.STATE)
    private final String state;
    @SerializedName("tag")
    private final String tag;
    @SerializedName("totalLots")
    private final Integer totalLots;

    public static DonateAuctionStateModel copy$default(DonateAuctionStateModel donateAuctionStateModel, Integer num, Long l, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String str, String str2, Integer num7, String str3, Long l2, Long l3, Long l4, Long l5, Long l6, Integer num8, Integer num9, Long l7, Long l8, Long l9, String str4, Integer num10, Long l10, Integer num11, Integer num12, String str5, Long l11, Long l12, Integer num13, int i, Object obj) {
        Integer num14;
        Long l13;
        Integer num15 = (i & 1) != 0 ? donateAuctionStateModel.available : num;
        Long l14 = (i & 2) != 0 ? donateAuctionStateModel.serverUnix : l;
        Integer num16 = (i & 4) != 0 ? donateAuctionStateModel.id : num2;
        Integer num17 = (i & 8) != 0 ? donateAuctionStateModel.itemId : num3;
        Integer num18 = (i & 16) != 0 ? donateAuctionStateModel.model : num4;
        Integer num19 = (i & 32) != 0 ? donateAuctionStateModel.imageId : num5;
        Integer num20 = (i & 64) != 0 ? donateAuctionStateModel.count : num6;
        String str6 = (i & 128) != 0 ? donateAuctionStateModel.name : str;
        String str7 = (i & 256) != 0 ? donateAuctionStateModel.tag : str2;
        Integer num21 = (i & 512) != 0 ? donateAuctionStateModel.currency : num7;
        String str8 = (i & 1024) != 0 ? donateAuctionStateModel.state : str3;
        Long l15 = (i & 2048) != 0 ? donateAuctionStateModel.startPrice : l2;
        Long l16 = (i & 4096) != 0 ? donateAuctionStateModel.price : l3;
        Long l17 = (i & 8192) != 0 ? donateAuctionStateModel.betStep : l4;
        Integer num22 = num15;
        Long l18 = (i & 16384) != 0 ? donateAuctionStateModel.minimumBet : l5;
        Long l19 = (i & 32768) != 0 ? donateAuctionStateModel.maxBet : l6;
        Integer num23 = (i & 65536) != 0 ? donateAuctionStateModel.currentLot : num8;
        Integer num24 = (i & 131072) != 0 ? donateAuctionStateModel.totalLots : num9;
        Long l20 = (i & 262144) != 0 ? donateAuctionStateModel.startUnix : l7;
        Long l21 = (i & 524288) != 0 ? donateAuctionStateModel.endUnix : l8;
        Long l22 = (i & 1048576) != 0 ? donateAuctionStateModel.finishedUnix : l9;
        String str9 = (i & 2097152) != 0 ? donateAuctionStateModel.leaderName : str4;
        Integer num25 = (i & 4194304) != 0 ? donateAuctionStateModel.leaderId : num10;
        Long l23 = (i & 8388608) != 0 ? donateAuctionStateModel.leaderMoney : l10;
        Integer num26 = (i & 16777216) != 0 ? donateAuctionStateModel.betsCount : num11;
        Integer num27 = (i & GroupFlagsKt.HasAuxSlotFlag) != 0 ? donateAuctionStateModel.nextId : num12;
        String str10 = (i & 67108864) != 0 ? donateAuctionStateModel.nextName : str5;
        Long l24 = (i & 134217728) != 0 ? donateAuctionStateModel.nextStartUnix : l11;
        Long l25 = (i & 268435456) != 0 ? donateAuctionStateModel.balance : l12;
        if ((i & 536870912) != 0) {
            l13 = l25;
            num14 = donateAuctionStateModel.isLeader;
        } else {
            num14 = num13;
            l13 = l25;
        }
        return donateAuctionStateModel.copy(num22, l14, num16, num17, num18, num19, num20, str6, str7, num21, str8, l15, l16, l17, l18, l19, num23, num24, l20, l21, l22, str9, num25, l23, num26, num27, str10, l24, l13, num14);
    }

    public final Integer component1() {
        return this.available;
    }

    public final Integer component10() {
        return this.currency;
    }

    public final String component11() {
        return this.state;
    }

    public final Long component12() {
        return this.startPrice;
    }

    public final Long component13() {
        return this.price;
    }

    public final Long component14() {
        return this.betStep;
    }

    public final Long component15() {
        return this.minimumBet;
    }

    public final Long component16() {
        return this.maxBet;
    }

    public final Integer component17() {
        return this.currentLot;
    }

    public final Integer component18() {
        return this.totalLots;
    }

    public final Long component19() {
        return this.startUnix;
    }

    public final Long component2() {
        return this.serverUnix;
    }

    public final Long component20() {
        return this.endUnix;
    }

    public final Long component21() {
        return this.finishedUnix;
    }

    public final String component22() {
        return this.leaderName;
    }

    public final Integer component23() {
        return this.leaderId;
    }

    public final Long component24() {
        return this.leaderMoney;
    }

    public final Integer component25() {
        return this.betsCount;
    }

    public final Integer component26() {
        return this.nextId;
    }

    public final String component27() {
        return this.nextName;
    }

    public final Long component28() {
        return this.nextStartUnix;
    }

    public final Long component29() {
        return this.balance;
    }

    public final Integer component3() {
        return this.id;
    }

    public final Integer component30() {
        return this.isLeader;
    }

    public final Integer component4() {
        return this.itemId;
    }

    public final Integer component5() {
        return this.model;
    }

    public final Integer component6() {
        return this.imageId;
    }

    public final Integer component7() {
        return this.count;
    }

    public final String component8() {
        return this.name;
    }

    public final String component9() {
        return this.tag;
    }

    public final DonateAuctionStateModel copy(Integer num, Long l, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String str, String str2, Integer num7, String str3, Long l2, Long l3, Long l4, Long l5, Long l6, Integer num8, Integer num9, Long l7, Long l8, Long l9, String str4, Integer num10, Long l10, Integer num11, Integer num12, String str5, Long l11, Long l12, Integer num13) {
        return new DonateAuctionStateModel(num, l, num2, num3, num4, num5, num6, str, str2, num7, str3, l2, l3, l4, l5, l6, num8, num9, l7, l8, l9, str4, num10, l10, num11, num12, str5, l11, l12, num13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DonateAuctionStateModel) {
            DonateAuctionStateModel donateAuctionStateModel = (DonateAuctionStateModel) obj;
            return Intrinsics.areEqual(this.available, donateAuctionStateModel.available) && Intrinsics.areEqual(this.serverUnix, donateAuctionStateModel.serverUnix) && Intrinsics.areEqual(this.id, donateAuctionStateModel.id) && Intrinsics.areEqual(this.itemId, donateAuctionStateModel.itemId) && Intrinsics.areEqual(this.model, donateAuctionStateModel.model) && Intrinsics.areEqual(this.imageId, donateAuctionStateModel.imageId) && Intrinsics.areEqual(this.count, donateAuctionStateModel.count) && Intrinsics.areEqual(this.name, donateAuctionStateModel.name) && Intrinsics.areEqual(this.tag, donateAuctionStateModel.tag) && Intrinsics.areEqual(this.currency, donateAuctionStateModel.currency) && Intrinsics.areEqual(this.state, donateAuctionStateModel.state) && Intrinsics.areEqual(this.startPrice, donateAuctionStateModel.startPrice) && Intrinsics.areEqual(this.price, donateAuctionStateModel.price) && Intrinsics.areEqual(this.betStep, donateAuctionStateModel.betStep) && Intrinsics.areEqual(this.minimumBet, donateAuctionStateModel.minimumBet) && Intrinsics.areEqual(this.maxBet, donateAuctionStateModel.maxBet) && Intrinsics.areEqual(this.currentLot, donateAuctionStateModel.currentLot) && Intrinsics.areEqual(this.totalLots, donateAuctionStateModel.totalLots) && Intrinsics.areEqual(this.startUnix, donateAuctionStateModel.startUnix) && Intrinsics.areEqual(this.endUnix, donateAuctionStateModel.endUnix) && Intrinsics.areEqual(this.finishedUnix, donateAuctionStateModel.finishedUnix) && Intrinsics.areEqual(this.leaderName, donateAuctionStateModel.leaderName) && Intrinsics.areEqual(this.leaderId, donateAuctionStateModel.leaderId) && Intrinsics.areEqual(this.leaderMoney, donateAuctionStateModel.leaderMoney) && Intrinsics.areEqual(this.betsCount, donateAuctionStateModel.betsCount) && Intrinsics.areEqual(this.nextId, donateAuctionStateModel.nextId) && Intrinsics.areEqual(this.nextName, donateAuctionStateModel.nextName) && Intrinsics.areEqual(this.nextStartUnix, donateAuctionStateModel.nextStartUnix) && Intrinsics.areEqual(this.balance, donateAuctionStateModel.balance) && Intrinsics.areEqual(this.isLeader, donateAuctionStateModel.isLeader);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.available;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.serverUnix;
        int hashCode2 = (hashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.id;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.itemId;
        int hashCode4 = (hashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.model;
        int hashCode5 = (hashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.imageId;
        int hashCode6 = (hashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.count;
        int hashCode7 = (hashCode6 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str = this.name;
        int hashCode8 = (hashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tag;
        int hashCode9 = (hashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num7 = this.currency;
        int hashCode10 = (hashCode9 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str3 = this.state;
        int hashCode11 = (hashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l2 = this.startPrice;
        int hashCode12 = (hashCode11 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.price;
        int hashCode13 = (hashCode12 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.betStep;
        int hashCode14 = (hashCode13 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.minimumBet;
        int hashCode15 = (hashCode14 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.maxBet;
        int hashCode16 = (hashCode15 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Integer num8 = this.currentLot;
        int hashCode17 = (hashCode16 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.totalLots;
        int hashCode18 = (hashCode17 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Long l7 = this.startUnix;
        int hashCode19 = (hashCode18 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.endUnix;
        int hashCode20 = (hashCode19 + (l8 == null ? 0 : l8.hashCode())) * 31;
        Long l9 = this.finishedUnix;
        int hashCode21 = (hashCode20 + (l9 == null ? 0 : l9.hashCode())) * 31;
        String str4 = this.leaderName;
        int hashCode22 = (hashCode21 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num10 = this.leaderId;
        int hashCode23 = (hashCode22 + (num10 == null ? 0 : num10.hashCode())) * 31;
        Long l10 = this.leaderMoney;
        int hashCode24 = (hashCode23 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Integer num11 = this.betsCount;
        int hashCode25 = (hashCode24 + (num11 == null ? 0 : num11.hashCode())) * 31;
        Integer num12 = this.nextId;
        int hashCode26 = (hashCode25 + (num12 == null ? 0 : num12.hashCode())) * 31;
        String str5 = this.nextName;
        int hashCode27 = (hashCode26 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l11 = this.nextStartUnix;
        int hashCode28 = (hashCode27 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.balance;
        int hashCode29 = (hashCode28 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Integer num13 = this.isLeader;
        return hashCode29 + (num13 != null ? num13.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.available;
        Long l = this.serverUnix;
        Integer num2 = this.id;
        Integer num3 = this.itemId;
        Integer num4 = this.model;
        Integer num5 = this.imageId;
        Integer num6 = this.count;
        String str = this.name;
        String str2 = this.tag;
        Integer num7 = this.currency;
        String str3 = this.state;
        Long l2 = this.startPrice;
        Long l3 = this.price;
        Long l4 = this.betStep;
        Long l5 = this.minimumBet;
        Long l6 = this.maxBet;
        Integer num8 = this.currentLot;
        Integer num9 = this.totalLots;
        Long l7 = this.startUnix;
        Long l8 = this.endUnix;
        Long l9 = this.finishedUnix;
        String str4 = this.leaderName;
        Integer num10 = this.leaderId;
        Long l10 = this.leaderMoney;
        Integer num11 = this.betsCount;
        Integer num12 = this.nextId;
        String str5 = this.nextName;
        Long l11 = this.nextStartUnix;
        Long l12 = this.balance;
        return "DonateAuctionStateModel(available=" + num + ", serverUnix=" + l + ", id=" + num2 + ", itemId=" + num3 + ", model=" + num4 + ", imageId=" + num5 + ", count=" + num6 + ", name=" + str + ", tag=" + str2 + ", currency=" + num7 + ", state=" + str3 + ", startPrice=" + l2 + ", price=" + l3 + ", betStep=" + l4 + ", minimumBet=" + l5 + ", maxBet=" + l6 + ", currentLot=" + num8 + ", totalLots=" + num9 + ", startUnix=" + l7 + ", endUnix=" + l8 + ", finishedUnix=" + l9 + ", leaderName=" + str4 + ", leaderId=" + num10 + ", leaderMoney=" + l10 + ", betsCount=" + num11 + ", nextId=" + num12 + ", nextName=" + str5 + ", nextStartUnix=" + l11 + ", balance=" + l12 + ", isLeader=" + this.isLeader + ")";
    }

    public DonateAuctionStateModel(Integer num, Long l, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String str, String str2, Integer num7, String str3, Long l2, Long l3, Long l4, Long l5, Long l6, Integer num8, Integer num9, Long l7, Long l8, Long l9, String str4, Integer num10, Long l10, Integer num11, Integer num12, String str5, Long l11, Long l12, Integer num13) {
        this.available = num;
        this.serverUnix = l;
        this.id = num2;
        this.itemId = num3;
        this.model = num4;
        this.imageId = num5;
        this.count = num6;
        this.name = str;
        this.tag = str2;
        this.currency = num7;
        this.state = str3;
        this.startPrice = l2;
        this.price = l3;
        this.betStep = l4;
        this.minimumBet = l5;
        this.maxBet = l6;
        this.currentLot = num8;
        this.totalLots = num9;
        this.startUnix = l7;
        this.endUnix = l8;
        this.finishedUnix = l9;
        this.leaderName = str4;
        this.leaderId = num10;
        this.leaderMoney = l10;
        this.betsCount = num11;
        this.nextId = num12;
        this.nextName = str5;
        this.nextStartUnix = l11;
        this.balance = l12;
        this.isLeader = num13;
    }

    public final Integer getAvailable() {
        return this.available;
    }

    public final Long getServerUnix() {
        return this.serverUnix;
    }

    public final Integer getId() {
        return this.id;
    }

    public final Integer getItemId() {
        return this.itemId;
    }

    public final Integer getModel() {
        return this.model;
    }

    public final Integer getImageId() {
        return this.imageId;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTag() {
        return this.tag;
    }

    public final Integer getCurrency() {
        return this.currency;
    }

    public final String getState() {
        return this.state;
    }

    public final Long getStartPrice() {
        return this.startPrice;
    }

    public final Long getPrice() {
        return this.price;
    }

    public final Long getBetStep() {
        return this.betStep;
    }

    public final Long getMinimumBet() {
        return this.minimumBet;
    }

    public final Long getMaxBet() {
        return this.maxBet;
    }

    public final Integer getCurrentLot() {
        return this.currentLot;
    }

    public final Integer getTotalLots() {
        return this.totalLots;
    }

    public final Long getStartUnix() {
        return this.startUnix;
    }

    public final Long getEndUnix() {
        return this.endUnix;
    }

    public final Long getFinishedUnix() {
        return this.finishedUnix;
    }

    public final String getLeaderName() {
        return this.leaderName;
    }

    public final Integer getLeaderId() {
        return this.leaderId;
    }

    public final Long getLeaderMoney() {
        return this.leaderMoney;
    }

    public final Integer getBetsCount() {
        return this.betsCount;
    }

    public final Integer getNextId() {
        return this.nextId;
    }

    public final String getNextName() {
        return this.nextName;
    }

    public final Long getNextStartUnix() {
        return this.nextStartUnix;
    }

    public final Long getBalance() {
        return this.balance;
    }

    public final Integer isLeader() {
        return this.isLeader;
    }
}

package com.arizonagames.feature.arizona.newyeargifts;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsProtocol;", "", "<init>", "()V", "VERSION", "", "SUB_STATE", "SUB_VISIBILITY", "SUB_ACTION", "ACTION_INDEX_KEY", "SUB_ITEM_DESCRIPTION", "DESCRIPTION_TYPE_ITEM", "DICTIONARY_KEY", "", "itemDescriptionJson", "itemId", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsProtocol {
    public static final int ACTION_INDEX_KEY = 0;
    public static final int DESCRIPTION_TYPE_ITEM = 0;
    public static final String DICTIONARY_KEY = "newyear_tree";
    public static final NewYearGiftsProtocol INSTANCE = new NewYearGiftsProtocol();
    public static final int SUB_ACTION = 0;
    public static final int SUB_ITEM_DESCRIPTION = 1;
    public static final int SUB_STATE = 0;
    public static final int SUB_VISIBILITY = 7;
    public static final int VERSION = 1;

    private NewYearGiftsProtocol() {
    }

    public final String itemDescriptionJson(int i) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", (Number) 0);
        jsonObject.addProperty(FirebaseAnalytics.Param.INDEX, Integer.valueOf(i));
        String jsonObject2 = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(jsonObject2, "toString(...)");
        return jsonObject2;
    }
}

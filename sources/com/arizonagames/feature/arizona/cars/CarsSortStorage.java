package com.arizonagames.feature.arizona.cars;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nR\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/arizona/cars/CarsSortStorage;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "preferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "load", "Lcom/arizonagames/feature/arizona/cars/CarsSortType;", "save", "", "sortType", "Companion", "cars"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CarsSortStorage {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final String KEY_SORT_TYPE = "cars_sort_type";
    @Deprecated
    public static final String PREFS_NAME = "arizona_cars_prefs";
    private final SharedPreferences preferences;

    public CarsSortStorage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.preferences = context.getApplicationContext().getSharedPreferences(PREFS_NAME, 0);
    }

    public final CarsSortType load() {
        return CarsSortType.Companion.fromName(this.preferences.getString(KEY_SORT_TYPE, null));
    }

    public final void save(CarsSortType sortType) {
        Intrinsics.checkNotNullParameter(sortType, "sortType");
        this.preferences.edit().putString(KEY_SORT_TYPE, sortType.name()).apply();
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/arizonagames/feature/arizona/cars/CarsSortStorage$Companion;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_SORT_TYPE", "cars"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.jvm.internal.DefaultConstructorMarker;
public final class C0677w7 implements Converter {
    public final C0599t7 f1264a;

    public C0677w7() {
        this(null, 1, null);
    }

    @Override
    public final ContentValues fromModel(C0651v7 c0651v7) {
        ContentValues contentValues = new ContentValues();
        Long l = c0651v7.f1248a;
        if (l != null) {
            contentValues.put("session_id", Long.valueOf(l.longValue()));
        }
        Al al = c0651v7.b;
        if (al != null) {
            contentValues.put("session_type", Integer.valueOf(al.f467a));
        }
        Long l2 = c0651v7.c;
        if (l2 != null) {
            contentValues.put("number_in_session", Long.valueOf(l2.longValue()));
        }
        Db db = c0651v7.d;
        if (db != null) {
            contentValues.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, Integer.valueOf(db.f515a));
        }
        Long l3 = c0651v7.e;
        if (l3 != null) {
            contentValues.put("global_number", Long.valueOf(l3.longValue()));
        }
        Long l4 = c0651v7.f;
        if (l4 != null) {
            contentValues.put("time", Long.valueOf(l4.longValue()));
        }
        C0599t7 c0599t7 = this.f1264a;
        contentValues.put("event_description", MessageNano.toByteArray(c0599t7.f1215a.fromModel(c0651v7.g)));
        return contentValues;
    }

    public C0677w7(C0599t7 c0599t7) {
        this.f1264a = c0599t7;
    }

    public C0677w7(C0599t7 c0599t7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C0599t7(null, 1, null) : c0599t7);
    }

    @Override
    public final C0651v7 toModel(ContentValues contentValues) {
        Al al;
        int intValue;
        Long asLong = contentValues.getAsLong("session_id");
        Integer asInteger = contentValues.getAsInteger("session_type");
        if (asInteger != null) {
            Integer valueOf = Integer.valueOf(asInteger.intValue());
            al = Al.FOREGROUND;
            if (valueOf != null && (intValue = valueOf.intValue()) != 0 && intValue == 1) {
                al = Al.BACKGROUND;
            }
        } else {
            al = null;
        }
        Long asLong2 = contentValues.getAsLong("number_in_session");
        Integer asInteger2 = contentValues.getAsInteger(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
        return new C0651v7(asLong, al, asLong2, asInteger2 != null ? Db.a(asInteger2.intValue()) : null, contentValues.getAsLong("global_number"), contentValues.getAsLong("time"), this.f1264a.toModel(contentValues.getAsByteArray("event_description")));
    }
}

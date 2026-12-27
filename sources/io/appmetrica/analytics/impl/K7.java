package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.jvm.internal.DefaultConstructorMarker;
public final class K7 implements Converter {
    public final H7 f629a;

    public K7() {
        this(null, 1, null);
    }

    @Override
    public final ContentValues fromModel(J7 j7) {
        ContentValues contentValues = new ContentValues();
        Long l = j7.f612a;
        if (l != null) {
            contentValues.put(TtmlNode.ATTR_ID, Long.valueOf(l.longValue()));
        }
        Al al = j7.b;
        if (al != null) {
            contentValues.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, Integer.valueOf(al.f467a));
        }
        String str = j7.c;
        if (str != null) {
            contentValues.put("report_request_parameters", str);
        }
        H7 h7 = this.f629a;
        contentValues.put("session_description", MessageNano.toByteArray(h7.f578a.fromModel(j7.d)));
        return contentValues;
    }

    public K7(H7 h7) {
        this.f629a = h7;
    }

    public K7(H7 h7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new H7(null, 1, null) : h7);
    }

    @Override
    public final J7 toModel(ContentValues contentValues) {
        Al al;
        int intValue;
        Long asLong = contentValues.getAsLong(TtmlNode.ATTR_ID);
        Integer asInteger = contentValues.getAsInteger(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
        if (asInteger != null) {
            Integer valueOf = Integer.valueOf(asInteger.intValue());
            al = Al.FOREGROUND;
            if (valueOf != null && (intValue = valueOf.intValue()) != 0 && intValue == 1) {
                al = Al.BACKGROUND;
            }
        } else {
            al = null;
        }
        return new J7(asLong, al, contentValues.getAsString("report_request_parameters"), this.f629a.toModel(contentValues.getAsByteArray("session_description")));
    }
}

package androidx.savedstate.serialization;

import android.os.Bundle;
import androidx.exifinterface.media.ExifInterface;
import androidx.savedstate.SavedStateReader;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.AbstractDecoder;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.modules.SerializersModule;
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\f\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u0012H\u0016J\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020\rH\u0016J\u0010\u0010,\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\u001aH\u0016J\b\u0010.\u001a\u00020\u001dH\u0016J!\u0010/\u001a\u0002H0\"\u0004\b\u0000\u001002\f\u00101\u001a\b\u0012\u0004\u0012\u0002H002H\u0016¢\u0006\u0002\u00103R\u001a\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u00064"}, d2 = {"Landroidx/savedstate/serialization/SavedStateDecoder;", "Lkotlinx/serialization/encoding/AbstractDecoder;", "savedState", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "configuration", "Landroidx/savedstate/serialization/SavedStateConfiguration;", "<init>", "(Landroid/os/Bundle;Landroidx/savedstate/serialization/SavedStateConfiguration;)V", "getSavedState$savedstate", "()Landroid/os/Bundle;", "Landroid/os/Bundle;", "value", "", "key", "getKey$savedstate", "()Ljava/lang/String;", FirebaseAnalytics.Param.INDEX, "", "serializersModule", "Lkotlinx/serialization/modules/SerializersModule;", "getSerializersModule", "()Lkotlinx/serialization/modules/SerializersModule;", "beginStructure", "Lkotlinx/serialization/encoding/CompositeDecoder;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "decodeElementIndex", "decodeBoolean", "", "decodeByte", "", "decodeShort", "", "decodeInt", "decodeLong", "", "decodeFloat", "", "decodeDouble", "", "decodeChar", "", "decodeString", "decodeEnum", "enumDescriptor", "decodeNotNullMark", "decodeSerializableValue", ExifInterface.GPS_DIRECTION_TRUE, "deserializer", "Lkotlinx/serialization/DeserializationStrategy;", "(Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SavedStateDecoder extends AbstractDecoder {
    private final SavedStateConfiguration configuration;
    private int index;
    private String key;
    private final Bundle savedState;

    public final Bundle getSavedState$savedstate() {
        return this.savedState;
    }

    public SavedStateDecoder(Bundle savedState, SavedStateConfiguration configuration) {
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.savedState = savedState;
        this.configuration = configuration;
        this.key = "";
    }

    public final String getKey$savedstate() {
        return this.key;
    }

    @Override
    public SerializersModule getSerializersModule() {
        return this.configuration.getSerializersModule();
    }

    @Override
    public CompositeDecoder beginStructure(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (Intrinsics.areEqual(this.key, "")) {
            return this;
        }
        return new SavedStateDecoder(SavedStateReader.m9132getSavedStateimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key), this.configuration);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int decodeElementIndex(kotlinx.serialization.descriptors.SerialDescriptor r4) {
        /*
            r3 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlinx.serialization.descriptors.SerialKind r0 = r4.getKind()
            kotlinx.serialization.descriptors.StructureKind$LIST r1 = kotlinx.serialization.descriptors.StructureKind.LIST.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L23
            kotlinx.serialization.descriptors.SerialKind r0 = r4.getKind()
            kotlinx.serialization.descriptors.StructureKind$MAP r1 = kotlinx.serialization.descriptors.StructureKind.MAP.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L1e
            goto L23
        L1e:
            int r0 = r4.getElementsCount()
            goto L2d
        L23:
            android.os.Bundle r0 = r3.savedState
            android.os.Bundle r0 = androidx.savedstate.SavedStateReader.m9075constructorimpl(r0)
            int r0 = androidx.savedstate.SavedStateReader.m9155sizeimpl(r0)
        L2d:
            int r1 = r3.index
            if (r1 >= r0) goto L59
            java.lang.String r1 = r4.getElementName(r1)
            int r2 = r3.index
            boolean r2 = r4.isElementOptional(r2)
            if (r2 == 0) goto L50
            android.os.Bundle r2 = r3.savedState
            android.os.Bundle r2 = androidx.savedstate.SavedStateReader.m9075constructorimpl(r2)
            boolean r2 = androidx.savedstate.SavedStateReader.m9076containsimpl(r2, r1)
            if (r2 != 0) goto L50
            int r1 = r3.index
            int r1 = r1 + 1
            r3.index = r1
            goto L2d
        L50:
            r3.key = r1
            int r4 = r3.index
            int r0 = r4 + 1
            r3.index = r0
            return r4
        L59:
            r3 = -1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.savedstate.serialization.SavedStateDecoder.decodeElementIndex(kotlinx.serialization.descriptors.SerialDescriptor):int");
    }

    @Override
    public boolean decodeBoolean() {
        return SavedStateReader.m9084getBooleanimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
    }

    @Override
    public byte decodeByte() {
        return (byte) SavedStateReader.m9106getIntimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
    }

    @Override
    public short decodeShort() {
        return (short) SavedStateReader.m9106getIntimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
    }

    @Override
    public int decodeInt() {
        return SavedStateReader.m9106getIntimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
    }

    @Override
    public long decodeLong() {
        return SavedStateReader.m9116getLongimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
    }

    @Override
    public float decodeFloat() {
        return SavedStateReader.m9102getFloatimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
    }

    @Override
    public double decodeDouble() {
        return SavedStateReader.m9098getDoubleimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
    }

    @Override
    public char decodeChar() {
        return SavedStateReader.m9088getCharimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
    }

    @Override
    public String decodeString() {
        return SavedStateReader.m9146getStringimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
    }

    @Override
    public int decodeEnum(SerialDescriptor enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        return SavedStateReader.m9106getIntimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
    }

    @Override
    public boolean decodeNotNullMark() {
        return !SavedStateReader.m9154isNullimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
    }

    @Override
    public <T> T decodeSerializableValue(DeserializationStrategy<? extends T> deserializer) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        T t = (T) SavedStateDecoder_androidKt.decodeFormatSpecificTypesOnPlatform(this, deserializer);
        if (t != null) {
            return t;
        }
        SerialDescriptor descriptor = deserializer.getDescriptor();
        if (Intrinsics.areEqual(descriptor, SavedStateCodecUtilsKt.getIntListDescriptor())) {
            return (T) SavedStateReader.m9109getIntListimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
        }
        if (Intrinsics.areEqual(descriptor, SavedStateCodecUtilsKt.getStringListDescriptor())) {
            return (T) SavedStateReader.m9149getStringListimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
        }
        if (Intrinsics.areEqual(descriptor, SavedStateCodecUtilsKt.getBooleanArrayDescriptor())) {
            return (T) SavedStateReader.m9085getBooleanArrayimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
        }
        if (Intrinsics.areEqual(descriptor, SavedStateCodecUtilsKt.getCharArrayDescriptor())) {
            return (T) SavedStateReader.m9089getCharArrayimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
        }
        if (Intrinsics.areEqual(descriptor, SavedStateCodecUtilsKt.getDoubleArrayDescriptor())) {
            return (T) SavedStateReader.m9099getDoubleArrayimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
        }
        if (Intrinsics.areEqual(descriptor, SavedStateCodecUtilsKt.getFloatArrayDescriptor())) {
            return (T) SavedStateReader.m9103getFloatArrayimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
        }
        if (Intrinsics.areEqual(descriptor, SavedStateCodecUtilsKt.getIntArrayDescriptor())) {
            return (T) SavedStateReader.m9107getIntArrayimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
        }
        if (Intrinsics.areEqual(descriptor, SavedStateCodecUtilsKt.getLongArrayDescriptor())) {
            return (T) SavedStateReader.m9117getLongArrayimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
        }
        if (Intrinsics.areEqual(descriptor, SavedStateCodecUtilsKt.getStringArrayDescriptor())) {
            return (T) SavedStateReader.m9147getStringArrayimpl(SavedStateReader.m9075constructorimpl(this.savedState), this.key);
        }
        return (T) super.decodeSerializableValue(deserializer);
    }
}

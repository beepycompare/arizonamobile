package com.arizonagames.feature.arizona.bank;

import com.google.gson.JsonDeserializer;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/BankBooleanJsonAdapter;", "Lcom/google/gson/JsonDeserializer;", "", "<init>", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Ljava/lang/Boolean;", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BankBooleanJsonAdapter implements JsonDeserializer<Boolean> {
    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Boolean deserialize(com.google.gson.JsonElement r1, java.lang.reflect.Type r2, com.google.gson.JsonDeserializationContext r3) {
        /*
            r0 = this;
            r0 = 0
            if (r1 == 0) goto L66
            boolean r2 = r1.isJsonNull()
            r3 = 0
            if (r2 != 0) goto Lb
            goto Lc
        Lb:
            r1 = r3
        Lc:
            if (r1 == 0) goto L66
            boolean r2 = r1.isJsonPrimitive()
            if (r2 == 0) goto L15
            r3 = r1
        L15:
            if (r3 == 0) goto L66
            com.google.gson.JsonPrimitive r1 = r3.getAsJsonPrimitive()
            if (r1 == 0) goto L66
            boolean r2 = r1.isBoolean()
            if (r2 == 0) goto L28
            boolean r0 = r1.getAsBoolean()
            goto L61
        L28:
            boolean r2 = r1.isNumber()
            r3 = 1
            if (r2 == 0) goto L37
            int r1 = r1.getAsInt()
            if (r1 == 0) goto L61
        L35:
            r0 = r3
            goto L61
        L37:
            boolean r2 = r1.isString()
            if (r2 == 0) goto L61
            java.lang.String r1 = r1.getAsString()
            java.lang.String r2 = "getAsString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.CharSequence r1 = kotlin.text.StringsKt.trim(r1)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "1"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r2 != 0) goto L35
            java.lang.String r2 = "true"
            boolean r1 = kotlin.text.StringsKt.equals(r1, r2, r3)
            if (r1 == 0) goto L61
            goto L35
        L61:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L66:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.bank.BankBooleanJsonAdapter.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Boolean");
    }
}

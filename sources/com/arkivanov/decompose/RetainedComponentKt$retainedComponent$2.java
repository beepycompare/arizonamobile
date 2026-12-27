package com.arkivanov.decompose;

import androidx.activity.ComponentActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
class RetainedComponentKt$retainedComponent$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    RetainedComponentKt$retainedComponent$2(Object obj) {
        super(0, obj, ComponentActivity.class, "isChangingConfigurations", "isChangingConfigurations()Z", 0);
    }

    @Override
    public final Boolean invoke() {
        return Boolean.valueOf(((ComponentActivity) this.receiver).isChangingConfigurations());
    }
}

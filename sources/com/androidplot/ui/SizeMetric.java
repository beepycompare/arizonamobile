package com.androidplot.ui;
public class SizeMetric extends LayoutMetric<SizeMode> {
    @Override
    public SizeMode getLayoutType() {
        return super.getLayoutType();
    }

    @Override
    public float getValue() {
        return super.getValue();
    }

    @Override
    public void set(float f, SizeMode sizeMode) {
        super.set(f, sizeMode);
    }

    @Override
    public void setValue(float f) {
        super.setValue(f);
    }

    public SizeMetric(float f, SizeMode sizeMode) {
        super(f, sizeMode);
    }

    static class AnonymousClass1 {
        static final int[] $SwitchMap$com$androidplot$ui$SizeMode;

        static {
            int[] iArr = new int[SizeMode.values().length];
            $SwitchMap$com$androidplot$ui$SizeMode = iArr;
            try {
                iArr[SizeMode.RELATIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$androidplot$ui$SizeMode[SizeMode.ABSOLUTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$androidplot$ui$SizeMode[SizeMode.FILL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override
    public void validatePair(float f, SizeMode sizeMode) {
        if (AnonymousClass1.$SwitchMap$com$androidplot$ui$SizeMode[sizeMode.ordinal()] != 1) {
            return;
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("SizeMetric Relative and Hybrid layout values must be within the range of 0 to 1.");
        }
    }

    @Override
    public float getPixelValue(float f) {
        int i = AnonymousClass1.$SwitchMap$com$androidplot$ui$SizeMode[((SizeMode) getLayoutType()).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return f - getValue();
                }
                throw new IllegalArgumentException("Unsupported LayoutType: " + getLayoutType());
            }
            return getValue();
        }
        return getValue() * f;
    }

    @Override
    public void setLayoutType(SizeMode sizeMode) {
        super.setLayoutType((SizeMetric) sizeMode);
    }
}

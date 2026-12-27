package com.androidplot.ui;

import java.lang.Enum;
public abstract class PositionMetric<LayoutType extends Enum> extends LayoutMetric<LayoutType> {

    protected enum LayoutMode {
        ABSOLUTE,
        RELATIVE
    }

    protected enum Origin {
        FROM_BEGINING,
        FROM_CENTER,
        FROM_END
    }

    @Override
    public Enum getLayoutType() {
        return super.getLayoutType();
    }

    @Override
    public float getValue() {
        return super.getValue();
    }

    @Override
    public void set(float f, Enum r2) {
        super.set(f, r2);
    }

    @Override
    public void setLayoutType(Enum r1) {
        super.setLayoutType(r1);
    }

    @Override
    public void setValue(float f) {
        super.setValue(f);
    }

    public PositionMetric(float f, LayoutType layouttype) {
        super(f, layouttype);
    }

    protected static void validateValue(float f, LayoutMode layoutMode) throws IllegalArgumentException {
        int i = AnonymousClass1.$SwitchMap$com$androidplot$ui$PositionMetric$LayoutMode[layoutMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new IllegalArgumentException("Unknown LayoutMode: " + layoutMode);
            }
            if (f < -1.0f || f > 1.0f) {
                throw new IllegalArgumentException("Relative layout values must be within the range of -1 to 1.");
            }
        }
    }

    static class AnonymousClass1 {
        static final int[] $SwitchMap$com$androidplot$ui$PositionMetric$LayoutMode;
        static final int[] $SwitchMap$com$androidplot$ui$PositionMetric$Origin;

        static {
            int[] iArr = new int[Origin.values().length];
            $SwitchMap$com$androidplot$ui$PositionMetric$Origin = iArr;
            try {
                iArr[Origin.FROM_BEGINING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$androidplot$ui$PositionMetric$Origin[Origin.FROM_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$androidplot$ui$PositionMetric$Origin[Origin.FROM_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[LayoutMode.values().length];
            $SwitchMap$com$androidplot$ui$PositionMetric$LayoutMode = iArr2;
            try {
                iArr2[LayoutMode.ABSOLUTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$androidplot$ui$PositionMetric$LayoutMode[LayoutMode.RELATIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    protected float getAbsolutePosition(float f, Origin origin) {
        int i = AnonymousClass1.$SwitchMap$com$androidplot$ui$PositionMetric$Origin[origin.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return f - getValue();
                }
                throw new IllegalArgumentException("Unsupported Origin: " + origin);
            }
            return (f / 2.0f) + getValue();
        }
        return getValue();
    }

    protected float getRelativePosition(float f, Origin origin) {
        int i = AnonymousClass1.$SwitchMap$com$androidplot$ui$PositionMetric$Origin[origin.ordinal()];
        if (i != 1) {
            if (i == 2) {
                float f2 = f / 2.0f;
                return f2 + (getValue() * f2);
            } else if (i == 3) {
                return f + (getValue() * f);
            } else {
                throw new IllegalArgumentException("Unsupported Origin: " + origin);
            }
        }
        return f * getValue();
    }
}

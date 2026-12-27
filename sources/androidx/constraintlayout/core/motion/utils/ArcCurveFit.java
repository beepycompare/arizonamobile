package androidx.constraintlayout.core.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;
public class ArcCurveFit extends CurveFit {
    public static final int ARC_ABOVE = 5;
    public static final int ARC_BELOW = 4;
    public static final int ARC_START_FLIP = 3;
    public static final int ARC_START_HORIZONTAL = 2;
    public static final int ARC_START_LINEAR = 0;
    public static final int ARC_START_VERTICAL = 1;
    private static final int DOWN_ARC = 4;
    private static final int START_HORIZONTAL = 2;
    private static final int START_LINEAR = 3;
    private static final int START_VERTICAL = 1;
    private static final int UP_ARC = 5;
    Arc[] mArcs;
    private boolean mExtrapolate = true;
    private final double[] mTime;

    @Override
    public void getPos(double d, double[] dArr) {
        boolean z = this.mExtrapolate;
        Arc[] arcArr = this.mArcs;
        if (z) {
            int i = (d > arcArr[0].mTime1 ? 1 : (d == arcArr[0].mTime1 ? 0 : -1));
            Arc[] arcArr2 = this.mArcs;
            if (i < 0) {
                double d2 = arcArr2[0].mTime1;
                double d3 = d - this.mArcs[0].mTime1;
                boolean z2 = this.mArcs[0].mLinear;
                Arc[] arcArr3 = this.mArcs;
                if (z2) {
                    dArr[0] = arcArr3[0].getLinearX(d2) + (this.mArcs[0].getLinearDX(d2) * d3);
                    dArr[1] = this.mArcs[0].getLinearY(d2) + (d3 * this.mArcs[0].getLinearDY(d2));
                    return;
                }
                arcArr3[0].setPoint(d2);
                dArr[0] = this.mArcs[0].getX() + (this.mArcs[0].getDX() * d3);
                dArr[1] = this.mArcs[0].getY() + (d3 * this.mArcs[0].getDY());
                return;
            } else if (d > arcArr2[arcArr2.length - 1].mTime2) {
                Arc[] arcArr4 = this.mArcs;
                double d4 = arcArr4[arcArr4.length - 1].mTime2;
                double d5 = d - d4;
                Arc[] arcArr5 = this.mArcs;
                int length = arcArr5.length - 1;
                boolean z3 = arcArr5[length].mLinear;
                Arc[] arcArr6 = this.mArcs;
                if (z3) {
                    dArr[0] = arcArr6[length].getLinearX(d4) + (this.mArcs[length].getLinearDX(d4) * d5);
                    dArr[1] = this.mArcs[length].getLinearY(d4) + (d5 * this.mArcs[length].getLinearDY(d4));
                    return;
                }
                arcArr6[length].setPoint(d);
                dArr[0] = this.mArcs[length].getX() + (this.mArcs[length].getDX() * d5);
                dArr[1] = this.mArcs[length].getY() + (d5 * this.mArcs[length].getDY());
                return;
            }
        } else {
            if (d < arcArr[0].mTime1) {
                d = this.mArcs[0].mTime1;
            }
            Arc[] arcArr7 = this.mArcs;
            if (d > arcArr7[arcArr7.length - 1].mTime2) {
                Arc[] arcArr8 = this.mArcs;
                d = arcArr8[arcArr8.length - 1].mTime2;
            }
        }
        int i2 = 0;
        while (true) {
            Arc[] arcArr9 = this.mArcs;
            if (i2 >= arcArr9.length) {
                return;
            }
            if (d <= arcArr9[i2].mTime2) {
                boolean z4 = this.mArcs[i2].mLinear;
                Arc[] arcArr10 = this.mArcs;
                if (z4) {
                    dArr[0] = arcArr10[i2].getLinearX(d);
                    dArr[1] = this.mArcs[i2].getLinearY(d);
                    return;
                }
                arcArr10[i2].setPoint(d);
                dArr[0] = this.mArcs[i2].getX();
                dArr[1] = this.mArcs[i2].getY();
                return;
            }
            i2++;
        }
    }

    @Override
    public void getPos(double d, float[] fArr) {
        boolean z = this.mExtrapolate;
        Arc[] arcArr = this.mArcs;
        if (z) {
            int i = (d > arcArr[0].mTime1 ? 1 : (d == arcArr[0].mTime1 ? 0 : -1));
            Arc[] arcArr2 = this.mArcs;
            if (i < 0) {
                double d2 = arcArr2[0].mTime1;
                double d3 = d - this.mArcs[0].mTime1;
                boolean z2 = this.mArcs[0].mLinear;
                Arc[] arcArr3 = this.mArcs;
                if (z2) {
                    fArr[0] = (float) (arcArr3[0].getLinearX(d2) + (this.mArcs[0].getLinearDX(d2) * d3));
                    fArr[1] = (float) (this.mArcs[0].getLinearY(d2) + (d3 * this.mArcs[0].getLinearDY(d2)));
                    return;
                }
                arcArr3[0].setPoint(d2);
                fArr[0] = (float) (this.mArcs[0].getX() + (this.mArcs[0].getDX() * d3));
                fArr[1] = (float) (this.mArcs[0].getY() + (d3 * this.mArcs[0].getDY()));
                return;
            } else if (d > arcArr2[arcArr2.length - 1].mTime2) {
                Arc[] arcArr4 = this.mArcs;
                double d4 = arcArr4[arcArr4.length - 1].mTime2;
                double d5 = d - d4;
                Arc[] arcArr5 = this.mArcs;
                int length = arcArr5.length - 1;
                boolean z3 = arcArr5[length].mLinear;
                Arc[] arcArr6 = this.mArcs;
                if (z3) {
                    fArr[0] = (float) (arcArr6[length].getLinearX(d4) + (this.mArcs[length].getLinearDX(d4) * d5));
                    fArr[1] = (float) (this.mArcs[length].getLinearY(d4) + (d5 * this.mArcs[length].getLinearDY(d4)));
                    return;
                }
                arcArr6[length].setPoint(d);
                fArr[0] = (float) this.mArcs[length].getX();
                fArr[1] = (float) this.mArcs[length].getY();
                return;
            }
        } else {
            int i2 = (d > arcArr[0].mTime1 ? 1 : (d == arcArr[0].mTime1 ? 0 : -1));
            Arc[] arcArr7 = this.mArcs;
            if (i2 < 0) {
                d = arcArr7[0].mTime1;
            } else if (d > arcArr7[arcArr7.length - 1].mTime2) {
                Arc[] arcArr8 = this.mArcs;
                d = arcArr8[arcArr8.length - 1].mTime2;
            }
        }
        int i3 = 0;
        while (true) {
            Arc[] arcArr9 = this.mArcs;
            if (i3 >= arcArr9.length) {
                return;
            }
            if (d <= arcArr9[i3].mTime2) {
                boolean z4 = this.mArcs[i3].mLinear;
                Arc[] arcArr10 = this.mArcs;
                if (z4) {
                    fArr[0] = (float) arcArr10[i3].getLinearX(d);
                    fArr[1] = (float) this.mArcs[i3].getLinearY(d);
                    return;
                }
                arcArr10[i3].setPoint(d);
                fArr[0] = (float) this.mArcs[i3].getX();
                fArr[1] = (float) this.mArcs[i3].getY();
                return;
            }
            i3++;
        }
    }

    @Override
    public void getSlope(double d, double[] dArr) {
        int i = (d > this.mArcs[0].mTime1 ? 1 : (d == this.mArcs[0].mTime1 ? 0 : -1));
        Arc[] arcArr = this.mArcs;
        if (i < 0) {
            d = arcArr[0].mTime1;
        } else if (d > arcArr[arcArr.length - 1].mTime2) {
            Arc[] arcArr2 = this.mArcs;
            d = arcArr2[arcArr2.length - 1].mTime2;
        }
        int i2 = 0;
        while (true) {
            Arc[] arcArr3 = this.mArcs;
            if (i2 >= arcArr3.length) {
                return;
            }
            if (d <= arcArr3[i2].mTime2) {
                boolean z = this.mArcs[i2].mLinear;
                Arc[] arcArr4 = this.mArcs;
                if (z) {
                    dArr[0] = arcArr4[i2].getLinearDX(d);
                    dArr[1] = this.mArcs[i2].getLinearDY(d);
                    return;
                }
                arcArr4[i2].setPoint(d);
                dArr[0] = this.mArcs[i2].getDX();
                dArr[1] = this.mArcs[i2].getDY();
                return;
            }
            i2++;
        }
    }

    @Override
    public double getPos(double d, int i) {
        Arc[] arcArr;
        Arc[] arcArr2;
        double linearY;
        double linearDY;
        double y;
        double dy;
        double linearY2;
        double linearDY2;
        boolean z = this.mExtrapolate;
        Arc[] arcArr3 = this.mArcs;
        int i2 = 0;
        if (z) {
            int i3 = (d > arcArr3[0].mTime1 ? 1 : (d == arcArr3[0].mTime1 ? 0 : -1));
            Arc[] arcArr4 = this.mArcs;
            if (i3 < 0) {
                double d2 = arcArr4[0].mTime1;
                double d3 = d - this.mArcs[0].mTime1;
                if (this.mArcs[0].mLinear) {
                    Arc[] arcArr5 = this.mArcs;
                    if (i == 0) {
                        linearY2 = arcArr5[0].getLinearX(d2);
                        linearDY2 = this.mArcs[0].getLinearDX(d2);
                    } else {
                        linearY2 = arcArr5[0].getLinearY(d2);
                        linearDY2 = this.mArcs[0].getLinearDY(d2);
                    }
                    return linearY2 + (d3 * linearDY2);
                }
                this.mArcs[0].setPoint(d2);
                Arc[] arcArr6 = this.mArcs;
                if (i == 0) {
                    y = arcArr6[0].getX();
                    dy = this.mArcs[0].getDX();
                } else {
                    y = arcArr6[0].getY();
                    dy = this.mArcs[0].getDY();
                }
                return y + (d3 * dy);
            } else if (d > arcArr4[arcArr4.length - 1].mTime2) {
                double d4 = this.mArcs[arcArr2.length - 1].mTime2;
                double d5 = d - d4;
                Arc[] arcArr7 = this.mArcs;
                int length = arcArr7.length - 1;
                if (i == 0) {
                    linearY = arcArr7[length].getLinearX(d4);
                    linearDY = this.mArcs[length].getLinearDX(d4);
                } else {
                    linearY = arcArr7[length].getLinearY(d4);
                    linearDY = this.mArcs[length].getLinearDY(d4);
                }
                return linearY + (d5 * linearDY);
            }
        } else {
            int i4 = (d > arcArr3[0].mTime1 ? 1 : (d == arcArr3[0].mTime1 ? 0 : -1));
            Arc[] arcArr8 = this.mArcs;
            if (i4 < 0) {
                d = arcArr8[0].mTime1;
            } else if (d > arcArr8[arcArr8.length - 1].mTime2) {
                d = this.mArcs[arcArr.length - 1].mTime2;
            }
        }
        while (true) {
            Arc[] arcArr9 = this.mArcs;
            if (i2 >= arcArr9.length) {
                return Double.NaN;
            }
            if (d <= arcArr9[i2].mTime2) {
                if (this.mArcs[i2].mLinear) {
                    Arc[] arcArr10 = this.mArcs;
                    if (i == 0) {
                        return arcArr10[i2].getLinearX(d);
                    }
                    return arcArr10[i2].getLinearY(d);
                }
                this.mArcs[i2].setPoint(d);
                Arc[] arcArr11 = this.mArcs;
                if (i == 0) {
                    return arcArr11[i2].getX();
                }
                return arcArr11[i2].getY();
            }
            i2++;
        }
    }

    @Override
    public double getSlope(double d, int i) {
        int i2 = 0;
        if (d < this.mArcs[0].mTime1) {
            d = this.mArcs[0].mTime1;
        }
        Arc[] arcArr = this.mArcs;
        if (d > arcArr[arcArr.length - 1].mTime2) {
            Arc[] arcArr2 = this.mArcs;
            d = arcArr2[arcArr2.length - 1].mTime2;
        }
        while (true) {
            Arc[] arcArr3 = this.mArcs;
            if (i2 >= arcArr3.length) {
                return Double.NaN;
            }
            if (d <= arcArr3[i2].mTime2) {
                if (this.mArcs[i2].mLinear) {
                    Arc[] arcArr4 = this.mArcs;
                    if (i == 0) {
                        return arcArr4[i2].getLinearDX(d);
                    }
                    return arcArr4[i2].getLinearDY(d);
                }
                this.mArcs[i2].setPoint(d);
                Arc[] arcArr5 = this.mArcs;
                if (i == 0) {
                    return arcArr5[i2].getDX();
                }
                return arcArr5[i2].getDY();
            }
            i2++;
        }
    }

    @Override
    public double[] getTimePoints() {
        return this.mTime;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ArcCurveFit(int[] r24, double[] r25, double[][] r26) {
        /*
            r23 = this;
            r0 = r23
            r1 = r25
            r0.<init>()
            r2 = 1
            r0.mExtrapolate = r2
            r0.mTime = r1
            int r3 = r1.length
            int r3 = r3 - r2
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r3 = new androidx.constraintlayout.core.motion.utils.ArcCurveFit.Arc[r3]
            r0.mArcs = r3
            r3 = 0
            r5 = r2
            r6 = r5
            r4 = r3
        L16:
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc[] r7 = r0.mArcs
            int r8 = r7.length
            if (r4 >= r8) goto L58
            r8 = r24[r4]
            r9 = 3
            if (r8 == 0) goto L35
            if (r8 == r2) goto L33
            r10 = 2
            if (r8 == r10) goto L31
            if (r8 == r9) goto L2f
            r9 = 4
            if (r8 == r9) goto L35
            r9 = 5
            if (r8 == r9) goto L35
            r9 = r6
            goto L35
        L2f:
            if (r5 != r2) goto L33
        L31:
            r5 = r10
            goto L34
        L33:
            r5 = r2
        L34:
            r9 = r5
        L35:
            androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc r8 = new androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc
            r10 = r1[r4]
            int r6 = r4 + 1
            r12 = r1[r6]
            r14 = r26[r4]
            r15 = r14[r3]
            r17 = r14[r2]
            r14 = r26[r6]
            r19 = r14[r3]
            r21 = r14[r2]
            r14 = r15
            r16 = r17
            r18 = r19
            r20 = r21
            r8.<init>(r9, r10, r12, r14, r16, r18, r20)
            r7[r4] = r8
            r4 = r6
            r6 = r9
            goto L16
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.ArcCurveFit.<init>(int[], double[], double[][]):void");
    }

    private static class Arc {
        private static final double EPSILON = 0.001d;
        private static final String TAG = "Arc";
        private static double[] sOurPercent = new double[91];
        double mArcDistance;
        double mArcVelocity;
        double mEllipseA;
        double mEllipseB;
        double mEllipseCenterX;
        double mEllipseCenterY;
        boolean mLinear;
        double[] mLut;
        double mOneOverDeltaTime;
        double mTime1;
        double mTime2;
        double mTmpCosAngle;
        double mTmpSinAngle;
        boolean mVertical;
        double mX1;
        double mX2;
        double mY1;
        double mY2;

        Arc(int i, double d, double d2, double d3, double d4, double d5, double d6) {
            this.mLinear = false;
            double d7 = d5 - d3;
            double d8 = d6 - d4;
            if (i == 1) {
                this.mVertical = true;
            } else if (i == 4) {
                this.mVertical = d8 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            } else if (i == 5) {
                this.mVertical = d8 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            } else {
                this.mVertical = false;
            }
            this.mTime1 = d;
            this.mTime2 = d2;
            this.mOneOverDeltaTime = 1.0d / (d2 - d);
            if (3 == i) {
                this.mLinear = true;
            }
            if (this.mLinear || Math.abs(d7) < EPSILON || Math.abs(d8) < EPSILON) {
                this.mLinear = true;
                this.mX1 = d3;
                this.mX2 = d5;
                this.mY1 = d4;
                this.mY2 = d6;
                double hypot = Math.hypot(d8, d7);
                this.mArcDistance = hypot;
                this.mArcVelocity = hypot * this.mOneOverDeltaTime;
                double d9 = this.mTime2;
                double d10 = this.mTime1;
                this.mEllipseCenterX = d7 / (d9 - d10);
                this.mEllipseCenterY = d8 / (d9 - d10);
                return;
            }
            this.mLut = new double[101];
            boolean z = this.mVertical;
            this.mEllipseA = d7 * (z ? -1 : 1);
            this.mEllipseB = d8 * (z ? 1 : -1);
            this.mEllipseCenterX = z ? d5 : d3;
            this.mEllipseCenterY = z ? d4 : d6;
            buildTable(d3, d4, d5, d6);
            this.mArcVelocity = this.mArcDistance * this.mOneOverDeltaTime;
        }

        void setPoint(double d) {
            double lookup = lookup((this.mVertical ? this.mTime2 - d : d - this.mTime1) * this.mOneOverDeltaTime) * 1.5707963267948966d;
            this.mTmpSinAngle = Math.sin(lookup);
            this.mTmpCosAngle = Math.cos(lookup);
        }

        double getX() {
            return this.mEllipseCenterX + (this.mEllipseA * this.mTmpSinAngle);
        }

        double getY() {
            return this.mEllipseCenterY + (this.mEllipseB * this.mTmpCosAngle);
        }

        double getDX() {
            double d = this.mEllipseA * this.mTmpCosAngle;
            double hypot = this.mArcVelocity / Math.hypot(d, (-this.mEllipseB) * this.mTmpSinAngle);
            return this.mVertical ? (-d) * hypot : d * hypot;
        }

        double getDY() {
            double d = this.mEllipseA * this.mTmpCosAngle;
            double d2 = (-this.mEllipseB) * this.mTmpSinAngle;
            double hypot = this.mArcVelocity / Math.hypot(d, d2);
            return this.mVertical ? (-d2) * hypot : d2 * hypot;
        }

        public double getLinearX(double d) {
            double d2 = (d - this.mTime1) * this.mOneOverDeltaTime;
            double d3 = this.mX1;
            return d3 + (d2 * (this.mX2 - d3));
        }

        public double getLinearY(double d) {
            double d2 = (d - this.mTime1) * this.mOneOverDeltaTime;
            double d3 = this.mY1;
            return d3 + (d2 * (this.mY2 - d3));
        }

        public double getLinearDX(double d) {
            return this.mEllipseCenterX;
        }

        public double getLinearDY(double d) {
            return this.mEllipseCenterY;
        }

        double lookup(double d) {
            if (d <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.mLut;
            double length = d * (dArr.length - 1);
            int i = (int) length;
            double d2 = length - i;
            double d3 = dArr[i];
            return d3 + (d2 * (dArr[i + 1] - d3));
        }

        private void buildTable(double d, double d2, double d3, double d4) {
            double[] dArr;
            double[] dArr2;
            double d5 = d3 - d;
            double d6 = d2 - d4;
            int i = 0;
            double d7 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            double d8 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            double d9 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            while (true) {
                if (i >= sOurPercent.length) {
                    break;
                }
                int i2 = i;
                double radians = Math.toRadians((i * 90.0d) / (dArr.length - 1));
                double sin = Math.sin(radians) * d5;
                double cos = Math.cos(radians) * d6;
                if (i2 > 0) {
                    d7 += Math.hypot(sin - d8, cos - d9);
                    sOurPercent[i2] = d7;
                }
                i = i2 + 1;
                d8 = sin;
                d9 = cos;
            }
            this.mArcDistance = d7;
            int i3 = 0;
            while (true) {
                double[] dArr3 = sOurPercent;
                if (i3 >= dArr3.length) {
                    break;
                }
                dArr3[i3] = dArr3[i3] / d7;
                i3++;
            }
            int i4 = 0;
            while (true) {
                if (i4 >= this.mLut.length) {
                    return;
                }
                double length = i4 / (dArr2.length - 1);
                int binarySearch = Arrays.binarySearch(sOurPercent, length);
                if (binarySearch >= 0) {
                    this.mLut[i4] = binarySearch / (sOurPercent.length - 1);
                } else if (binarySearch == -1) {
                    this.mLut[i4] = 0.0d;
                } else {
                    int i5 = -binarySearch;
                    int i6 = i5 - 2;
                    double[] dArr4 = sOurPercent;
                    double d10 = dArr4[i6];
                    this.mLut[i4] = (i6 + ((length - d10) / (dArr4[i5 - 1] - d10))) / (dArr4.length - 1);
                }
                i4++;
            }
        }
    }
}

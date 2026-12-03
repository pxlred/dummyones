package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p81 {
    public final long a;

    public /* synthetic */ p81(long j) {
        this.a = j;
    }

    public static final /* synthetic */ p81 a(long j) {
        return new p81(j);
    }

    public static final long b(long j, h91 h91Var) {
        ei1 ei1VarG;
        h91 h91VarF = f(j);
        int i = h91VarF.c;
        int i2 = h91Var.c;
        if ((i | i2) < 0) {
            ei1VarG = y06.G(h91VarF, h91Var);
        } else {
            yp5 yp5Var = fi1.a;
            int i3 = i | (i2 << 6);
            Object objB = yp5Var.b(i3);
            if (objB == null) {
                objB = y06.G(h91VarF, h91Var);
                yp5Var.i(i3, objB);
            }
            ei1VarG = (ei1) objB;
        }
        return ei1VarG.a(j);
    }

    public static long c(long j, float f) {
        return k75.d(h(j), g(j), e(j), f, f(j));
    }

    public static final float d(long j) {
        float fN;
        float f;
        if ((63 & j) == 0) {
            fN = (float) hk8.n((j >>> 56) & 255);
            f = 255.0f;
        } else {
            fN = (float) hk8.n((j >>> 6) & 1023);
            f = 1023.0f;
        }
        return fN / f;
    }

    public static final float e(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) hk8.n((j >>> 32) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 16) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - xr2.a;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    public static final h91 f(long j) {
        float[] fArr = l91.a;
        return l91.y[(int) (j & 63)];
    }

    public static final float g(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) hk8.n((j >>> 40) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 32) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - xr2.a;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    public static final float h(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) hk8.n((j >>> 48) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 48) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - xr2.a;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    public static String i(long j) {
        float fH = h(j);
        float fG = g(j);
        float fE = e(j);
        float fD = d(j);
        String str = f(j).a;
        StringBuilder sbP = wl1.p("Color(", fH, ", ", fG, ", ");
        u06.A(sbP, fE, ", ", fD, ", ");
        return u06.s(sbP, str, ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p81) {
            return this.a == ((p81) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return i(this.a);
    }
}

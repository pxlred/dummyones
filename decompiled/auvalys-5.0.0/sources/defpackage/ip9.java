package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ip9 {
    public final boolean a;
    public final hp9 b;
    public final int c;
    public final vr1[] d;
    public int e;
    public final float[] f;
    public final float[] g;
    public final float[] h;

    public ip9(boolean z, hp9 hp9Var) {
        int i;
        this.a = z;
        this.b = hp9Var;
        if (z && hp9Var.equals(hp9.X)) {
            qi0.p("Lsq2 not (yet) supported for differential axes");
            throw null;
        }
        int iOrdinal = hp9Var.ordinal();
        if (iOrdinal == 0) {
            i = 3;
        } else {
            if (iOrdinal != 1) {
                k91.d();
                throw null;
            }
            i = 2;
        }
        this.c = i;
        this.d = new vr1[20];
        this.f = new float[20];
        this.g = new float[20];
        this.h = new float[3];
    }

    public final void a(long j, float f) {
        int i = (this.e + 1) % 20;
        this.e = i;
        vr1[] vr1VarArr = this.d;
        vr1 vr1Var = vr1VarArr[i];
        if (vr1Var != null) {
            vr1Var.a = j;
            vr1Var.b = f;
        } else {
            vr1 vr1Var2 = new vr1();
            vr1Var2.a = j;
            vr1Var2.b = f;
            vr1VarArr[i] = vr1Var2;
        }
    }

    public final float b(float f) {
        hp9 hp9Var;
        float[] fArr;
        float[] fArr2;
        float f2;
        boolean z;
        int i;
        float f3;
        float fSignum;
        float f4 = 0.0f;
        if (f <= 0.0f) {
            gq3.b("maximumVelocity should be a positive value. You specified=" + f);
        }
        int i2 = this.e;
        vr1[] vr1VarArr = this.d;
        vr1 vr1Var = vr1VarArr[i2];
        if (vr1Var == null) {
            f3 = 0.0f;
            f2 = 0.0f;
        } else {
            int i3 = 0;
            vr1 vr1Var2 = vr1Var;
            while (true) {
                vr1 vr1Var3 = vr1VarArr[i2];
                boolean z2 = this.a;
                hp9Var = this.b;
                fArr = this.f;
                fArr2 = this.g;
                if (vr1Var3 == null) {
                    f2 = f4;
                    z = z2;
                    i = 1;
                    break;
                }
                long j = vr1Var.a;
                f2 = f4;
                int i4 = i2;
                long j2 = vr1Var3.a;
                float f5 = j - j2;
                z = z2;
                i = 1;
                float fAbs = Math.abs(j2 - vr1Var2.a);
                vr1Var2 = (hp9Var == hp9.X || z) ? vr1Var3 : vr1Var;
                if (f5 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                fArr[i3] = vr1Var3.b;
                fArr2[i3] = -f5;
                i2 = (i4 == 0 ? 20 : i4) - 1;
                i3++;
                if (i3 >= 20) {
                    break;
                }
                f4 = f2;
            }
            if (i3 >= this.c) {
                int iOrdinal = hp9Var.ordinal();
                if (iOrdinal == 0) {
                    try {
                        float[] fArr3 = this.h;
                        ut8.n(fArr2, fArr, i3, fArr3);
                        fSignum = fArr3[1];
                    } catch (IllegalArgumentException unused) {
                        fSignum = f2;
                    }
                } else {
                    if (iOrdinal != i) {
                        k91.d();
                        return f2;
                    }
                    int i5 = i3 - i;
                    float f6 = fArr2[i5];
                    int i6 = i5;
                    float fAbs2 = f2;
                    while (i6 > 0) {
                        int i7 = i6 - 1;
                        float f7 = fArr2[i7];
                        if (f6 != f7) {
                            float f8 = (z ? -fArr[i7] : fArr[i6] - fArr[i7]) / (f6 - f7);
                            fAbs2 += Math.abs(f8) * (f8 - (Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2.0f))));
                            if (i6 == i5) {
                                fAbs2 *= 0.5f;
                            }
                        }
                        i6--;
                        f6 = f7;
                    }
                    fSignum = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2.0f));
                }
                f3 = fSignum * 1000.0f;
            } else {
                f3 = f2;
            }
        }
        if (f3 == f2 || Float.isNaN(f3)) {
            return f2;
        }
        if (f3 <= f2) {
            float f9 = -f;
            if (f3 < f9) {
                return f9;
            }
        } else if (f3 > f) {
            f3 = f;
        }
        return f3;
    }

    public /* synthetic */ ip9() {
        this(false, hp9.X);
    }

    public ip9(int i) {
        this(true, hp9.Y);
    }
}

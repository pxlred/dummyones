package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y89 {
    public final int a;
    public final kl5 b;
    public final h13 c;
    public y89 d;
    public long e;
    public long f;
    public long g = Long.MIN_VALUE;
    public final /* synthetic */ z89 h;

    public y89(z89 z89Var, int i, kl5 kl5Var, h13 h13Var) {
        this.h = z89Var;
        this.a = i;
        this.b = kl5Var;
        this.c = h13Var;
    }

    public final void a(long j, long j2, long j3, long j4, float[] fArr) {
        ce7 ce7Var;
        ce7 ce7Var2;
        long j5 = this.h.f;
        kl5 kl5Var = this.b;
        yv5 yv5VarX0 = eh9.x0(kl5Var, 2);
        p74 p74VarA0 = eh9.A0(kl5Var);
        boolean zI = p74VarA0.I();
        go0 go0Var = p74VarA0.J0;
        if (zI) {
            if (((yv5) go0Var.e) != yv5VarX0) {
                long jFloatToRawIntBits = (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32);
                long j6 = yv5VarX0.Z;
                yv5 yv5Var = (yv5) go0Var.e;
                yv5Var.getClass();
                ce7Var = new ce7(t32.I(yv5Var.i0(yv5VarX0, jFloatToRawIntBits)), (4294967295L & (((int) (r3 & 4294967295L)) + ((int) (j6 & 4294967295L)))) | ((((int) (r3 >> 32)) + ((int) (j6 >> 32))) << 32), j3, j4, j5, fArr, kl5Var);
            } else {
                ce7Var = new ce7(j, j2, j3, j4, j5, fArr, kl5Var);
            }
            ce7Var2 = ce7Var;
        } else {
            ce7Var2 = null;
        }
        if (ce7Var2 == null) {
            return;
        }
        this.c.b(ce7Var2);
    }

    public final void b() {
        z89 z89Var = this.h;
        yp5 yp5Var = z89Var.a;
        int i = this.a;
        y89 y89Var = (y89) yp5Var.g(i);
        if (y89Var != null) {
            if (y89Var == this) {
                y89 y89Var2 = this.d;
                this.d = null;
                if (y89Var2 != null) {
                    int iD = yp5Var.d(i);
                    Object[] objArr = yp5Var.c;
                    Object obj = objArr[iD];
                    yp5Var.b[iD] = i;
                    objArr[iD] = y89Var2;
                    return;
                }
                p74 p74VarA0 = eh9.A0(this.b.X);
                if (p74VarA0.H()) {
                    sc7 rectManager = ((rg) s74.a(p74VarA0)).getRectManager();
                    rectManager.getClass();
                    if (p74VarA0.k0 != -4) {
                        yy2 yy2Var = rectManager.c;
                        int iD2 = rectManager.d(p74VarA0);
                        long[] jArr = (long[]) yy2Var.Z;
                        int i2 = iD2 + 2;
                        jArr[i2] = jArr[i2] & 8070450532247928831L;
                        return;
                    }
                    return;
                }
                return;
            }
            int iD3 = yp5Var.d(i);
            Object[] objArr2 = yp5Var.c;
            Object obj2 = objArr2[iD3];
            yp5Var.b[iD3] = i;
            objArr2[iD3] = y89Var;
            while (true) {
                y89 y89Var3 = y89Var.d;
                if (y89Var3 == null) {
                    break;
                }
                if (y89Var3 == this) {
                    y89Var.d = this.d;
                    this.d = null;
                    return;
                }
                y89Var = y89Var3;
            }
        }
        y89 y89Var4 = z89Var.b;
        if (y89Var4 == this) {
            z89Var.b = y89Var4.d;
            this.d = null;
            return;
        }
        y89 y89Var5 = y89Var4 != null ? y89Var4.d : null;
        while (true) {
            y89 y89Var6 = y89Var4;
            y89Var4 = y89Var5;
            if (y89Var4 == null) {
                return;
            }
            if (y89Var4 == this) {
                if (y89Var6 != null) {
                    y89Var6.d = y89Var4.d;
                }
                this.d = null;
                return;
            }
            y89Var5 = y89Var4.d;
        }
    }
}

package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gz4 implements r02 {
    public final ze3 X;
    public boolean Y;
    public long Z = 9223372034707292159L;
    public long h0 = 0;
    public lq5 i0;
    public final /* synthetic */ iz4 j0;

    public gz4(iz4 iz4Var, ze3 ze3Var) {
        this.j0 = iz4Var;
        this.X = ze3Var;
    }

    @Override // defpackage.r02
    public final float a() {
        return this.j0.a();
    }

    public final void d(ze3 ze3Var, float f) {
        iz4 iz4Var = this.j0;
        o80 o80Var = iz4Var.u0;
        if (o80Var == null) {
            o80Var = new o80();
            iz4Var.u0 = o80Var;
        }
        int iQ0 = rt.Q0((ze3[]) o80Var.b, ze3Var);
        if (iQ0 < 0) {
            int i = o80Var.a;
            ze3[] ze3VarArr = (ze3[]) o80Var.b;
            if (i == ze3VarArr.length) {
                int i2 = i * 2;
                o80Var.b = (ze3[]) Arrays.copyOf(ze3VarArr, i2);
                o80Var.c = Arrays.copyOf((float[]) o80Var.c, i2);
                o80Var.d = Arrays.copyOf((byte[]) o80Var.d, i2);
            }
            ((ze3[]) o80Var.b)[i] = ze3Var;
            ((byte[]) o80Var.d)[i] = 3;
            ((float[]) o80Var.c)[i] = f;
            o80Var.a++;
        } else {
            float[] fArr = (float[]) o80Var.c;
            if (fArr[iQ0] == f) {
                byte[] bArr = (byte[]) o80Var.d;
                if (bArr[iQ0] == 2) {
                    bArr[iQ0] = 0;
                }
            } else {
                fArr[iQ0] = f;
                ((byte[]) o80Var.d)[iQ0] = 1;
            }
        }
        ze3 ze3Var2 = this.X;
        if (ze3Var2 == null || tt3.o0(ze3Var, ze3Var2)) {
            return;
        }
        lq5 lq5Var = this.i0;
        if (lq5Var == null) {
            lq5Var = new lq5(2);
            this.i0 = lq5Var;
        }
        if (lq5Var.e(ze3Var)) {
            return;
        }
        lq5Var.a(ze3Var);
    }

    @Override // defpackage.r02
    public final float w0() {
        return this.j0.w0();
    }
}

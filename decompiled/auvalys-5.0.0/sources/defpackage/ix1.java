package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ix1 implements gu5 {
    public final v66 X;
    public final y64 Y;

    public ix1(v66 v66Var, y64 y64Var) {
        this.X = v66Var;
        this.Y = y64Var;
    }

    @Override // defpackage.gu5
    public final long U0(long j, long j2, int i) {
        if (i != 2 || Float.intBitsToFloat((int) (j2 >> 32)) == 0.0f) {
            return 0L;
        }
        throw new CancellationException("Scroll cancelled");
    }

    @Override // defpackage.gu5
    public final Object Y0(long j, long j2, ek1 ek1Var) {
        return new gp9(gp9.a(j2, 0.0f, 0.0f, 1));
    }

    @Override // defpackage.gu5
    public final long e0(int i, long j) {
        if (i != 1) {
            return 0L;
        }
        v66 v66Var = this.X;
        if (Math.abs(v66Var.l()) <= 1.0E-6d) {
            return 0L;
        }
        int i2 = (int) (j >> 32);
        if (Math.abs(Float.intBitsToFloat(i2)) <= 0.0f) {
            return 0L;
        }
        n66 n66VarM = v66Var.m();
        float fL = v66Var.l() * v66Var.o();
        float f = ((n66VarM.b + n66VarM.c) * (-Math.signum(v66Var.l()))) + fL;
        if (v66Var.l() > 0.0f) {
            fL = f;
            f = fL;
        }
        float fA = v62.A(Float.intBitsToFloat(i2), fL, f);
        boolean z = this.Y == y64.Y;
        rx1 rx1Var = v66Var.k;
        return (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(z ? rx1Var.e(fA) : -rx1Var.e(-fA)) << 32);
    }
}

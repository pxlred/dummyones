package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lz4 implements x64 {
    public final kz4 X;

    public lz4(kz4 kz4Var) {
        this.X = kz4Var;
    }

    @Override // defpackage.x64
    public final void C(x64 x64Var, float[] fArr) {
        this.X.y0.C(x64Var, fArr);
    }

    @Override // defpackage.x64
    public final long D() {
        kz4 kz4Var = this.X;
        return (kz4Var.X << 32) | (kz4Var.Y & 4294967295L);
    }

    @Override // defpackage.x64
    public final boolean N() {
        return this.X.y0.A1().r0;
    }

    @Override // defpackage.x64
    public final long R(long j) {
        return this.X.y0.R(dy5.f(j, a()));
    }

    @Override // defpackage.x64
    public final long U(long j) {
        return dy5.f(this.X.y0.U(j), a());
    }

    public final long a() {
        kz4 kz4Var = this.X;
        kz4 kz4VarB = m52.B(kz4Var);
        return dy5.e(i0(kz4VarB.B0, 0L), kz4Var.y0.i0(kz4VarB.y0, 0L));
    }

    @Override // defpackage.x64
    public final x64 a0() {
        kz4 kz4VarY1;
        if (!N()) {
            gq3.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        yv5 yv5Var = ((yv5) this.X.y0.y0.J0.e).A0;
        if (yv5Var == null || (kz4VarY1 = yv5Var.y1()) == null) {
            return null;
        }
        return kz4VarY1.B0;
    }

    @Override // defpackage.x64
    public final long g0(x64 x64Var, long j) {
        return i0(x64Var, j);
    }

    @Override // defpackage.x64
    public final long h0(long j) {
        return dy5.f(this.X.y0.h0(j), a());
    }

    @Override // defpackage.x64
    public final long i0(x64 x64Var, long j) {
        boolean z = x64Var instanceof lz4;
        kz4 kz4Var = this.X;
        if (!z) {
            kz4 kz4VarB = m52.B(kz4Var);
            x64 x64Var2 = kz4VarB.y0;
            long jI0 = i0(kz4VarB.B0, j);
            float f = (int) (kz4VarB.z0 & 4294967295L);
            long jE = dy5.e(jI0, (4294967295L & Float.floatToRawIntBits(f)) | (Float.floatToRawIntBits((int) (r5 >> 32)) << 32));
            x64 x64VarX = x64Var2.x();
            if (x64VarX != null) {
                x64Var2 = x64VarX;
            }
            return dy5.f(jE, ((yv5) x64Var2).i0(x64Var, 0L));
        }
        kz4 kz4Var2 = ((lz4) x64Var).X;
        yv5 yv5Var = kz4Var2.y0;
        yv5Var.K1();
        kz4 kz4VarY1 = kz4Var.y0.w1(yv5Var).y1();
        if (kz4VarY1 != null) {
            long jC = ms3.c(ms3.d(kz4Var2.r1(kz4VarY1, false), t32.I(j)), kz4Var.r1(kz4VarY1, false));
            return (Float.floatToRawIntBits((int) (jC >> 32)) << 32) | (Float.floatToRawIntBits((int) (jC & 4294967295L)) & 4294967295L);
        }
        kz4 kz4VarB2 = m52.B(kz4Var2);
        long jD = ms3.d(ms3.d(kz4Var2.r1(kz4VarB2, false), kz4VarB2.z0), t32.I(j));
        kz4 kz4VarB3 = m52.B(kz4Var);
        long jC2 = ms3.c(jD, ms3.d(kz4Var.r1(kz4VarB3, false), kz4VarB3.z0));
        long jFloatToRawIntBits = Float.floatToRawIntBits((int) (jC2 >> 32));
        long jFloatToRawIntBits2 = Float.floatToRawIntBits((int) (jC2 & 4294967295L)) & 4294967295L;
        yv5 yv5Var2 = kz4VarB3.y0.A0;
        yv5Var2.getClass();
        yv5 yv5Var3 = kz4VarB2.y0.A0;
        yv5Var3.getClass();
        return yv5Var2.i0(yv5Var3, jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
    }

    @Override // defpackage.x64
    public final qc7 k0(x64 x64Var, boolean z) {
        return this.X.y0.k0(x64Var, z);
    }

    @Override // defpackage.x64
    public final long l(long j) {
        return this.X.y0.l(dy5.f(j, a()));
    }

    @Override // defpackage.x64
    public final long m0(long j) {
        return this.X.y0.m0(dy5.f(j, a()));
    }

    @Override // defpackage.x64
    public final x64 x() {
        kz4 kz4VarY1;
        if (!N()) {
            gq3.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        yv5 yv5Var = this.X.y0.A0;
        if (yv5Var == null || (kz4VarY1 = yv5Var.y1()) == null) {
            return null;
        }
        return kz4VarY1.B0;
    }

    @Override // defpackage.x64
    public final void z(float[] fArr) {
        this.X.y0.z(fArr);
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p58 implements in7 {
    public byte X;
    public boolean Y;
    public final /* synthetic */ r58 Z;

    public p58(r58 r58Var) {
        this.Z = r58Var;
    }

    @Override // defpackage.in7
    public final int I(yq3 yq3Var, ut1 ut1Var, int i) {
        a();
        r58 r58Var = this.Z;
        boolean z = r58Var.n0;
        if (z && r58Var.o0 == null) {
            this.X = (byte) 2;
        }
        byte b = this.X;
        if (b == 2) {
            ut1Var.a(4);
            return -4;
        }
        if ((i & 2) != 0 || b == 0) {
            yq3Var.Z = r58Var.m0;
            this.X = (byte) 1;
            return -5;
        }
        if (!z) {
            return -3;
        }
        r58Var.o0.getClass();
        ut1Var.a(1);
        ut1Var.k0 = 0L;
        if ((i & 4) == 0) {
            ut1Var.g(r58Var.p0);
            ut1Var.i0.put(r58Var.o0, 0, r58Var.p0);
        }
        if ((i & 1) == 0) {
            this.X = (byte) 2;
        }
        return -4;
    }

    public final void a() {
        r58 r58Var = this.Z;
        jx2 jx2Var = r58Var.m0;
        if (this.Y) {
            return;
        }
        yy2 yy2Var = r58Var.i0;
        yy2Var.j(new tc(yy2Var, new uc5(1, tj5.f(jx2Var.o), jx2Var, ao9.Z(0L), -9223372036854775807L), (byte) 29));
        this.Y = true;
    }

    @Override // defpackage.in7
    public final boolean h() {
        return this.Z.n0;
    }

    @Override // defpackage.in7
    public final int m(long j) {
        a();
        if (j <= 0 || this.X == 2) {
            return 0;
        }
        this.X = (byte) 2;
        return 1;
    }

    @Override // defpackage.in7
    public final void i() {
    }
}

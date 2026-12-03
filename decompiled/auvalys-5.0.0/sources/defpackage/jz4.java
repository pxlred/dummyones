package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jz4 extends td6 {
    public final /* synthetic */ byte Y;
    public final Object Z;

    public /* synthetic */ jz4(Object obj, byte b) {
        this.Y = b;
        this.Z = obj;
    }

    @Override // defpackage.r02
    public final float a() {
        byte b = this.Y;
        Object obj = this.Z;
        switch (b) {
            case 0:
                return ((iz4) obj).a();
            default:
                return ((rg) obj).getDensity().a();
        }
    }

    @Override // defpackage.td6
    public float d(ze3 ze3Var) {
        h13 h13Var;
        int iQ0;
        s46 snapshotObserver;
        int iQ02;
        switch (this.Y) {
            case 0:
                v13 v13Var = ze3Var.a;
                if (v13Var != null) {
                    return ((Number) v13Var.l(this, Float.valueOf(Float.NaN))).floatValue();
                }
                iz4 iz4Var = (iz4) this.Z;
                if (iz4Var.s0) {
                    return Float.NaN;
                }
                ad7 ad7Var = new ad7();
                ad7Var.X = iz4Var;
                while (true) {
                    o80 o80Var = ((iz4) ad7Var.X).u0;
                    float f = (o80Var == null || (iQ02 = rt.Q0((ze3[]) o80Var.b, ze3Var)) < 0) ? Float.NaN : ((float[]) o80Var.c)[iQ02];
                    boolean zIsNaN = Float.isNaN(f);
                    Object obj = ad7Var.X;
                    if (!zIsNaN) {
                        ((iz4) obj).Q0(iz4Var.f1(), ze3Var);
                        return ze3Var.a(f, ((iz4) ad7Var.X).a1(), iz4Var.a1());
                    }
                    iz4 iz4Var2 = (iz4) obj;
                    v13 v13Var2 = iz4Var2.l0;
                    if (v13Var2 != null && (h13Var = iz4Var2.m0) != null && ((Boolean) h13Var.b(ze3Var)).booleanValue()) {
                        iz4 iz4Var3 = (iz4) ad7Var.X;
                        tq5 tq5Var = iz4Var3.o0;
                        if (tq5Var == null) {
                            long[] jArr = jp7.a;
                            tq5Var = new tq5();
                            iz4Var3.o0 = tq5Var;
                        }
                        Object objG = tq5Var.g(ze3Var);
                        if (objG == null) {
                            objG = new vd6(iz4Var3.g1(), iz4Var3, ze3Var);
                            tq5Var.m(ze3Var, objG);
                        }
                        vd6 vd6Var = (vd6) objG;
                        vd6Var.X = iz4Var3.g1();
                        p46 p46Var = iz4Var.f1().r0;
                        if (p46Var != null && (snapshotObserver = ((rg) p46Var).getSnapshotObserver()) != null) {
                            snapshotObserver.a.c(vd6Var, iz4.x0, new wz3(v13Var2, ad7Var, ze3Var, (byte) 19));
                        }
                        ((iz4) ad7Var.X).Q0(iz4Var.f1(), ze3Var);
                        o80 o80Var2 = ((iz4) ad7Var.X).u0;
                        float f2 = (o80Var2 == null || (iQ0 = rt.Q0((ze3[]) o80Var2.b, ze3Var)) < 0) ? Float.NaN : ((float[]) o80Var2.c)[iQ0];
                        if (!Float.isNaN(f2)) {
                            return ze3Var.a(f2, ((iz4) ad7Var.X).a1(), iz4Var.a1());
                        }
                    }
                    iz4 iz4VarH1 = ((iz4) ad7Var.X).h1();
                    if (iz4VarH1 == null) {
                        ((iz4) ad7Var.X).Q0(iz4Var.f1(), ze3Var);
                        return Float.NaN;
                    }
                    ad7Var.X = iz4VarH1;
                }
                break;
            default:
                return super.d(ze3Var);
        }
    }

    @Override // defpackage.td6
    public final y64 j() {
        byte b = this.Y;
        Object obj = this.Z;
        switch (b) {
            case 0:
                return ((iz4) obj).getLayoutDirection();
            default:
                return ((rg) obj).getLayoutDirection();
        }
    }

    @Override // defpackage.td6
    public final int l() {
        byte b = this.Y;
        Object obj = this.Z;
        switch (b) {
            case 0:
                return ((iz4) obj).A0();
            default:
                return ((rg) obj).getRoot().K0.p.X;
        }
    }

    @Override // defpackage.r02
    public final float w0() {
        byte b = this.Y;
        Object obj = this.Z;
        switch (b) {
            case 0:
                return ((iz4) obj).w0();
            default:
                return ((rg) obj).getDensity().w0();
        }
    }
}

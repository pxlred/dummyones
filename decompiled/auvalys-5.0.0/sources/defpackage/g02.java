package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class g02 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ i02 Y;

    public /* synthetic */ g02(i02 i02Var, byte b) {
        this.X = b;
        this.Y = i02Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        ri7 qi7Var;
        byte b = this.X;
        i02 i02Var = this.Y;
        switch (b) {
            case 0:
                hi7 hi7Var = (hi7) dt1.M(i02Var, li7.b);
                mi7 mi7Var = i02Var.C0;
                if (hi7Var == null) {
                    if (mi7Var != null) {
                        i02Var.s1(mi7Var);
                    }
                    i02Var.C0 = null;
                } else if (mi7Var == null) {
                    aq5 aq5Var = i02Var.u0;
                    g02 g02Var = i02Var.I0;
                    zg9 zg9Var = ki7.a;
                    mi7 mi7Var2 = new mi7();
                    mi7Var2.r1(new rk(aq5Var, g02Var));
                    i02Var.r1(mi7Var2);
                    i02Var.C0 = mi7Var2;
                }
                return dj9.a;
            default:
                en5 en5Var = ((h75) dt1.M(i02Var, j75.b)).d;
                yi7 yi7Var = (yi7) dt1.M(i02Var, li7.a);
                hi7 hi7Var2 = (hi7) dt1.M(i02Var, li7.b);
                wi7 wi7Var = i02Var.G0;
                if (wi7Var != null && tt3.o0(i02Var.E0, yi7Var) && tt3.o0(i02Var.D0, hi7Var2) && tt3.o0(i02Var.F0, en5Var)) {
                    return wi7Var;
                }
                vi7 ui7Var = i02Var.y0 ? new ui7() : s57.n0;
                if (i02Var.z0) {
                    yi7Var.getClass();
                    qi7Var = new qi7();
                } else {
                    qi7Var = s57.l0;
                }
                wi7 wi7Var2 = new wi7(i02Var.v0, i02Var.w0, i02Var.H0, ui7Var, qi7Var, i02Var.A0 ? new si7() : s57.m0, i02Var.B0 ? new oi7() : s57.k0);
                i02Var.G0 = wi7Var2;
                i02Var.E0 = yi7Var;
                i02Var.D0 = hi7Var2;
                i02Var.F0 = en5Var;
                return wi7Var2;
        }
    }
}

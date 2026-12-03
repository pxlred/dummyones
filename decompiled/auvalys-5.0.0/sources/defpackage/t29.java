package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class t29 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ h13 Y;
    public final /* synthetic */ f13 Z;
    public final /* synthetic */ f13 h0;
    public final /* synthetic */ String i0;

    public /* synthetic */ t29(h13 h13Var, f13 f13Var, f13 f13Var2, String str, int i) {
        this.Y = h13Var;
        this.Z = f13Var;
        this.h0 = f13Var2;
        this.i0 = str;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    mp2 mp2Var = l68.c;
                    ll5 ll5VarH = bi1.h(mp2Var, -72057594037927936L, oz.z);
                    nb0 nb0Var = t.j0;
                    b85 b85VarC = de0.c(nb0Var, false);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, b85VarC);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    rr5.l(this.Y, this.Z, mp2Var, b33Var, 384);
                    nb0 nb0Var2 = t.n0;
                    pe0 pe0Var = pe0.a;
                    il5 il5Var = il5.b;
                    de0.a(bi1.j(l68.m(pe0Var.a(il5Var, nb0Var2), 260.0f), 2.0f, -4294967296L, hk7.b(16.0f)), b33Var, 0);
                    z69.b(this.i0, rr5.g0(l68.f(pe0Var.a(il5Var, t.q0), 1.0f), 24.0f, 64.0f), -4294967296L, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).d, b33Var, 384, 0, 130040);
                    ah.f(this.h0, pe0Var.a(rr5.j0(bi1.O(il5Var, bi1.m), 4.0f, 4.0f, 0.0f, 0.0f, 12), nb0Var), false, null, null, null, y06.k, b33Var, 1572864, 60);
                    b33Var.q(true);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                l80.l(this.Y, this.Z, this.h0, this.i0, (lf1) obj, o42.t0(385));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ t29(h13 h13Var, f13 f13Var, String str, f13 f13Var2) {
        this.Y = h13Var;
        this.Z = f13Var;
        this.i0 = str;
        this.h0 = f13Var2;
    }
}

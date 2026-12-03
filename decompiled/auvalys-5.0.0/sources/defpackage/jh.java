package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class jh implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ jh(long j, ll5 ll5Var) {
        this.X = (byte) 0;
        this.Y = j;
        this.Z = ll5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        long j = this.Y;
        Object obj3 = this.Z;
        switch (b) {
            case 0:
                ll5 ll5Var = (ll5) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else if (j == 9205357640488583168L) {
                    b33Var.b0(-1243644858);
                    sd0.i(0, 0, b33Var, ll5Var);
                    b33Var.q(false);
                    break;
                } else {
                    b33Var.b0(-1244013944);
                    ll5 ll5VarL = l68.l(ll5Var, h72.b(j), h72.a(j), 0.0f, 0.0f, 12);
                    b85 b85VarC = de0.c(t.k0, false);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarL);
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
                    sd0.i(0, 1, b33Var, null);
                    b33Var.q(true);
                    b33Var.q(false);
                    break;
                }
            case 1:
                ((Integer) obj2).getClass();
                tt3.h((v05) obj3, j, (lf1) obj, o42.t0(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                k02.f((String) obj3, j, (lf1) obj, o42.t0(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                k02.b((es2) obj3, j, (lf1) obj, o42.t0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                gf8.n((f13) obj3, j, (lf1) obj, o42.t0(1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ jh(Object obj, long j, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = j;
    }
}

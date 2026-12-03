package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cf2 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ float Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ cf2(float f, f13 f13Var, ll5 ll5Var, int i) {
        this.Y = f;
        this.Z = f13Var;
        this.h0 = ll5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.h0;
        Object obj4 = this.Z;
        float f = this.Y;
        switch (b) {
            case 0:
                fp6 fp6Var = (fp6) obj4;
                cs6 cs6Var = (cs6) obj3;
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                int i = cs6Var.c;
                int i2 = cs6Var.d;
                fp6Var.getClass();
                float fB = bf2.b(bf2.a(fp6Var, i, i2, iIntValue, f), iIntValue, iIntValue2);
                break;
            case 1:
                ((Integer) obj2).getClass();
                tt3.q(f, (f13) obj4, (ll5) obj3, (lf1) obj, o42.t0(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                sp8.g((s09) obj4, (ll5) obj3, f, (lf1) obj, o42.t0(57));
                break;
            case 3:
                ((Integer) obj2).getClass();
                aa9.a((ll5) obj4, f, (ce1) obj3, (lf1) obj, o42.t0(385));
                break;
            default:
                z46 z46Var = (z46) obj4;
                ce1 ce1Var = (ce1) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    ll5 ll5VarE0 = rr5.e0(l68.b(il5.b, f, 1), z46Var);
                    el7 el7VarA = cl7.a(rw.g, t.t0, b33Var, 54);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarE0);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, el7VarA);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    b33Var.b0(1884008924);
                    b33Var.q(false);
                    ce1Var.d(gl7.a, b33Var, 6);
                    b33Var.q(true);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ cf2(float f, z46 z46Var, float f2, float f3, ce1 ce1Var) {
        this.Y = f;
        this.Z = z46Var;
        this.h0 = ce1Var;
    }

    public /* synthetic */ cf2(ll5 ll5Var, float f, ce1 ce1Var, int i) {
        this.Z = ll5Var;
        this.Y = f;
        this.h0 = ce1Var;
    }

    public /* synthetic */ cf2(fp6 fp6Var, cs6 cs6Var, float f) {
        this.Z = fp6Var;
        this.h0 = cs6Var;
        this.Y = f;
    }

    public /* synthetic */ cf2(s09 s09Var, ll5 ll5Var, float f, int i) {
        this.Z = s09Var;
        this.h0 = ll5Var;
        this.Y = f;
    }
}

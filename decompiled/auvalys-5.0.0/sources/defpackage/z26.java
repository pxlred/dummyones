package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class z26 implements x13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ v13 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ boolean i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ w13 l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    public /* synthetic */ z26(v13 v13Var, String str, String str2, boolean z, boolean z2, f13 f13Var, f13 f13Var2, f13 f13Var3, x13 x13Var) {
        this.Y = v13Var;
        this.Z = str;
        this.j0 = str2;
        this.h0 = z;
        this.i0 = z2;
        this.k0 = f13Var;
        this.l0 = f13Var2;
        this.m0 = f13Var3;
        this.n0 = x13Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.n0;
        Object obj5 = this.m0;
        w13 w13Var = this.l0;
        Object obj6 = this.k0;
        Object obj7 = this.j0;
        switch (b) {
            case 0:
                w57 w57Var = (w57) obj7;
                aq5 aq5Var = (aq5) obj6;
                v13 v13Var = (v13) w13Var;
                r49 r49Var = (r49) obj5;
                p08 p08Var = (p08) obj4;
                v13 v13Var2 = (v13) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).i(v13Var2) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b33Var.V();
                    break;
                } else {
                    js5 js5Var = js5.p0;
                    boolean z = this.h0;
                    js5Var.h(this.Z, v13Var2, z, this.i0, w57Var, aq5Var, this.Y, v13Var, r49Var, null, rw.Y(-656940872, new zo1((Object) aq5Var, (Object) r49Var, z, (Object) p08Var, (byte) 6), b33Var), b33Var, (iIntValue << 3) & 112);
                    break;
                }
            default:
                String str = (String) obj7;
                f13 f13Var = (f13) obj6;
                f13 f13Var2 = (f13) w13Var;
                f13 f13Var3 = (f13) obj5;
                x13 x13Var = (x13) obj4;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    v13 v13Var3 = this.Y;
                    if (v13Var3 == null) {
                        b33Var2.b0(605898340);
                    } else {
                        b33Var2.b0(1405018429);
                        v13Var3.l(b33Var2, 0);
                    }
                    b33Var2.q(false);
                    y76.g(this.Z, b33Var2, 0);
                    il5 il5Var = il5.b;
                    if (str == null || rp8.e0(str)) {
                        b33Var2.b0(606091533);
                    } else {
                        b33Var2.b0(1405022894);
                        gf8.f(str, rr5.j0(il5Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), 0, b33Var2, 48, 4);
                    }
                    b33Var2.q(false);
                    ll5 ll5VarJ0 = rr5.j0(il5Var, 0.0f, 20.0f, 0.0f, 12.0f, 5);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB = bi1.B(b33Var2, ll5VarJ0);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(p74.W0);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, t.O0, b85VarC);
                    nl8.B(b33Var2, t.N0, sb6VarM);
                    nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var2);
                    nl8.B(b33Var2, t.M0, ll5VarB);
                    o42.p(this.h0, this.i0, f13Var, f13Var2, f13Var3, false, x13Var, b33Var2, 196608, 0);
                    b33Var2.q(true);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ z26(String str, boolean z, boolean z2, w57 w57Var, aq5 aq5Var, v13 v13Var, v13 v13Var2, r49 r49Var, p08 p08Var) {
        this.Z = str;
        this.h0 = z;
        this.i0 = z2;
        this.j0 = w57Var;
        this.k0 = aq5Var;
        this.Y = v13Var;
        this.l0 = v13Var2;
        this.m0 = r49Var;
        this.n0 = p08Var;
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class aw implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ce1 Y;
    public final /* synthetic */ wp7 Z;
    public final /* synthetic */ String h0;
    public final /* synthetic */ f13 i0;
    public final /* synthetic */ float j0;

    public /* synthetic */ aw(ce1 ce1Var, wp7 wp7Var, String str, f13 f13Var, float f, byte b) {
        this.X = b;
        this.Y = ce1Var;
        this.Z = wp7Var;
        this.h0 = str;
        this.i0 = f13Var;
        this.j0 = f;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zh0 zh0Var = kf1.a;
        do3 do3Var = p74.W0;
        float f = this.j0;
        f13 f13Var = this.i0;
        wp7 wp7Var = this.Z;
        ce1 ce1Var = this.Y;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    ll5 ll5VarH = bi1.h(l68.c, ((k76) b33Var.k(i89.a)).a, oz.z);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, b85VarC);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    ce1Var.d(sp8.r(wp7Var.h, b33Var, 2), b33Var, 0);
                    yq yqVar = wp7Var.f;
                    boolean zG = b33Var.g(f13Var) | b33Var.d(f);
                    Object objP = b33Var.P();
                    if (zG || objP == zh0Var) {
                        objP = new dw(f13Var, f, (byte) 0);
                        b33Var.k0(objP);
                    }
                    sp8.e(this.h0, yqVar, (f13) objP, null, null, null, false, false, null, null, b33Var, 6, 0, 1016);
                    b33Var.q(true);
                    break;
                }
            default:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    ll5 ll5VarH2 = bi1.h(l68.c, ((k76) b33Var2.k(i89.a)).a, oz.z);
                    b85 b85VarC2 = de0.c(t.j0, false);
                    int iHashCode2 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM2 = b33Var2.m();
                    ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarH2);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, t.O0, b85VarC2);
                    nl8.B(b33Var2, t.N0, sb6VarM2);
                    nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode2));
                    nl8.y(b33Var2);
                    nl8.B(b33Var2, t.M0, ll5VarB2);
                    ce1Var.d(sp8.r(wp7Var.h, b33Var2, 2), b33Var2, 0);
                    yq yqVar2 = wp7Var.f;
                    boolean zG2 = b33Var2.g(f13Var) | b33Var2.d(f);
                    Object objP2 = b33Var2.P();
                    if (zG2 || objP2 == zh0Var) {
                        objP2 = new dw(f13Var, f, (byte) 1);
                        b33Var2.k0(objP2);
                    }
                    sp8.e(this.h0, yqVar2, (f13) objP2, null, null, null, false, false, null, null, b33Var2, 6, 0, 1016);
                    b33Var2.q(true);
                    break;
                }
        }
        return dj9Var;
    }
}

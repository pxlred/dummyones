package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w11 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public /* synthetic */ w11(bq bqVar, zq5 zq5Var, oc9 oc9Var, wp7 wp7Var, boolean z, boolean z2) {
        this.X = (byte) 2;
        this.h0 = bqVar;
        this.i0 = zq5Var;
        this.j0 = oc9Var;
        this.k0 = wp7Var;
        this.Y = z;
        this.Z = z2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.k0;
        Object obj4 = this.j0;
        Object obj5 = this.i0;
        Object obj6 = this.h0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                s55.p((String) obj6, (String) obj5, this.Y, this.Z, (f13) obj4, (f13) obj3, (lf1) obj, o42.t0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                tt3.n((th6) obj6, (fc5) obj5, this.Y, this.Z, (ll5) obj4, (u15) obj3, (lf1) obj, o42.t0(9));
                break;
            case 2:
                bq bqVar = (bq) obj6;
                zq5 zq5Var = (zq5) obj5;
                oc9 oc9Var = (oc9) obj4;
                wp7 wp7Var = (wp7) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(1 & iIntValue, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    boolean zI = b33Var.i(bqVar) | b33Var.g(zq5Var) | b33Var.i(oc9Var) | b33Var.i(wp7Var);
                    Object objP = b33Var.P();
                    if (zI || objP == kf1.a) {
                        objP = new s04(bqVar, wp7Var, oc9Var, zq5Var);
                        b33Var.k0(objP);
                    }
                    final boolean z = this.Y;
                    final boolean z2 = this.Z;
                    ah.f((f13) ((h23) objP), null, false, null, null, null, rw.Y(2091248332, new v13() { // from class: e04
                        @Override // defpackage.v13
                        public final Object l(Object obj7, Object obj8) {
                            long j;
                            lf1 lf1Var2 = (lf1) obj7;
                            int iIntValue2 = ((Integer) obj8).intValue();
                            b33 b33Var2 = (b33) lf1Var2;
                            if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                boolean z3 = z;
                                hl3 hl3Var = cd4.a;
                                hl3 hl3VarG = z3 ? cd4.g() : cd4.f();
                                String strI = un9.i(z2 ? z3 ? R.string.menus_remove_later : R.string.menus_save_later : z3 ? R.string.menus_unlike : R.string.menus_like, b33Var2);
                                if (z3) {
                                    b33Var2.b0(-355036129);
                                    j = ((k76) b33Var2.k(i89.a)).n ? -205359566290944L : -216397632241664L;
                                } else {
                                    b33Var2.b0(-355035024);
                                    j = ((k76) b33Var2.k(i89.a)).e;
                                }
                                b33Var2.q(false);
                                fi3.a(hl3VarG, strI, null, j, b33Var2, 0, 4);
                            } else {
                                b33Var2.V();
                            }
                            return dj9.a;
                        }
                    }, b33Var), b33Var, 1572864, 62);
                    break;
                }
            case 3:
                ((Integer) obj2).getClass();
                q42.e((np4) obj5, (String) obj6, this.Y, this.Z, (f13) obj4, (f13) obj3, (lf1) obj, o42.t0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                ((s57) obj6).h(this.Y, this.Z, (aq5) obj5, (r49) obj4, (p08) obj3, (lf1) obj, o42.t0(114822145));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ w11(np4 np4Var, String str, boolean z, boolean z2, f13 f13Var, f13 f13Var2, int i) {
        this.X = (byte) 3;
        this.i0 = np4Var;
        this.h0 = str;
        this.Y = z;
        this.Z = z2;
        this.j0 = f13Var;
        this.k0 = f13Var2;
    }

    public /* synthetic */ w11(s57 s57Var, boolean z, boolean z2, aq5 aq5Var, r49 r49Var, p08 p08Var, int i) {
        this.X = (byte) 4;
        this.h0 = s57Var;
        this.Y = z;
        this.Z = z2;
        this.i0 = aq5Var;
        this.j0 = r49Var;
        this.k0 = p08Var;
    }

    public /* synthetic */ w11(Object obj, Object obj2, boolean z, boolean z2, Object obj3, Object obj4, int i, byte b) {
        this.X = b;
        this.h0 = obj;
        this.i0 = obj2;
        this.Y = z;
        this.Z = z2;
        this.j0 = obj3;
        this.k0 = obj4;
    }
}

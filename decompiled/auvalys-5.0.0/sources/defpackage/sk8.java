package defpackage;

import ai.onnxruntime.R;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sk8 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zq5 Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ sk8(zq5 zq5Var, zq5 zq5Var2, byte b) {
        this.X = b;
        this.Y = zq5Var;
        this.Z = zq5Var2;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        float f;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zh0 zh0Var = kf1.a;
        zq5 zq5Var = this.Z;
        zq5 zq5Var2 = this.Y;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    hl3 hl3Var = tq1.a;
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(hl3Var, "search");
                    String strI = un9.i(R.string.you_filter_artists, b33Var);
                    Object objP = b33Var.P();
                    if (objP == zh0Var) {
                        objP = new y68(zq5Var2, (byte) 16);
                        b33Var.k0(objP);
                    }
                    gf8.c(24576, 12, 0L, b33Var, (f13) objP, hl3VarF, strI, false);
                    hl3 hl3VarD = um2.d(jl8.g(), "sync");
                    String strI2 = un9.i(R.string.you_time_transfer, b33Var);
                    Object objP2 = b33Var.P();
                    if (objP2 == zh0Var) {
                        objP2 = new y68(zq5Var, (byte) 17);
                        b33Var.k0(objP2);
                    }
                    gf8.c(24576, 12, 0L, b33Var, (f13) objP2, hl3VarD, strI2, false);
                    break;
                }
            case 1:
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    String strI3 = un9.i(R.string.temu_settings_rename, b33Var2);
                    Object objP3 = b33Var2.P();
                    if (objP3 == zh0Var) {
                        objP3 = new q71(zq5Var2, zq5Var, (byte) 28);
                        b33Var2.k0(objP3);
                    }
                    e86 e86Var2 = di3.a;
                    qv3.a(strI3, (f13) objP3, wl1.f(null, "edit"), null, null, false, false, false, 0L, null, null, null, b33Var2, 48, 0, 4088);
                    break;
                }
            default:
                qe0 qe0Var = (qe0) obj;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                qe0Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((b33) lf1Var3).g(qe0Var) ? 4 : 2;
                }
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    b33Var3.V();
                    break;
                } else {
                    boolean z = Math.abs((qe0Var.c() - qe0Var.d()) + 0.0f) > 4.0f;
                    if (z) {
                        b33Var3.b0(-1232644817);
                        r02 r02Var = (r02) b33Var3.k(jg1.i);
                        WeakHashMap weakHashMap = f0a.v;
                        float fJ0 = r02Var.j0(lp8.c(b33Var3).f.e().b) + 72.0f + 0.0f;
                        b33Var3.q(false);
                        f = fJ0;
                    } else {
                        b33Var3.b0(-1232642017);
                        b33Var3.q(false);
                        f = 0.0f;
                    }
                    d72 d72Var = new d72((((qe0Var.c() - f) + 0.0f) - (z ? 56.0f : 0.0f)) + 0.0f);
                    d72 d72Var2 = new d72(0.0f);
                    if (d72Var.compareTo(d72Var2) < 0) {
                        d72Var = d72Var2;
                    }
                    float f2 = (((it9) zq5Var2.getValue()).a <= 0 || ((it9) zq5Var2.getValue()).b <= 0) ? 1.7777778f : (((it9) zq5Var2.getValue()).a * ((it9) zq5Var2.getValue()).c) / ((it9) zq5Var2.getValue()).b;
                    d72 d72Var3 = new d72(qe0Var.d());
                    float f3 = d72Var.X;
                    float f4 = ((d72) bd1.L0(d72Var3, new d72((f3 * f2) + 0.0f))).X;
                    float f5 = (f4 / f2) + 0.0f;
                    il5 il5Var = il5.b;
                    ll5 ll5VarH = l68.h(rr5.j0(l68.f(il5Var, 1.0f), 0.0f, f, 0.0f, 0.0f, 13), f3);
                    b85 b85VarC = de0.c(t.n0, false);
                    int iHashCode = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM = b33Var3.m();
                    ll5 ll5VarB = bi1.B(b33Var3, ll5VarH);
                    ff1.l.getClass();
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(p74.W0);
                    } else {
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, t.O0, b85VarC);
                    nl8.B(b33Var3, t.N0, sb6VarM);
                    nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var3);
                    nl8.B(b33Var3, t.M0, ll5VarB);
                    Object objP4 = b33Var3.P();
                    if (objP4 == zh0Var) {
                        objP4 = new xq7(zq5Var, (byte) 26);
                        b33Var3.k0(objP4);
                    }
                    yd5.a((h13) objP4, l68.n(il5Var, f4, f5), null, b33Var3, 6, 4);
                    b33Var3.q(true);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}

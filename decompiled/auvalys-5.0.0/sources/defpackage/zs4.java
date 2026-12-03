package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zs4 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ f13 Z;

    public /* synthetic */ zs4(f13 f13Var, f13 f13Var2, byte b) {
        this.X = b;
        this.Y = f13Var;
        this.Z = f13Var2;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        il5 il5Var = il5.b;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    ll5 ll5VarG0 = rr5.g0(l68.f(il5Var, 1.0f), 20.0f, 8.0f);
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, ka1VarA);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    String strI = un9.i(R.string.live_create, b33Var);
                    ll5 ll5VarF = l68.f(il5Var, 1.0f);
                    e86 e86Var = di3.a;
                    n62.h(strI, ll5VarF, wl1.f(null, "add"), false, 52.0f, this.Y, b33Var, 24624, 8);
                    n62.e(wl1.k(10.0f, R.string.live_join_code, b33Var, b33Var, il5Var), l68.f(il5Var, 1.0f), wl1.f(null, "qr"), 52.0f, this.Z, b33Var, 24624, 8);
                    b33Var.q(true);
                    break;
                }
            default:
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    oz.A(un9.i(R.string.start_yt_connect, b33Var2), false, false, null, this.Y, b33Var2, 0, 14);
                    oz.B(wl1.k(8.0f, R.string.start_welcome_skip, b33Var2, b33Var2, il5Var), this.Z, b33Var2, 0);
                    break;
                }
        }
        return dj9Var;
    }
}

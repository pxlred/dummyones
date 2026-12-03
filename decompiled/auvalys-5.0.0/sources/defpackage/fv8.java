package defpackage;

import ai.onnxruntime.R;
import android.content.res.Resources;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fv8 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ h13 Z;

    public /* synthetic */ fv8(h13 h13Var, f13 f13Var) {
        this.X = (byte) 0;
        this.Z = h13Var;
        this.Y = f13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Resources.NotFoundException {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        h13 h13Var = this.Z;
        f13 f13Var = this.Y;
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
                    b85 b85VarC = de0.c(t.j0, false);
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
                    boolean zG = b33Var.g(h13Var);
                    Object objP = b33Var.P();
                    if (zG || objP == kf1.a) {
                        objP = new mi0(h13Var, (byte) 18);
                        b33Var.k0(objP);
                    }
                    rr5.l((h13) objP, f13Var, mp2Var, b33Var, 384);
                    nb0 nb0Var = t.n0;
                    pe0 pe0Var = pe0.a;
                    il5 il5Var = il5.b;
                    de0.a(bi1.j(l68.m(pe0Var.a(il5Var, nb0Var), 260.0f), 2.0f, -4294967296L, hk7.b(16.0f)), b33Var, 0);
                    z69.b(un9.i(R.string.sync_scan_prompt, b33Var), rr5.g0(l68.f(pe0Var.a(il5Var, t.q0), 1.0f), 24.0f, 64.0f), -4294967296L, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).d, b33Var, 384, 0, 130040);
                    b33Var.q(true);
                    break;
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                bi1.c(f13Var, h13Var, (lf1) obj, o42.t0(7));
                break;
            case 2:
                ((Integer) obj2).getClass();
                bi1.c(f13Var, h13Var, (lf1) obj, o42.t0(7));
                break;
            default:
                ((Integer) obj2).getClass();
                eh9.v(f13Var, h13Var, (lf1) obj, o42.t0(55));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ fv8(f13 f13Var, h13 h13Var, int i, byte b) {
        this.X = b;
        this.Y = f13Var;
        this.Z = h13Var;
    }
}

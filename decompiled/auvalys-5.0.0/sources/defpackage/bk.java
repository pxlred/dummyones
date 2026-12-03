package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bk implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ so6 Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ bk(so6 so6Var, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = so6Var;
        this.Z = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Z;
        so6 so6Var = this.Y;
        byte b2 = 1;
        lf1 lf1Var = (lf1) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    st3.d(mk.b.a(Boolean.TRUE), rw.Y(1022273628, new bk(so6Var, zq5Var, b2), b33Var), b33Var, 56);
                    break;
                }
            default:
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    Object objP = b33Var2.P();
                    zh0 zh0Var = kf1.a;
                    if (objP == zh0Var) {
                        objP = new gk((byte) 0);
                        b33Var2.k0(objP);
                    }
                    ll5 ll5VarB = nw7.b(il5.b, false, (h13) objP);
                    boolean zI = b33Var2.i(so6Var);
                    Object objP2 = b33Var2.P();
                    if (zI || objP2 == zh0Var) {
                        objP2 = new ek(so6Var, (byte) 1);
                        b33Var2.k0(objP2);
                    }
                    ll5 ll5VarK0 = mj7.k0(tt3.F0(ll5VarB, (h13) objP2), so6Var.getCanCalculatePosition() ? 1.0f : 0.0f);
                    v13 v13Var = (v13) zq5Var.getValue();
                    Object objP3 = b33Var2.P();
                    if (objP3 == zh0Var) {
                        objP3 = th.c;
                        b33Var2.k0(objP3);
                    }
                    b85 b85Var = (b85) objP3;
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarK0);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(p74.W0);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, t.O0, b85Var);
                    nl8.B(b33Var2, t.N0, sb6VarM);
                    nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var2);
                    nl8.B(b33Var2, t.M0, ll5VarB2);
                    v13Var.l(b33Var2, 0);
                    b33Var2.q(true);
                    break;
                }
        }
        return dj9Var;
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wp3 {
    public final dr5 a = new dr5(new up3[16]);
    public final e86 b = n62.N(Boolean.FALSE);
    public long c = Long.MIN_VALUE;
    public final e86 d = n62.N(Boolean.TRUE);

    public final void a(int i, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-318043801);
        int i2 = (b33Var.i(this) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(null);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            if (((Boolean) this.d.getValue()).booleanValue() || ((Boolean) this.b.getValue()).booleanValue()) {
                b33Var.b0(-144841960);
                boolean zI = b33Var.i(this);
                Object objP2 = b33Var.P();
                if (zI || objP2 == zh0Var) {
                    objP2 = new re(zq5Var, this, (ek1) null);
                    b33Var.k0(objP2);
                }
                mj7.W(b33Var, (v13) objP2, this);
                b33Var.q(false);
            } else {
                b33Var.b0(-143455237);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w0(this, i, (byte) 16);
        }
    }
}

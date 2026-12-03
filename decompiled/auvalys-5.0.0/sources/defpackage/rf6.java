package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rf6 {
    public static final rf6 a = new rf6();
    public static final e86 b = n62.N(null);
    public static final e86 c = n62.N(null);

    public static void b(pf6 pf6Var) {
        b.setValue(pf6Var);
    }

    public final void a(final th6 th6Var, lf1 lf1Var, final int i) {
        int i2;
        zb7 zb7VarU;
        v13 v13Var;
        th6Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1795038591);
        byte b2 = 4;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(th6Var) : b33Var.i(th6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.g(this) ? 32 : 16;
        }
        final byte b3 = 1;
        final byte b4 = 0;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new Object();
                b33Var.k0(objP);
            }
            boolean zI = b33Var.i(objP);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new fn(objP, b2);
                b33Var.k0(objP2);
            }
            mj7.R(objP, (h13) objP2, b33Var);
            if (c.getValue() != objP) {
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    v13Var = new v13(this) { // from class: of6
                        public final /* synthetic */ rf6 Y;

                        {
                            this.Y = this;
                        }

                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b5 = b4;
                            dj9 dj9Var = dj9.a;
                            int i3 = i;
                            th6 th6Var2 = th6Var;
                            rf6 rf6Var = this.Y;
                            lf1 lf1Var2 = (lf1) obj;
                            ((Integer) obj2).getClass();
                            switch (b5) {
                                case 0:
                                    rf6Var.a(th6Var2, lf1Var2, o42.t0(i3 | 1));
                                    break;
                                default:
                                    rf6Var.a(th6Var2, lf1Var2, o42.t0(i3 | 1));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    zb7VarU.d = v13Var;
                }
                return;
            }
            pf6 pf6Var = (pf6) b.getValue();
            int i3 = pf6Var == null ? -1 : qf6.a[pf6Var.ordinal()];
            if (i3 == -1) {
                b33Var.b0(643638047);
                b33Var.q(false);
            } else if (i3 == 1) {
                b33Var.b0(1544777129);
                Object objP3 = b33Var.P();
                if (objP3 == zh0Var) {
                    objP3 = new ou5((byte) 17);
                    b33Var.k0(objP3);
                }
                t32.f(th6Var, (f13) objP3, b33Var, (i2 & 14) | 56);
                b33Var.q(false);
            } else if (i3 == 2) {
                b33Var.b0(1544779268);
                Object objP4 = b33Var.P();
                if (objP4 == zh0Var) {
                    objP4 = new ou5((byte) 18);
                    b33Var.k0(objP4);
                }
                t32.i(th6Var, (f13) objP4, b33Var, (i2 & 14) | 56);
                b33Var.q(false);
            } else {
                if (i3 != 3) {
                    throw yf9.c(b33Var, 1544776051, false);
                }
                b33Var.b0(1544781257);
                Object objP5 = b33Var.P();
                if (objP5 == zh0Var) {
                    objP5 = new ou5((byte) 19);
                    b33Var.k0(objP5);
                }
                t32.h(th6Var, (f13) objP5, b33Var, (i2 & 14) | 56);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            v13Var = new v13(this) { // from class: of6
                public final /* synthetic */ rf6 Y;

                {
                    this.Y = this;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    byte b5 = b3;
                    dj9 dj9Var = dj9.a;
                    int i32 = i;
                    th6 th6Var2 = th6Var;
                    rf6 rf6Var = this.Y;
                    lf1 lf1Var2 = (lf1) obj;
                    ((Integer) obj2).getClass();
                    switch (b5) {
                        case 0:
                            rf6Var.a(th6Var2, lf1Var2, o42.t0(i32 | 1));
                            break;
                        default:
                            rf6Var.a(th6Var2, lf1Var2, o42.t0(i32 | 1));
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }
}

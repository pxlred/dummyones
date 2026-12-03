package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qa0 implements e49 {
    public final ce1 a;
    public final kr5 b = new kr5();
    public final e86 c = n62.N(null);

    public qa0(ce1 ce1Var) {
        this.a = ce1Var;
    }

    @Override // defpackage.e49
    public final Object a(w39 w39Var, vt8 vt8Var) {
        ek1 ek1Var = null;
        Object objG = r55.G(new pv((Object) fr5.X, (Object) this.b, (Object) new ll(this, new pa0(w39Var), ek1Var, (byte) 1), ek1Var, (byte) 5), vt8Var);
        return objG == jm1.X ? objG : dj9.a;
    }

    public final void b(final f13 f13Var, lf1 lf1Var, final int i) {
        final f13 f13Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(723898654);
        int i2 = (b33Var.g(this) ? 32 : 16) | i;
        final byte b = 0;
        final byte b2 = 1;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            pa0 pa0Var = (pa0) this.c.getValue();
            if (pa0Var == null) {
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new v13(this, f13Var, i, b) { // from class: oa0
                        public final /* synthetic */ byte X;
                        public final /* synthetic */ qa0 Y;
                        public final /* synthetic */ f13 Z;

                        {
                            this.X = b;
                            this.Y = this;
                        }

                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b3 = this.X;
                            dj9 dj9Var = dj9.a;
                            f13 f13Var3 = this.Z;
                            qa0 qa0Var = this.Y;
                            lf1 lf1Var2 = (lf1) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    qa0Var.b(f13Var3, lf1Var2, o42.t0(7));
                                    break;
                                default:
                                    qa0Var.b(f13Var3, lf1Var2, o42.t0(7));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    return;
                }
                return;
            }
            f13Var2 = f13Var;
            this.a.m(pa0Var, pa0Var.a, f13Var2, b33Var, 384);
        } else {
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            zb7VarU2.d = new v13(this, f13Var2, i, b2) { // from class: oa0
                public final /* synthetic */ byte X;
                public final /* synthetic */ qa0 Y;
                public final /* synthetic */ f13 Z;

                {
                    this.X = b2;
                    this.Y = this;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    byte b3 = this.X;
                    dj9 dj9Var = dj9.a;
                    f13 f13Var3 = this.Z;
                    qa0 qa0Var = this.Y;
                    lf1 lf1Var2 = (lf1) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            qa0Var.b(f13Var3, lf1Var2, o42.t0(7));
                            break;
                        default:
                            qa0Var.b(f13Var3, lf1Var2, o42.t0(7));
                            break;
                    }
                    return dj9Var;
                }
            };
        }
    }
}

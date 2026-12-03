package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class zv5 {
    public static final hq5 a;

    static {
        hq5 hq5Var = jx5.a;
        a = new hq5();
    }

    public static final void a(kl5 kl5Var, int i, int i2) {
        if (!(kl5Var instanceof c02)) {
            b(kl5Var, i & kl5Var.Z, i2);
            return;
        }
        c02 c02Var = (c02) kl5Var;
        int i3 = c02Var.s0;
        b(kl5Var, i3 & i, i2);
        int i4 = (~i3) & i;
        for (kl5 kl5Var2 = c02Var.t0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
            a(kl5Var2, i4, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(kl5 kl5Var, int i, int i2) {
        if (i2 != 0 || kl5Var.g1()) {
            if ((i & 2) != 0 && (kl5Var instanceof h74)) {
                d6.O((h74) kl5Var);
                if (i2 == 2) {
                    eh9.x0(kl5Var, 2).N1();
                }
            }
            if ((i & 128) != 0 && i2 != 2) {
                eh9.A0(kl5Var).E();
            }
            if ((4194304 & i) != 0 && i2 != 2) {
                eh9.A0(kl5Var).V(false);
            }
            if ((i & 256) != 0 && (kl5Var instanceof d53)) {
                if (i2 == 1) {
                    p74 p74VarA0 = eh9.A0(kl5Var);
                    p74VarA0.b0(p74VarA0.T0 + 1);
                } else if (i2 == 2) {
                    eh9.A0(kl5Var).b0(r0.T0 - 1);
                }
                if (i2 != 2) {
                    p74 p74VarA02 = eh9.A0(kl5Var);
                    if (p74VarA02.T0 != 0 && !p74VarA02.p() && !p74VarA02.q() && !p74VarA02.S0) {
                        rg rgVar = (rg) s74.a(p74VarA02);
                        ya4 ya4Var = (ya4) rgVar.Y0.f;
                        if (p74VarA02.T0 > 0) {
                            ((dr5) ya4Var.X).b(p74VarA02);
                            p74VarA02.S0 = true;
                        }
                        rgVar.E(null);
                    }
                }
            }
            if ((i & 4) != 0 && (kl5Var instanceof m92)) {
                y12.i0((m92) kl5Var);
            }
            if ((i & 8) != 0 && (kl5Var instanceof ow7)) {
                eh9.A0(kl5Var).v0 = true;
            }
            if ((i & 64) != 0 && (kl5Var instanceof g86)) {
                t74 t74Var = eh9.A0((g86) kl5Var).K0;
                t74Var.p.v0 = true;
                oz4 oz4Var = t74Var.q;
                if (oz4Var != null) {
                    oz4Var.B0 = true;
                }
            }
            if ((i & 2048) != 0 && (kl5Var instanceof iv2)) {
                iv2 iv2Var = (iv2) kl5Var;
                xs0.b = null;
                iv2Var.R(xs0.a);
                if (xs0.b != null) {
                    kl5 kl5Var2 = (kl5) iv2Var;
                    if (!kl5Var2.X.r0) {
                        gq3.b("visitChildren called on an unattached node");
                    }
                    dr5 dr5Var = new dr5(new kl5[16]);
                    kl5 kl5Var3 = kl5Var2.X;
                    kl5 kl5Var4 = kl5Var3.j0;
                    if (kl5Var4 == null) {
                        eh9.N(dr5Var, kl5Var3);
                    } else {
                        dr5Var.b(kl5Var4);
                    }
                    while (true) {
                        int i3 = dr5Var.Z;
                        if (i3 == 0) {
                            break;
                        }
                        kl5 kl5VarT0 = (kl5) dr5Var.k(i3 - 1);
                        if ((kl5VarT0.h0 & 1024) == 0) {
                            eh9.N(dr5Var, kl5VarT0);
                        } else {
                            while (true) {
                                if (kl5VarT0 == null) {
                                    break;
                                }
                                if ((kl5VarT0.Z & 1024) != 0) {
                                    dr5 dr5Var2 = null;
                                    while (kl5VarT0 != null) {
                                        if (kl5VarT0 instanceof sv2) {
                                            sv2 sv2Var = (sv2) kl5VarT0;
                                            tu2 tu2Var = ((zu2) ((rg) eh9.B0(sv2Var)).getFocusOwner()).d;
                                            if (tu2Var.c.a(sv2Var)) {
                                                tu2Var.a();
                                            }
                                        } else if ((kl5VarT0.Z & 1024) != 0 && (kl5VarT0 instanceof c02)) {
                                            int i4 = 0;
                                            for (kl5 kl5Var5 = ((c02) kl5VarT0).t0; kl5Var5 != null; kl5Var5 = kl5Var5.j0) {
                                                if ((kl5Var5.Z & 1024) != 0) {
                                                    i4++;
                                                    if (i4 == 1) {
                                                        kl5VarT0 = kl5Var5;
                                                    } else {
                                                        if (dr5Var2 == null) {
                                                            dr5Var2 = new dr5(new kl5[16]);
                                                        }
                                                        if (kl5VarT0 != null) {
                                                            dr5Var2.b(kl5VarT0);
                                                            kl5VarT0 = null;
                                                        }
                                                        dr5Var2.b(kl5Var5);
                                                    }
                                                }
                                            }
                                            if (i4 == 1) {
                                            }
                                        }
                                        kl5VarT0 = eh9.t0(dr5Var2);
                                    }
                                } else {
                                    kl5VarT0 = kl5VarT0.j0;
                                }
                            }
                        }
                    }
                }
            }
            if ((i & 4096) != 0 && (kl5Var instanceof eu2)) {
                eu2 eu2Var = (eu2) kl5Var;
                tu2 tu2Var2 = ((zu2) ((rg) eh9.B0(eu2Var)).getFocusOwner()).d;
                if (tu2Var2.d.a(eu2Var)) {
                    tu2Var2.a();
                }
            }
            if ((i & 2097152) != 0 && (kl5Var instanceof rp3) && i2 == 2) {
                ((rp3) kl5Var).F0();
            }
        }
    }

    public static final void c(kl5 kl5Var) {
        if (!kl5Var.r0) {
            gq3.b("autoInvalidateUpdatedNode called on unattached node");
        }
        a(kl5Var, -1, 0);
    }

    public static final int d(jl5 jl5Var) {
        int i = jl5Var instanceof f74 ? 3 : 1;
        if (jl5Var instanceof l92) {
            i |= 4;
        }
        if (jl5Var instanceof mw7) {
            i |= 8;
        }
        if (jl5Var instanceof yn6) {
            i |= 16;
        }
        if (jl5Var instanceof f86) {
            i |= 64;
        }
        return jl5Var instanceof we0 ? 524288 | i : i;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int e(kl5 kl5Var) {
        int i;
        int i2 = kl5Var.Z;
        if (i2 != 0) {
            return i2;
        }
        Class<?> cls = kl5Var.getClass();
        hq5 hq5Var = a;
        int iD = hq5Var.d(cls);
        if (iD >= 0) {
            return hq5Var.c[iD];
        }
        int i3 = kl5Var instanceof h74 ? 3 : 1;
        if (kl5Var instanceof m92) {
            i3 |= 4;
        }
        if (kl5Var instanceof ow7) {
            i3 |= 8;
        }
        if (kl5Var instanceof un6) {
            i3 |= 16;
        }
        if (kl5Var instanceof nl5) {
            i3 |= 32;
        }
        if (kl5Var instanceof g86) {
            i3 |= 64;
        }
        if (kl5Var instanceof b06) {
            i = 4194304;
        } else {
            if (!(kl5Var instanceof v64)) {
                if (kl5Var instanceof g85) {
                    i3 |= 128;
                }
                if (kl5Var instanceof d53) {
                    i3 |= 256;
                }
                if (kl5Var instanceof sv2) {
                    i3 |= 1024;
                }
                if (kl5Var instanceof iv2) {
                    i3 |= 2048;
                }
                if (kl5Var instanceof eu2) {
                    i3 |= 4096;
                }
                if (kl5Var instanceof e54) {
                    i3 |= 8192;
                }
                if (kl5Var instanceof lg) {
                    i3 |= 16384;
                }
                if (kl5Var instanceof gg1) {
                    i3 |= 32768;
                }
                if (kl5Var instanceof of9) {
                    i3 |= 262144;
                }
                if (kl5Var instanceof we0) {
                    i3 |= 524288;
                }
                if (kl5Var instanceof kj9) {
                    i3 |= 1048576;
                }
                if (kl5Var instanceof rp3) {
                    i3 |= 2097152;
                }
                if (kl5Var instanceof v94) {
                    i3 |= 8388608;
                }
                hq5Var.g(i3, cls);
                return i3;
            }
            i = 4194432;
        }
        i3 |= i;
        if (kl5Var instanceof d53) {
        }
        if (kl5Var instanceof sv2) {
        }
        if (kl5Var instanceof iv2) {
        }
        if (kl5Var instanceof eu2) {
        }
        if (kl5Var instanceof e54) {
        }
        if (kl5Var instanceof lg) {
        }
        if (kl5Var instanceof gg1) {
        }
        if (kl5Var instanceof of9) {
        }
        if (kl5Var instanceof we0) {
        }
        if (kl5Var instanceof kj9) {
        }
        if (kl5Var instanceof rp3) {
        }
        if (kl5Var instanceof v94) {
        }
        hq5Var.g(i3, cls);
        return i3;
    }

    public static final int f(kl5 kl5Var) {
        if (!(kl5Var instanceof c02)) {
            return e(kl5Var);
        }
        c02 c02Var = (c02) kl5Var;
        int iF = c02Var.s0;
        for (kl5 kl5Var2 = c02Var.t0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
            iF |= f(kl5Var2);
        }
        return iF;
    }

    public static final boolean g(int i) {
        return ((i & 128) != 0) | ((i & 4194304) != 0);
    }
}

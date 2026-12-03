package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wv5 implements xv5 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [dr5] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [dr5] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [kl5] */
    /* JADX WARN: Type inference failed for: r7v1, types: [kl5] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [kl5] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // defpackage.xv5
    public final boolean c(kl5 kl5Var) {
        ?? dr5Var = 0;
        while (true) {
            int i = 0;
            if (kl5Var == 0) {
                return false;
            }
            if (kl5Var instanceof un6) {
                ((un6) kl5Var).g0();
            } else if ((kl5Var.Z & 16) != 0 && (kl5Var instanceof c02)) {
                kl5 kl5Var2 = kl5Var.t0;
                dr5Var = dr5Var;
                kl5Var = kl5Var;
                while (kl5Var2 != null) {
                    if ((kl5Var2.Z & 16) != 0) {
                        i++;
                        dr5Var = dr5Var;
                        if (i == 1) {
                            kl5Var = kl5Var2;
                        } else {
                            if (dr5Var == 0) {
                                dr5Var = new dr5(new kl5[16]);
                            }
                            if (kl5Var != 0) {
                                dr5Var.b(kl5Var);
                                kl5Var = 0;
                            }
                            dr5Var.b(kl5Var2);
                        }
                    }
                    kl5Var2 = kl5Var2.j0;
                    dr5Var = dr5Var;
                    kl5Var = kl5Var;
                }
                if (i == 1) {
                }
            }
            kl5Var = eh9.t0(dr5Var);
        }
    }

    @Override // defpackage.xv5
    public final int d() {
        return 16;
    }

    @Override // defpackage.xv5
    public final void f(p74 p74Var, long j, rb3 rb3Var, int i, boolean z) {
        p74Var.A(j, rb3Var, i, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [kl5] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [kl5] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [dr5] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [dr5] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // defpackage.xv5
    public final boolean j(rb3 rb3Var, p74 p74Var) {
        yv5 yv5Var = (yv5) p74Var.J0.e;
        yv5Var.getClass();
        kl5 kl5VarD1 = yv5Var.D1(zv5.g(16));
        if (kl5VarD1 != null && kl5VarD1.r0) {
            if (!kl5VarD1.X.r0) {
                gq3.b("visitLocalDescendants called on an unattached node");
            }
            kl5 kl5Var = kl5VarD1.X;
            if ((kl5Var.h0 & 16) != 0) {
                while (kl5Var != null) {
                    if ((kl5Var.Z & 16) != 0) {
                        c02 c02VarT0 = kl5Var;
                        ?? dr5Var = 0;
                        while (c02VarT0 != 0) {
                            if (c02VarT0 instanceof un6) {
                                if (((un6) c02VarT0).Q0()) {
                                    rb3Var.Z = rb3Var.X.b - 1;
                                    return true;
                                }
                            } else if ((c02VarT0.Z & 16) != 0 && (c02VarT0 instanceof c02)) {
                                kl5 kl5Var2 = c02VarT0.t0;
                                int i = 0;
                                c02VarT0 = c02VarT0;
                                dr5Var = dr5Var;
                                while (kl5Var2 != null) {
                                    if ((kl5Var2.Z & 16) != 0) {
                                        i++;
                                        dr5Var = dr5Var;
                                        if (i == 1) {
                                            c02VarT0 = kl5Var2;
                                        } else {
                                            if (dr5Var == 0) {
                                                dr5Var = new dr5(new kl5[16]);
                                            }
                                            if (c02VarT0 != 0) {
                                                dr5Var.b(c02VarT0);
                                                c02VarT0 = 0;
                                            }
                                            dr5Var.b(kl5Var2);
                                        }
                                    }
                                    kl5Var2 = kl5Var2.j0;
                                    c02VarT0 = c02VarT0;
                                    dr5Var = dr5Var;
                                }
                                if (i == 1) {
                                }
                            }
                            c02VarT0 = eh9.t0(dr5Var);
                        }
                    }
                    kl5Var = kl5Var.j0;
                }
            }
        }
        return false;
    }

    @Override // defpackage.xv5
    public final boolean l(p74 p74Var) {
        return true;
    }
}

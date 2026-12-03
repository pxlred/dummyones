package defpackage;

import android.os.Trace;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sv2 extends kl5 implements gg1, sx5, nl5, kj9, b02 {
    public final boolean s0;
    public final v13 t0;
    public boolean u0;
    public boolean v0;
    public final int w0;
    public pn7 x0;

    public sv2(int i, v13 v13Var, int i2) {
        i = (i2 & 1) != 0 ? 1 : i;
        boolean z = (i2 & 2) == 0;
        v13Var = (i2 & 4) != 0 ? null : v13Var;
        this.s0 = z;
        this.t0 = v13Var;
        this.w0 = i;
    }

    @Override // defpackage.sx5
    public final void J0() {
        x1();
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    @Override // defpackage.kl5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k1() {
        int iOrdinal = w1().ordinal();
        if (iOrdinal == 0) {
            zu2 zu2Var = (zu2) ((rg) eh9.B0(this)).getFocusOwner();
            zu2Var.c(8, true, false);
            if (this.s0) {
                zu2Var.a.C();
            }
            zu2Var.d.a();
        } else if (iOrdinal == 1) {
            xu2 focusOwner = ((rg) eh9.B0(this)).getFocusOwner();
            sv2 sv2VarA = a52.A(this);
            if (sv2VarA != null && sv2VarA.s0) {
                zu2 zu2Var2 = (zu2) focusOwner;
                zu2Var2.a.C();
                zu2Var2.d.a();
            }
        } else if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                k91.d();
                return;
            }
        }
        pn7 pn7Var = this.x0;
        if (pn7Var != null) {
            ((z44) pn7Var).Q();
        }
        this.x0 = null;
    }

    @Override // defpackage.kl5
    public final void l1() {
        if (w1().b()) {
            ((zu2) ((rg) eh9.B0(this)).getFocusOwner()).c(8, true, true);
        }
    }

    public final boolean r1(int i) {
        int iOrdinal = q42.N(this, i).ordinal();
        if (iOrdinal == 0) {
            return q42.O(this);
        }
        if (iOrdinal == 1) {
            return false;
        }
        if (iOrdinal == 2) {
            return true;
        }
        if (iOrdinal == 3) {
            return false;
        }
        k91.d();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [kl5] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [kl5] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [dr5] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [dr5] */
    public final void s1(ov2 ov2Var, ov2 ov2Var2) {
        go0 go0Var;
        v13 v13Var;
        zu2 zu2Var = (zu2) ((rg) eh9.B0(this)).getFocusOwner();
        sv2 sv2VarG = zu2Var.g();
        if (!ov2Var.equals(ov2Var2) && (v13Var = this.t0) != null) {
            v13Var.l(ov2Var, ov2Var2);
        }
        kl5 kl5Var = this.X;
        if (!kl5Var.r0) {
            gq3.b("visitAncestors called on an unattached node");
        }
        kl5 kl5Var2 = this.X;
        p74 p74VarA0 = eh9.A0(this);
        while (p74VarA0 != null) {
            if ((((kl5) p74VarA0.J0.g).h0 & 5120) != 0) {
                while (kl5Var2 != null) {
                    int i = kl5Var2.Z;
                    if ((i & 5120) != 0) {
                        if (kl5Var2 != kl5Var && (i & 1024) != 0) {
                            return;
                        }
                        if ((i & 4096) != 0) {
                            c02 c02VarT0 = kl5Var2;
                            ?? dr5Var = 0;
                            while (c02VarT0 != 0) {
                                if (c02VarT0 instanceof eu2) {
                                    eu2 eu2Var = (eu2) c02VarT0;
                                    if (sv2VarG == zu2Var.g()) {
                                        eu2Var.U(ov2Var2);
                                    }
                                } else if ((c02VarT0.Z & 4096) != 0 && (c02VarT0 instanceof c02)) {
                                    kl5 kl5Var3 = c02VarT0.t0;
                                    int i2 = 0;
                                    c02VarT0 = c02VarT0;
                                    dr5Var = dr5Var;
                                    while (kl5Var3 != null) {
                                        if ((kl5Var3.Z & 4096) != 0) {
                                            i2++;
                                            dr5Var = dr5Var;
                                            if (i2 == 1) {
                                                c02VarT0 = kl5Var3;
                                            } else {
                                                if (dr5Var == 0) {
                                                    dr5Var = new dr5(new kl5[16]);
                                                }
                                                if (c02VarT0 != 0) {
                                                    dr5Var.b(c02VarT0);
                                                    c02VarT0 = 0;
                                                }
                                                dr5Var.b(kl5Var3);
                                            }
                                        }
                                        kl5Var3 = kl5Var3.j0;
                                        c02VarT0 = c02VarT0;
                                        dr5Var = dr5Var;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                c02VarT0 = eh9.t0(dr5Var);
                            }
                        }
                    }
                    kl5Var2 = kl5Var2.i0;
                }
            }
            p74VarA0 = p74VarA0.u();
            kl5Var2 = (p74VarA0 == null || (go0Var = p74VarA0.J0) == null) ? null : (wx8) go0Var.f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [kl5] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [kl5] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [dr5] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [dr5] */
    public final gv2 t1() {
        boolean z;
        go0 go0Var;
        gv2 gv2Var = new gv2();
        gv2Var.a = true;
        kv2 kv2Var = kv2.b;
        gv2Var.b = kv2Var;
        gv2Var.c = kv2Var;
        gv2Var.d = kv2Var;
        gv2Var.e = kv2Var;
        gv2Var.f = kv2Var;
        gv2Var.g = kv2Var;
        gv2Var.h = kv2Var;
        gv2Var.i = kv2Var;
        gv2Var.j = new ah2((byte) 15);
        gv2Var.k = new ah2((byte) 16);
        gv2Var.l = u02.n0;
        int i = this.w0;
        if (i == 1) {
            z = true;
        } else if (i == 0) {
            z = !(((ar3) ((cr3) ((br3) dt1.M(this, jg1.n))).a.getValue()).a == 1);
        } else {
            if (i != 2) {
                qi0.p("Unknown Focusability");
                return null;
            }
            z = false;
        }
        gv2Var.a = z;
        kl5 kl5Var = this.X;
        if (!kl5Var.r0) {
            gq3.b("visitAncestors called on an unattached node");
        }
        kl5 kl5Var2 = this.X;
        p74 p74VarA0 = eh9.A0(this);
        loop0: while (p74VarA0 != null) {
            if ((((kl5) p74VarA0.J0.g).h0 & 3072) != 0) {
                while (kl5Var2 != null) {
                    int i2 = kl5Var2.Z;
                    if ((i2 & 3072) != 0) {
                        if (kl5Var2 != kl5Var && (i2 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i2 & 2048) != 0) {
                            ?? dr5Var = 0;
                            c02 c02VarT0 = kl5Var2;
                            while (c02VarT0 != 0) {
                                if (c02VarT0 instanceof iv2) {
                                    ((iv2) c02VarT0).R(gv2Var);
                                } else if ((c02VarT0.Z & 2048) != 0 && (c02VarT0 instanceof c02)) {
                                    kl5 kl5Var3 = c02VarT0.t0;
                                    int i3 = 0;
                                    c02VarT0 = c02VarT0;
                                    dr5Var = dr5Var;
                                    while (kl5Var3 != null) {
                                        if ((kl5Var3.Z & 2048) != 0) {
                                            i3++;
                                            dr5Var = dr5Var;
                                            if (i3 == 1) {
                                                c02VarT0 = kl5Var3;
                                            } else {
                                                if (dr5Var == 0) {
                                                    dr5Var = new dr5(new kl5[16]);
                                                }
                                                if (c02VarT0 != 0) {
                                                    dr5Var.b(c02VarT0);
                                                    c02VarT0 = 0;
                                                }
                                                dr5Var.b(kl5Var3);
                                            }
                                        }
                                        kl5Var3 = kl5Var3.j0;
                                        c02VarT0 = c02VarT0;
                                        dr5Var = dr5Var;
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                c02VarT0 = eh9.t0(dr5Var);
                            }
                        }
                    }
                    kl5Var2 = kl5Var2.i0;
                }
            }
            p74VarA0 = p74VarA0.u();
            kl5Var2 = (p74VarA0 == null || (go0Var = p74VarA0.J0) == null) ? null : (wx8) go0Var.f;
        }
        return gv2Var;
    }

    public final qc7 u1(x64 x64Var) {
        qc7 qc7Var = t1().l;
        return qc7Var != u02.n0 ? x64Var == null ? qc7Var : qc7Var.j(x64Var.i0(eh9.z0(this), 0L)) : x64Var != null ? x64Var.k0(eh9.z0(this), false) : n62.k(0L, y32.e0(eh9.z0(this).Z));
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x009f, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final v94 v1() {
        go0 go0Var;
        Object obj;
        if (!this.X.r0) {
            gq3.b("visitAncestors called on an unattached node");
        }
        kl5 kl5Var = this.X.i0;
        p74 p74VarA0 = eh9.A0(this);
        while (true) {
            if (p74VarA0 == null) {
                break;
            }
            if ((((kl5) p74VarA0.J0.g).h0 & 8388640) != 0) {
                while (kl5Var != null) {
                    int i = kl5Var.Z;
                    if ((i & 8388640) != 0) {
                        if ((8388608 & i) != 0) {
                            if (!(kl5Var instanceof v94)) {
                                if (kl5Var instanceof c02) {
                                    kl5Var = null;
                                    for (kl5 kl5Var2 = ((c02) kl5Var).t0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
                                        if (kl5Var2 instanceof v94) {
                                            kl5Var = kl5Var2;
                                        }
                                    }
                                } else {
                                    kl5Var = null;
                                }
                            }
                            v94 v94Var = (v94) kl5Var;
                            if (v94Var != null) {
                                return v94Var;
                            }
                        } else if ((i & 32) == 0) {
                            continue;
                        } else {
                            if (kl5Var instanceof nl5) {
                                obj = kl5Var;
                            } else if (kl5Var instanceof c02) {
                                obj = null;
                                for (kl5 kl5Var3 = ((c02) kl5Var).t0; kl5Var3 != null; kl5Var3 = kl5Var3.j0) {
                                    if (kl5Var3 instanceof nl5) {
                                        obj = kl5Var3;
                                    }
                                }
                            } else {
                                obj = null;
                            }
                            nl5 nl5Var = (nl5) obj;
                            if (nl5Var != null && nl5Var.r0().r(tt3.b)) {
                                return (v94) nl5Var.r0().w();
                            }
                        }
                    }
                    kl5Var = kl5Var.i0;
                }
            }
            p74VarA0 = p74VarA0.u();
            kl5Var = (p74VarA0 == null || (go0Var = p74VarA0.J0) == null) ? null : (wx8) go0Var.f;
        }
    }

    public final ov2 w1() {
        sv2 sv2VarG;
        go0 go0Var;
        boolean z = this.r0;
        ov2 ov2Var = ov2.Z;
        if (!z || (sv2VarG = ((zu2) ((rg) eh9.B0(this)).getFocusOwner()).g()) == null) {
            return ov2Var;
        }
        if (this == sv2VarG) {
            return ov2.X;
        }
        if (sv2VarG.r0) {
            if (!sv2VarG.X.r0) {
                gq3.b("visitAncestors called on an unattached node");
            }
            kl5 kl5Var = sv2VarG.X.i0;
            p74 p74VarA0 = eh9.A0(sv2VarG);
            while (p74VarA0 != null) {
                if ((((kl5) p74VarA0.J0.g).h0 & 1024) != 0) {
                    while (kl5Var != null) {
                        if ((kl5Var.Z & 1024) != 0) {
                            kl5 kl5VarT0 = kl5Var;
                            dr5 dr5Var = null;
                            while (kl5VarT0 != null) {
                                if (kl5VarT0 instanceof sv2) {
                                    if (this == ((sv2) kl5VarT0)) {
                                        return ov2.Y;
                                    }
                                } else if ((kl5VarT0.Z & 1024) != 0 && (kl5VarT0 instanceof c02)) {
                                    int i = 0;
                                    for (kl5 kl5Var2 = ((c02) kl5VarT0).t0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
                                        if ((kl5Var2.Z & 1024) != 0) {
                                            i++;
                                            if (i == 1) {
                                                kl5VarT0 = kl5Var2;
                                            } else {
                                                if (dr5Var == null) {
                                                    dr5Var = new dr5(new kl5[16]);
                                                }
                                                if (kl5VarT0 != null) {
                                                    dr5Var.b(kl5VarT0);
                                                    kl5VarT0 = null;
                                                }
                                                dr5Var.b(kl5Var2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                kl5VarT0 = eh9.t0(dr5Var);
                            }
                        }
                        kl5Var = kl5Var.i0;
                    }
                }
                p74VarA0 = p74VarA0.u();
                kl5Var = (p74VarA0 == null || (go0Var = p74VarA0.J0) == null) ? null : (wx8) go0Var.f;
            }
        }
        return ov2Var;
    }

    public final void x1() {
        int iOrdinal = w1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return;
                }
                k91.d();
                return;
            }
        }
        ad7 ad7Var = new ad7();
        f72.P(this, new by1(ad7Var, this, (byte) 9));
        Object obj = ad7Var.X;
        if (obj == null) {
            tt3.N0("focusProperties");
            throw null;
        }
        if (((ev2) obj).c()) {
            return;
        }
        ((zu2) ((rg) eh9.B0(this)).getFocusOwner()).c(8, true, true);
    }

    public final boolean y1(int i) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            return t1().a ? r1(i) : op8.h(this, i, new hg(i, (byte) 6));
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.kj9
    public final void e1() {
    }

    @Override // defpackage.kl5
    public final void j1() {
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qw7 {
    public final kl5 a;
    public final boolean b;
    public final p74 c;
    public final lw7 d;
    public qw7 e;
    public final int f;

    public qw7(kl5 kl5Var, boolean z, p74 p74Var, lw7 lw7Var) {
        this.a = kl5Var;
        this.b = z;
        this.c = p74Var;
        this.d = lw7Var;
        this.f = p74Var.Y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [kl5] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [kl5] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [dr5] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [dr5] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final qc7 a(yv5 yv5Var) {
        c02 c02VarT0;
        qw7 qw7VarL = l();
        if (qw7VarL == null) {
            return qc7.e;
        }
        kl5 kl5Var = (kl5) qw7VarL.c.J0.g;
        if ((kl5Var.h0 & 8) != 0) {
            loop0: while (kl5Var != null) {
                if ((kl5Var.Z & 8) != 0) {
                    c02VarT0 = kl5Var;
                    ?? dr5Var = 0;
                    while (c02VarT0 != 0) {
                        if (c02VarT0 instanceof ow7) {
                            if (c02VarT0.y()) {
                                break loop0;
                            }
                        } else if ((c02VarT0.Z & 8) != 0 && (c02VarT0 instanceof c02)) {
                            kl5 kl5Var2 = c02VarT0.t0;
                            int i = 0;
                            c02VarT0 = c02VarT0;
                            dr5Var = dr5Var;
                            while (kl5Var2 != null) {
                                if ((kl5Var2.Z & 8) != 0) {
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
                if ((kl5Var.h0 & 8) == 0) {
                    break;
                }
                kl5Var = kl5Var.j0;
            }
            c02VarT0 = 0;
        } else {
            c02VarT0 = 0;
        }
        ow7 ow7Var = (ow7) c02VarT0;
        yv5 yv5VarX0 = ow7Var != null ? eh9.x0(ow7Var, 8) : null;
        return yv5VarX0 == null ? qw7VarL.a(yv5Var) : yv5VarX0.k0(yv5Var, true);
    }

    public final qw7 b(zi7 zi7Var, h13 h13Var) {
        lw7 lw7Var = new lw7();
        lw7Var.Z = false;
        lw7Var.h0 = false;
        h13Var.b(lw7Var);
        qw7 qw7Var = new qw7(new pw7(h13Var), false, new p74(true, this.f + (zi7Var != null ? 1000000000 : 2000000000)), lw7Var);
        qw7Var.e = this;
        return qw7Var;
    }

    public final void c(p74 p74Var, ArrayList arrayList) {
        dr5 dr5VarY = p74Var.y();
        Object[] objArr = dr5VarY.X;
        int i = dr5VarY.Z;
        for (int i2 = 0; i2 < i; i2++) {
            p74 p74Var2 = (p74) objArr[i2];
            if (p74Var2.H() && !p74Var2.U0) {
                if (p74Var2.J0.g(8)) {
                    arrayList.add(o42.D(p74Var2, this.b));
                } else {
                    c(p74Var2, arrayList);
                }
            }
        }
    }

    public final yv5 d() {
        if (!n()) {
            ow7 ow7VarF = f();
            return ow7VarF != null ? eh9.x0(ow7VarF, 8) : (lq3) this.c.J0.d;
        }
        qw7 qw7VarL = l();
        if (qw7VarL != null) {
            return qw7VarL.d();
        }
        return null;
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2) {
        q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            qw7 qw7Var = (qw7) arrayList.get(size2);
            if (qw7Var.o()) {
                arrayList2.add(qw7Var);
            } else if (!qw7Var.d.h0) {
                qw7Var.e(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ow7 f() {
        kl5 kl5VarT0;
        boolean z;
        boolean z2 = this.d.Z;
        Object obj = null;
        p74 p74Var = this.c;
        if (z2) {
            kl5 kl5Var = (kl5) p74Var.J0.g;
            if ((kl5Var.h0 & 8) != 0) {
                kl5VarT0 = null;
                while (kl5Var != null) {
                    if ((kl5Var.Z & 8) != 0) {
                        kl5 kl5VarT02 = kl5Var;
                        dr5 dr5Var = null;
                        while (kl5VarT02 != null) {
                            if (kl5VarT02 instanceof ow7) {
                                ow7 ow7Var = (ow7) kl5VarT02;
                                if (ow7Var.y()) {
                                    if (ow7Var.a1()) {
                                        return ow7Var;
                                    }
                                    if (kl5VarT0 == null) {
                                        kl5VarT0 = ow7Var;
                                    }
                                }
                                z = false;
                            } else {
                                z = true;
                            }
                            if (z && (kl5VarT02.Z & 8) != 0 && (kl5VarT02 instanceof c02)) {
                                int i = 0;
                                for (kl5 kl5Var2 = ((c02) kl5VarT02).t0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
                                    if ((kl5Var2.Z & 8) != 0) {
                                        i++;
                                        if (i == 1) {
                                            kl5VarT02 = kl5Var2;
                                        } else {
                                            if (dr5Var == null) {
                                                dr5Var = new dr5(new kl5[16]);
                                            }
                                            if (kl5VarT02 != null) {
                                                dr5Var.b(kl5VarT02);
                                                kl5VarT02 = null;
                                            }
                                            dr5Var.b(kl5Var2);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            kl5VarT02 = eh9.t0(dr5Var);
                        }
                    }
                    if ((kl5Var.h0 & 8) == 0) {
                        break;
                    }
                    kl5Var = kl5Var.j0;
                }
                obj = kl5VarT0;
            }
        } else {
            kl5 kl5Var3 = (kl5) p74Var.J0.g;
            if ((kl5Var3.h0 & 8) != 0) {
                loop3: while (kl5Var3 != null) {
                    if ((kl5Var3.Z & 8) != 0) {
                        kl5VarT0 = kl5Var3;
                        dr5 dr5Var2 = null;
                        while (kl5VarT0 != null) {
                            if (kl5VarT0 instanceof ow7) {
                                if (((ow7) kl5VarT0).y()) {
                                    obj = kl5VarT0;
                                }
                            } else if ((kl5VarT0.Z & 8) != 0 && (kl5VarT0 instanceof c02)) {
                                int i2 = 0;
                                for (kl5 kl5Var4 = ((c02) kl5VarT0).t0; kl5Var4 != null; kl5Var4 = kl5Var4.j0) {
                                    if ((kl5Var4.Z & 8) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            kl5VarT0 = kl5Var4;
                                        } else {
                                            if (dr5Var2 == null) {
                                                dr5Var2 = new dr5(new kl5[16]);
                                            }
                                            if (kl5VarT0 != null) {
                                                dr5Var2.b(kl5VarT0);
                                                kl5VarT0 = null;
                                            }
                                            dr5Var2.b(kl5Var4);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            kl5VarT0 = eh9.t0(dr5Var2);
                        }
                    }
                    if ((kl5Var3.h0 & 8) == 0) {
                        break;
                    }
                    kl5Var3 = kl5Var3.j0;
                }
            }
        }
        return (ow7) obj;
    }

    public final qc7 g() {
        yv5 yv5VarD = d();
        if (yv5VarD != null) {
            if (!yv5VarD.A1().r0) {
                yv5VarD = null;
            }
            if (yv5VarD != null) {
                return w02.T(yv5VarD).k0(yv5VarD, true);
            }
        }
        return qc7.e;
    }

    public final qc7 h() {
        yv5 yv5VarD = d();
        if (yv5VarD != null) {
            if (!yv5VarD.A1().r0) {
                yv5VarD = null;
            }
            if (yv5VarD != null) {
                return w02.v(yv5VarD, true);
            }
        }
        return qc7.e;
    }

    public final List i(boolean z, boolean z2) {
        if (!z && this.d.h0) {
            return ge2.X;
        }
        ArrayList arrayList = new ArrayList();
        if (!o()) {
            return q(arrayList, z2);
        }
        ArrayList arrayList2 = new ArrayList();
        e(arrayList, arrayList2);
        return arrayList2;
    }

    public final lw7 k() {
        boolean zO = o();
        lw7 lw7Var = this.d;
        if (!zO) {
            return lw7Var;
        }
        lw7 lw7Var2 = new lw7();
        lw7Var2.Z = lw7Var.Z;
        lw7Var2.h0 = lw7Var.h0;
        lw7Var2.X.j(lw7Var.X);
        p(new ArrayList(), lw7Var2);
        return lw7Var2;
    }

    public final qw7 l() {
        p74 p74VarU;
        qw7 qw7Var = this.e;
        if (qw7Var != null) {
            return qw7Var;
        }
        p74 p74Var = this.c;
        boolean z = this.b;
        if (z) {
            p74VarU = p74Var.u();
            while (p74VarU != null) {
                lw7 lw7VarW = p74VarU.w();
                if (lw7VarW != null && lw7VarW.Z) {
                    break;
                }
                p74VarU = p74VarU.u();
            }
            p74VarU = null;
        } else {
            p74VarU = null;
        }
        if (p74VarU == null) {
            p74 p74VarU2 = p74Var.u();
            while (true) {
                if (p74VarU2 == null) {
                    p74VarU = null;
                    break;
                }
                if (p74VarU2.J0.g(8)) {
                    p74VarU = p74VarU2;
                    break;
                }
                p74VarU2 = p74VarU2.u();
            }
        }
        if (p74VarU == null) {
            return null;
        }
        return o42.D(p74VarU, z);
    }

    public final qc7 m() {
        b02 b02VarF = f();
        if (b02VarF == null) {
            return ((lq3) this.c.J0.d).X1();
        }
        kl5 kl5Var = ((kl5) b02VarF).X;
        Object objG = this.d.X.g(kw7.b);
        if (objG == null) {
            objG = null;
        }
        return y32.z(kl5Var, objG != null, true);
    }

    public final boolean n() {
        return this.e != null;
    }

    public final boolean o() {
        return this.b && this.d.Z;
    }

    public final void p(ArrayList arrayList, lw7 lw7Var) {
        if (this.d.h0) {
            return;
        }
        q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            qw7 qw7Var = (qw7) arrayList.get(size2);
            if (!qw7Var.o()) {
                lw7Var.c(qw7Var.d);
                qw7Var.p(arrayList, lw7Var);
            }
        }
    }

    public final List q(ArrayList arrayList, boolean z) {
        if (n()) {
            return ge2.X;
        }
        c(this.c, arrayList);
        if (z) {
            lw7 lw7Var = this.d;
            tq5 tq5Var = lw7Var.X;
            Object objG = tq5Var.g(tw7.A);
            if (objG == null) {
                objG = null;
            }
            zi7 zi7Var = (zi7) objG;
            if (zi7Var != null && lw7Var.Z && !arrayList.isEmpty()) {
                arrayList.add(b(zi7Var, new gs7((Object) zi7Var, (byte) 2)));
            }
            vw7 vw7Var = tw7.a;
            if (tq5Var.c(vw7Var) && !arrayList.isEmpty() && lw7Var.Z) {
                Object objG2 = tq5Var.g(vw7Var);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                String str = list != null ? (String) i81.L0(list) : null;
                if (str != null) {
                    arrayList.add(0, b(null, new sj6(str, (byte) 24)));
                }
            }
        }
        return arrayList;
    }
}

package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jz6 implements in7 {
    public final int X;
    public final /* synthetic */ lz6 Y;

    public jz6(lz6 lz6Var, int i) {
        this.Y = lz6Var;
        this.X = i;
    }

    @Override // defpackage.in7
    public final int I(yq3 yq3Var, ut1 ut1Var, int i) {
        int i2;
        lz6 lz6Var = this.Y;
        int i3 = this.X;
        if (lz6Var.C()) {
            return -3;
        }
        lz6Var.x(i3);
        hn7 hn7Var = lz6Var.z0[i3];
        boolean z = lz6Var.U0;
        hn7Var.getClass();
        boolean z2 = (i & 2) != 0;
        s41 s41Var = hn7Var.b;
        synchronized (hn7Var) {
            ut1Var.j0 = false;
            int i4 = hn7Var.q;
            int i5 = hn7Var.s;
            int i6 = i4 + i5;
            int i7 = hn7Var.x;
            boolean z3 = i7 != -1 && i6 >= i7;
            if (!(i5 != hn7Var.p) || z3) {
                if (!z && !hn7Var.y && !z3) {
                    jx2 jx2Var = hn7Var.B;
                    if (jx2Var == null || (!z2 && jx2Var == hn7Var.g)) {
                        i2 = -3;
                    } else {
                        hn7Var.p(jx2Var, yq3Var);
                        i2 = -5;
                    }
                }
                ut1Var.Y = 4;
                ut1Var.k0 = Long.MIN_VALUE;
                i2 = -4;
            } else {
                jx2 jx2Var2 = ((gn7) hn7Var.c.l(i6)).a;
                if (!z2 && jx2Var2 == hn7Var.g) {
                    int iL = hn7Var.l(hn7Var.s);
                    if (hn7Var.o(iL)) {
                        ut1Var.Y = hn7Var.m[iL];
                        if (hn7Var.s == hn7Var.p - 1 && (z || hn7Var.y)) {
                            ut1Var.a(536870912);
                        }
                        ut1Var.k0 = hn7Var.n[iL];
                        s41Var.a = hn7Var.l[iL];
                        s41Var.b = hn7Var.k[iL];
                        s41Var.c = hn7Var.o[iL];
                        i2 = -4;
                    } else {
                        ut1Var.j0 = true;
                        i2 = -3;
                    }
                }
                hn7Var.p(jx2Var2, yq3Var);
                i2 = -5;
            }
        }
        if (i2 == -4 && !ut1Var.c(4)) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                mk2 mk2Var = hn7Var.a;
                s41 s41Var2 = hn7Var.b;
                ie0 ie0Var = (ie0) mk2Var.f;
                if (z4) {
                    mk2.h(ie0Var, ut1Var, s41Var2, (i86) mk2Var.d);
                } else {
                    mk2Var.f = mk2.h(ie0Var, ut1Var, s41Var2, (i86) mk2Var.d);
                }
            }
            if (!z4) {
                hn7Var.s++;
            }
        }
        if (i2 == -3) {
            lz6Var.y(i3);
        }
        return i2;
    }

    @Override // defpackage.in7
    public final boolean h() {
        lz6 lz6Var = this.Y;
        return !lz6Var.C() && lz6Var.z0[this.X].n(lz6Var.U0);
    }

    @Override // defpackage.in7
    public final void i() throws IOException {
        int i = this.X;
        lz6 lz6Var = this.Y;
        hn7 hn7Var = lz6Var.z0[i];
        ba2 ba2Var = hn7Var.h;
        if (ba2Var != null && ba2Var.e() == 1) {
            aa2 aa2VarG = hn7Var.h.g();
            aa2VarG.getClass();
            throw aa2VarG;
        }
        eq eqVar = lz6Var.q0;
        int iO = lz6Var.h0.O(lz6Var.J0);
        IOException iOException = (IOException) eqVar.h0;
        if (iOException != null) {
            throw iOException;
        }
        su4 su4Var = (su4) eqVar.Z;
        if (su4Var != null) {
            if (iO == Integer.MIN_VALUE) {
                iO = su4Var.X;
            }
            IOException iOException2 = su4Var.i0;
            if (iOException2 != null && su4Var.j0 > iO) {
                throw iOException2;
            }
        }
    }

    @Override // defpackage.in7
    public final int m(long j) {
        int iK;
        lz6 lz6Var = this.Y;
        int i = this.X;
        boolean z = false;
        if (lz6Var.C()) {
            return 0;
        }
        lz6Var.x(i);
        hn7 hn7Var = lz6Var.z0[i];
        boolean z2 = lz6Var.U0;
        synchronized (hn7Var) {
            int iL = hn7Var.l(hn7Var.s);
            int i2 = hn7Var.s;
            int i3 = hn7Var.p;
            if ((i2 != i3) && j >= hn7Var.n[iL]) {
                if (j <= hn7Var.w || !z2) {
                    iK = hn7Var.k(iL, i3 - i2, j, true);
                    if (iK == -1) {
                    }
                } else {
                    iK = i3 - i2;
                }
            }
            iK = 0;
        }
        synchronized (hn7Var) {
            if (iK >= 0) {
                try {
                    if (hn7Var.s + iK <= hn7Var.p) {
                        z = true;
                    }
                } finally {
                }
            }
            w02.A(z);
            hn7Var.s += iK;
        }
        if (iK == 0) {
            lz6Var.y(i);
        }
        return iK;
    }
}

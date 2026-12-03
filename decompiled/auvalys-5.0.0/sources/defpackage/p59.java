package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p59 {
    public final cp a;
    public final long b;
    public final c79 c;
    public final gy5 d;
    public final p79 e;
    public long f;
    public final cp g;
    public final h69 h;
    public final d79 i;

    public p59(h69 h69Var, gy5 gy5Var, d79 d79Var, p79 p79Var) {
        cp cpVar = h69Var.a;
        long j = h69Var.b;
        c79 c79Var = d79Var != null ? d79Var.a : null;
        this.a = cpVar;
        this.b = j;
        this.c = c79Var;
        this.d = gy5Var;
        this.e = p79Var;
        this.f = j;
        this.g = cpVar;
        this.h = h69Var;
        this.i = d79Var;
    }

    public final List a(h13 h13Var) {
        if (!q79.c(this.f)) {
            return r55.Z(new kb1("", 0), new fz7(q79.f(this.f), q79.f(this.f)));
        }
        sc2 sc2Var = (sc2) h13Var.b(this);
        if (sc2Var != null) {
            return r55.Y(sc2Var);
        }
        return null;
    }

    public final Integer b() {
        c79 c79Var = this.c;
        if (c79Var == null) {
            return null;
        }
        oo5 oo5Var = c79Var.b;
        int iE = q79.e(this.f);
        gy5 gy5Var = this.d;
        return Integer.valueOf(gy5Var.i(oo5Var.c(oo5Var.d(gy5Var.n(iE)), true)));
    }

    public final Integer c() {
        c79 c79Var = this.c;
        if (c79Var == null) {
            return null;
        }
        int iF = q79.f(this.f);
        gy5 gy5Var = this.d;
        return Integer.valueOf(gy5Var.i(c79Var.i(c79Var.b.d(gy5Var.n(iF)))));
    }

    public final Integer d() {
        int length;
        c79 c79Var = this.c;
        if (c79Var == null) {
            return null;
        }
        int iR = r();
        while (true) {
            cp cpVar = this.a;
            if (iR < cpVar.Y.length()) {
                int length2 = this.g.Y.length() - 1;
                if (iR <= length2) {
                    length2 = iR;
                }
                long jL = c79Var.l(length2);
                int i = q79.c;
                int i2 = (int) (jL & 4294967295L);
                if (i2 > iR) {
                    length = this.d.i(i2);
                    break;
                }
                iR++;
            } else {
                length = cpVar.Y.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer e() {
        int i;
        c79 c79Var = this.c;
        if (c79Var == null) {
            return null;
        }
        int iR = r();
        while (true) {
            if (iR <= 0) {
                i = 0;
                break;
            }
            int length = this.g.Y.length() - 1;
            if (iR <= length) {
                length = iR;
            }
            long jL = c79Var.l(length);
            int i2 = q79.c;
            int i3 = (int) (jL >> 32);
            if (i3 < iR) {
                i = this.d.i(i3);
                break;
            }
            iR--;
        }
        return Integer.valueOf(i);
    }

    public final boolean f() {
        c79 c79Var = this.c;
        return (c79Var != null ? c79Var.j(r()) : null) != bg7.Y;
    }

    public final int g(int i, c79 c79Var) {
        int iR = r();
        p79 p79Var = this.e;
        if (p79Var.a == null) {
            p79Var.a = Float.valueOf(c79Var.c(iR).a);
        }
        oo5 oo5Var = c79Var.b;
        int iD = oo5Var.d(iR) + i;
        if (iD < 0) {
            return 0;
        }
        if (iD >= oo5Var.f) {
            return this.g.Y.length();
        }
        float fB = oo5Var.b(iD) - 1.0f;
        Float f = p79Var.a;
        f.getClass();
        float fFloatValue = f.floatValue();
        if ((f() && fFloatValue >= c79Var.h(iD)) || (!f() && fFloatValue <= c79Var.g(iD))) {
            return oo5Var.c(iD, true);
        }
        return this.d.i(oo5Var.g((Float.floatToRawIntBits(fB) & 4294967295L) | (Float.floatToRawIntBits(f.floatValue()) << 32)));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(d79 d79Var, int i) {
        qc7 qc7VarK0;
        x64 x64Var = d79Var.b;
        c79 c79Var = d79Var.a;
        if (x64Var == null) {
            qc7VarK0 = qc7.e;
        } else {
            x64 x64Var2 = d79Var.c;
            qc7VarK0 = x64Var2 != null ? x64Var2.k0(x64Var, true) : null;
            if (qc7VarK0 == null) {
            }
        }
        long j = this.h.b;
        int i2 = q79.c;
        gy5 gy5Var = this.d;
        qc7 qc7VarC = c79Var.c(gy5Var.n((int) (j & 4294967295L)));
        float f = qc7VarC.a;
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (qc7VarK0.d() & 4294967295L)) * i) + qc7VarC.b;
        return gy5Var.i(c79Var.b.g((Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(f) << 32)));
    }

    public final void i() {
        p79 p79Var = this.e;
        p79Var.a = null;
        cp cpVar = this.g;
        if (cpVar.Y.length() > 0) {
            if (f()) {
                k();
                return;
            }
            p79Var.a = null;
            if (cpVar.Y.length() > 0) {
                String str = cpVar.Y;
                long j = this.f;
                int i = q79.c;
                int iF = c0a.f((int) (j & 4294967295L), str);
                if (iF != -1) {
                    q(iF, iF);
                }
            }
        }
    }

    public final void j() {
        this.e.a = null;
        cp cpVar = this.g;
        String str = cpVar.Y;
        String str2 = cpVar.Y;
        if (str.length() > 0) {
            int iC = jp8.c(str2, q79.e(this.f));
            if (iC == q79.e(this.f) && iC != str2.length()) {
                iC = jp8.c(str2, iC + 1);
            }
            q(iC, iC);
        }
    }

    public final void k() {
        this.e.a = null;
        cp cpVar = this.g;
        if (cpVar.Y.length() > 0) {
            String str = cpVar.Y;
            long j = this.f;
            int i = q79.c;
            int iG = c0a.g((int) (j & 4294967295L), str);
            if (iG != -1) {
                q(iG, iG);
            }
        }
    }

    public final void l() {
        this.e.a = null;
        cp cpVar = this.g;
        String str = cpVar.Y;
        String str2 = cpVar.Y;
        if (str.length() > 0) {
            int iD = jp8.d(str2, q79.f(this.f));
            if (iD == q79.f(this.f) && iD != 0) {
                iD = jp8.d(str2, iD - 1);
            }
            q(iD, iD);
        }
    }

    public final void m() {
        p79 p79Var = this.e;
        p79Var.a = null;
        cp cpVar = this.g;
        if (cpVar.Y.length() > 0) {
            if (!f()) {
                k();
                return;
            }
            p79Var.a = null;
            if (cpVar.Y.length() > 0) {
                String str = cpVar.Y;
                long j = this.f;
                int i = q79.c;
                int iF = c0a.f((int) (j & 4294967295L), str);
                if (iF != -1) {
                    q(iF, iF);
                }
            }
        }
    }

    public final void n() {
        Integer numB;
        this.e.a = null;
        if (this.g.Y.length() <= 0 || (numB = b()) == null) {
            return;
        }
        int iIntValue = numB.intValue();
        q(iIntValue, iIntValue);
    }

    public final void o() {
        Integer numC;
        this.e.a = null;
        if (this.g.Y.length() <= 0 || (numC = c()) == null) {
            return;
        }
        int iIntValue = numC.intValue();
        q(iIntValue, iIntValue);
    }

    public final void p() {
        if (this.g.Y.length() > 0) {
            int i = q79.c;
            this.f = or8.a((int) (this.b >> 32), (int) (this.f & 4294967295L));
        }
    }

    public final void q(int i, int i2) {
        this.f = or8.a(i, i2);
    }

    public final int r() {
        long j = this.f;
        int i = q79.c;
        return this.d.n((int) (j & 4294967295L));
    }
}

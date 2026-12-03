package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ro5 {
    public cp a;
    public zv2 b;
    public int c;
    public boolean d;
    public int e;
    public int f;
    public List g;
    public c30 h;
    public vj5 i;
    public r02 k;
    public b89 l;
    public r81 m;
    public y64 n;
    public c79 o;
    public qo5 r;
    public long s;
    public boolean t;
    public long j = d6.z(Float.NaN, Float.NaN);
    public int p = -1;
    public int q = -1;

    public ro5(cp cpVar, b89 b89Var, zv2 zv2Var, int i, boolean z, int i2, int i3, List list, c30 c30Var) {
        this.a = cpVar;
        this.b = zv2Var;
        this.c = i;
        this.d = z;
        this.e = i2;
        this.f = i3;
        this.g = list;
        this.h = c30Var;
        this.l = b89Var;
    }

    public final int a(int i, y64 y64Var) {
        r81 r81Var;
        int i2 = this.p;
        int i3 = this.q;
        if (i == i2 && i2 != -1 && y64Var == this.n && ((r81Var = this.m) == null || !r81Var.a())) {
            return i3;
        }
        long jA = ri1.a(0, i, 0, Integer.MAX_VALUE);
        if (this.f > 1) {
            jA = h(jA, y64Var);
        }
        int iB = hk8.b(b(jA, y64Var).e);
        int i4 = qi1.i(jA);
        if (iB < i4) {
            iB = i4;
        }
        this.p = i;
        this.q = iB;
        return iB;
    }

    public final oo5 b(long j, y64 y64Var) {
        r81 r81VarE = e(y64Var);
        long jR = w22.r(j, this.d, this.c, r81VarE.c());
        boolean z = this.d;
        int i = this.c;
        int i2 = this.e;
        return new oo5(r81VarE, jR, ((z || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i);
    }

    public final boolean c(long j, y64 y64Var) {
        boolean z;
        long j2;
        this.s = (this.s << 2) | 3;
        boolean z2 = true;
        long jH = this.f > 1 ? h(j, y64Var) : j;
        c79 c79Var = this.o;
        if (c79Var != null) {
            oo5 oo5Var = c79Var.b;
            b79 b79Var = c79Var.a;
            if (!this.t && !oo5Var.a.a()) {
                y64 y64Var2 = b79Var.h;
                long j3 = b79Var.j;
                if (y64Var == y64Var2 && (qi1.b(jH, j3) || (qi1.h(jH) == qi1.h(j3) && qi1.j(jH) == qi1.j(j3) && qi1.g(jH) >= oo5Var.e && !oo5Var.c))) {
                    c79 c79Var2 = this.o;
                    c79Var2.getClass();
                    if (qi1.b(jH, c79Var2.a.j)) {
                        return false;
                    }
                    c79 c79Var3 = this.o;
                    c79Var3.getClass();
                    this.o = g(y64Var, jH, c79Var3.b);
                    return true;
                }
            }
        }
        c30 c30Var = this.h;
        if (c30Var != null) {
            this.n = y64Var;
            long j4 = this.l.a.b;
            qo5 qo5Var = this.r;
            if (qo5Var == null) {
                qo5Var = new qo5(this);
                this.r = qo5Var;
            }
            float fW0 = qo5Var.W0(c30Var.c);
            float fW02 = qo5Var.W0(c30Var.a);
            float fW03 = qo5Var.W0(c30Var.b);
            float f = (fW02 + fW03) / 2.0f;
            float f2 = fW03;
            float f3 = fW02;
            while (f2 - f3 >= fW0) {
                boolean z3 = z2;
                long j5 = jH;
                if (c30.a(qo5Var.d(j, qo5Var.d0(f)))) {
                    f2 = f;
                } else {
                    f3 = f;
                }
                f = (f3 + f2) / 2.0f;
                z2 = z3;
                jH = j5;
            }
            z = z2;
            long j6 = jH;
            float fFloor = (((float) Math.floor((f3 - fW02) / fW0)) * fW0) + fW02;
            float f4 = fW0 + fFloor;
            if (f4 <= fW03 && !c30.a(qo5Var.d(j, qo5Var.d0(f4)))) {
                fFloor = f4;
            }
            long jD0 = qo5Var.d0(fFloor);
            if (e89.d(jD0)) {
                jD0 = w22.R(j4, jD0);
            }
            qo5 qo5Var2 = this.r;
            if (qo5Var2 == null) {
                qo5Var2 = new qo5(this);
                this.r = qo5Var2;
            }
            c79 c79Var4 = qo5Var2.X;
            if (c79Var4 != null) {
                b79 b79Var2 = c79Var4.a;
                if (e89.a(jD0, b79Var2.b.a.b) && b79Var2.f == this.c) {
                    this.o = c79Var4;
                    return z;
                }
            }
            f(b89.a(this.l, 0L, jD0, null, null, null, null, 0L, null, 0, 0L, null, 0, 16777213));
            j2 = j6;
        } else {
            z = true;
            j2 = jH;
        }
        this.o = g(y64Var, j2, b(j2, y64Var));
        this.t = false;
        return z;
    }

    public final void d(r02 r02Var) {
        r02 r02Var2 = this.k;
        long jZ = r02Var != null ? d6.z(r02Var.a(), r02Var.w0()) : d6.z(Float.NaN, Float.NaN);
        if (r02Var2 == null) {
            this.k = r02Var;
            this.j = jZ;
            return;
        }
        if (r02Var == null || this.j != jZ) {
            this.k = r02Var;
            this.j = jZ;
            this.s = (this.s << 2) | 1;
            this.m = null;
            this.o = null;
            this.q = -1;
            this.p = -1;
            this.t = false;
            this.r = null;
        }
    }

    public final r81 e(y64 y64Var) {
        r81 r81Var = this.m;
        if (r81Var == null || y64Var != this.n || r81Var.a()) {
            if (r81Var != null && r81Var.a()) {
                this.t = true;
            }
            this.n = y64Var;
            this.p = -1;
            this.q = -1;
            this.i = null;
            cp cpVar = this.a;
            b89 b89VarP = ut8.p(this.l, y64Var);
            r02 r02Var = this.k;
            r02Var.getClass();
            zv2 zv2Var = this.b;
            List list = this.g;
            if (list == null) {
                list = ge2.X;
            }
            r81Var = new r81(cpVar, r02Var, zv2Var, b89VarP, list, this.d);
        }
        this.m = r81Var;
        return r81Var;
    }

    public final void f(b89 b89Var) {
        boolean zC = b89Var.c(this.l);
        this.l = b89Var;
        if (zC) {
            return;
        }
        this.s <<= 2;
        this.m = null;
        this.o = null;
        this.q = -1;
        this.p = -1;
        this.t = false;
    }

    public final c79 g(y64 y64Var, long j, oo5 oo5Var) {
        float fMin = Math.min(oo5Var.a.c(), oo5Var.d);
        cp cpVar = this.a;
        b89 b89Var = this.l;
        List list = this.g;
        if (list == null) {
            list = ge2.X;
        }
        int i = this.e;
        boolean z = this.d;
        int i2 = this.c;
        r02 r02Var = this.k;
        r02Var.getClass();
        return new c79(new b79(cpVar, b89Var, list, i, z, i2, r02Var, y64Var, this.b, j), oo5Var, ri1.d(j, (hk8.b(fMin) << 32) | (hk8.b(oo5Var.e) & 4294967295L)));
    }

    public final long h(long j, y64 y64Var) {
        vj5 vj5Var = this.i;
        b89 b89Var = this.l;
        r02 r02Var = this.k;
        r02Var.getClass();
        zv2 zv2Var = this.b;
        if (vj5Var == null || y64Var != vj5Var.a || !ut8.p(b89Var, y64Var).equals(vj5Var.b) || r02Var.a() != vj5Var.c.X || zv2Var != vj5Var.d) {
            vj5Var = new vj5(y64Var, ut8.p(b89Var, y64Var), new v02(r02Var.a(), r02Var.w0()), zv2Var);
        }
        this.i = vj5Var;
        return vj5Var.a(this.f, j);
    }

    public final String toString() {
        b79 b79Var;
        Object qi1Var = "null";
        String str = this.o != null ? "<TextLayoutResult>" : "null";
        String strE0 = d6.e0(this.j);
        long j = this.s;
        c79 c79Var = this.o;
        if (c79Var != null && (b79Var = c79Var.a) != null) {
            qi1Var = new qi1(b79Var.j);
        }
        StringBuilder sbO = um2.o("MultiParagraphLayoutCache(textLayoutResult=", str, ", lastDensity=", strE0, ", history=");
        sbO.append(j);
        sbO.append(", constraints=");
        sbO.append(qi1Var);
        sbO.append(")");
        return sbO.toString();
    }
}

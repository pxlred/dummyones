package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r76 {
    public String a;
    public b89 b;
    public zv2 c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public r02 i;
    public nj j;
    public boolean k;
    public vj5 m;
    public q76 n;
    public y64 o;
    public long s;
    public boolean t;
    public long h = d6.z(Float.NaN, Float.NaN);
    public long l = 0;
    public long p = ri1.h(0, 0, 0, 0);
    public int q = -1;
    public int r = -1;

    public r76(String str, b89 b89Var, zv2 zv2Var, int i, boolean z, int i2, int i3) {
        this.a = str;
        this.b = b89Var;
        this.c = zv2Var;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
    }

    public static long f(r76 r76Var, long j, y64 y64Var) {
        b89 b89Var = r76Var.b;
        vj5 vj5Var = r76Var.m;
        r02 r02Var = r76Var.i;
        r02Var.getClass();
        zv2 zv2Var = r76Var.c;
        if (vj5Var == null || y64Var != vj5Var.a || !ut8.p(b89Var, y64Var).equals(vj5Var.b) || r02Var.a() != vj5Var.c.X || zv2Var != vj5Var.d) {
            vj5Var = new vj5(y64Var, ut8.p(b89Var, y64Var), new v02(r02Var.a(), r02Var.w0()), zv2Var);
        }
        r76Var.m = vj5Var;
        return vj5Var.a(r76Var.g, j);
    }

    public final int a(int i, y64 y64Var) {
        q76 q76Var;
        int i2 = this.q;
        int i3 = this.r;
        if (i == i2 && i2 != -1 && y64Var == this.o && ((q76Var = this.n) == null || !q76Var.a())) {
            return i3;
        }
        long jA = ri1.a(0, i, 0, Integer.MAX_VALUE);
        if (this.g > 1) {
            jA = f(this, jA, y64Var);
        }
        q76 q76VarE = e(y64Var);
        long jR = w22.r(jA, this.e, this.d, q76VarE.c());
        boolean z = this.e;
        int i4 = this.d;
        int i5 = this.f;
        int iB = hk8.b(new nj((rj) q76VarE, ((z || !(i4 == 2 || i4 == 4 || i4 == 5)) && i5 >= 1) ? i5 : 1, i4, jR).f);
        int i6 = qi1.i(jA);
        if (iB < i6) {
            iB = i6;
        }
        this.q = i;
        this.r = iB;
        return iB;
    }

    public final boolean b(long j, y64 y64Var) {
        q76 q76Var;
        this.s = (this.s << 2) | 3;
        boolean z = true;
        long jF = this.g > 1 ? f(this, j, y64Var) : j;
        nj njVar = this.j;
        boolean z2 = false;
        if (njVar != null && (q76Var = this.n) != null && !this.t && !q76Var.a() && y64Var == this.o && (qi1.b(jF, this.p) || (qi1.h(jF) == qi1.h(this.p) && qi1.j(jF) == qi1.j(this.p) && qi1.g(jF) >= njVar.f && !njVar.d.d))) {
            if (!qi1.b(jF, this.p)) {
                nj njVar2 = this.j;
                njVar2.getClass();
                this.l = ri1.d(jF, (hk8.b(Math.min(njVar2.a.m0.c(), njVar2.d())) << 32) | (hk8.b(njVar2.f) & 4294967295L));
                if (this.d == 3 || (((int) (r12 >> 32)) >= njVar2.d() && ((int) (4294967295L & r12)) >= njVar2.f)) {
                    z = false;
                }
                this.k = z;
                this.p = jF;
            }
            return false;
        }
        q76 q76VarE = e(y64Var);
        long jR = w22.r(jF, this.e, this.d, q76VarE.c());
        boolean z3 = this.e;
        int i = this.d;
        int i2 = this.f;
        nj njVar3 = new nj((rj) q76VarE, ((z3 || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i, jR);
        this.t = false;
        this.p = jF;
        int iB = hk8.b(njVar3.d());
        float f = njVar3.f;
        this.l = ri1.d(jF, (hk8.b(f) & 4294967295L) | (iB << 32));
        if (this.d != 3 && (((int) (r3 >> 32)) < njVar3.d() || ((int) (r3 & 4294967295L)) < f)) {
            z2 = true;
        }
        this.k = z2;
        this.j = njVar3;
        return true;
    }

    public final void c() {
        this.j = null;
        this.n = null;
        this.o = null;
        this.q = -1;
        this.r = -1;
        this.t = false;
        this.p = ri1.h(0, 0, 0, 0);
        this.l = 0L;
        this.k = false;
    }

    public final void d(r02 r02Var) {
        r02 r02Var2 = this.i;
        long jZ = r02Var != null ? d6.z(r02Var.a(), r02Var.w0()) : d6.z(Float.NaN, Float.NaN);
        if (r02Var2 == null) {
            this.i = r02Var;
            this.h = jZ;
        } else if (r02Var == null || this.h != jZ) {
            this.i = r02Var;
            this.h = jZ;
            this.s = (this.s << 2) | 1;
            c();
        }
    }

    public final q76 e(y64 y64Var) {
        q76 rjVar = this.n;
        if (rjVar == null || y64Var != this.o || rjVar.a()) {
            if (rjVar != null && rjVar.a()) {
                this.t = true;
            }
            this.o = y64Var;
            this.q = -1;
            this.r = -1;
            this.m = null;
            String str = this.a;
            b89 b89VarP = ut8.p(this.b, y64Var);
            r02 r02Var = this.i;
            r02Var.getClass();
            zv2 zv2Var = this.c;
            boolean z = this.e;
            ge2 ge2Var = ge2.X;
            rjVar = new rj(str, b89VarP, ge2Var, ge2Var, zv2Var, r02Var, z);
        }
        this.n = rjVar;
        return rjVar;
    }

    public final String toString() {
        return u06.q(um2.o("ParagraphLayoutCache(paragraph=", this.j != null ? "<paragraph>" : "null", ", lastDensity=", d6.e0(this.h), ", history="), this.s, ", constraints=$)");
    }
}

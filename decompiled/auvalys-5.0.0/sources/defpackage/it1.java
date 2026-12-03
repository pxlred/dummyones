package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class it1 implements lo {
    public final yo9 a;
    public final bh9 b;
    public final Object c;
    public final wo d;
    public final wo e;
    public final wo f;
    public final Object g;
    public final long h;

    public it1(jt1 jt1Var, bh9 bh9Var, Object obj, wo woVar) {
        yo9 yo9Var = new yo9(jt1Var.a);
        this.a = yo9Var;
        this.b = bh9Var;
        this.c = obj;
        wo woVar2 = (wo) bh9Var.a.b(obj);
        this.d = woVar2;
        this.e = l80.E(woVar);
        h13 h13Var = bh9Var.b;
        wo woVarC = yo9Var.d;
        if (woVarC == null) {
            woVarC = woVar2.c();
            yo9Var.d = woVarC;
        }
        int iB = woVarC.b();
        int i = 0;
        while (true) {
            wo woVar3 = yo9Var.d;
            bs2 bs2Var = yo9Var.a;
            if (i >= iB) {
                if (woVar3 == null) {
                    tt3.N0("targetVector");
                    throw null;
                }
                this.g = h13Var.b(woVar3);
                wo woVarC2 = yo9Var.c;
                if (woVarC2 == null) {
                    woVarC2 = woVar2.c();
                    yo9Var.c = woVarC2;
                }
                int iB2 = woVarC2.b();
                long jMax = 0;
                for (int i2 = 0; i2 < iB2; i2++) {
                    woVar2.getClass();
                    jMax = Math.max(jMax, bs2Var.m(woVar.a(i2)));
                }
                this.h = jMax;
                wo woVarE = l80.E(this.a.a(jMax, this.d, woVar));
                this.f = woVarE;
                int iB3 = woVarE.b();
                for (int i3 = 0; i3 < iB3; i3++) {
                    wo woVar4 = this.f;
                    float fA = woVar4.a(i3);
                    float f = this.a.e;
                    woVar4.e(v62.A(fA, -f, f), i3);
                }
                return;
            }
            if (woVar3 == null) {
                tt3.N0("targetVector");
                throw null;
            }
            woVar3.e(bs2Var.n(woVar2.a(i), woVar.a(i)), i);
            i++;
        }
    }

    @Override // defpackage.lo
    public final boolean b() {
        return false;
    }

    @Override // defpackage.lo
    public final long c() {
        return this.h;
    }

    @Override // defpackage.lo
    public final bh9 d() {
        return this.b;
    }

    @Override // defpackage.lo
    public final wo e(long j) {
        if (f(j)) {
            return this.f;
        }
        return this.a.a(j, this.d, this.e);
    }

    @Override // defpackage.lo
    public final Object g(long j) {
        if (f(j)) {
            return this.g;
        }
        h13 h13Var = this.b.b;
        yo9 yo9Var = this.a;
        wo woVarC = yo9Var.b;
        wo woVar = this.d;
        if (woVarC == null) {
            woVarC = woVar.c();
            yo9Var.b = woVarC;
        }
        int iB = woVarC.b();
        int i = 0;
        while (true) {
            wo woVar2 = yo9Var.b;
            if (i >= iB) {
                if (woVar2 != null) {
                    return h13Var.b(woVar2);
                }
                tt3.N0("valueVector");
                throw null;
            }
            if (woVar2 == null) {
                tt3.N0("valueVector");
                throw null;
            }
            woVar2.e(yo9Var.a.j(woVar.a(i), this.e.a(i), j), i);
            i++;
        }
    }

    @Override // defpackage.lo
    public final Object h() {
        return this.g;
    }
}

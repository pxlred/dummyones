package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sy8 implements lo {
    public final uo9 a;
    public final bh9 b;
    public final Object c;
    public final Object d;
    public final wo e;
    public final wo f;
    public final wo g;
    public long h;
    public wo i;

    public sy8(qo qoVar, bh9 bh9Var, Object obj, Object obj2, wo woVar) {
        this.a = qoVar.a(bh9Var);
        this.b = bh9Var;
        this.c = obj2;
        this.d = obj;
        this.e = (wo) bh9Var.a.b(obj);
        h13 h13Var = bh9Var.a;
        this.f = (wo) h13Var.b(obj2);
        this.g = woVar != null ? l80.E(woVar) : ((wo) h13Var.b(obj)).c();
        this.h = -1L;
    }

    @Override // defpackage.lo
    public final boolean b() {
        return this.a.b();
    }

    @Override // defpackage.lo
    public final long c() {
        long j = this.h;
        if (j >= 0) {
            return j;
        }
        long jC = this.a.c(this.e, this.f, this.g);
        this.h = jC;
        return jC;
    }

    @Override // defpackage.lo
    public final bh9 d() {
        return this.b;
    }

    @Override // defpackage.lo
    public final wo e(long j) {
        if (!f(j)) {
            return this.a.k(j, this.e, this.f, this.g);
        }
        wo woVar = this.i;
        if (woVar != null) {
            return woVar;
        }
        wo woVarH = this.a.H(this.e, this.f, this.g);
        this.i = woVarH;
        return woVarH;
    }

    @Override // defpackage.lo
    public final Object g(long j) {
        if (f(j)) {
            return this.c;
        }
        wo woVarA = this.a.A(j, this.e, this.f, this.g);
        int iB = woVarA.b();
        for (int i = 0; i < iB; i++) {
            if (Float.isNaN(woVarA.a(i))) {
                st6.b("AnimationVector cannot contain a NaN. " + woVarA + ". Animation: " + this + ", playTimeNanos: " + j);
            }
        }
        return this.b.b.b(woVarA);
    }

    @Override // defpackage.lo
    public final Object h() {
        return this.c;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.d + " -> " + this.c + ",initial velocity: " + this.g + ", duration: " + (c() / 1000000) + " ms,animationSpec: " + this.a;
    }
}

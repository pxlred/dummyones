package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class le9 implements pj8 {
    public final bh9 X;
    public final e86 Y;
    public final e86 Z;
    public final e86 h0;
    public final e86 i0;
    public final a86 j0;
    public boolean k0;
    public final e86 l0;
    public wo m0;
    public final c86 n0;
    public boolean o0;
    public final li8 p0;
    public final /* synthetic */ ne9 q0;

    public le9(ne9 ne9Var, Object obj, wo woVar, bh9 bh9Var) {
        this.q0 = ne9Var;
        this.X = bh9Var;
        e86 e86VarN = n62.N(obj);
        this.Y = e86VarN;
        Object objB = null;
        e86 e86VarN2 = n62.N(rw.f0(0.0f, 0.0f, null, 7));
        this.Z = e86VarN2;
        this.h0 = n62.N(new sy8((hq2) e86VarN2.getValue(), bh9Var, obj, e86VarN.getValue(), woVar));
        this.i0 = n62.N(Boolean.TRUE);
        this.j0 = new a86(-1.0f);
        this.l0 = n62.N(obj);
        this.m0 = woVar;
        this.n0 = new c86(a().c());
        Float f = (Float) vv9.a.get(bh9Var);
        if (f != null) {
            float fFloatValue = f.floatValue();
            wo woVar2 = (wo) bh9Var.a.b(obj);
            int iB = woVar2.b();
            for (int i = 0; i < iB; i++) {
                woVar2.e(fFloatValue, i);
            }
            objB = this.X.b.b(woVar2);
        }
        this.p0 = rw.f0(0.0f, 0.0f, objB, 3);
    }

    public final sy8 a() {
        return (sy8) this.h0.getValue();
    }

    public final void b() {
        if (this.j0.h() == -1.0f) {
            this.o0 = true;
            if (tt3.o0(a().c, a().d)) {
                e(a().c);
            } else {
                e(a().g(0L));
                this.m0 = a().e(0L);
            }
        }
    }

    public final void e(Object obj) {
        this.l0.setValue(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [dj8] */
    public final void f(Object obj, boolean z) {
        e86 e86Var = this.Y;
        boolean zO0 = tt3.o0(null, e86Var.getValue());
        c86 c86Var = this.n0;
        e86 e86Var2 = this.h0;
        hq2 dj8Var = this.p0;
        if (zO0) {
            e86Var2.setValue(new sy8(dj8Var, this.X, obj, obj, this.m0.c()));
            this.k0 = true;
            c86Var.i(a().c());
            return;
        }
        e86 e86Var3 = this.Z;
        if (!z || this.o0 || (((hq2) e86Var3.getValue()) instanceof li8)) {
            dj8Var = (hq2) e86Var3.getValue();
        }
        ne9 ne9Var = this.q0;
        long jE = ne9Var.e();
        e86 e86Var4 = ne9Var.i;
        if (jE > 0) {
            dj8Var = new dj8(dj8Var, ne9Var.e());
        }
        hq2 hq2Var = dj8Var;
        e86Var2.setValue(new sy8(hq2Var, this.X, obj, e86Var.getValue(), this.m0));
        c86Var.i(a().c());
        this.k0 = false;
        e86Var4.setValue(Boolean.TRUE);
        if (ne9Var.h()) {
            r98 r98Var = ne9Var.j;
            int size = r98Var.size();
            for (int i = 0; i < size; i++) {
                le9 le9Var = (le9) r98Var.get(i);
                le9Var.n0.h();
                le9Var.b();
            }
            e86Var4.setValue(Boolean.FALSE);
        }
    }

    public final void g(Object obj, Object obj2, hq2 hq2Var) {
        this.Y.setValue(obj2);
        this.Z.setValue(hq2Var);
        if (tt3.o0(a().d, obj) && tt3.o0(a().c, obj2)) {
            return;
        }
        f(obj, false);
    }

    @Override // defpackage.pj8
    public final Object getValue() {
        return this.l0.getValue();
    }

    public final void h(Object obj, hq2 hq2Var, Object obj2, wo woVar) {
        if (this.k0 && tt3.o0(obj, null)) {
            return;
        }
        e86 e86Var = this.Y;
        boolean zO0 = tt3.o0(e86Var.getValue(), obj);
        a86 a86Var = this.j0;
        if (zO0 && a86Var.h() == -1.0f && (obj2 == null || obj2.equals(a().d))) {
            return;
        }
        e86Var.setValue(obj);
        this.Z.setValue(hq2Var);
        Object value = obj2 == null ? a86Var.h() == -3.0f ? obj : this.l0.getValue() : obj2;
        if (obj2 != null) {
            e(value);
            if (woVar != null) {
                this.m0 = woVar;
            }
        }
        e86 e86Var2 = this.i0;
        f(value, !((Boolean) e86Var2.getValue()).booleanValue() && obj2 == null);
        e86Var2.setValue(Boolean.valueOf(a86Var.h() == -3.0f));
        if (a86Var.h() >= 0.0f) {
            e(a().g((long) (a86Var.h() * a().c())));
        } else if (a86Var.h() == -3.0f) {
            e(obj);
        }
        this.k0 = false;
        a86Var.i(-1.0f);
    }

    public final String toString() {
        return "current value: " + this.l0.getValue() + ", target: " + this.Y.getValue() + ", spec: " + ((hq2) this.Z.getValue());
    }
}

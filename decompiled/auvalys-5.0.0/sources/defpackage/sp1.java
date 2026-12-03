package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sp1 {
    public final z50 a;
    public final im1 b;
    public final e86 c;
    public yi8 d;
    public qp1 e;

    public sp1(z50 z50Var, im1 im1Var) {
        im1Var.getClass();
        this.a = z50Var;
        this.b = im1Var;
        float f = z50Var.d;
        float f2 = z50Var.c;
        this.c = n62.N(new qp1(f, wl1.C(z50Var.a, f, f2, 2.0f), wl1.C(z50Var.b, f, f2, 2.0f)));
    }

    public final qp1 a() {
        return (qp1) this.c.getValue();
    }

    public final void b(qp1 qp1Var) {
        float f = qp1Var.a;
        yi8 yi8Var = this.d;
        ek1 ek1Var = null;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.d = null;
        this.e = null;
        qp1 qp1VarA = a();
        if (Math.abs(qp1VarA.a - f) <= f * 1.0E-4f && Math.abs(qp1VarA.b - qp1Var.b) < 0.5f && Math.abs(qp1VarA.c - qp1Var.c) < 0.5f) {
            this.c.setValue(qp1Var);
            return;
        }
        this.e = qp1Var;
        this.d = rr5.Y(this.b, null, null, new m0((Object) this, (Object) qp1Var, (Object) qp1VarA, ek1Var, (byte) 20), 3);
    }
}

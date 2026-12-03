package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nz5 extends tt5 {
    public final a80 d;
    public boolean e;

    public nz5(a80 a80Var, oz5 oz5Var) {
        boolean z = a80Var.b;
        this.a = oz5Var;
        this.b = z;
        this.d = a80Var;
        this.e = true;
    }

    @Override // defpackage.tt5
    public final void a() {
        a80 a80Var = this.d;
        switch (a80Var.d) {
            case 0:
                ((z3) a80Var.e).g();
                break;
        }
    }

    @Override // defpackage.tt5
    public final void b() {
        a80 a80Var = this.d;
        switch (a80Var.d) {
            case 0:
                ((z3) a80Var.e).h();
                break;
            default:
                ((ph) a80Var.e).b(a80Var);
                break;
        }
    }

    @Override // defpackage.tt5
    public final void c(rt5 rt5Var) {
        y70 y70Var = new y70(rt5Var);
        a80 a80Var = this.d;
        switch (a80Var.d) {
            case 0:
                ((z3) a80Var.e).i(y70Var);
                break;
        }
    }

    @Override // defpackage.tt5
    public final void d(rt5 rt5Var) {
        rt5Var.getClass();
        new y70(rt5Var);
        a80 a80Var = this.d;
        switch (a80Var.d) {
            case 0:
                ((z3) a80Var.e).j();
                break;
        }
    }

    public final void g(boolean z) {
        this.e = z;
        f(z && this.d.b);
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zb7 {
    public fg1 a;
    public int b;
    public w23 c;
    public v13 d;
    public int e;
    public hq5 f;
    public tq5 g;

    public zb7(fg1 fg1Var) {
        this.a = fg1Var;
    }

    public final boolean a() {
        if (this.a != null) {
            w23 w23Var = this.c;
            if (w23Var != null ? w23Var.a() : false) {
                return true;
            }
        }
        return false;
    }

    public final void b() {
        fg1 fg1Var = this.a;
        if (fg1Var != null) {
            fg1Var.s(this, null);
        }
    }

    public final fu3 c(Object obj) {
        fu3 fu3VarS;
        fg1 fg1Var = this.a;
        return (fg1Var == null || (fu3VarS = fg1Var.s(this, obj)) == null) ? fu3.X : fu3VarS;
    }

    public final void d() {
        fg1 fg1Var = this.a;
        if (fg1Var != null) {
            fg1Var.s0 = true;
            fg1Var.x0.A();
        }
        this.a = null;
        this.f = null;
        this.g = null;
        this.d = null;
    }

    public final void e(boolean z) {
        int i = this.b;
        this.b = z ? i | 32 : i & (-33);
    }

    public final void f() {
        this.b |= 1;
    }

    public final void g(v13 v13Var) {
        this.d = v13Var;
    }
}

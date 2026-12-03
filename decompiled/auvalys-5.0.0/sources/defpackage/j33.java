package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class j33 implements Cloneable {
    public final l33 X;
    public l33 Y;

    public j33(l33 l33Var) {
        this.X = l33Var;
        if (l33Var.g()) {
            qi0.n("Default instance must be immutable.");
            throw null;
        }
        this.Y = l33Var.i();
    }

    public final l33 a() {
        l33 l33VarB = b();
        l33VarB.getClass();
        if (l33.f(l33VarB, true)) {
            return l33VarB;
        }
        throw new aj9();
    }

    public final l33 b() {
        boolean zG = this.Y.g();
        l33 l33Var = this.Y;
        if (!zG) {
            return l33Var;
        }
        l33Var.getClass();
        uz6 uz6Var = uz6.c;
        uz6Var.getClass();
        uz6Var.a(l33Var.getClass()).b(l33Var);
        l33Var.h();
        return this.Y;
    }

    public final void c() {
        if (this.Y.g()) {
            return;
        }
        l33 l33VarI = this.X.i();
        l33 l33Var = this.Y;
        uz6 uz6Var = uz6.c;
        uz6Var.getClass();
        uz6Var.a(l33VarI.getClass()).a(l33VarI, l33Var);
        this.Y = l33VarI;
    }

    public final Object clone() {
        j33 j33Var = (j33) this.X.c(5);
        j33Var.Y = b();
        return j33Var;
    }
}

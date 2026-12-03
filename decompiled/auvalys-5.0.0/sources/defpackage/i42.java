package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i42 implements ge7 {
    public final h13 X;
    public j42 Y;

    public i42(h13 h13Var) {
        this.X = h13Var;
    }

    @Override // defpackage.ge7
    public final void f() {
        j42 j42Var = this.Y;
        if (j42Var != null) {
            j42Var.a();
        }
        this.Y = null;
    }

    @Override // defpackage.ge7
    public final void i() {
        this.Y = (j42) this.X.b(mj7.h);
    }

    @Override // defpackage.ge7
    public final void b() {
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u55 extends s55 {
    public final v9 v;

    public u55(v9 v9Var) {
        this.v = v9Var;
    }

    public final void T(Object obj) {
        z9 z9Var = this.v.a;
        if (z9Var != null) {
            z9Var.T(obj);
        } else {
            qi0.p("Launcher has not been initialized");
        }
    }
}

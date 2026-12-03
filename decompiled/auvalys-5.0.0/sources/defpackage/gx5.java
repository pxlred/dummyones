package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gx5 implements w44 {
    public final w44 a;
    public final ux7 b;

    public gx5(w44 w44Var) {
        w44Var.getClass();
        this.a = w44Var;
        this.b = new ux7(w44Var.d());
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        if (pt1Var.v()) {
            return pt1Var.a(this.a);
        }
        return null;
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        if (obj != null) {
            ep8Var.t(this.a, obj);
        } else {
            ep8Var.q();
        }
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && gx5.class == obj.getClass() && tt3.o0(this.a, ((gx5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

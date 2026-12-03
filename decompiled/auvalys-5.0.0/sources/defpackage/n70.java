package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n70 implements zs0 {
    public final m70[] X;

    public n70(m70[] m70VarArr) {
        this.X = m70VarArr;
    }

    public final void a() {
        for (m70 m70Var : this.X) {
            m42 m42Var = m70Var.j0;
            if (m42Var == null) {
                tt3.N0("handle");
                throw null;
            }
            m42Var.a();
        }
    }

    @Override // defpackage.zs0
    public final void b(Throwable th) {
        a();
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.X + ']';
    }
}

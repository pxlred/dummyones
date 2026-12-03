package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ge9 implements pj8 {
    public final le9 X;
    public h13 Y;
    public h13 Z;
    public final /* synthetic */ he9 h0;

    public ge9(he9 he9Var, le9 le9Var, h13 h13Var, h13 h13Var2) {
        this.h0 = he9Var;
        this.X = le9Var;
        this.Y = h13Var;
        this.Z = h13Var2;
    }

    public final void a(je9 je9Var, Object obj, wo woVar) {
        Object objB = this.Z.b(je9Var.d());
        boolean zH = this.h0.c.h();
        le9 le9Var = this.X;
        if (zH) {
            le9Var.g(this.Z.b(je9Var.b()), objB, (hq2) this.Y.b(je9Var));
        } else {
            le9Var.h(objB, (hq2) this.Y.b(je9Var), obj, woVar);
        }
    }

    @Override // defpackage.pj8
    public final Object getValue() {
        a(this.h0.c.f(), null, null);
        return this.X.l0.getValue();
    }
}

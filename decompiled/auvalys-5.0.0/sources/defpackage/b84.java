package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b84 implements tq8 {
    public final zp5 a;
    public final /* synthetic */ c84 b;
    public final /* synthetic */ Object c;

    public b84(c84 c84Var, Object obj) {
        this.b = c84Var;
        this.c = obj;
        int[] iArr = ts3.a;
        this.a = new zp5();
    }

    @Override // defpackage.tq8
    public final void a() {
        this.b.g(this.c);
    }

    @Override // defpackage.tq8
    public final void b(eg egVar) {
        go0 go0Var;
        p74 p74Var = (p74) this.b.n0.g(this.c);
        kl5 kl5Var = (p74Var == null || (go0Var = p74Var.J0) == null) ? null : (kl5) go0Var.g;
        if (kl5Var == null || !kl5Var.r0) {
            return;
        }
        zl8.j(kl5Var, "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", egVar);
    }

    @Override // defpackage.tq8
    public final long c(int i) {
        p74 p74Var = (p74) this.b.n0.g(this.c);
        if (p74Var == null || !p74Var.H()) {
            return 0L;
        }
        int i2 = ((dr5) ((jq5) p74Var.n()).Y).Z;
        if (i < 0 || i >= i2) {
            gq3.d("Index (" + i + ") is out of bound of [0, " + i2 + ")");
        }
        if (!this.a.c(i)) {
            return 0L;
        }
        int i3 = ((p74) ((jq5) p74Var.n()).get(i)).K0.p.X;
        return (((p74) ((jq5) p74Var.n()).get(i)).K0.p.Y & 4294967295L) | (i3 << 32);
    }

    @Override // defpackage.tq8
    public final int d() {
        p74 p74Var = (p74) this.b.n0.g(this.c);
        if (p74Var != null) {
            return ((dr5) ((jq5) p74Var.n()).Y).Z;
        }
        return 0;
    }

    @Override // defpackage.tq8
    public final void e(int i, long j) {
        c84 c84Var = this.b;
        p74 p74Var = (p74) c84Var.n0.g(this.c);
        if (p74Var == null || !p74Var.H()) {
            return;
        }
        int i2 = ((dr5) ((jq5) p74Var.n()).Y).Z;
        if (i < 0 || i >= i2) {
            gq3.d("Index (" + i + ") is out of bound of [0, " + i2 + ")");
        }
        if (p74Var.I()) {
            gq3.a("Pre-measure called on node that is not placed");
        }
        p74 p74Var2 = c84Var.X;
        p74Var2.u0 = true;
        ((rg) s74.a(p74Var)).s((p74) ((jq5) p74Var.n()).get(i), j);
        p74Var2.u0 = false;
        this.a.a(i);
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gj1 extends pl5 {
    public final yk3 b;
    public final p77 c;
    public final jx d;
    public final h13 e;
    public final qd f;
    public final lj1 g;
    public final tx h;

    public gj1(yk3 yk3Var, p77 p77Var, jx jxVar, h13 h13Var, qd qdVar, lj1 lj1Var, tx txVar) {
        this.b = yk3Var;
        this.c = p77Var;
        this.d = jxVar;
        this.e = h13Var;
        this.f = qdVar;
        this.g = lj1Var;
        this.h = txVar;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        jx jxVar = this.d;
        p77 p77Var = this.c;
        yk3 yk3Var = this.b;
        kx kxVar = new kx(p77Var, yk3Var, jxVar);
        qx qxVar = new qx(kxVar);
        qxVar.q0 = this.e;
        lj1 lj1Var = this.g;
        qxVar.r0 = lj1Var;
        qxVar.s0 = this.h;
        qxVar.l(kxVar);
        n68 n68Var = yk3Var.o;
        return new hj1(qxVar, this.f, lj1Var, n68Var instanceof ti1 ? (ti1) n68Var : null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gj1) {
            gj1 gj1Var = (gj1) obj;
            if (this.b.equals(gj1Var.b) && this.c == gj1Var.c && tt3.o0(this.d, gj1Var.d) && tt3.o0(this.e, gj1Var.e) && tt3.o0(this.f, gj1Var.f) && tt3.o0(this.g, gj1Var.g) && Float.compare(1.0f, 1.0f) == 0 && tt3.o0(this.h, gj1Var.h)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        hj1 hj1Var = (hj1) kl5Var;
        long jG = hj1Var.x0.g();
        ti1 ti1Var = hj1Var.w0;
        jx jxVar = this.d;
        p77 p77Var = this.c;
        yk3 yk3Var = this.b;
        kx kxVar = new kx(p77Var, yk3Var, jxVar);
        qx qxVar = hj1Var.x0;
        qxVar.q0 = this.e;
        lj1 lj1Var = this.g;
        qxVar.r0 = lj1Var;
        qxVar.s0 = this.h;
        qxVar.l(kxVar);
        boolean zA = f68.a(jG, qxVar.g());
        hj1Var.s0 = this.f;
        n68 n68Var = yk3Var.o;
        hj1Var.w0 = n68Var instanceof ti1 ? (ti1) n68Var : null;
        hj1Var.t0 = lj1Var;
        hj1Var.u0 = 1.0f;
        hj1Var.v0 = true;
        boolean zO0 = tt3.o0(ti1Var, hj1Var.w0);
        if (!zA || !zO0) {
            d6.O(hj1Var);
        }
        y12.i0(hj1Var);
    }

    public final int hashCode() {
        int iD = u06.d(yf9.b(1.0f, (this.g.hashCode() + ((this.f.hashCode() + fo0.d(1, (this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31)) * 961, 31)) * 31)) * 31, 961), 31, true);
        tx txVar = this.h;
        return (iD + (txVar == null ? 0 : txVar.hashCode())) * 31;
    }

    public final String toString() {
        return "ContentPainterElement(request=" + this.b + ", imageLoader=" + this.c + ", modelEqualityDelegate=" + this.d + ", transform=" + this.e + ", onState=null, filterQuality=Low, alignment=" + this.f + ", contentScale=" + this.g + ", alpha=1.0, colorFilter=null, clipToBounds=true, previewHandler=" + this.h + ", contentDescription=null)";
    }
}

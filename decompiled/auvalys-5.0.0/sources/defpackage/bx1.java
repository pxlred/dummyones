package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bx1 implements dn2 {
    public final /* synthetic */ byte a = 1;
    public final Object b;

    public bx1(int i) {
        if ((i & 1) != 0) {
            this.b = new o58(65496, 2, "image/jpeg");
        } else {
            this.b = new s24();
        }
    }

    @Override // defpackage.dn2
    public final void a() {
        switch (this.a) {
            case 0:
                break;
            default:
                ((dn2) this.b).a();
                break;
        }
    }

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((dn2) this.b).b(en2Var);
        }
    }

    @Override // defpackage.dn2
    public final int c(en2 en2Var, nk nkVar) {
        switch (this.a) {
            case 0:
                return en2Var.p(Integer.MAX_VALUE) == -1 ? -1 : 0;
            default:
                return ((dn2) this.b).c(en2Var, nkVar);
        }
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((dn2) this.b).d(j, j2);
                break;
        }
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vc9 vc9VarE = fn2Var.E(0, 3);
                fn2Var.H(new h70(-9223372036854775807L));
                fn2Var.r();
                jx2 jx2Var = (jx2) obj;
                ix2 ix2VarA = jx2Var.a();
                ix2VarA.n = tj5.k("text/x-unknown");
                ix2VarA.j = jx2Var.o;
                fo0.v(ix2VarA, vc9VarE);
                break;
            default:
                ((dn2) obj).f(fn2Var);
                break;
        }
    }

    private final void g() {
    }

    public bx1(jx2 jx2Var) {
        this.b = jx2Var;
    }

    private final void h(long j, long j2) {
    }
}

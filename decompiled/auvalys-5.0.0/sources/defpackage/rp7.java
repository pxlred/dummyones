package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class rp7 extends a1 implements km1 {
    public final ek1 i0;

    public rp7(ek1 ek1Var, zl1 zl1Var) {
        super(zl1Var, true);
        this.i0 = ek1Var;
    }

    @Override // defpackage.g24
    public final boolean W() {
        return true;
    }

    @Override // defpackage.g24
    public void c(Object obj) throws p32 {
        k75.k0(a52.N(this.i0), ah.L(obj));
    }

    @Override // defpackage.km1
    public final km1 e() {
        ek1 ek1Var = this.i0;
        if (ek1Var instanceof km1) {
            return (km1) ek1Var;
        }
        return null;
    }

    @Override // defpackage.g24
    public void f(Object obj) {
        this.i0.u(ah.L(obj));
    }

    public void t0() {
    }
}

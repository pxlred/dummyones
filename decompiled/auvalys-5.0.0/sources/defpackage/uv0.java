package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class uv0 extends tv0 {
    public final v13 h0;

    public uv0(v13 v13Var, zl1 zl1Var, int i, xf0 xf0Var) {
        super(zl1Var, i, xf0Var);
        this.h0 = v13Var;
    }

    @Override // defpackage.tv0
    public Object e(gw6 gw6Var, ek1 ek1Var) {
        Object objL = this.h0.l(gw6Var, ek1Var);
        return objL == jm1.X ? objL : dj9.a;
    }

    @Override // defpackage.tv0
    public tv0 f(zl1 zl1Var, int i, xf0 xf0Var) {
        return new uv0(this.h0, zl1Var, i, xf0Var);
    }

    @Override // defpackage.tv0
    public final String toString() {
        return "block[" + this.h0 + "] -> " + super.toString();
    }
}

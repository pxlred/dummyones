package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class wv0 extends tv0 {
    public final js2 h0;

    public wv0(int i, xf0 xf0Var, zl1 zl1Var, js2 js2Var) {
        super(zl1Var, i, xf0Var);
        this.h0 = js2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006f  */
    @Override // defpackage.tv0, defpackage.js2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ks2 ks2Var, ek1 ek1Var) throws Throwable {
        int i = this.Y;
        jm1 jm1Var = jm1.X;
        if (i == -3) {
            zl1 zl1VarZ = ek1Var.z();
            Boolean bool = Boolean.FALSE;
            ne1 ne1Var = new ne1((byte) 13);
            zl1 zl1Var = this.X;
            zl1 zl1VarF0 = !((Boolean) zl1Var.E(ne1Var, bool)).booleanValue() ? zl1VarZ.f0(zl1Var) : dt1.V(zl1VarZ, zl1Var, false);
            if (tt3.o0(zl1VarF0, zl1VarZ)) {
                Object objK = k(ks2Var, ek1Var);
                if (objK == jm1Var) {
                    return objK;
                }
            } else {
                t tVar = t.U0;
                if (tt3.o0(zl1VarF0.k0(tVar), zl1VarZ.k0(tVar))) {
                    zl1 zl1VarZ2 = ek1Var.z();
                    if (!(ks2Var instanceof fx7) && !(ks2Var instanceof lw5)) {
                        ks2Var = new io(ks2Var, zl1VarZ2);
                    }
                    Object objS = yd5.S(zl1VarF0, ks2Var, r55.j0(zl1VarF0), new k0((Object) this, (ek1) null, (byte) 25), ek1Var);
                    if (objS == jm1Var) {
                        return objS;
                    }
                } else {
                    Object objA = super.a(ks2Var, ek1Var);
                    if (objA == jm1Var) {
                        return objA;
                    }
                }
            }
        }
        return dj9.a;
    }

    @Override // defpackage.tv0
    public final Object e(gw6 gw6Var, ek1 ek1Var) {
        Object objK = k(new fx7(gw6Var), ek1Var);
        return objK == jm1.X ? objK : dj9.a;
    }

    public Object k(ks2 ks2Var, ek1 ek1Var) {
        Object objA = this.h0.a(ks2Var, ek1Var);
        return objA == jm1.X ? objA : dj9.a;
    }

    @Override // defpackage.tv0
    public final String toString() {
        return this.h0 + " -> " + super.toString();
    }
}

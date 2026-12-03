package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class a1 extends g24 implements ek1, im1 {
    public final zl1 h0;

    public a1(zl1 zl1Var, boolean z) {
        super(z);
        T((t14) zl1Var.k0(u02.t0));
        this.h0 = zl1Var.f0(this);
    }

    @Override // defpackage.im1
    public final zl1 H() {
        return this.h0;
    }

    @Override // defpackage.g24
    public final void S(id1 id1Var) {
        tt3.C0(this.h0, id1Var);
    }

    @Override // defpackage.g24
    public String Z() {
        return super.Z();
    }

    @Override // defpackage.g24
    public final void c0(Object obj) {
        if (!(obj instanceof hd1)) {
            r0(obj);
        } else {
            hd1 hd1Var = (hd1) obj;
            q0(hd1Var.a, vt.a.getIntVolatile(hd1Var, hd1.b) == 1);
        }
    }

    @Override // defpackage.g24
    public final String r() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public final void s0(lm1 lm1Var, a1 a1Var, v13 v13Var) {
        Object objL;
        int iOrdinal = lm1Var.ordinal();
        dj9 dj9Var = dj9.a;
        if (iOrdinal == 0) {
            try {
                k75.k0(a52.N(a52.u(a1Var, this, v13Var)), dj9Var);
                return;
            } finally {
                th = th;
                if (th instanceof p32) {
                    th = ((p32) th).X;
                }
                u(new tg7(th));
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                v13Var.getClass();
                a52.N(a52.u(a1Var, this, v13Var)).u(dj9Var);
                return;
            }
            if (iOrdinal != 3) {
                k91.d();
                return;
            }
            try {
                zl1 zl1Var = this.h0;
                Object objO0 = r55.o0(zl1Var, null);
                try {
                    if (v13Var instanceof t90) {
                        eh9.U(2, v13Var);
                        objL = v13Var.l(a1Var, this);
                    } else {
                        objL = a52.h0(v13Var, a1Var, this);
                    }
                    r55.g0(zl1Var, objO0);
                    if (objL != jm1.X) {
                        u(objL);
                    }
                } catch (Throwable th) {
                    r55.g0(zl1Var, objO0);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // defpackage.ek1
    public final void u(Object obj) {
        Throwable thA = ug7.a(obj);
        if (thA != null) {
            obj = new hd1(thA, false);
        }
        Object objY = Y(obj);
        if (objY == dt1.k) {
            return;
        }
        f(objY);
    }

    @Override // defpackage.ek1
    public final zl1 z() {
        return this.h0;
    }

    public void r0(Object obj) {
    }

    public void q0(Throwable th, boolean z) {
    }
}

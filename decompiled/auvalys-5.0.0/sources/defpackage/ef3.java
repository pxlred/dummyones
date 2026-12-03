package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ef3 extends kl5 implements of9, un6, gg1 {
    public i72 s0;
    public ak t0;
    public boolean u0;

    public ef3(ak akVar, i72 i72Var) {
        this.s0 = i72Var;
        this.t0 = akVar;
    }

    @Override // defpackage.un6
    public final long G() {
        if (this.s0 == null) {
            return aq8.k(0, 0, 0, 0);
        }
        r02 r02Var = eh9.A0(this).C0;
        return aq8.k(r02Var.M0(10.0f), r02Var.M0(40.0f), r02Var.M0(10.0f), r02Var.M0(40.0f));
    }

    @Override // defpackage.un6
    public final void P(jn6 jn6Var, kn6 kn6Var, long j) {
        if (kn6Var == kn6.Y) {
            List list = jn6Var.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (u1(((rn6) list.get(i)).i)) {
                    int i2 = jn6Var.f;
                    if (i2 == 4) {
                        this.u0 = true;
                        t1();
                        return;
                    } else {
                        if (i2 == 5) {
                            v1();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // defpackage.un6
    public final void Z() {
        v1();
    }

    @Override // defpackage.kl5
    public final void k1() {
        v1();
    }

    public final void r1() {
        ak akVar;
        ad7 ad7Var = new ad7();
        zl8.i(this, new sc3(ad7Var));
        ef3 ef3Var = (ef3) ad7Var.X;
        if (ef3Var == null || (akVar = ef3Var.t0) == null) {
            akVar = this.t0;
        }
        s1(akVar);
    }

    public void s1(on6 on6Var) {
        pn6 pn6Var = (pn6) dt1.M(this, jg1.y);
        if (pn6Var != null) {
            ((ng) pn6Var).a = on6Var;
        }
    }

    public final void t1() {
        vc7 vc7Var = new vc7();
        vc7Var.X = true;
        zl8.k(this, new k72(vc7Var, (byte) 1));
        if (vc7Var.X) {
            r1();
        }
    }

    public boolean u1(int i) {
        return (i == 3 || i == 4) ? false : true;
    }

    public final void v1() {
        if (this.u0) {
            this.u0 = false;
            if (this.r0) {
                ad7 ad7Var = new ad7();
                zl8.i(this, new eg(ad7Var, (byte) 2));
                ef3 ef3Var = (ef3) ad7Var.X;
                if (ef3Var != null) {
                    ef3Var.r1();
                } else {
                    s1(null);
                }
            }
        }
    }
}

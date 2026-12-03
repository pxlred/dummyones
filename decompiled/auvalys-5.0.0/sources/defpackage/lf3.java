package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lf3 extends kl5 implements un6, kj9 {
    public aq5 s0;
    public ff3 t0;

    @Override // defpackage.un6
    public final void P(jn6 jn6Var, kn6 kn6Var, long j) {
        if (kn6Var == kn6.Y) {
            int i = jn6Var.f;
            ek1 ek1Var = null;
            if (i == 4) {
                rr5.Y(f1(), null, null, new kf3(this, ek1Var, (byte) 0), 3);
            } else if (i == 5) {
                rr5.Y(f1(), null, null, new kf3(this, ek1Var, (byte) 1), 3);
            }
        }
    }

    @Override // defpackage.un6
    public final void Z() {
        t1();
    }

    @Override // defpackage.kj9
    public final void e1() {
        t1();
    }

    @Override // defpackage.kl5
    public final void k1() {
        t1();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r1(fk1 fk1Var) throws Throwable {
        if3 if3Var;
        ff3 ff3Var;
        if (fk1Var instanceof if3) {
            if3Var = (if3) fk1Var;
            int i = if3Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                if3Var.k0 = i - Integer.MIN_VALUE;
            } else {
                if3Var = new if3(this, fk1Var);
            }
        }
        Object obj = if3Var.i0;
        int i2 = if3Var.k0;
        if (i2 == 0) {
            x32.R(obj);
            if (this.t0 == null) {
                ff3 ff3Var2 = new ff3();
                aq5 aq5Var = this.s0;
                if3Var.h0 = ff3Var2;
                if3Var.k0 = 1;
                Object objA = aq5Var.a(ff3Var2, if3Var);
                jm1 jm1Var = jm1.X;
                if (objA == jm1Var) {
                    return jm1Var;
                }
                ff3Var = ff3Var2;
            }
            return dj9.a;
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ff3Var = if3Var.h0;
        x32.R(obj);
        this.t0 = ff3Var;
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s1(fk1 fk1Var) throws Throwable {
        jf3 jf3Var;
        if (fk1Var instanceof jf3) {
            jf3Var = (jf3) fk1Var;
            int i = jf3Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                jf3Var.j0 = i - Integer.MIN_VALUE;
            } else {
                jf3Var = new jf3(this, fk1Var);
            }
        }
        Object obj = jf3Var.h0;
        int i2 = jf3Var.j0;
        if (i2 == 0) {
            x32.R(obj);
            ff3 ff3Var = this.t0;
            if (ff3Var != null) {
                gf3 gf3Var = new gf3(ff3Var);
                aq5 aq5Var = this.s0;
                jf3Var.j0 = 1;
                Object objA = aq5Var.a(gf3Var, jf3Var);
                jm1 jm1Var = jm1.X;
                if (objA == jm1Var) {
                    return jm1Var;
                }
            }
            return dj9.a;
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        this.t0 = null;
        return dj9.a;
    }

    public final void t1() {
        ff3 ff3Var = this.t0;
        if (ff3Var != null) {
            this.s0.b(new gf3(ff3Var));
            this.t0 = null;
        }
    }
}

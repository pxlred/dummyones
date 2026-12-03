package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ev6 implements r02 {
    public final /* synthetic */ r02 X;
    public boolean Y;
    public boolean Z;
    public final or5 h0 = new or5();

    public ev6(r02 r02Var) {
        this.X = r02Var;
    }

    @Override // defpackage.r02
    public final float D0(float f) {
        return this.X.D0(f);
    }

    @Override // defpackage.r02
    public final long H(float f) {
        return this.X.H(f);
    }

    @Override // defpackage.r02
    public final long I(long j) {
        return this.X.I(j);
    }

    @Override // defpackage.r02
    public final int M0(float f) {
        return this.X.M0(f);
    }

    @Override // defpackage.r02
    public final float Q(long j) {
        return this.X.Q(j);
    }

    @Override // defpackage.r02
    public final long S0(long j) {
        return this.X.S0(j);
    }

    @Override // defpackage.r02
    public final float W0(long j) {
        return this.X.W0(j);
    }

    @Override // defpackage.r02
    public final float a() {
        return this.X.a();
    }

    public final void d() {
        this.Z = true;
        or5 or5Var = this.h0;
        if (or5Var.e()) {
            or5Var.j(null);
        }
    }

    @Override // defpackage.r02
    public final long d0(float f) {
        return this.X.d0(f);
    }

    public final void j() {
        this.Y = true;
        or5 or5Var = this.h0;
        if (or5Var.e()) {
            or5Var.j(null);
        }
    }

    @Override // defpackage.r02
    public final float j0(int i) {
        return this.X.j0(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(fk1 fk1Var) {
        cv6 cv6Var;
        if (fk1Var instanceof cv6) {
            cv6Var = (cv6) fk1Var;
            int i = cv6Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                cv6Var.j0 = i - Integer.MIN_VALUE;
            } else {
                cv6Var = new cv6(this, fk1Var);
            }
        }
        Object obj = cv6Var.h0;
        int i2 = cv6Var.j0;
        if (i2 == 0) {
            x32.R(obj);
            cv6Var.j0 = 1;
            Object objD = this.h0.d(cv6Var);
            jm1 jm1Var = jm1.X;
            if (objD == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        this.Y = false;
        this.Z = false;
        return dj9.a;
    }

    @Override // defpackage.r02
    public final float n0(float f) {
        return this.X.n0(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(fk1 fk1Var) {
        dv6 dv6Var;
        if (fk1Var instanceof dv6) {
            dv6Var = (dv6) fk1Var;
            int i = dv6Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                dv6Var.j0 = i - Integer.MIN_VALUE;
            } else {
                dv6Var = new dv6(this, fk1Var);
            }
        }
        Object obj = dv6Var.h0;
        int i2 = dv6Var.j0;
        or5 or5Var = this.h0;
        if (i2 == 0) {
            x32.R(obj);
            if (!this.Y && !this.Z) {
                dv6Var.j0 = 1;
                Object objD = or5Var.d(dv6Var);
                jm1 jm1Var = jm1.X;
                if (objD == jm1Var) {
                    return jm1Var;
                }
            }
            return Boolean.valueOf(this.Y);
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        or5Var.j(null);
        return Boolean.valueOf(this.Y);
    }

    @Override // defpackage.r02
    public final float w0() {
        return this.X.w0();
    }
}

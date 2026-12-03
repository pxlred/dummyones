package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bu8 implements r02, ek1 {
    public final /* synthetic */ cu8 X;
    public final dt0 Y;
    public dt0 Z;
    public kn6 h0 = kn6.Y;
    public final /* synthetic */ cu8 i0;

    public bu8(cu8 cu8Var, dt0 dt0Var) {
        this.i0 = cu8Var;
        this.X = cu8Var;
        this.Y = dt0Var;
    }

    @Override // defpackage.r02
    public final float D0(float f) {
        return this.X.a() * f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E(long j, v13 v13Var, t90 t90Var) {
        au8 au8Var;
        if (t90Var instanceof au8) {
            au8Var = (au8) t90Var;
            int i = au8Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                au8Var.j0 = i - Integer.MIN_VALUE;
            } else {
                au8Var = new au8(this, t90Var);
            }
        }
        Object obj = au8Var.h0;
        int i2 = au8Var.j0;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            au8Var.j0 = 1;
            Object objY = y(j, v13Var, au8Var);
            Object obj2 = jm1.X;
            return objY == obj2 ? obj2 : objY;
        } catch (ln6 unused) {
            return null;
        }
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

    public final Object d(kn6 kn6Var, ek1 ek1Var) {
        dt0 dt0Var = new dt0(1, a52.N(ek1Var));
        dt0Var.q();
        this.h0 = kn6Var;
        this.Z = dt0Var;
        return dt0Var.o();
    }

    @Override // defpackage.r02
    public final long d0(float f) {
        return this.X.d0(f);
    }

    public final long j() {
        cu8 cu8Var = this.i0;
        long jS0 = cu8Var.S0(eh9.A0(cu8Var).E0.e());
        long j = cu8Var.C0;
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (jS0 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (jS0 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        return (Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(fMax2) & 4294967295L);
    }

    @Override // defpackage.r02
    public final float j0(int i) {
        return this.X.j0(i);
    }

    public final cu9 l() {
        return eh9.A0(this.i0).E0;
    }

    @Override // defpackage.r02
    public final float n0(float f) {
        return this.X.n0(f);
    }

    @Override // defpackage.ek1
    public final void u(Object obj) {
        cu8 cu8Var = this.i0;
        synchronized (cu8Var.z0) {
            cu8Var.y0.j(this);
        }
        this.Y.u(obj);
    }

    @Override // defpackage.r02
    public final float w0() {
        return this.X.w0();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(long j, v13 v13Var, t90 t90Var) {
        yt8 yt8Var;
        Throwable th;
        yi8 yi8Var;
        dt0 dt0Var;
        if (t90Var instanceof yt8) {
            yt8Var = (yt8) t90Var;
            int i = yt8Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                yt8Var.k0 = i - Integer.MIN_VALUE;
            } else {
                yt8Var = new yt8(this, t90Var);
            }
        }
        Object objL = yt8Var.i0;
        int i2 = yt8Var.k0;
        if (i2 != 0) {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yi8Var = yt8Var.h0;
            try {
                x32.R(objL);
                yi8Var.j(bt0.Y);
                return objL;
            } catch (Throwable th2) {
                th = th2;
                yi8Var.j(bt0.Y);
                throw th;
            }
        }
        x32.R(objL);
        if (j <= 0 && (dt0Var = this.Z) != null) {
            dt0Var.u(new tg7(new ln6(j)));
        }
        yi8 yi8VarY = rr5.Y(this.i0.f1(), null, null, new zt8(j, this, null), 3);
        try {
            yt8Var.h0 = yi8VarY;
            yt8Var.k0 = 1;
            objL = v13Var.l(this, yt8Var);
            Object obj = jm1.X;
            if (objL == obj) {
                return obj;
            }
            yi8Var = yi8VarY;
            yi8Var.j(bt0.Y);
            return objL;
        } catch (Throwable th3) {
            th = th3;
            yi8Var = yi8VarY;
            yi8Var.j(bt0.Y);
            throw th;
        }
    }

    @Override // defpackage.ek1
    public final zl1 z() {
        return de2.X;
    }
}

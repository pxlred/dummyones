package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a17 extends c02 implements gu5 {
    public final a86 A0;
    public final a86 B0;
    public boolean u0;
    public f13 v0;
    public boolean w0;
    public b17 x0;
    public float y0;
    public final nu5 z0;

    public a17(boolean z, f13 f13Var, boolean z2, b17 b17Var, float f) {
        this.u0 = z;
        this.v0 = f13Var;
        this.w0 = z2;
        this.x0 = b17Var;
        this.y0 = f;
        ou5 ou5Var = pu5.a;
        this.z0 = new nu5(this, null);
        this.A0 = new a86(0.0f);
        this.B0 = new a86(0.0f);
    }

    public final void A1(float f) {
        this.A0.i(f);
    }

    @Override // defpackage.gu5
    public final long U0(long j, long j2, int i) {
        if (this.x0.a.f() || !this.w0) {
            return 0L;
        }
        byte b = 1;
        if (i != 1) {
            return 0L;
        }
        long jW1 = w1(j2);
        rr5.Y(f1(), null, null, new x07(this, null, b), 3);
        return jW1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.gu5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object X(long j, ek1 ek1Var) {
        y07 y07Var;
        if (ek1Var instanceof y07) {
            y07Var = (y07) ek1Var;
            int i = y07Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                y07Var.j0 = i - Integer.MIN_VALUE;
            } else {
                y07Var = new y07(this, (fk1) ek1Var);
            }
        }
        Object objY1 = y07Var.h0;
        int i2 = y07Var.j0;
        if (i2 == 0) {
            x32.R(objY1);
            float fC = gp9.c(j);
            y07Var.j0 = 1;
            objY1 = y1(fC, y07Var);
            Object obj = jm1.X;
            if (objY1 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objY1);
        }
        return new gp9(yr8.a(0.0f, ((Number) objY1).floatValue()));
    }

    @Override // defpackage.gu5
    public final long e0(int i, long j) {
        if (!this.x0.a.f() && this.w0 && i == 1 && Float.intBitsToFloat((int) (4294967295L & j)) < 0.0f) {
            return w1(j);
        }
        return 0L;
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    @Override // defpackage.kl5
    public final void j1() {
        r1(this.z0);
        rr5.Y(f1(), null, null, new x07(this, null, (byte) 0), 3);
        A1(this.u0 ? x1() : 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u1(fk1 fk1Var) {
        v07 v07Var;
        if (fk1Var instanceof v07) {
            v07Var = (v07) fk1Var;
            int i = v07Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                v07Var.j0 = i - Integer.MIN_VALUE;
            } else {
                v07Var = new v07(this, fk1Var);
            }
        }
        v07 v07Var2 = v07Var;
        Object obj = v07Var2.h0;
        int i2 = v07Var2.j0;
        dj9 dj9Var = dj9.a;
        try {
            if (i2 == 0) {
                x32.R(obj);
                b17 b17Var = this.x0;
                v07Var2.j0 = 1;
                Object objB = um.b(b17Var.a, new Float(0.0f), null, null, null, v07Var2, 14);
                jm1 jm1Var = jm1.X;
                if (objB != jm1Var) {
                    objB = dj9Var;
                }
                if (objB == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
            }
            z1(0.0f);
            A1(0.0f);
            return dj9Var;
        } catch (Throwable th) {
            z1(0.0f);
            A1(0.0f);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v1(fk1 fk1Var) {
        w07 w07Var;
        if (fk1Var instanceof w07) {
            w07Var = (w07) fk1Var;
            int i = w07Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                w07Var.j0 = i - Integer.MIN_VALUE;
            } else {
                w07Var = new w07(this, fk1Var);
            }
        }
        w07 w07Var2 = w07Var;
        Object obj = w07Var2.h0;
        int i2 = w07Var2.j0;
        dj9 dj9Var = dj9.a;
        try {
            if (i2 == 0) {
                x32.R(obj);
                b17 b17Var = this.x0;
                w07Var2.j0 = 1;
                Object objB = um.b(b17Var.a, new Float(1.0f), null, null, null, w07Var2, 14);
                jm1 jm1Var = jm1.X;
                if (objB != jm1Var) {
                    objB = dj9Var;
                }
                if (objB == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
            }
            if (this.r0) {
                z1(x1());
                A1(x1());
            }
            return dj9Var;
        } finally {
        }
    }

    public final long w1(long j) {
        float fH;
        float fX1;
        if (this.u0) {
            fH = 0.0f;
        } else {
            a86 a86Var = this.B0;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L)) + a86Var.h();
            if (fIntBitsToFloat < 0.0f) {
                fIntBitsToFloat = 0.0f;
            }
            fH = fIntBitsToFloat - a86Var.h();
            z1(fIntBitsToFloat);
            if (a86Var.h() * 0.5f <= x1()) {
                fX1 = a86Var.h() * 0.5f;
            } else {
                float fA = v62.A(Math.abs((a86Var.h() * 0.5f) / x1()) - 1.0f, 0.0f, 2.0f);
                fX1 = x1() + (x1() * (fA - (((float) Math.pow(fA, 2.0d)) / 4.0f)));
            }
            A1(fX1);
        }
        return (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(fH) & 4294967295L);
    }

    public final int x1() {
        return eh9.A0(this).C0.M0(this.y0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y1(float f, fk1 fk1Var) {
        z07 z07Var;
        if (fk1Var instanceof z07) {
            z07Var = (z07) fk1Var;
            int i = z07Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                z07Var.k0 = i - Integer.MIN_VALUE;
            } else {
                z07Var = new z07(this, fk1Var);
            }
        }
        Object obj = z07Var.i0;
        int i2 = z07Var.k0;
        if (i2 == 0) {
            x32.R(obj);
            if (this.u0) {
                return new Float(0.0f);
            }
            a86 a86Var = this.B0;
            if (a86Var.h() * 0.5f > x1()) {
                this.v0.a();
            }
            if (a86Var.h() == 0.0f || f < 0.0f) {
                f = 0.0f;
            }
            z07Var.h0 = f;
            z07Var.k0 = 1;
            Object objU1 = u1(z07Var);
            Object obj2 = jm1.X;
            if (objU1 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f = z07Var.h0;
            x32.R(obj);
        }
        z1(0.0f);
        return new Float(f);
    }

    public final void z1(float f) {
        this.B0.i(f);
    }
}

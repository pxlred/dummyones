package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class km7 implements i46 {
    public boolean e;
    public final a86 a = new a86(0.0f);
    public final a86 b = new a86(0.0f);
    public int c = 1;
    public int d = 1;
    public final gm7 f = new gm7(this);

    public static float f(float f, float f2, int i) {
        float f3 = i;
        float f4 = f3 < 1.0f ? 1.0f : f3;
        float fAbs = Math.abs(f);
        float f5 = f4 * 0.4f;
        if (fAbs > f5) {
            fAbs = f5;
        }
        float fSignum = (((((1.0f / (1.0f - (fAbs / f4))) - 1.0f) * f4) / 0.55f) * Math.signum(f)) + f2;
        if (f3 < 1.0f) {
            f3 = 1.0f;
        }
        float fAbs2 = (1.0f - (1.0f / (((Math.abs(fSignum) * 0.55f) / f3) + 1.0f))) * f3;
        float fSignum2 = Math.signum(fSignum);
        float f6 = f3 * 0.4f;
        if (fAbs2 > f6) {
            fAbs2 = f6;
        }
        return fSignum2 * fAbs2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    @Override // defpackage.i46
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(long j, int i, nn5 nn5Var) {
        float fIntBitsToFloat;
        a86 a86Var = this.b;
        float fIntBitsToFloat2 = 0.0f;
        if (a86Var.h() == 0.0f) {
            fIntBitsToFloat = 0.0f;
        } else {
            int i2 = (int) (j & 4294967295L);
            if (Float.intBitsToFloat(i2) != 0.0f && Math.signum(Float.intBitsToFloat(i2)) != Math.signum(a86Var.h())) {
                fIntBitsToFloat = Math.abs(Float.intBitsToFloat(i2)) >= Math.abs(a86Var.h()) ? -a86Var.h() : Float.intBitsToFloat(i2);
                a86Var.i(a86Var.h() + fIntBitsToFloat);
            }
        }
        a86 a86Var2 = this.a;
        if (a86Var2.h() != 0.0f) {
            int i3 = (int) (j >> 32);
            if (Float.intBitsToFloat(i3) != 0.0f && Math.signum(Float.intBitsToFloat(i3)) != Math.signum(a86Var2.h())) {
                fIntBitsToFloat2 = Math.abs(Float.intBitsToFloat(i3)) >= Math.abs(a86Var2.h()) ? -a86Var2.h() : Float.intBitsToFloat(i3);
                a86Var2.i(a86Var2.h() + fIntBitsToFloat2);
            }
        }
        long jFloatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) - fIntBitsToFloat2) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - fIntBitsToFloat) & 4294967295L);
        er7 er7Var = nn5Var.Y;
        long j2 = new dy5(er7Var.d(er7Var.k, jFloatToRawIntBits, er7Var.j)).a;
        long jE = dy5.e(jFloatToRawIntBits, j2);
        if (i != 1) {
            return dy5.f((Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32), j2);
        }
        int i4 = (int) (jE & 4294967295L);
        if (Math.abs(Float.intBitsToFloat(i4)) > 0.5f) {
            a86Var.i(f(a86Var.h(), Float.intBitsToFloat(i4), this.d));
        }
        int i5 = (int) (jE >> 32);
        if (Math.abs(Float.intBitsToFloat(i5)) > 0.5f) {
            a86Var2.i(f(a86Var2.h(), Float.intBitsToFloat(i5), this.c));
        }
        return j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d2, code lost:
    
        if (defpackage.r55.G(r9, r4) == r13) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.i46
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(long j, dr7 dr7Var, fk1 fk1Var) {
        bm7 bm7Var;
        float fA;
        float fA2;
        long j2 = j;
        if (fk1Var instanceof bm7) {
            bm7Var = (bm7) fk1Var;
            int i = bm7Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                bm7Var.k0 = i - Integer.MIN_VALUE;
            } else {
                bm7Var = new bm7(this, fk1Var);
            }
        }
        Object objQ = bm7Var.i0;
        int i2 = bm7Var.k0;
        dj9 dj9Var = dj9.a;
        Object obj = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(objQ);
                if (this.a.h() == 0.0f && this.b.h() == 0.0f) {
                    bm7Var.h0 = j2;
                    bm7Var.k0 = 2;
                    dr7Var.getClass();
                    dr7 dr7Var2 = new dr7(dr7Var.l0, bm7Var);
                    dr7Var2.k0 = j2;
                    objQ = dr7Var2.q(dj9Var);
                    if (objQ != obj) {
                    }
                } else {
                    bm7Var.h0 = j2;
                    bm7Var.k0 = 1;
                    if (h(j2, bm7Var) != obj) {
                        return dj9Var;
                    }
                }
                return obj;
            }
            if (i2 == 1) {
                x32.R(objQ);
                return dj9Var;
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    x32.R(objQ);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = bm7Var.h0;
            x32.R(objQ);
            long j3 = ((gp9) objQ).a;
            float fC = gp9.c(j3);
            int i3 = this.d;
            if (Math.abs(fC) < 40.0f) {
                fA = 0.0f;
            } else {
                float f = i3 * 3.0f;
                fA = v62.A(fC * 0.5f, -f, f);
            }
            float fB = gp9.b(j3);
            int i4 = this.c;
            if (Math.abs(fB) < 40.0f) {
                fA2 = 0.0f;
            } else {
                float f2 = i4 * 3.0f;
                fA2 = v62.A(fB * 0.5f, -f2, f2);
            }
            if (fA != 0.0f || fA2 != 0.0f) {
                this.e = true;
                em7 em7Var = new em7(fA, fA2, this, null);
                bm7Var.h0 = j2;
                bm7Var.k0 = 3;
            }
            return dj9Var;
        } finally {
            this.e = false;
        }
    }

    @Override // defpackage.i46
    public final b02 c() {
        return this.f;
    }

    @Override // defpackage.i46
    public final boolean d() {
        return (this.a.h() == 0.0f && this.b.h() == 0.0f && !this.e) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(float f, h13 h13Var, fk1 fk1Var) {
        fm7 fm7Var;
        if (fk1Var instanceof fm7) {
            fm7Var = (fm7) fk1Var;
            int i = fm7Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                fm7Var.k0 = i - Integer.MIN_VALUE;
            } else {
                fm7Var = new fm7(this, fk1Var);
            }
        }
        fm7 fm7Var2 = fm7Var;
        Object obj = fm7Var2.i0;
        int i2 = fm7Var2.k0;
        if (i2 == 0) {
            x32.R(obj);
            um umVarA = rr5.a(0.0f);
            Float f2 = new Float(0.0f);
            li8 li8VarF0 = rw.f0(0.62f, 260.0f, null, 4);
            Float f3 = new Float(f);
            mi0 mi0Var = new mi0(h13Var, (byte) 13);
            fm7Var2.h0 = h13Var;
            fm7Var2.k0 = 1;
            Object objA = umVarA.a(f2, li8VarF0, f3, mi0Var, fm7Var2);
            jm1 jm1Var = jm1.X;
            if (objA == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            h13Var = fm7Var2.h0;
            x32.R(obj);
        }
        h13Var.b(new Float(0.0f));
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(float f, float f2, h13 h13Var, fk1 fk1Var) {
        hm7 hm7Var;
        if (fk1Var instanceof hm7) {
            hm7Var = (hm7) fk1Var;
            int i = hm7Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hm7Var.k0 = i - Integer.MIN_VALUE;
            } else {
                hm7Var = new hm7(this, fk1Var);
            }
        }
        hm7 hm7Var2 = hm7Var;
        Object obj = hm7Var2.i0;
        int i2 = hm7Var2.k0;
        if (i2 == 0) {
            x32.R(obj);
            um umVarA = rr5.a(f);
            Float f3 = new Float(0.0f);
            li8 li8VarF0 = rw.f0(0.62f, 260.0f, null, 4);
            Float f4 = new Float(f2);
            mi0 mi0Var = new mi0(h13Var, (byte) 12);
            hm7Var2.h0 = h13Var;
            hm7Var2.k0 = 1;
            Object objA = umVarA.a(f3, li8VarF0, f4, mi0Var, hm7Var2);
            jm1 jm1Var = jm1.X;
            if (objA == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            h13Var = hm7Var2.h0;
            x32.R(obj);
        }
        h13Var.b(new Float(0.0f));
        return dj9.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v2, types: [dj9, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(long j, fk1 fk1Var) {
        im7 im7Var;
        if (fk1Var instanceof im7) {
            im7Var = (im7) fk1Var;
            int i = im7Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                im7Var.j0 = i - Integer.MIN_VALUE;
            } else {
                im7Var = new im7(this, fk1Var);
            }
        }
        Object obj = im7Var.h0;
        int i2 = im7Var.j0;
        try {
            if (i2 == 0) {
                x32.R(obj);
                this.e = true;
                jm7 jm7Var = new jm7(this, j, null);
                im7Var.j0 = 1;
                Object objG = r55.G(jm7Var, im7Var);
                jm1 jm1Var = jm1.X;
                if (objG == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
            }
            this.e = false;
            this = dj9.a;
            return this;
        } catch (Throwable th) {
            this.e = false;
            throw th;
        }
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dj1 extends kl5 implements gg1, g85 {
    public boolean A0;
    public q26 s0;
    public final er7 t0;
    public boolean u0;
    public hf0 v0;
    public final tq7 w0;
    public boolean y0;
    public final ye0 x0 = new ye0((byte) 0);
    public long z0 = -1;

    public dj1(q26 q26Var, er7 er7Var, boolean z, hf0 hf0Var, tq7 tq7Var) {
        this.s0 = q26Var;
        this.t0 = er7Var;
        this.u0 = z;
        this.v0 = hf0Var;
        this.w0 = tq7Var;
    }

    public static boolean t1(dj1 dj1Var, qc7 qc7Var, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = dj1Var.s1();
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = 0;
        }
        long jV1 = dj1Var.v1(qc7Var, j3, j2);
        return Math.abs(Float.intBitsToFloat((int) (jV1 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (jV1 & 4294967295L))) <= 0.5f;
    }

    @Override // defpackage.g85
    public final void d(long j) {
        int iS0;
        long jS1 = s1();
        this.z0 = j;
        int iOrdinal = this.s0.ordinal();
        if (iOrdinal == 0) {
            iS0 = tt3.s0((int) (j & 4294967295L), (int) (jS1 & 4294967295L));
        } else {
            if (iOrdinal != 1) {
                k91.d();
                return;
            }
            iS0 = tt3.s0((int) (j >> 32), (int) (jS1 >> 32));
        }
        if (iS0 >= 0) {
            return;
        }
        long j2 = !this.u0 ? this.s0 == q26.X ? (((int) (jS1 & 4294967295L)) - ((int) (j & 4294967295L))) & 4294967295L : (((int) (jS1 >> 32)) - ((int) (j >> 32))) << 32 : 0L;
        qc7 qc7Var = (qc7) this.w0.a();
        if (qc7Var == null || this.A0 || this.y0 || !t1(this, qc7Var, jS1, 0L, 2) || t1(this, qc7Var, 0L, j2, 1)) {
            return;
        }
        this.y0 = true;
        u1(j2);
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    public final float r1(hf0 hf0Var, long j) {
        float f;
        qc7 qc7Var;
        int iCompare;
        long j2 = this.z0;
        dr5 dr5Var = this.x0.a;
        int i = dr5Var.Z - 1;
        Object[] objArr = dr5Var.X;
        if (i < objArr.length) {
            qc7Var = null;
            while (true) {
                if (i < 0) {
                    f = 0.0f;
                    break;
                }
                qc7 qc7Var2 = (qc7) ((cj1) objArr[i]).a.a();
                if (qc7Var2 != null) {
                    long jD = qc7Var2.d();
                    long jE0 = y32.e0(s1());
                    f = 0.0f;
                    int iOrdinal = this.s0.ordinal();
                    if (iOrdinal == 0) {
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jD & 4294967295L)), Float.intBitsToFloat((int) (jE0 & 4294967295L)));
                    } else {
                        if (iOrdinal != 1) {
                            k91.d();
                            return 0.0f;
                        }
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jD >> 32)), Float.intBitsToFloat((int) (jE0 >> 32)));
                    }
                    if (iCompare <= 0) {
                        qc7Var = qc7Var2;
                    } else if (qc7Var == null) {
                        qc7Var = qc7Var2;
                    }
                }
                i--;
            }
        } else {
            f = 0.0f;
            qc7Var = null;
        }
        if (qc7Var == null) {
            qc7 qc7Var3 = this.y0 ? (qc7) this.w0.a() : null;
            if (qc7Var3 == null) {
                return f;
            }
            qc7Var = qc7Var3;
        }
        long jE02 = y32.e0(j2);
        int iOrdinal2 = this.s0.ordinal();
        if (iOrdinal2 == 0) {
            float f2 = qc7Var.b;
            return hf0Var.a(f2 - ((int) (j & 4294967295L)), qc7Var.d - f2, Float.intBitsToFloat((int) (jE02 & 4294967295L)));
        }
        if (iOrdinal2 == 1) {
            float f3 = qc7Var.a;
            return hf0Var.a(f3 - ((int) (j >> 32)), qc7Var.c - f3, Float.intBitsToFloat((int) (jE02 >> 32)));
        }
        k91.d();
        return f;
    }

    public final long s1() {
        long j = this.z0;
        if (us3.a(j, -1L)) {
            return 0L;
        }
        return j;
    }

    public final void u1(long j) {
        hf0 hf0Var = this.v0;
        if (hf0Var == null) {
            hf0Var = (hf0) dt1.M(this, jf0.a);
        }
        hf0 hf0Var2 = hf0Var;
        if (this.A0) {
            jq3.c("launchAnimation called when previous animation was running");
        }
        hf0 hf0Var3 = this.v0;
        if (hf0Var3 == null) {
            hf0Var3 = (hf0) dt1.M(this, jf0.a);
        }
        hf0Var3.getClass();
        hf0.a.getClass();
        yj9 yj9Var = new yj9(gf0.b);
        rr5.Y(f1(), null, lm1.h0, new uz0(this, yj9Var, hf0Var2, j, null), 1);
    }

    public final long v1(qc7 qc7Var, long j, long j2) {
        long jE0 = y32.e0(j);
        int iOrdinal = this.s0.ordinal();
        if (iOrdinal == 0) {
            hf0 hf0Var = this.v0;
            if (hf0Var == null) {
                hf0Var = (hf0) dt1.M(this, jf0.a);
            }
            float f = qc7Var.b;
            float fA = hf0Var.a(f - ((int) (j2 & 4294967295L)), qc7Var.d - f, Float.intBitsToFloat((int) (jE0 & 4294967295L)));
            return (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(fA) & 4294967295L);
        }
        if (iOrdinal != 1) {
            k91.d();
            return 0L;
        }
        hf0 hf0Var2 = this.v0;
        if (hf0Var2 == null) {
            hf0Var2 = (hf0) dt1.M(this, jf0.a);
        }
        float f2 = qc7Var.a;
        return (Float.floatToRawIntBits(hf0Var2.a(f2 - ((int) (j2 >> 32)), qc7Var.c - f2, Float.intBitsToFloat((int) (jE0 >> 32)))) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
    }
}

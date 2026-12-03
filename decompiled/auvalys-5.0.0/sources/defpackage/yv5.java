package defpackage;

import android.os.Build;
import android.view.ViewParent;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class yv5 extends iz4 implements x75, x64 {
    public static final lj5 Z0 = new lj5(20);
    public static final lj5 a1 = new lj5(21);
    public static final vh7 b1 = new vh7();
    public static final u64 c1 = new u64();
    public static final float[] d1 = l75.a();
    public static final wv5 e1 = new wv5();
    public static final r24 f1 = new r24(17);
    public yv5 A0;
    public boolean B0;
    public boolean C0;
    public h13 D0;
    public r02 E0;
    public y64 F0;
    public c85 H0;
    public hq5 I0;
    public float K0;
    public pp2 L0;
    public u64 M0;
    public qc7 O0;
    public qc7 P0;
    public boolean Q0;
    public boolean R0;
    public v63 S0;
    public it0 T0;
    public bo4 U0;
    public final vv5 V0;
    public boolean W0;
    public o46 X0;
    public v63 Y0;
    public final p74 y0;
    public yv5 z0;
    public float G0 = 1.0f;
    public long J0 = 0;
    public p08 N0 = oz.z;

    public yv5(p74 p74Var) {
        this.y0 = p74Var;
        this.E0 = p74Var.C0;
        this.F0 = p74Var.D0;
        qc7 qc7Var = qc7.e;
        this.O0 = qc7Var;
        this.P0 = qc7Var;
        this.V0 = new vv5(this, (byte) 1);
    }

    public static yv5 W1(x64 x64Var) {
        yv5 yv5Var;
        lz4 lz4Var = x64Var instanceof lz4 ? (lz4) x64Var : null;
        if (lz4Var != null && (yv5Var = lz4Var.X.y0) != null) {
            return yv5Var;
        }
        x64Var.getClass();
        return (yv5) x64Var;
    }

    public abstract kl5 A1();

    public final boolean B1() {
        return this.Q0 && !this.O0.g();
    }

    @Override // defpackage.x64
    public final void C(x64 x64Var, float[] fArr) {
        yv5 yv5VarW1 = W1(x64Var);
        yv5VarW1.K1();
        yv5 yv5VarW12 = w1(yv5VarW1);
        l75.d(fArr);
        yv5VarW1.Z1(yv5VarW12, fArr);
        Y1(yv5VarW12, fArr);
    }

    public final kl5 C1(int i) {
        boolean zG = zv5.g(i);
        kl5 kl5VarA1 = A1();
        if (!zG && (kl5VarA1 = kl5VarA1.i0) == null) {
            return null;
        }
        for (kl5 kl5VarD1 = D1(zG); kl5VarD1 != null && (kl5VarD1.h0 & i) != 0; kl5VarD1 = kl5VarD1.j0) {
            if ((kl5VarD1.Z & i) != 0) {
                return kl5VarD1;
            }
            if (kl5VarD1 == kl5VarA1) {
                return null;
            }
        }
        return null;
    }

    @Override // defpackage.x64
    public final long D() {
        return this.Z;
    }

    public final kl5 D1(boolean z) {
        kl5 kl5VarA1;
        go0 go0Var = this.y0.J0;
        if (((yv5) go0Var.e) == this) {
            return (kl5) go0Var.g;
        }
        yv5 yv5Var = this.A0;
        if (!z) {
            if (yv5Var != null) {
                return yv5Var.A1();
            }
            return null;
        }
        if (yv5Var == null || (kl5VarA1 = yv5Var.A1()) == null) {
            return null;
        }
        return kl5VarA1.j0;
    }

    public final void E1(kl5 kl5Var, xv5 xv5Var, long j, rb3 rb3Var, int i, boolean z) {
        if (kl5Var == null) {
            H1(xv5Var, j, rb3Var, i, z);
            return;
        }
        if (!xv5Var.e(kl5Var)) {
            E1(q42.K(kl5Var, xv5Var.d()), xv5Var, j, rb3Var, i, z);
            return;
        }
        int i2 = rb3Var.Z;
        lq5 lq5Var = rb3Var.X;
        rb3Var.b(i2 + 1, lq5Var.b);
        rb3Var.Z++;
        lq5Var.a(kl5Var);
        rb3Var.Y.a(x32.a(-1.0f, z, false));
        E1(q42.K(kl5Var, xv5Var.d()), xv5Var, j, rb3Var, i, z);
        rb3Var.Z = i2;
    }

    public final void F1(kl5 kl5Var, xv5 xv5Var, long j, rb3 rb3Var, int i, boolean z, float f) {
        if (kl5Var == null) {
            H1(xv5Var, j, rb3Var, i, z);
            return;
        }
        if (!xv5Var.e(kl5Var)) {
            F1(q42.K(kl5Var, xv5Var.d()), xv5Var, j, rb3Var, i, z, f);
            return;
        }
        int i2 = rb3Var.Z;
        lq5 lq5Var = rb3Var.X;
        rb3Var.b(i2 + 1, lq5Var.b);
        rb3Var.Z++;
        lq5Var.a(kl5Var);
        rb3Var.Y.a(x32.a(f, z, false));
        P1(q42.K(kl5Var, xv5Var.d()), xv5Var, j, rb3Var, i, z, f, true);
        rb3Var.Z = i2;
    }

    public final void G1(xv5 xv5Var, long j, rb3 rb3Var, int i, boolean z) {
        boolean z2;
        lq5 lq5Var = rb3Var.X;
        kl5 kl5VarC1 = C1(xv5Var.d());
        boolean z3 = false;
        if (!c2(j)) {
            if (i == 1) {
                float fS1 = s1(j, z1());
                if ((Float.floatToRawIntBits(fS1) & Integer.MAX_VALUE) < 2139095040) {
                    if (rb3Var.Z != lq5Var.b - 1) {
                        if (q42.p(rb3Var.a(), x32.a(fS1, false, false)) <= 0) {
                            return;
                        }
                    }
                    F1(kl5VarC1, xv5Var, j, rb3Var, i, false, fS1);
                    return;
                }
                return;
            }
            return;
        }
        if (kl5VarC1 == null) {
            H1(xv5Var, j, rb3Var, i, z);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < A0() && fIntBitsToFloat2 < x0()) {
            E1(kl5VarC1, xv5Var, j, rb3Var, i, z);
            return;
        }
        float fS12 = i == 1 ? s1(j, z1()) : Float.POSITIVE_INFINITY;
        if ((Float.floatToRawIntBits(fS12) & Integer.MAX_VALUE) < 2139095040) {
            if (rb3Var.Z == lq5Var.b - 1) {
                z2 = z;
            } else {
                z2 = z;
                if (q42.p(rb3Var.a(), x32.a(fS12, z2, false)) > 0) {
                }
            }
            z3 = true;
        } else {
            z2 = z;
        }
        P1(kl5VarC1, xv5Var, j, rb3Var, i, z2, fS12, z3);
    }

    public void H1(xv5 xv5Var, long j, rb3 rb3Var, int i, boolean z) {
        yv5 yv5Var = this.z0;
        if (yv5Var != null) {
            yv5Var.G1(xv5Var, yv5Var.x1(j), rb3Var, i, z);
        }
    }

    public final void I1() {
        o46 o46Var = this.X0;
        if (o46Var != null) {
            ((y63) o46Var).c();
            return;
        }
        yv5 yv5Var = this.A0;
        if (yv5Var != null) {
            yv5Var.I1();
        }
    }

    @Override // defpackage.ud6
    public void J0(long j, float f, v63 v63Var) {
        R1(j, f, null, v63Var);
        if (this.r0) {
            return;
        }
        this.y0.K0.p.Z0();
    }

    public final boolean J1() {
        v63 v63Var = this.Y0;
        if ((v63Var != null ? v63Var.a.u() : this.X0 != null ? this.G0 : 1.0f) <= 0.0f) {
            return true;
        }
        yv5 yv5Var = this.A0;
        if (yv5Var != null) {
            return yv5Var.J1();
        }
        return false;
    }

    @Override // defpackage.iz4, defpackage.q46
    public final boolean K() {
        return (this.X0 == null || this.B0 || !this.y0.H()) ? false : true;
    }

    public final void K1() {
        this.y0.K0.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [kl5] */
    /* JADX WARN: Type inference failed for: r7v7, types: [kl5] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [dr5] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [dr5] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void L1() {
        kl5 kl5VarA1;
        boolean zG = zv5.g(128);
        kl5 kl5VarD1 = D1(zG);
        if (kl5VarD1 == null || (kl5VarD1.X.h0 & 128) == 0) {
            return;
        }
        z88 z88VarC = ww6.c();
        h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
        z88 z88VarG = ww6.g(z88VarC);
        try {
            if (!zG) {
                kl5VarA1 = A1().i0;
                if (kl5VarA1 == null) {
                }
            }
            kl5VarA1 = A1();
            for (kl5 kl5VarD12 = D1(zG); kl5VarD12 != null; kl5VarD12 = kl5VarD12.j0) {
                if ((kl5VarD12.h0 & 128) == 0) {
                    break;
                }
                if ((kl5VarD12.Z & 128) != 0) {
                    c02 c02VarT0 = kl5VarD12;
                    ?? dr5Var = 0;
                    while (c02VarT0 != 0) {
                        if (c02VarT0 instanceof g85) {
                            ((g85) c02VarT0).d(this.Z);
                        } else if ((c02VarT0.Z & 128) != 0 && (c02VarT0 instanceof c02)) {
                            kl5 kl5Var = c02VarT0.t0;
                            int i = 0;
                            c02VarT0 = c02VarT0;
                            dr5Var = dr5Var;
                            while (kl5Var != null) {
                                if ((kl5Var.Z & 128) != 0) {
                                    i++;
                                    dr5Var = dr5Var;
                                    if (i == 1) {
                                        c02VarT0 = kl5Var;
                                    } else {
                                        if (dr5Var == 0) {
                                            dr5Var = new dr5(new kl5[16]);
                                        }
                                        if (c02VarT0 != 0) {
                                            dr5Var.b(c02VarT0);
                                            c02VarT0 = 0;
                                        }
                                        dr5Var.b(kl5Var);
                                    }
                                }
                                kl5Var = kl5Var.j0;
                                c02VarT0 = c02VarT0;
                                dr5Var = dr5Var;
                            }
                            if (i == 1) {
                            }
                        }
                        c02VarT0 = eh9.t0(dr5Var);
                    }
                }
                if (kl5VarD12 == kl5VarA1) {
                    break;
                }
            }
        } finally {
            ww6.v(z88VarC, z88VarG, h13VarE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [kl5] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [kl5] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [dr5] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [dr5] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void M1() {
        boolean zG = zv5.g(4194304);
        kl5 kl5VarA1 = A1();
        if (!zG && (kl5VarA1 = kl5VarA1.i0) == null) {
            return;
        }
        for (kl5 kl5VarD1 = D1(zG); kl5VarD1 != null && (kl5VarD1.h0 & 4194304) != 0; kl5VarD1 = kl5VarD1.j0) {
            if ((kl5VarD1.Z & 4194304) != 0) {
                c02 c02VarT0 = kl5VarD1;
                ?? dr5Var = 0;
                while (c02VarT0 != 0) {
                    if (c02VarT0 instanceof v64) {
                        ((v64) c02VarT0).D(this);
                    } else if ((c02VarT0.Z & 4194304) != 0 && (c02VarT0 instanceof c02)) {
                        kl5 kl5Var = c02VarT0.t0;
                        int i = 0;
                        c02VarT0 = c02VarT0;
                        dr5Var = dr5Var;
                        while (kl5Var != null) {
                            if ((kl5Var.Z & 4194304) != 0) {
                                i++;
                                dr5Var = dr5Var;
                                if (i == 1) {
                                    c02VarT0 = kl5Var;
                                } else {
                                    if (dr5Var == 0) {
                                        dr5Var = new dr5(new kl5[16]);
                                    }
                                    if (c02VarT0 != 0) {
                                        dr5Var.b(c02VarT0);
                                        c02VarT0 = 0;
                                    }
                                    dr5Var.b(kl5Var);
                                }
                            }
                            kl5Var = kl5Var.j0;
                            c02VarT0 = c02VarT0;
                            dr5Var = dr5Var;
                        }
                        if (i == 1) {
                        }
                    }
                    c02VarT0 = eh9.t0(dr5Var);
                }
            }
            if (kl5VarD1 == kl5VarA1) {
                return;
            }
        }
    }

    @Override // defpackage.x64
    public final boolean N() {
        return A1().r0;
    }

    public final void N1() {
        this.B0 = true;
        this.V0.a();
        T1();
        if (ms3.b(this.J0, 0L)) {
            return;
        }
        this.y0.O(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [kl5] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [kl5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [dr5] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [dr5] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final void O1() {
        boolean zG = zv5.g(1048576);
        kl5 kl5VarD1 = D1(zG);
        if (kl5VarD1 == null || (kl5VarD1.X.h0 & 1048576) == 0) {
            return;
        }
        kl5 kl5VarA1 = A1();
        if (!zG && (kl5VarA1 = kl5VarA1.i0) == null) {
            return;
        }
        for (kl5 kl5VarD12 = D1(zG); kl5VarD12 != null && (kl5VarD12.h0 & 1048576) != 0; kl5VarD12 = kl5VarD12.j0) {
            if ((kl5VarD12.Z & 1048576) != 0) {
                c02 c02VarT0 = kl5VarD12;
                ?? dr5Var = 0;
                while (c02VarT0 != 0) {
                    if (c02VarT0 instanceof kj9) {
                        ((kj9) c02VarT0).e1();
                    } else if ((c02VarT0.Z & 1048576) != 0 && (c02VarT0 instanceof c02)) {
                        kl5 kl5Var = c02VarT0.t0;
                        int i = 0;
                        c02VarT0 = c02VarT0;
                        dr5Var = dr5Var;
                        while (kl5Var != null) {
                            if ((kl5Var.Z & 1048576) != 0) {
                                i++;
                                dr5Var = dr5Var;
                                if (i == 1) {
                                    c02VarT0 = kl5Var;
                                } else {
                                    if (dr5Var == 0) {
                                        dr5Var = new dr5(new kl5[16]);
                                    }
                                    if (c02VarT0 != 0) {
                                        dr5Var.b(c02VarT0);
                                        c02VarT0 = 0;
                                    }
                                    dr5Var.b(kl5Var);
                                }
                            }
                            kl5Var = kl5Var.j0;
                            c02VarT0 = c02VarT0;
                            dr5Var = dr5Var;
                        }
                        if (i == 1) {
                        }
                    }
                    c02VarT0 = eh9.t0(dr5Var);
                }
            }
            if (kl5VarD12 == kl5VarA1) {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01d5 A[PHI: r3
      0x01d5: PHI (r3v18 dr5) = (r3v1 dr5), (r3v1 dr5), (r3v20 dr5) binds: [B:58:0x019f, B:60:0x01a3, B:74:0x01cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [kl5] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P1(kl5 kl5Var, xv5 xv5Var, long j, rb3 rb3Var, int i, boolean z, float f, boolean z2) {
        y64 y64Var;
        char c;
        int i2;
        kl5 kl5VarT0;
        lq5 lq5Var = rb3Var.X;
        if (kl5Var == null) {
            H1(xv5Var, j, rb3Var, i, z);
            return;
        }
        if (!xv5Var.e(kl5Var)) {
            P1(q42.K(kl5Var, xv5Var.d()), xv5Var, j, rb3Var, i, z, f, z2);
            return;
        }
        int i3 = i;
        boolean z3 = z;
        if (i3 == 3 || i3 == 4) {
            c02 c02Var = kl5Var;
            dr5 dr5Var = null;
            while (true) {
                if (c02Var == 0) {
                    break;
                }
                if (c02Var instanceof un6) {
                    long jG = ((un6) c02Var).G();
                    int i4 = (int) (j >> 32);
                    float fIntBitsToFloat = Float.intBitsToFloat(i4);
                    p74 p74Var = this.y0;
                    y64 y64Var2 = p74Var.D0;
                    long j2 = Long.MIN_VALUE & jG;
                    y64 y64Var3 = y64.X;
                    if (j2 == 0 || y64Var2 == y64Var3) {
                        y64Var = y64Var3;
                        c = 30;
                        i2 = (int) jG;
                    } else {
                        y64Var = y64Var3;
                        c = 30;
                        i2 = (int) (jG >> 30);
                    }
                    if (fIntBitsToFloat >= (-(i2 & 32767))) {
                        if (Float.intBitsToFloat(i4) < A0() + (((j2 == 0 || p74Var.D0 == y64Var) ? (int) (jG >> c) : (int) jG) & 32767)) {
                            int i5 = (int) (j & 4294967295L);
                            if (Float.intBitsToFloat(i5) >= (-(((int) (jG >> 15)) & 32767)) && Float.intBitsToFloat(i5) < x0() + (((int) (jG >> 45)) & 32767)) {
                                dq5 dq5Var = rb3Var.Y;
                                int i6 = rb3Var.Z;
                                int i7 = lq5Var.b;
                                if (i6 == i7 - 1) {
                                    rb3Var.b(i6 + 1, i7);
                                    rb3Var.Z++;
                                    lq5Var.a(kl5Var);
                                    dq5Var.a(x32.a(0.0f, z3, true));
                                    P1(q42.K(kl5Var, xv5Var.d()), xv5Var, j, rb3Var, i3, z3, f, z2);
                                    rb3Var.Z = i6;
                                    return;
                                }
                                long jA = rb3Var.a();
                                int i8 = rb3Var.Z;
                                if (!q42.E(jA)) {
                                    if (q42.x(jA) > 0.0f) {
                                        int i9 = rb3Var.Z;
                                        rb3Var.b(i9 + 1, lq5Var.b);
                                        rb3Var.Z++;
                                        lq5Var.a(kl5Var);
                                        dq5Var.a(x32.a(0.0f, z3, true));
                                        P1(q42.K(kl5Var, xv5Var.d()), xv5Var, j, rb3Var, i, z3, f, z2);
                                        rb3Var.Z = i9;
                                        return;
                                    }
                                    return;
                                }
                                int i10 = lq5Var.b;
                                int i11 = i10 - 1;
                                rb3Var.Z = i11;
                                rb3Var.b(i10, lq5Var.b);
                                rb3Var.Z++;
                                lq5Var.a(kl5Var);
                                dq5Var.a(x32.a(0.0f, z3, true));
                                P1(q42.K(kl5Var, xv5Var.d()), xv5Var, j, rb3Var, i, z3, f, z2);
                                rb3Var.Z = i11;
                                if (q42.x(rb3Var.a()) < 0.0f) {
                                    rb3Var.b(i8 + 1, rb3Var.Z + 1);
                                }
                                rb3Var.Z = i8;
                                return;
                            }
                        }
                    }
                } else {
                    if ((c02Var.Z & 16) == 0 || !(c02Var instanceof c02)) {
                        kl5VarT0 = eh9.t0(dr5Var);
                    } else {
                        kl5 kl5Var2 = c02Var.t0;
                        int i12 = 0;
                        kl5VarT0 = c02Var;
                        dr5Var = dr5Var;
                        while (kl5Var2 != null) {
                            if ((kl5Var2.Z & 16) != 0) {
                                i12++;
                                dr5Var = dr5Var;
                                if (i12 == 1) {
                                    kl5VarT0 = kl5Var2;
                                } else {
                                    if (dr5Var == null) {
                                        dr5Var = new dr5(new kl5[16]);
                                    }
                                    if (kl5VarT0 != null) {
                                        dr5Var.b(kl5VarT0);
                                        kl5VarT0 = null;
                                    }
                                    dr5Var.b(kl5Var2);
                                }
                            }
                            kl5Var2 = kl5Var2.j0;
                            kl5VarT0 = kl5VarT0;
                            dr5Var = dr5Var;
                        }
                        if (i12 == 1) {
                        }
                    }
                    i3 = i;
                    z3 = z;
                    c02Var = kl5VarT0;
                    dr5Var = dr5Var;
                }
            }
        }
        if (z2) {
            F1(kl5Var, xv5Var, j, rb3Var, i, z, f);
        } else {
            V1(kl5Var, xv5Var, j, rb3Var, i, z, f);
        }
    }

    public void Q1(it0 it0Var, v63 v63Var) throws Throwable {
        p74 p74Var = this.y0;
        p46 p46VarA = s74.a(p74Var);
        dr5 dr5VarY = p74Var.y();
        Object[] objArr = dr5VarY.X;
        int i = dr5VarY.Z;
        for (int i2 = 0; i2 < i; i2++) {
            p74 p74Var2 = (p74) objArr[i2];
            if (p74Var2.I()) {
                p74Var2.i(it0Var, v63Var);
            }
        }
        if (((rg) p46VarA).getShowLayoutBounds()) {
            cd9 cd9Var = lq3.i1;
            long j = this.Z;
            it0Var.g(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, cd9Var);
        }
    }

    @Override // defpackage.x64
    public final long R(long j) {
        if (!A1().r0) {
            gq3.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return ((rg) s74.a(this.y0)).q(m0(j));
    }

    public final void R1(long j, float f, h13 h13Var, v63 v63Var) {
        byte b = 0;
        p74 p74Var = this.y0;
        if (v63Var != null) {
            if (h13Var != null) {
                gq3.a("both ways to create layers shouldn't be used together");
            }
            if (this.Y0 != v63Var) {
                this.Y0 = null;
                a2(null, false);
                this.Y0 = v63Var;
            }
            if (this.X0 == null) {
                p46 p46VarA = s74.a(p74Var);
                bo4 bo4Var = this.U0;
                if (bo4Var == null) {
                    bo4 bo4Var2 = new bo4(this, new vv5(this, b), (byte) 18);
                    this.U0 = bo4Var2;
                    bo4Var = bo4Var2;
                }
                vv5 vv5Var = this.V0;
                o46 o46VarE = ((rg) p46VarA).e(bo4Var, vv5Var, v63Var);
                y63 y63Var = (y63) o46VarE;
                y63Var.e(this.Z);
                y63Var.d(j);
                this.X0 = o46VarE;
                p74Var.N0 = true;
                vv5Var.a();
            }
        } else {
            if (this.Y0 != null) {
                this.Y0 = null;
                a2(null, false);
            }
            a2(h13Var, false);
        }
        if (!ms3.b(this.J0, j)) {
            ((rg) s74.a(p74Var)).L(-4.0f);
            this.J0 = j;
            o46 o46Var = this.X0;
            if (o46Var != null) {
                ((y63) o46Var).d(j);
            } else {
                yv5 yv5Var = this.A0;
                if (yv5Var != null) {
                    yv5Var.I1();
                }
            }
            p74Var.O(this);
            iz4.k1(this);
            p46 p46Var = p74Var.r0;
            if (p46Var != null) {
                ((rg) p46Var).v(p74Var);
            }
        }
        this.K0 = f;
        if (this == ((yv5) p74Var.J0.e)) {
            ((rg) s74.a(p74Var)).getRectManager().g(p74Var);
        }
        if (this.s0) {
            return;
        }
        Y0(g1());
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S1(pp2 pp2Var, boolean z, boolean z2) {
        long jFloatToRawIntBits;
        o46 o46Var = this.X0;
        if (o46Var != null) {
            if (this.C0) {
                if (z2) {
                    long jZ1 = z1();
                    float f = pp2Var.b;
                    float f2 = pp2Var.c;
                    if (pp2Var.d >= 0.0f) {
                        long j = this.Z;
                        if (f > ((int) (j >> 32)) || pp2Var.e < 0.0f || f2 > ((int) (j & 4294967295L))) {
                            jFloatToRawIntBits = 0;
                        } else {
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (jZ1 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jZ1 & 4294967295L));
                            float f3 = (fIntBitsToFloat - (pp2Var.d - pp2Var.b)) / 2.0f;
                            if (f3 > 0.0f) {
                                f -= f3;
                            } else {
                                float f4 = (-fIntBitsToFloat) / 2.0f;
                                if (f < f4) {
                                    f = f4;
                                }
                            }
                            float f5 = (fIntBitsToFloat2 - (pp2Var.e - pp2Var.c)) / 2.0f;
                            if (f5 > 0.0f) {
                                f2 -= f5;
                            } else {
                                float f6 = (-fIntBitsToFloat2) / 2.0f;
                                if (f2 < f6) {
                                    f2 = f6;
                                }
                            }
                            jFloatToRawIntBits = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
                        }
                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                        long j2 = this.Z;
                        float f7 = (int) (j2 >> 32);
                        int i = (int) (jZ1 >> 32);
                        float f8 = (int) (j2 & 4294967295L);
                        int i2 = (int) (jZ1 & 4294967295L);
                        pp2Var.a(fIntBitsToFloat3, fIntBitsToFloat4, Math.min(Float.intBitsToFloat(i) + f7, Math.max(f7, Float.intBitsToFloat(i) + fIntBitsToFloat3)), Math.min(Float.intBitsToFloat(i2) + f8, Math.max(f8, Float.intBitsToFloat(i2) + fIntBitsToFloat4)));
                    }
                } else if (z) {
                    long j3 = this.Z;
                    pp2Var.a(0.0f, 0.0f, (int) (j3 >> 32), (int) (j3 & 4294967295L));
                }
                if (pp2Var.b()) {
                    return;
                }
            }
            y63 y63Var = (y63) o46Var;
            float[] fArrB = y63Var.b();
            if (!y63Var.w0) {
                if (fArrB == null) {
                    pp2Var.b = 0.0f;
                    pp2Var.c = 0.0f;
                    pp2Var.d = 0.0f;
                    pp2Var.e = 0.0f;
                } else {
                    l75.c(fArrB, pp2Var);
                }
            }
        }
        long j4 = this.J0;
        float f9 = (int) (j4 >> 32);
        pp2Var.b += f9;
        pp2Var.d += f9;
        float f10 = (int) (j4 & 4294967295L);
        pp2Var.c += f10;
        pp2Var.e += f10;
    }

    public final void T1() {
        if (this.X0 != null) {
            if (this.Y0 != null) {
                this.Y0 = null;
            }
            a2(null, false);
            this.y0.V(false);
        }
    }

    @Override // defpackage.x64
    public final long U(long j) {
        if (!A1().r0) {
            gq3.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        x64 x64VarT = w02.T(this);
        rg rgVar = (rg) s74.a(this.y0);
        rgVar.A();
        return i0(x64VarT, dy5.e(l75.b(j, rgVar.e1), x64VarT.m0(0L)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [kl5] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [kl5] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [dr5] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [dr5] */
    public final void U1(c85 c85Var) {
        yv5 yv5Var;
        c85 c85Var2 = this.H0;
        if (c85Var != c85Var2) {
            this.H0 = c85Var;
            p74 p74Var = this.y0;
            int i = 0;
            if (c85Var2 == null || c85Var.b() != c85Var2.b() || c85Var.a() != c85Var2.a()) {
                int iB = c85Var.b();
                int iA = c85Var.a();
                o46 o46Var = this.X0;
                if (o46Var != null) {
                    ((y63) o46Var).e((iB << 32) | (iA & 4294967295L));
                } else if (p74Var.I() && (yv5Var = this.A0) != null) {
                    yv5Var.I1();
                }
                K0((iA & 4294967295L) | (iB << 32));
                if (this.D0 != null) {
                    b2(false);
                }
                boolean zG = zv5.g(4);
                kl5 kl5VarA1 = A1();
                if (zG || (kl5VarA1 = kl5VarA1.i0) != null) {
                    for (kl5 kl5VarD1 = D1(zG); kl5VarD1 != null && (kl5VarD1.h0 & 4) != 0; kl5VarD1 = kl5VarD1.j0) {
                        if ((kl5VarD1.Z & 4) != 0) {
                            c02 c02VarT0 = kl5VarD1;
                            ?? dr5Var = 0;
                            while (c02VarT0 != 0) {
                                if (c02VarT0 instanceof m92) {
                                    ((m92) c02VarT0).f0();
                                } else if ((c02VarT0.Z & 4) != 0 && (c02VarT0 instanceof c02)) {
                                    kl5 kl5Var = c02VarT0.t0;
                                    int i2 = 0;
                                    c02VarT0 = c02VarT0;
                                    dr5Var = dr5Var;
                                    while (kl5Var != null) {
                                        if ((kl5Var.Z & 4) != 0) {
                                            i2++;
                                            dr5Var = dr5Var;
                                            if (i2 == 1) {
                                                c02VarT0 = kl5Var;
                                            } else {
                                                if (dr5Var == 0) {
                                                    dr5Var = new dr5(new kl5[16]);
                                                }
                                                if (c02VarT0 != 0) {
                                                    dr5Var.b(c02VarT0);
                                                    c02VarT0 = 0;
                                                }
                                                dr5Var.b(kl5Var);
                                            }
                                        }
                                        kl5Var = kl5Var.j0;
                                        c02VarT0 = c02VarT0;
                                        dr5Var = dr5Var;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                c02VarT0 = eh9.t0(dr5Var);
                            }
                        }
                        if (kl5VarD1 == kl5VarA1) {
                            break;
                        }
                    }
                }
                p46 p46Var = p74Var.r0;
                if (p46Var != null) {
                    ((rg) p46Var).v(p74Var);
                }
                p74Var.O(this);
            }
            hq5 hq5Var = this.I0;
            if ((hq5Var == null || hq5Var.e == 0) && c85Var.d().isEmpty()) {
                return;
            }
            hq5 hq5Var2 = this.I0;
            Map mapD = c85Var.d();
            if (hq5Var2 != null && hq5Var2.e == mapD.size()) {
                Object[] objArr = hq5Var2.b;
                int[] iArr = hq5Var2.c;
                long[] jArr = hq5Var2.a;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i3 = 0;
                loop0: while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = i; i5 < i4; i5++) {
                            if ((255 & j) < 128) {
                                int i6 = (i3 << 3) + i5;
                                Object obj = objArr[i6];
                                int i7 = iArr[i6];
                                Integer num = (Integer) mapD.get((rd) obj);
                                if (num == null || num.intValue() != i7) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            return;
                        }
                    }
                    if (i3 == length) {
                        return;
                    }
                    i3++;
                    i = 0;
                }
            }
            p74Var.K0.p.C0.f();
            hq5 hq5Var3 = this.I0;
            if (hq5Var3 == null) {
                hq5 hq5Var4 = jx5.a;
                hq5Var3 = new hq5();
                this.I0 = hq5Var3;
            }
            hq5Var3.a();
            for (Map.Entry entry : c85Var.d().entrySet()) {
                hq5Var3.g(((Number) entry.getValue()).intValue(), entry.getKey());
            }
        }
    }

    public final void V1(kl5 kl5Var, xv5 xv5Var, long j, rb3 rb3Var, int i, boolean z, float f) {
        int i2;
        lq5 lq5Var = rb3Var.X;
        if (kl5Var == null) {
            H1(xv5Var, j, rb3Var, i, z);
            return;
        }
        if (!xv5Var.e(kl5Var)) {
            V1(q42.K(kl5Var, xv5Var.d()), xv5Var, j, rb3Var, i, z, f);
            return;
        }
        if (!xv5Var.c(kl5Var)) {
            P1(q42.K(kl5Var, xv5Var.d()), xv5Var, j, rb3Var, i, z, f, false);
            return;
        }
        dq5 dq5Var = rb3Var.Y;
        int i3 = rb3Var.Z;
        int i4 = lq5Var.b;
        if (i3 != i4 - 1) {
            long jA = rb3Var.a();
            int i5 = rb3Var.Z;
            int i6 = lq5Var.b;
            int i7 = i6 - 1;
            rb3Var.Z = i7;
            rb3Var.b(i6, lq5Var.b);
            rb3Var.Z++;
            lq5Var.a(kl5Var);
            dq5Var.a(x32.a(f, z, false));
            P1(q42.K(kl5Var, xv5Var.d()), xv5Var, j, rb3Var, i, z, f, false);
            rb3Var.Z = i7;
            long jA2 = rb3Var.a();
            if (rb3Var.Z + 1 >= lq5Var.b - 1 || q42.p(jA, jA2) <= 0) {
                rb3Var.b(rb3Var.Z + 1, lq5Var.b);
            } else {
                int i8 = i5 + 1;
                boolean zE = q42.E(jA2);
                int i9 = rb3Var.Z;
                rb3Var.b(i8, zE ? i9 + 2 : i9 + 1);
            }
            rb3Var.Z = i5;
            return;
        }
        int i10 = i3 + 1;
        rb3Var.b(i10, i4);
        rb3Var.Z++;
        lq5Var.a(kl5Var);
        dq5Var.a(x32.a(f, z, false));
        P1(q42.K(kl5Var, xv5Var.d()), xv5Var, j, rb3Var, i, z, f, false);
        rb3Var.Z = i3;
        if (i10 == lq5Var.b - 1 || q42.E(rb3Var.a())) {
            int i11 = rb3Var.Z;
            int i12 = i11 + 1;
            lq5Var.l(i12);
            if (i12 < 0 || i12 >= (i2 = dq5Var.b)) {
                ju1.m("Index must be between 0 and size");
                return;
            }
            long[] jArr = dq5Var.a;
            long j2 = jArr[i12];
            if (i12 != i2 - 1) {
                rt.z0(jArr, jArr, i12, i11 + 2, i2);
            }
            dq5Var.b--;
        }
    }

    public final qc7 X1() {
        if (A1().r0) {
            x64 x64VarT = w02.T(this);
            pp2 pp2Var = this.L0;
            if (pp2Var == null) {
                pp2Var = new pp2();
                this.L0 = pp2Var;
            }
            long jR1 = r1(z1());
            float f = B1() ? this.O0.a : 0.0f;
            float f2 = B1() ? this.O0.b : 0.0f;
            float fA0 = B1() ? this.O0.c : A0();
            float fX0 = B1() ? this.O0.d : x0();
            int i = (int) (jR1 >> 32);
            pp2Var.b = f - Float.intBitsToFloat(i);
            int i2 = (int) (jR1 & 4294967295L);
            pp2Var.c = f2 - Float.intBitsToFloat(i2);
            pp2Var.d = Float.intBitsToFloat(i) + fA0;
            pp2Var.e = Float.intBitsToFloat(i2) + fX0;
            while (this != x64VarT) {
                this.S1(pp2Var, false, true);
                if (!pp2Var.b()) {
                    this = this.A0;
                    this.getClass();
                }
            }
            return new qc7(pp2Var.b, pp2Var.c, pp2Var.d, pp2Var.e);
        }
        return qc7.e;
    }

    public final void Y1(yv5 yv5Var, float[] fArr) {
        float[] fArrA;
        if (tt3.o0(yv5Var, this)) {
            return;
        }
        yv5 yv5Var2 = this.A0;
        yv5Var2.getClass();
        yv5Var2.Y1(yv5Var, fArr);
        if (!ms3.b(this.J0, 0L)) {
            float[] fArr2 = d1;
            l75.d(fArr2);
            long j = this.J0;
            l75.g(fArr2, -((int) (j >> 32)), -((int) (j & 4294967295L)));
            l75.f(fArr, fArr2);
        }
        o46 o46Var = this.X0;
        if (o46Var == null || (fArrA = ((y63) o46Var).a()) == null) {
            return;
        }
        l75.f(fArr, fArrA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [kl5] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [kl5] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [dr5] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [dr5] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // defpackage.ud6, defpackage.x75
    public final Object Z() {
        p74 p74Var = this.y0;
        if (!p74Var.J0.g(64)) {
            return null;
        }
        A1();
        Object objN = null;
        for (kl5 kl5Var = (wx8) p74Var.J0.f; kl5Var != null; kl5Var = kl5Var.i0) {
            if ((kl5Var.Z & 64) != 0) {
                c02 c02VarT0 = kl5Var;
                ?? dr5Var = 0;
                while (c02VarT0 != 0) {
                    if (c02VarT0 instanceof g86) {
                        objN = ((g86) c02VarT0).N(p74Var.C0, objN);
                    } else if ((c02VarT0.Z & 64) != 0 && (c02VarT0 instanceof c02)) {
                        kl5 kl5Var2 = c02VarT0.t0;
                        int i = 0;
                        c02VarT0 = c02VarT0;
                        dr5Var = dr5Var;
                        while (kl5Var2 != null) {
                            if ((kl5Var2.Z & 64) != 0) {
                                i++;
                                dr5Var = dr5Var;
                                if (i == 1) {
                                    c02VarT0 = kl5Var2;
                                } else {
                                    if (dr5Var == 0) {
                                        dr5Var = new dr5(new kl5[16]);
                                    }
                                    if (c02VarT0 != 0) {
                                        dr5Var.b(c02VarT0);
                                        c02VarT0 = 0;
                                    }
                                    dr5Var.b(kl5Var2);
                                }
                            }
                            kl5Var2 = kl5Var2.j0;
                            c02VarT0 = c02VarT0;
                            dr5Var = dr5Var;
                        }
                        if (i == 1) {
                        }
                    }
                    c02VarT0 = eh9.t0(dr5Var);
                }
            }
        }
        return objN;
    }

    @Override // defpackage.iz4
    public final iz4 Z0() {
        return this.z0;
    }

    public final void Z1(yv5 yv5Var, float[] fArr) {
        while (!this.equals(yv5Var)) {
            o46 o46Var = this.X0;
            if (o46Var != null) {
                l75.f(fArr, ((y63) o46Var).b());
            }
            if (!ms3.b(this.J0, 0L)) {
                float[] fArr2 = d1;
                l75.d(fArr2);
                l75.g(fArr2, (int) (r0 >> 32), (int) (r0 & 4294967295L));
                l75.f(fArr, fArr2);
            }
            this = this.A0;
            this.getClass();
        }
    }

    @Override // defpackage.r02
    public final float a() {
        return this.y0.C0.a();
    }

    @Override // defpackage.x64
    public final x64 a0() {
        boolean z = A1().r0;
        p74 p74Var = this.y0;
        if (!z) {
            StringBuilder sb = new StringBuilder("LayoutCoordinate operations are only valid when isAttached is true");
            for (p74 p74VarU = p74Var; p74VarU != null; p74VarU = p74VarU.u()) {
                sb.append("\n|");
                sb.append(p74VarU);
                sb.append(" isAttached=");
                sb.append(p74VarU.H());
                sb.append(" modifier=");
                sb.append(p74VarU.O0);
                sb.append(" tail=");
                sb.append(A1());
            }
            gq3.b(sb.toString());
        }
        K1();
        return ((yv5) p74Var.J0.e).A0;
    }

    public final void a2(h13 h13Var, boolean z) {
        p46 p46Var;
        dr5 dr5Var;
        Reference referencePoll;
        if (h13Var != null && this.Y0 != null) {
            gq3.a("layerBlock can't be provided when explicitLayer is provided");
        }
        byte b = 0;
        p74 p74Var = this.y0;
        boolean z2 = (!z && this.D0 == h13Var && tt3.o0(this.E0, p74Var.C0) && this.F0 == p74Var.D0) ? false : true;
        this.E0 = p74Var.C0;
        this.F0 = p74Var.D0;
        boolean zH = p74Var.H();
        vv5 vv5Var = this.V0;
        if (zH && h13Var != null) {
            this.D0 = h13Var;
            if (this.X0 != null) {
                if (z2) {
                    b2(true);
                    return;
                }
                return;
            }
            p46 p46VarA = s74.a(p74Var);
            bo4 bo4Var = this.U0;
            if (bo4Var == null) {
                bo4 bo4Var2 = new bo4(this, new vv5(this, b), (byte) 18);
                this.U0 = bo4Var2;
                bo4Var = bo4Var2;
            }
            o46 o46VarE = ((rg) p46VarA).e(bo4Var, vv5Var, null);
            y63 y63Var = (y63) o46VarE;
            y63Var.e(this.Z);
            y63Var.d(this.J0);
            this.X0 = o46VarE;
            b2(true);
            p74Var.N0 = true;
            vv5Var.a();
            return;
        }
        this.D0 = null;
        o46 o46Var = this.X0;
        if (o46Var != null) {
            y63 y63Var2 = (y63) o46Var;
            if (!i52.H(y63Var2.b())) {
                p74Var.O(this);
            }
            y63Var2.h0 = null;
            y63Var2.i0 = null;
            y63Var2.k0 = true;
            y63Var2.f(false);
            t63 t63Var = y63Var2.Y;
            if (t63Var != null) {
                t63Var.a(y63Var2.X);
                rg rgVar = y63Var2.Z;
                ya4 ya4Var = rgVar.u1;
                do {
                    ReferenceQueue referenceQueue = (ReferenceQueue) ya4Var.Y;
                    dr5Var = (dr5) ya4Var.X;
                    referencePoll = referenceQueue.poll();
                    if (referencePoll != null) {
                        dr5Var.j(referencePoll);
                    }
                } while (referencePoll != null);
                dr5Var.b(new WeakReference(y63Var2, (ReferenceQueue) ya4Var.Y));
                rgVar.I0.k(y63Var2);
            }
            this.X0 = null;
            p74Var.N0 = true;
            vv5Var.a();
            if (A1().r0 && p74Var.I() && (p46Var = p74Var.r0) != null) {
                ((rg) p46Var).v(p74Var);
            }
        }
        this.W0 = false;
    }

    public final void b2(boolean z) {
        float f;
        rg rgVar;
        int i;
        long j;
        int i2;
        boolean z2;
        boolean z3;
        rg rgVar2;
        p46 p46Var;
        f13 f13Var;
        int i3;
        f13 f13Var2;
        if (this.Y0 != null) {
            return;
        }
        o46 o46Var = this.X0;
        h13 h13Var = this.D0;
        if (o46Var == null) {
            if (h13Var == null) {
                return;
            }
            gq3.b("null layer with a non-null layerBlock");
            return;
        }
        if (h13Var == null) {
            throw wl1.e("updateLayerParameters requires a non-null layerBlock");
        }
        vh7 vh7Var = b1;
        vh7Var.d();
        p74 p74Var = this.y0;
        vh7Var.v0 = p74Var.C0;
        vh7Var.w0 = p74Var.D0;
        vh7Var.t0 = y32.e0(this.Z);
        vc7 vc7Var = new vc7();
        ((rg) s74.a(p74Var)).getSnapshotObserver().a.c(this, Z0, new wz3(h13Var, this, vc7Var, (byte) 24));
        u64 u64Var = this.M0;
        if (u64Var == null) {
            u64Var = new u64();
            this.M0 = u64Var;
        }
        u64 u64Var2 = c1;
        u64Var2.getClass();
        u64Var2.a = u64Var.a;
        u64Var2.b = u64Var.b;
        u64Var2.c = u64Var.c;
        u64Var2.d = u64Var.d;
        u64Var2.e = u64Var.e;
        u64Var2.f = u64Var.f;
        u64Var2.g = u64Var.g;
        u64Var2.h = u64Var.h;
        u64Var2.i = u64Var.i;
        u64Var.a = vh7Var.Y;
        u64Var.b = vh7Var.Z;
        u64Var.c = vh7Var.i0;
        u64Var.d = vh7Var.j0;
        u64Var.e = 0.0f;
        u64Var.f = 0.0f;
        u64Var.g = vh7Var.n0;
        u64Var.h = vh7Var.o0;
        u64Var.i = vh7Var.p0;
        y63 y63Var = (y63) o46Var;
        rg rgVar3 = y63Var.Z;
        int i4 = vh7Var.X | y63Var.r0;
        y63Var.p0 = vh7Var.w0;
        r02 r02Var = vh7Var.v0;
        y63Var.o0 = r02Var;
        if ((1048576 & i4) != 0) {
            v63 v63Var = y63Var.X;
            vh7Var.u0.getClass();
            int iM0 = r02Var.M0(0.0f);
            vh7Var.u0.getClass();
            int iM02 = r02Var.M0(0.0f);
            vh7Var.u0.getClass();
            int iM03 = r02Var.M0(0.0f);
            vh7Var.u0.getClass();
            int iM04 = r02Var.M0(0.0f);
            v63Var.v = iM0;
            v63Var.w = iM02;
            v63Var.x = iM03;
            v63Var.y = iM04;
            v63Var.a.J(iM0, iM02, iM03, iM04);
            y63Var.c();
        }
        int i5 = i4 & 4096;
        if (i5 != 0) {
            y63Var.s0 = vh7Var.p0;
        }
        if ((i4 & 1) != 0) {
            v63 v63Var2 = y63Var.X;
            float f2 = vh7Var.Y;
            x63 x63Var = v63Var2.a;
            if (x63Var.x() != f2) {
                x63Var.q(f2);
            }
        }
        if ((i4 & 2) != 0) {
            v63 v63Var3 = y63Var.X;
            float f3 = vh7Var.Z;
            x63 x63Var2 = v63Var3.a;
            if (x63Var2.T() != f3) {
                x63Var2.i(f3);
            }
        }
        if ((i4 & 4) != 0) {
            y63Var.X.f(vh7Var.h0);
        }
        if ((i4 & 8) != 0) {
            v63 v63Var4 = y63Var.X;
            float f4 = vh7Var.i0;
            x63 x63Var3 = v63Var4.a;
            if (x63Var3.O() != f4) {
                x63Var3.s(f4);
            }
        }
        if ((i4 & 16) != 0) {
            v63 v63Var5 = y63Var.X;
            float f5 = vh7Var.j0;
            x63 x63Var4 = v63Var5.a;
            if (x63Var4.K() != f5) {
                x63Var4.f(f5);
            }
        }
        if ((i4 & 32) != 0) {
            v63 v63Var6 = y63Var.X;
            float f6 = vh7Var.k0;
            x63 x63Var5 = v63Var6.a;
            if (x63Var5.S() != f6) {
                x63Var5.c(f6);
                v63Var6.g = true;
                v63Var6.a();
            }
            if (vh7Var.k0 > 0.0f && !y63Var.x0 && (f13Var2 = y63Var.i0) != null) {
                f13Var2.a();
            }
        }
        if ((i4 & 64) != 0) {
            v63 v63Var7 = y63Var.X;
            long j2 = vh7Var.l0;
            x63 x63Var6 = v63Var7.a;
            f = 0.0f;
            rgVar = rgVar3;
            if (!di9.a(j2, x63Var6.I())) {
                x63Var6.o(j2);
            }
        } else {
            f = 0.0f;
            rgVar = rgVar3;
        }
        if ((i4 & 128) != 0) {
            v63 v63Var8 = y63Var.X;
            long j3 = vh7Var.m0;
            x63 x63Var7 = v63Var8.a;
            i = i5;
            if (!di9.a(j3, x63Var7.L())) {
                x63Var7.t(j3);
            }
        } else {
            i = i5;
        }
        if ((i4 & 1024) != 0) {
            v63 v63Var9 = y63Var.X;
            float f7 = vh7Var.n0;
            x63 x63Var8 = v63Var9.a;
            if (x63Var8.G() != f7) {
                x63Var8.e(f7);
            }
        }
        if ((i4 & 256) != 0) {
            x63 x63Var9 = y63Var.X.a;
            if (x63Var9.P() != f) {
                x63Var9.k();
            }
        }
        if ((i4 & 512) != 0) {
            x63 x63Var10 = y63Var.X.a;
            if (x63Var10.E() != f) {
                x63Var10.n();
            }
        }
        if ((i4 & 2048) != 0) {
            v63 v63Var10 = y63Var.X;
            float f8 = vh7Var.o0;
            x63 x63Var11 = v63Var10.a;
            if (x63Var11.M() != f8) {
                x63Var11.v(f8);
            }
        }
        if (i != 0) {
            j = 4294967295L;
            boolean zA = qd9.a(y63Var.s0, ut8.a(0.5f, 0.5f));
            v63 v63Var11 = y63Var.X;
            if (!zA) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (y63Var.s0 >> 32)) * ((int) (y63Var.j0 >> 32));
                long jFloatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (y63Var.s0 & 4294967295L)) * ((int) (y63Var.j0 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
                if (!dy5.c(v63Var11.z, jFloatToRawIntBits)) {
                    v63Var11.z = jFloatToRawIntBits;
                    v63Var11.a.H(jFloatToRawIntBits);
                }
            } else if (!dy5.c(v63Var11.z, 9205357640488583168L)) {
                v63Var11.z = 9205357640488583168L;
                v63Var11.a.H(9205357640488583168L);
            }
        } else {
            j = 4294967295L;
        }
        if ((i4 & 16384) != 0) {
            v63 v63Var12 = y63Var.X;
            boolean z4 = vh7Var.r0;
            if (v63Var12.A != z4) {
                v63Var12.A = z4;
                v63Var12.g = true;
                v63Var12.a();
            }
        }
        if ((131072 & i4) != 0) {
            y63Var.X.g(vh7Var.x0);
        }
        if ((262144 & i4) != 0) {
            x63 x63Var12 = y63Var.X.a;
            if (!tt3.o0(x63Var12.D(), null)) {
                x63Var12.p();
            }
        }
        if ((524288 & i4) != 0) {
            v63 v63Var13 = y63Var.X;
            byte b = vh7Var.y0;
            x63 x63Var13 = v63Var13.a;
            if (x63Var13.w() != b) {
                x63Var13.h(b);
            }
        }
        if ((32768 & i4) != 0) {
            v63 v63Var14 = y63Var.X;
            int i6 = vh7Var.s0;
            if (i6 == 0) {
                i3 = 0;
            } else if (i6 == 1) {
                i3 = 1;
            } else {
                i3 = 2;
                if (i6 != 2) {
                    qi0.p("Not supported composition strategy");
                    return;
                }
            }
            x63 x63Var14 = v63Var14.a;
            if (x63Var14.C() != i3) {
                x63Var14.Q(i3);
            }
        }
        if ((i4 & 7963) != 0) {
            y63Var.u0 = true;
            y63Var.v0 = true;
        }
        if (tt3.o0(y63Var.t0, vh7Var.z0)) {
            i2 = i4;
            z2 = false;
            z3 = false;
        } else {
            m52 m52Var = vh7Var.z0;
            y63Var.t0 = m52Var;
            if (m52Var == null) {
                i2 = i4;
                z2 = false;
            } else {
                v63 v63Var15 = y63Var.X;
                if (m52Var instanceof u26) {
                    qc7 qc7Var = ((u26) m52Var).f;
                    float f9 = qc7Var.a;
                    float f10 = qc7Var.b;
                    i2 = i4;
                    v63Var15.h((Float.floatToRawIntBits(f9) << 32) | (Float.floatToRawIntBits(f10) & j), (Float.floatToRawIntBits(qc7Var.c - f9) << 32) | (Float.floatToRawIntBits(qc7Var.d - f10) & j), 0.0f);
                } else {
                    i2 = i4;
                    if (m52Var instanceof t26) {
                        sj sjVar = ((t26) m52Var).f;
                        v63Var15.k = null;
                        v63Var15.i = 9205357640488583168L;
                        v63Var15.h = 0L;
                        v63Var15.j = 0.0f;
                        v63Var15.g = true;
                        v63Var15.n = false;
                        v63Var15.l = sjVar;
                        v63Var15.a();
                    } else {
                        if (!(m52Var instanceof v26)) {
                            k91.d();
                            return;
                        }
                        v26 v26Var = (v26) m52Var;
                        sj sjVar2 = v26Var.g;
                        if (sjVar2 != null) {
                            v63Var15.k = null;
                            v63Var15.i = 9205357640488583168L;
                            v63Var15.h = 0L;
                            v63Var15.j = 0.0f;
                            v63Var15.g = true;
                            z2 = false;
                            v63Var15.n = false;
                            v63Var15.l = sjVar2;
                            v63Var15.a();
                        } else {
                            z2 = false;
                            v63Var15.h((Float.floatToRawIntBits(r9.a) << 32) | (Float.floatToRawIntBits(r9.b) & j), (Float.floatToRawIntBits(r9.b()) << 32) | (Float.floatToRawIntBits(r9.a()) & j), Float.intBitsToFloat((int) (v26Var.f.h >> 32)));
                        }
                        if (Build.VERSION.SDK_INT < 33 && (((m52Var instanceof t26) || ((m52Var instanceof v26) && !m52.G(((v26) m52Var).f))) && (f13Var = y63Var.i0) != null)) {
                            f13Var.a();
                        }
                    }
                }
                z2 = false;
                if (Build.VERSION.SDK_INT < 33) {
                    f13Var.a();
                }
            }
            z3 = true;
        }
        y63Var.r0 = vh7Var.X;
        if (i2 != 0 || z3) {
            ViewParent parent = rgVar.getParent();
            if (parent != null) {
                rgVar2 = rgVar;
                parent.onDescendantInvalidated(rgVar2, rgVar2);
            } else {
                rgVar2 = rgVar;
            }
            if (rg.l()) {
                rgVar2.L(0.0f);
            }
        }
        boolean z5 = this.C0;
        this.C0 = vh7Var.r0;
        this.G0 = vh7Var.h0;
        if (u64Var2.a == u64Var.a && u64Var2.b == u64Var.b && u64Var2.c == u64Var.c && u64Var2.d == u64Var.d && u64Var2.e == u64Var.e && u64Var2.f == u64Var.f && u64Var2.g == u64Var.g && u64Var2.h == u64Var.h && qd9.a(u64Var2.i, u64Var.i)) {
            z2 = true;
        }
        if (z && ((!z2 || z5 != this.C0 || vc7Var.X) && (p46Var = p74Var.r0) != null)) {
            ((rg) p46Var).v(p74Var);
        }
        if (z2) {
            return;
        }
        p74Var.O(this);
        if (p74Var.T0 > 0) {
            rg rgVar4 = (rg) s74.a(p74Var);
            ya4 ya4Var = (ya4) rgVar4.Y0.f;
            if (p74Var.T0 > 0) {
                ((dr5) ya4Var.X).b(p74Var);
                p74Var.S0 = true;
            }
            rgVar4.E(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c2(long j) {
        boolean z;
        boolean z2;
        boolean zA;
        if ((((9187343241974906880L ^ (j & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        o46 o46Var = this.X0;
        if (o46Var == null || !this.C0) {
            return true;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        v63 v63Var = ((y63) o46Var).X;
        if (v63Var.A) {
            m52 m52VarD = v63Var.d();
            if (m52VarD instanceof u26) {
                qc7 qc7Var = ((u26) m52VarD).f;
                if (qc7Var.a > fIntBitsToFloat || fIntBitsToFloat >= qc7Var.c || qc7Var.b > fIntBitsToFloat2 || fIntBitsToFloat2 >= qc7Var.d) {
                    z = false;
                    z2 = true;
                }
                z = false;
                z2 = true;
            } else if (m52VarD instanceof v26) {
                dk7 dk7Var = ((v26) m52VarD).f;
                float f = dk7Var.a;
                long j2 = dk7Var.f;
                long j3 = dk7Var.h;
                long j4 = dk7Var.g;
                float f2 = dk7Var.d;
                float f3 = dk7Var.b;
                z = false;
                float f4 = dk7Var.c;
                z2 = true;
                long j5 = dk7Var.e;
                if (fIntBitsToFloat >= f && fIntBitsToFloat < f4 && fIntBitsToFloat2 >= f3 && fIntBitsToFloat2 < f2) {
                    int i = (int) (j5 >> 32);
                    int i2 = (int) (j2 >> 32);
                    if (Float.intBitsToFloat(i2) + Float.intBitsToFloat(i) <= dk7Var.b()) {
                        int i3 = (int) (j3 >> 32);
                        int i4 = (int) (j4 >> 32);
                        if (Float.intBitsToFloat(i4) + Float.intBitsToFloat(i3) <= dk7Var.b()) {
                            int i5 = (int) (j5 & 4294967295L);
                            int i6 = (int) (j3 & 4294967295L);
                            if (Float.intBitsToFloat(i6) + Float.intBitsToFloat(i5) <= dk7Var.a()) {
                                int i7 = (int) (j2 & 4294967295L);
                                int i8 = (int) (j4 & 4294967295L);
                                if (Float.intBitsToFloat(i8) + Float.intBitsToFloat(i7) <= dk7Var.a()) {
                                    float fIntBitsToFloat3 = Float.intBitsToFloat(i) + f;
                                    float fIntBitsToFloat4 = Float.intBitsToFloat(i5) + f3;
                                    float fIntBitsToFloat5 = f4 - Float.intBitsToFloat(i2);
                                    float fIntBitsToFloat6 = Float.intBitsToFloat(i7) + f3;
                                    float fIntBitsToFloat7 = f4 - Float.intBitsToFloat(i4);
                                    float fIntBitsToFloat8 = f2 - Float.intBitsToFloat(i8);
                                    float fIntBitsToFloat9 = f2 - Float.intBitsToFloat(i6);
                                    float fIntBitsToFloat10 = Float.intBitsToFloat(i3) + f;
                                    zA = (fIntBitsToFloat >= fIntBitsToFloat3 || fIntBitsToFloat2 >= fIntBitsToFloat4) ? (fIntBitsToFloat >= fIntBitsToFloat10 || fIntBitsToFloat2 <= fIntBitsToFloat9) ? (fIntBitsToFloat <= fIntBitsToFloat5 || fIntBitsToFloat2 >= fIntBitsToFloat6) ? (fIntBitsToFloat <= fIntBitsToFloat7 || fIntBitsToFloat2 <= fIntBitsToFloat8) ? z2 : x32.A(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat7, fIntBitsToFloat8, dk7Var.g) : x32.A(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat5, fIntBitsToFloat6, dk7Var.f) : x32.A(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat10, fIntBitsToFloat9, dk7Var.h) : x32.A(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, dk7Var.e);
                                } else {
                                    sj sjVarA = vj.a();
                                    sj.c(sjVarA, dk7Var);
                                    zA = x32.y(fIntBitsToFloat, fIntBitsToFloat2, sjVarA);
                                }
                            }
                        }
                    }
                }
            } else {
                z = false;
                z2 = true;
                if (!(m52VarD instanceof t26)) {
                    k91.d();
                    return false;
                }
                zA = x32.y(fIntBitsToFloat, fIntBitsToFloat2, ((t26) m52VarD).f);
            }
            zA = z;
        } else {
            z = false;
            z2 = true;
        }
        return zA ? z2 : z;
    }

    @Override // defpackage.iz4
    public final boolean e1() {
        return this.H0 != null;
    }

    @Override // defpackage.iz4
    public final p74 f1() {
        return this.y0;
    }

    @Override // defpackage.x64
    public final long g0(x64 x64Var, long j) {
        return i0(x64Var, j);
    }

    @Override // defpackage.iz4
    public final c85 g1() {
        c85 c85Var = this.H0;
        if (c85Var != null) {
            return c85Var;
        }
        qi0.p("Asking for measurement result of unmeasured layout modifier");
        return null;
    }

    @Override // defpackage.kt3
    public final y64 getLayoutDirection() {
        return this.y0.D0;
    }

    @Override // defpackage.x64
    public final long h0(long j) {
        if (!A1().r0) {
            gq3.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return i0(w02.T(this), ((rg) s74.a(this.y0)).F(j));
    }

    @Override // defpackage.iz4
    public final iz4 h1() {
        return this.A0;
    }

    @Override // defpackage.x64
    public final long i0(x64 x64Var, long j) {
        if (x64Var instanceof lz4) {
            lz4 lz4Var = (lz4) x64Var;
            lz4Var.X.y0.K1();
            return lz4Var.i0(this, j ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        yv5 yv5VarW1 = W1(x64Var);
        yv5VarW1.K1();
        yv5 yv5VarW12 = w1(yv5VarW1);
        while (yv5VarW1 != yv5VarW12) {
            o46 o46Var = yv5VarW1.X0;
            if (o46Var != null) {
                y63 y63Var = (y63) o46Var;
                float[] fArrB = y63Var.b();
                if (!y63Var.w0) {
                    j = l75.b(j, fArrB);
                }
            }
            j = t32.F(j, yv5VarW1.J0);
            yv5VarW1 = yv5VarW1.A0;
            yv5VarW1.getClass();
        }
        return q1(yv5VarW12, j);
    }

    @Override // defpackage.iz4
    public final long i1() {
        return this.J0;
    }

    @Override // defpackage.x64
    public final qc7 k0(x64 x64Var, boolean z) {
        if (!A1().r0) {
            gq3.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!x64Var.N()) {
            gq3.b("LayoutCoordinates " + x64Var + " is not attached!");
        }
        yv5 yv5VarW1 = W1(x64Var);
        yv5VarW1.K1();
        yv5 yv5VarW12 = w1(yv5VarW1);
        pp2 pp2Var = this.L0;
        if (pp2Var == null) {
            pp2Var = new pp2();
            this.L0 = pp2Var;
        }
        pp2Var.b = 0.0f;
        pp2Var.c = 0.0f;
        pp2Var.d = (int) (x64Var.D() >> 32);
        pp2Var.e = (int) (x64Var.D() & 4294967295L);
        while (yv5VarW1 != yv5VarW12) {
            yv5VarW1.S1(pp2Var, z, false);
            if (pp2Var.b()) {
                return qc7.e;
            }
            yv5VarW1 = yv5VarW1.A0;
            yv5VarW1.getClass();
        }
        p1(yv5VarW12, pp2Var, z);
        return new qc7(pp2Var.b, pp2Var.c, pp2Var.d, pp2Var.e);
    }

    @Override // defpackage.x64
    public final long l(long j) {
        long jM0 = m0(j);
        rg rgVar = (rg) s74.a(this.y0);
        rgVar.A();
        return l75.b(jM0, rgVar.d1);
    }

    @Override // defpackage.x64
    public final long m0(long j) {
        if (!A1().r0) {
            gq3.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        K1();
        while (this != null) {
            p74 p74Var = this.y0;
            if (this == ((yv5) p74Var.J0.e) && !p74Var.Z) {
                long jB = ((rg) s74.a(p74Var)).getRectManager().b(p74Var);
                if (!ms3.b(jB, 9223372034707292159L)) {
                    return t32.F(j, jB);
                }
            }
            o46 o46Var = this.X0;
            if (o46Var != null) {
                y63 y63Var = (y63) o46Var;
                float[] fArrB = y63Var.b();
                if (!y63Var.w0) {
                    j = l75.b(j, fArrB);
                }
            }
            j = t32.F(j, this.J0);
            this = this.A0;
        }
        return j;
    }

    @Override // defpackage.iz4
    public final void m1() {
        v63 v63Var = this.Y0;
        long j = this.J0;
        if (v63Var != null) {
            J0(j, this.K0, v63Var);
        } else {
            G0(j, this.K0, this.D0);
        }
    }

    public final void p1(yv5 yv5Var, pp2 pp2Var, boolean z) {
        if (yv5Var == this) {
            return;
        }
        yv5 yv5Var2 = this.A0;
        if (yv5Var2 != null) {
            yv5Var2.p1(yv5Var, pp2Var, z);
        }
        long j = this.J0;
        float f = (int) (j >> 32);
        pp2Var.b -= f;
        pp2Var.d -= f;
        float f2 = (int) (j & 4294967295L);
        pp2Var.c -= f2;
        pp2Var.e -= f2;
        o46 o46Var = this.X0;
        if (o46Var != null) {
            y63 y63Var = (y63) o46Var;
            float[] fArrA = y63Var.a();
            if (!y63Var.w0) {
                if (fArrA == null) {
                    pp2Var.b = 0.0f;
                    pp2Var.c = 0.0f;
                    pp2Var.d = 0.0f;
                    pp2Var.e = 0.0f;
                } else {
                    l75.c(fArrA, pp2Var);
                }
            }
            if (this.C0 && z) {
                long j2 = this.Z;
                pp2Var.a(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            }
        }
    }

    public final long q1(yv5 yv5Var, long j) {
        if (yv5Var == this) {
            return j;
        }
        yv5 yv5Var2 = this.A0;
        return (yv5Var2 == null || tt3.o0(yv5Var, yv5Var2)) ? x1(j) : x1(yv5Var2.q1(yv5Var, j));
    }

    public final long r1(long j) {
        float fA0;
        float fX0;
        if (B1()) {
            qc7 qc7Var = this.O0;
            fA0 = qc7Var.c - qc7Var.a;
        } else {
            fA0 = A0();
        }
        if (B1()) {
            qc7 qc7Var2 = this.O0;
            fX0 = qc7Var2.d - qc7Var2.b;
        } else {
            fX0 = x0();
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - fA0;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - fX0;
        float fMax = Math.max(0.0f, fIntBitsToFloat / 2.0f);
        float fMax2 = Math.max(0.0f, fIntBitsToFloat2 / 2.0f);
        return (Float.floatToRawIntBits(fMax2) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
    }

    public final float s1(long j, long j2) {
        if (A0() >= Float.intBitsToFloat((int) (j2 >> 32)) && x0() >= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jR1 = r1(j2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jR1 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jR1 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat3 < 0.0f ? -fIntBitsToFloat3 : fIntBitsToFloat3 - A0());
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (j & 4294967295L)) < 0.0f ? -r9 : r9 - x0())) & 4294967295L);
        if (fIntBitsToFloat > 0.0f || fIntBitsToFloat2 > 0.0f) {
            int i = (int) (jFloatToRawIntBits >> 32);
            if (Float.intBitsToFloat(i) <= fIntBitsToFloat) {
                int i2 = (int) (jFloatToRawIntBits & 4294967295L);
                if (Float.intBitsToFloat(i2) <= fIntBitsToFloat2) {
                    float fIntBitsToFloat4 = Float.intBitsToFloat(i);
                    float fIntBitsToFloat5 = Float.intBitsToFloat(i2);
                    return (fIntBitsToFloat5 * fIntBitsToFloat5) + (fIntBitsToFloat4 * fIntBitsToFloat4);
                }
            }
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void t1(it0 it0Var, v63 v63Var) throws Throwable {
        o46 o46Var = this.X0;
        if (o46Var == null) {
            long j = this.J0;
            float f = (int) (j >> 32);
            float f2 = (int) (j & 4294967295L);
            it0Var.p(f, f2);
            u1(it0Var, v63Var);
            it0Var.p(-f, -f2);
            return;
        }
        y63 y63Var = (y63) o46Var;
        lt0 lt0Var = y63Var.q0;
        y63Var.g();
        y63Var.x0 = y63Var.X.a.S() > 0.0f;
        eq eqVar = lt0Var.Y;
        eqVar.O(it0Var);
        eqVar.Z = v63Var;
        a52.y(lt0Var, y63Var.X);
    }

    public final void u1(it0 it0Var, v63 v63Var) throws Throwable {
        yv5 yv5Var;
        it0 it0Var2;
        v63 v63Var2;
        kl5 kl5VarC1 = C1(4);
        if (kl5VarC1 == null) {
            Q1(it0Var, v63Var);
            return;
        }
        p74 p74Var = this.y0;
        p74Var.getClass();
        r74 sharedDrawScope = ((rg) s74.a(p74Var)).getSharedDrawScope();
        long jE0 = y32.e0(this.Z);
        sharedDrawScope.getClass();
        dr5 dr5Var = null;
        while (kl5VarC1 != null) {
            if (kl5VarC1 instanceof m92) {
                yv5Var = this;
                it0Var2 = it0Var;
                v63Var2 = v63Var;
                sharedDrawScope.j(it0Var2, jE0, yv5Var, (m92) kl5VarC1, v63Var2);
            } else {
                yv5Var = this;
                it0Var2 = it0Var;
                v63Var2 = v63Var;
                if ((kl5VarC1.Z & 4) != 0 && (kl5VarC1 instanceof c02)) {
                    int i = 0;
                    for (kl5 kl5Var = ((c02) kl5VarC1).t0; kl5Var != null; kl5Var = kl5Var.j0) {
                        if ((kl5Var.Z & 4) != 0) {
                            i++;
                            if (i == 1) {
                                kl5VarC1 = kl5Var;
                            } else {
                                if (dr5Var == null) {
                                    dr5Var = new dr5(new kl5[16]);
                                }
                                if (kl5VarC1 != null) {
                                    dr5Var.b(kl5VarC1);
                                    kl5VarC1 = null;
                                }
                                dr5Var.b(kl5Var);
                            }
                        }
                    }
                    if (i == 1) {
                    }
                }
                it0Var = it0Var2;
                this = yv5Var;
                v63Var = v63Var2;
            }
            kl5VarC1 = eh9.t0(dr5Var);
            it0Var = it0Var2;
            this = yv5Var;
            v63Var = v63Var2;
        }
    }

    public abstract void v1();

    @Override // defpackage.r02
    public final float w0() {
        return this.y0.C0.w0();
    }

    public final yv5 w1(yv5 yv5Var) {
        p74 p74VarU = yv5Var.y0;
        p74 p74Var = this.y0;
        if (p74VarU == p74Var) {
            kl5 kl5VarA1 = yv5Var.A1();
            kl5 kl5VarA12 = A1();
            if (!kl5VarA12.X.r0) {
                gq3.b("visitLocalAncestors called on an unattached node");
            }
            for (kl5 kl5Var = kl5VarA12.X.i0; kl5Var != null; kl5Var = kl5Var.i0) {
                if ((kl5Var.Z & 2) != 0 && kl5Var == kl5VarA1) {
                    return yv5Var;
                }
            }
            return this;
        }
        while (p74VarU.t0 > p74Var.t0) {
            p74VarU = p74VarU.u();
            p74VarU.getClass();
        }
        p74 p74VarU2 = p74Var;
        while (p74VarU2.t0 > p74VarU.t0) {
            p74VarU2 = p74VarU2.u();
            p74VarU2.getClass();
        }
        while (p74VarU != p74VarU2) {
            p74VarU = p74VarU.u();
            p74VarU2 = p74VarU2.u();
            if (p74VarU == null || p74VarU2 == null) {
                qi0.n("layouts are not part of the same hierarchy");
                return null;
            }
        }
        if (p74VarU2 != p74Var) {
            if (p74VarU != yv5Var.y0) {
                return (lq3) p74VarU.J0.d;
            }
            return yv5Var;
        }
        return this;
    }

    @Override // defpackage.x64
    public final x64 x() {
        if (!A1().r0) {
            gq3.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        K1();
        return this.A0;
    }

    public final long x1(long j) {
        long j2 = this.J0;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - ((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L));
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        o46 o46Var = this.X0;
        if (o46Var != null) {
            y63 y63Var = (y63) o46Var;
            float[] fArrA = y63Var.a();
            if (fArrA == null) {
                return 9187343241974906880L;
            }
            if (!y63Var.w0) {
                return l75.b(jFloatToRawIntBits, fArrA);
            }
        }
        return jFloatToRawIntBits;
    }

    public abstract kz4 y1();

    @Override // defpackage.x64
    public final void z(float[] fArr) {
        p46 p46VarA = s74.a(this.y0);
        yv5 yv5VarW1 = W1(w02.T(this));
        Z1(yv5VarW1, fArr);
        if (p46VarA instanceof rg) {
            ((rg) p46VarA).p(fArr);
            return;
        }
        long jR = yv5VarW1.R(0L);
        if ((9223372034707292159L & jR) != 9205357640488583168L) {
            l75.g(fArr, Float.intBitsToFloat((int) (jR >> 32)), Float.intBitsToFloat((int) (jR & 4294967295L)));
        }
    }

    public final long z1() {
        return this.E0.S0(this.y0.E0.e());
    }

    @Override // defpackage.iz4
    public final x64 a1() {
        return this;
    }
}

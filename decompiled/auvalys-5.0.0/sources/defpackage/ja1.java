package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ja1 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ ja1(int i, um umVar, um umVar2, c87 c87Var, ld2 ld2Var) {
        this.X = (byte) 2;
        this.Y = i;
        this.Z = umVar;
        this.h0 = umVar2;
        this.i0 = c87Var;
        this.j0 = ld2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03f5 A[Catch: all -> 0x03e1, TRY_LEAVE, TryCatch #1 {all -> 0x03e1, blocks: (B:115:0x038b, B:117:0x0399, B:125:0x03aa, B:135:0x03c8, B:137:0x03d6, B:151:0x0422, B:153:0x042a, B:154:0x042d, B:156:0x0437, B:157:0x045f, B:159:0x0463, B:141:0x03e4, B:143:0x03f5, B:150:0x041f, B:120:0x03a0), top: B:181:0x038b }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x042a A[Catch: all -> 0x03e1, TryCatch #1 {all -> 0x03e1, blocks: (B:115:0x038b, B:117:0x0399, B:125:0x03aa, B:135:0x03c8, B:137:0x03d6, B:151:0x0422, B:153:0x042a, B:154:0x042d, B:156:0x0437, B:157:0x045f, B:159:0x0463, B:141:0x03e4, B:143:0x03f5, B:150:0x041f, B:120:0x03a0), top: B:181:0x038b }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0437 A[Catch: all -> 0x03e1, TryCatch #1 {all -> 0x03e1, blocks: (B:115:0x038b, B:117:0x0399, B:125:0x03aa, B:135:0x03c8, B:137:0x03d6, B:151:0x0422, B:153:0x042a, B:154:0x042d, B:156:0x0437, B:157:0x045f, B:159:0x0463, B:141:0x03e4, B:143:0x03f5, B:150:0x041f, B:120:0x03a0), top: B:181:0x038b }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0463 A[Catch: all -> 0x03e1, TRY_LEAVE, TryCatch #1 {all -> 0x03e1, blocks: (B:115:0x038b, B:117:0x0399, B:125:0x03aa, B:135:0x03c8, B:137:0x03d6, B:151:0x0422, B:153:0x042a, B:154:0x042d, B:156:0x0437, B:157:0x045f, B:159:0x0463, B:141:0x03e4, B:143:0x03f5, B:150:0x041f, B:120:0x03a0), top: B:181:0x038b }] */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        long j;
        boolean z;
        Throwable th;
        boolean z2;
        ka4 ka4Var;
        c79 c79Var;
        long j2;
        long j3;
        f01 f01Var;
        c79 c79Var2;
        c79 c79Var3;
        float f;
        float f2;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.Y;
        Object obj2 = this.j0;
        Object obj3 = this.i0;
        Object obj4 = this.h0;
        Object obj5 = this.Z;
        switch (b) {
            case 0:
                ud6[] ud6VarArr = (ud6[]) obj5;
                ka1 ka1Var = (ka1) obj4;
                e85 e85Var = (e85) obj3;
                int[] iArr = (int[]) obj2;
                td6 td6Var = (td6) obj;
                int length = ud6VarArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    ud6 ud6Var = ud6VarArr[i2];
                    int i4 = i3 + 1;
                    ud6Var.getClass();
                    Object objZ = ud6Var.Z();
                    al7 al7Var = objZ instanceof al7 ? (al7) objZ : null;
                    y64 layoutDirection = e85Var.getLayoutDirection();
                    tp1 tp1Var = al7Var != null ? al7Var.c : null;
                    td6Var.x(ud6Var, tp1Var != null ? tp1Var.O(i, ud6Var.X, layoutDirection) : ka1Var.b.a(ud6Var.X, i, layoutDirection), iArr[i3], 0.0f);
                    i2++;
                    i3 = i4;
                }
                return dj9Var;
            case 1:
                v05 v05Var = (v05) obj5;
                wk7 wk7Var = (wk7) obj4;
                yk7 yk7Var = (yk7) obj3;
                pj8 pj8Var = (pj8) obj2;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                float fFloatValue = pj8Var != null ? ((Number) pj8Var.getValue()).floatValue() : 0.0f;
                q15 q15Var = v05Var.b;
                e86 e86Var = v05Var.E;
                v45 v45Var = v05Var.f;
                b86 b86Var = v05Var.T;
                boolean z3 = v05Var.h;
                u45 u45Var = v05Var.c;
                float fIntBitsToFloat = v05Var.q;
                float f3 = fFloatValue;
                long j4 = q15Var.i;
                boolean z4 = wk7Var.b;
                int i5 = wk7Var.c;
                boolean z5 = true;
                if (!z4) {
                    c79 c79Var4 = yk7Var.b;
                    if (c79Var4 != null) {
                        if (wk7Var.h) {
                            ((n85) n92Var.H0().Y).J(fIntBitsToFloat, 0.0f);
                            try {
                                long jH = u45Var.a.h();
                                long jC = p81.c(j4, p81.d(j4) * 0.7f);
                                if (z3 && v45Var.b(i5, jH)) {
                                    try {
                                        try {
                                            du8.b(v05Var.p, n92Var, c79Var4, v45Var.d(i5, jH) * yk7Var.g.length(), jC, p81.c(j4, p81.d(j4) * 0.28f));
                                            n92Var = n92Var;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            n92Var = n92Var;
                                            ((n85) n92Var.H0().Y).J(-fIntBitsToFloat, -0.0f);
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        n92Var = n92Var;
                                    }
                                } else {
                                    aq8.d(n92Var, c79Var4, jC, 0L, 252);
                                }
                                ((n85) n92Var.H0().Y).J(-fIntBitsToFloat, -0.0f);
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } else {
                            if (v05Var.i().contains(Integer.valueOf(i5))) {
                                long j5 = v05Var.b.m;
                                float fD0 = n92Var.D0(8.0f);
                                j = j4;
                                n92.M(n92Var, j5, 0L, 0L, (Float.floatToRawIntBits(fD0) << 32) | (Float.floatToRawIntBits(fD0) & 4294967295L), null, 0.0f, 246);
                            } else {
                                j = j4;
                            }
                            float f4 = yk7Var.i;
                            ((n85) n92Var.H0().Y).J(fIntBitsToFloat, f4);
                            if (z3) {
                                try {
                                    int[] iArr2 = ((l9) v05Var.V.getValue()).a;
                                    int length2 = iArr2.length;
                                    int i6 = 0;
                                    while (true) {
                                        if (i6 >= length2) {
                                            z = false;
                                        } else if (iArr2[i6] == i5) {
                                            z = true;
                                        } else {
                                            i6++;
                                        }
                                    }
                                    z2 = z;
                                    ka4Var = yk7Var.j;
                                    if (Math.abs(i - b86Var.h()) <= 3) {
                                        z5 = false;
                                    }
                                    if (ka4Var == null && z3 && (z2 || z5)) {
                                        long jH2 = u45Var.a.h();
                                        if (((vc4) ka4Var.Y) == vc4.X) {
                                            c79Var = c79Var4;
                                            j3 = j;
                                            p15.c(n92Var, c79Var, ka4Var, jH2, j3);
                                            j2 = j3;
                                            f01Var = (f01) e86Var.getValue();
                                            if (f01Var != null) {
                                            }
                                            float f5 = (int) (c79Var.c & 4294967295L);
                                            c79Var2 = yk7Var.c;
                                            if (c79Var2 != null) {
                                            }
                                            c79Var3 = yk7Var.d;
                                            if (c79Var3 != null) {
                                            }
                                            ((n85) n92Var.H0().Y).J(-fIntBitsToFloat, -f4);
                                        } else {
                                            c79Var = c79Var4;
                                            long j6 = j;
                                            p15.b(n92Var, c79Var, ka4Var, jH2, j6, wk7Var.g);
                                            j2 = j6;
                                            f01Var = (f01) e86Var.getValue();
                                            if (f01Var != null) {
                                            }
                                            float f52 = (int) (c79Var.c & 4294967295L);
                                            c79Var2 = yk7Var.c;
                                            if (c79Var2 != null) {
                                            }
                                            c79Var3 = yk7Var.d;
                                            if (c79Var3 != null) {
                                            }
                                            ((n85) n92Var.H0().Y).J(-fIntBitsToFloat, -f4);
                                        }
                                    } else {
                                        c79Var = c79Var4;
                                        j2 = j;
                                        if (z2) {
                                            aq8.d(n92Var, c79Var, j2, 0L, 252);
                                            f01Var = (f01) e86Var.getValue();
                                            if (f01Var != null) {
                                            }
                                            float f522 = (int) (c79Var.c & 4294967295L);
                                            c79Var2 = yk7Var.c;
                                            if (c79Var2 != null) {
                                            }
                                            c79Var3 = yk7Var.d;
                                            if (c79Var3 != null) {
                                            }
                                            ((n85) n92Var.H0().Y).J(-fIntBitsToFloat, -f4);
                                        } else {
                                            try {
                                                v05Var.p.a(n92Var, c79Var, v05Var.b(wk7Var, yk7Var, u45Var.a.h()), j2, p81.c(j2, 0.4f));
                                                n92Var = n92Var;
                                                c79Var = c79Var;
                                                j3 = j2;
                                                j2 = j3;
                                                f01Var = (f01) e86Var.getValue();
                                                if (f01Var != null) {
                                                    f01Var.b(n92Var, i5, c79Var, z2);
                                                }
                                                float f5222 = (int) (c79Var.c & 4294967295L);
                                                c79Var2 = yk7Var.c;
                                                if (c79Var2 != null) {
                                                    aq8.d(n92Var, c79Var2, p81.c(j2, 0.6f), (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(r0) & 4294967295L), 248);
                                                    f5222 = f5222 + v05Var.w + ((int) (c79Var2.c & 4294967295L));
                                                }
                                                c79Var3 = yk7Var.d;
                                                if (c79Var3 != null) {
                                                    aq8.d(n92Var, c79Var3, p81.c(j2, 0.5f), (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f5222 + v05Var.x) & 4294967295L), 248);
                                                }
                                                ((n85) n92Var.H0().Y).J(-fIntBitsToFloat, -f4);
                                            } catch (Throwable th5) {
                                                th = th5;
                                                n92Var = n92Var;
                                                ((n85) n92Var.H0().Y).J(-fIntBitsToFloat, -f4);
                                                throw th;
                                            }
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    ((n85) n92Var.H0().Y).J(-fIntBitsToFloat, -f4);
                                    throw th;
                                }
                            }
                            ka4Var = yk7Var.j;
                            if (Math.abs(i - b86Var.h()) <= 3) {
                            }
                            if (ka4Var == null) {
                                c79Var = c79Var4;
                                j2 = j;
                                if (z2) {
                                }
                            }
                        }
                    }
                } else if (q15Var.o) {
                    f01 f01Var2 = (f01) e86Var.getValue();
                    if (f01Var2 != null) {
                        boolean z6 = Math.abs(i - b86Var.h()) <= 3;
                        float f6 = v05Var.r;
                        ((n85) n92Var.H0().Y).J(fIntBitsToFloat, f6);
                        try {
                            try {
                                f01Var2.a(n92Var, wk7Var.e, wk7Var.f, wk7Var.j, Float.intBitsToFloat((int) (n92Var.b() >> 32)) - (2.0f * fIntBitsToFloat), z6);
                                ((n85) n92Var.H0().Y).J(-fIntBitsToFloat, -f6);
                            } catch (Throwable th7) {
                                th = th7;
                                n92Var = n92Var;
                                ((n85) n92Var.H0().Y).J(-fIntBitsToFloat, -f6);
                                throw th;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                        }
                    }
                } else if (f3 > 0.0f) {
                    float f7 = v05Var.u;
                    float f8 = v05Var.t;
                    long jH3 = u45Var.a.h();
                    long j7 = wk7Var.f;
                    int i7 = wk7Var.g;
                    long j8 = j7 - wk7Var.e;
                    if (j8 < 1) {
                        j8 = 1;
                    }
                    float f9 = (jH3 - r11) / j8;
                    float f10 = 1.0f;
                    float fA = v62.A(f9, 0.0f, 1.0f);
                    float f11 = (f7 * 2.0f) + (f8 * 3.0f);
                    if (i7 == 6) {
                        fIntBitsToFloat = (Float.intBitsToFloat((int) (n92Var.b() >> 32)) - fIntBitsToFloat) - f11;
                    } else if (i7 == 3) {
                        fIntBitsToFloat = (Float.intBitsToFloat((int) (n92Var.b() >> 32)) - f11) / 2.0f;
                    }
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) / 2.0f;
                    if (q15Var.j) {
                        long jNanoTime = (System.nanoTime() / 1000000) % 2200;
                        if (jNanoTime >= 1100) {
                            jNanoTime = 2200 - jNanoTime;
                        }
                        float f12 = jNanoTime / 1100.0f;
                        f = ((3.0f - (f12 * 2.0f)) * f12 * f12 * 0.16f) + 0.92f;
                    } else {
                        f = 1.0f;
                    }
                    u45Var.b.h();
                    float f13 = 3.0f;
                    long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(i7 == 6 ? f11 + fIntBitsToFloat : i7 == 3 ? (f11 / 2.0f) + fIntBitsToFloat : fIntBitsToFloat) << 32);
                    eq eqVarH0 = n92Var.H0();
                    long jF = eqVarH0.F();
                    eqVarH0.z().i();
                    try {
                        ((n85) eqVarH0.Y).I(f, f, jFloatToRawIntBits);
                        float f14 = f8 / 2.0f;
                        int i8 = 0;
                        while (i8 < 3) {
                            float f15 = i8;
                            float fA2 = v62.A((fA * f13) - f15, 0.0f, f10);
                            float f16 = ((f8 + f7) * f15) + fIntBitsToFloat + f14;
                            int i9 = i8;
                            float f17 = f7;
                            float f18 = f8;
                            n92.X0(n92Var, p81.c(q15Var.i, 0.25f), f14, (Float.floatToRawIntBits(f16) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L), 0.0f, null, 0, 120);
                            float f19 = f14;
                            if (fA2 > 0.0f) {
                                f2 = f19;
                                n92.X0(n92Var, q15Var.i, f19 * fA2, (Float.floatToRawIntBits(f16) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L), 0.0f, null, 0, 120);
                            } else {
                                f2 = f19;
                            }
                            i8 = i9 + 1;
                            f14 = f2;
                            f7 = f17;
                            f8 = f18;
                            f10 = 1.0f;
                            f13 = 3.0f;
                        }
                    } finally {
                        wl1.t(eqVarH0, jF);
                    }
                }
                return dj9Var;
            case 2:
                final um umVar = (um) obj5;
                final um umVar2 = (um) obj4;
                final c87 c87Var = (c87) obj3;
                final ld2 ld2Var = (ld2) obj2;
                ni0 ni0Var = (ni0) obj;
                ni0Var.getClass();
                final float fB = f68.b(ni0Var.X.b()) / 2.0f;
                final float fB2 = f68.b(ni0Var.X.b()) * 0.86f;
                final long jFloatToRawIntBits2 = (Float.floatToRawIntBits((Float.intBitsToFloat((int) (ni0Var.X.b() >> 32)) - fB2) / 2.0f) << 32) | (Float.floatToRawIntBits((Float.intBitsToFloat((int) (ni0Var.X.b() & 4294967295L)) - fB2) / 2.0f) & 4294967295L);
                final int i10 = this.Y;
                return ni0Var.d(new h13() { // from class: h97
                    @Override // defpackage.h13
                    public final Object b(Object obj6) {
                        n92 n92Var2 = (n92) obj6;
                        n92Var2.getClass();
                        n92.X0(n92Var2, i10 << 32, fB * ((Number) umVar.e()).floatValue(), 0L, 0.0f, null, 0, 124);
                        float fFloatValue2 = ((Number) umVar2.e()).floatValue();
                        if (fFloatValue2 > 0.0f) {
                            HashMap map = j87.a;
                            j87.a(n92Var2, c87Var, ld2Var, jFloatToRawIntBits2, fB2, (0.1f * fFloatValue2) + 0.9f, v62.A(fFloatValue2, 0.0f, 1.0f), 32);
                        }
                        return dj9.a;
                    }
                });
            default:
                sv2 sv2Var = (sv2) obj4;
                qc7 qc7Var = (qc7) obj3;
                s4 s4Var = (s4) obj2;
                jb0 jb0Var = (jb0) obj;
                if (((sv2) obj5) != ((zu2) ((rg) eh9.B0(sv2Var)).getFocusOwner()).g()) {
                    return Boolean.TRUE;
                }
                boolean zR = op8.r(i, s4Var, sv2Var, qc7Var);
                Boolean boolValueOf = Boolean.valueOf(zR);
                if (zR || !jb0Var.a()) {
                    return boolValueOf;
                }
                return null;
        }
    }

    public /* synthetic */ ja1(byte b, int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = i;
        this.i0 = obj3;
        this.j0 = obj4;
    }

    public /* synthetic */ ja1(sv2 sv2Var, sv2 sv2Var2, qc7 qc7Var, int i, s4 s4Var) {
        this.X = (byte) 3;
        this.Z = sv2Var;
        this.h0 = sv2Var2;
        this.i0 = qc7Var;
        this.Y = i;
        this.j0 = s4Var;
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class od9 extends sg7 implements v13 {
    public float Z;
    public float h0;
    public float i0;
    public long j0;
    public int k0;
    public int l0;
    public byte m0;
    public /* synthetic */ Object n0;
    public final /* synthetic */ e03 o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od9(e03 e03Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.o0 = e03Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((od9) o((ek1) obj2, (bu8) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        od9 od9Var = new od9(this.o0, ek1Var);
        od9Var.n0 = obj;
        return od9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0097, code lost:
    
        if (r4 != r9) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0242  */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v26, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0097 -> B:18:0x009a). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        bu8 bu8Var;
        float fG;
        long j;
        float f;
        float f2;
        int i;
        int i2;
        float f3;
        bu8 bu8Var2;
        float f4;
        float f5;
        long jF;
        int i3;
        float f6;
        Object objD;
        boolean z;
        int i4;
        boolean z2;
        bu8 bu8Var3;
        jm1 jm1Var;
        float f7;
        long j2;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        ?? r1;
        jm1 jm1Var2;
        float f13;
        float f14;
        float f15;
        boolean z3;
        long jE;
        int i5;
        int size;
        int i6;
        byte b = this.m0;
        float f16 = 1.0f;
        float f17 = 0.0f;
        boolean z4 = false;
        boolean z5 = true;
        jm1 jm1Var3 = jm1.X;
        if (b == 0) {
            x32.R(obj);
            bu8Var = (bu8) this.n0;
            fG = bu8Var.l().g();
            this.n0 = bu8Var;
            this.Z = 0.0f;
            this.h0 = 1.0f;
            this.j0 = 0L;
            this.k0 = 0;
            this.i0 = fG;
            this.l0 = 0;
            this.m0 = (byte) 1;
            if (ly8.b(bu8Var, this, 2) != jm1Var3) {
                j = 0;
                f = 1.0f;
                f2 = 0.0f;
                i = 0;
                i2 = 0;
            }
            return jm1Var3;
        }
        if (b != 1) {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.l0;
            f3 = this.i0;
            i3 = this.k0;
            jF = this.j0;
            f5 = this.h0;
            f4 = this.Z;
            bu8Var2 = (bu8) this.n0;
            x32.R(obj);
            f6 = 1.0f;
            objD = obj;
            jn6 jn6Var = (jn6) objD;
            float f18 = f17;
            ?? r6 = jn6Var.a;
            int size2 = r6.size();
            ?? r3 = z4;
            while (true) {
                if (r3 >= size2) {
                    z = z4;
                    break;
                }
                if (((rn6) r6.get(r3)).c()) {
                    z = z5;
                    break;
                }
                r3++;
            }
            if (z) {
                i4 = i;
                z2 = z;
                bu8Var3 = bu8Var2;
                jm1Var = jm1Var3;
                f7 = f3;
                j2 = 0;
            } else {
                float fD = yr8.d(jn6Var, z5);
                float fD2 = yr8.d(jn6Var, z4);
                float f19 = (fD == f18 || fD2 == f18) ? f6 : fD / fD2;
                int size3 = r6.size();
                int i7 = i;
                int i8 = 0;
                int i9 = 0;
                while (i9 < size3) {
                    boolean z6 = z;
                    rn6 rn6Var = (rn6) r6.get(i9);
                    bu8 bu8Var4 = bu8Var2;
                    i8 += (rn6Var.h && rn6Var.d) ? 1 : 0;
                    i9++;
                    bu8Var2 = bu8Var4;
                    z = z6;
                }
                z2 = z;
                bu8Var3 = bu8Var2;
                if (i8 < 2) {
                    f8 = f19;
                    jm1Var = jm1Var3;
                    f7 = f3;
                    f10 = f5;
                    f11 = f4;
                    f12 = f18;
                    r1 = 1;
                    f9 = 180.0f;
                } else {
                    long jC = yr8.c(jn6Var, true);
                    f8 = f19;
                    f9 = 180.0f;
                    long jC2 = yr8.c(jn6Var, false);
                    int size4 = r6.size();
                    float f20 = f18;
                    float f21 = f20;
                    int i10 = 0;
                    while (i10 < size4) {
                        int i11 = size4;
                        rn6 rn6Var2 = (rn6) r6.get(i10);
                        int i12 = i10;
                        if (rn6Var2.d && rn6Var2.h) {
                            jm1Var2 = jm1Var3;
                            f13 = f3;
                            long j3 = rn6Var2.c;
                            f14 = f5;
                            f15 = f4;
                            long jE2 = dy5.e(rn6Var2.g, jC2);
                            long jE3 = dy5.e(j3, jC);
                            float fB = yr8.b(jE3) - yr8.b(jE2);
                            float fD3 = dy5.d(dy5.f(jE3, jE2)) / 2.0f;
                            if (fB > 180.0f) {
                                fB -= 360.0f;
                            } else if (fB < -180.0f) {
                                fB += 360.0f;
                            }
                            f21 = (fB * fD3) + f21;
                            f20 += fD3;
                        } else {
                            jm1Var2 = jm1Var3;
                            f13 = f3;
                            f14 = f5;
                            f15 = f4;
                        }
                        jm1Var3 = jm1Var2;
                        f3 = f13;
                        f5 = f14;
                        f4 = f15;
                        i10 = i12 + 1;
                        size4 = i11;
                    }
                    jm1Var = jm1Var3;
                    f7 = f3;
                    f10 = f5;
                    f11 = f4;
                    f12 = f20 == f18 ? f18 : f21 / f20;
                    r1 = 1;
                }
                long jC3 = yr8.c(jn6Var, r1);
                if (dy5.c(jC3, 9205357640488583168L)) {
                    jE = 0;
                    z3 = false;
                } else {
                    z3 = false;
                    jE = dy5.e(jC3, yr8.c(jn6Var, false));
                }
                if (i3 == 0) {
                    f5 = f10 * f8;
                    f4 = f11 + f12;
                    jF = dy5.f(jF, jE);
                    float fD4 = yr8.d(jn6Var, z3);
                    float fAbs = Math.abs(f6 - f5) * fD4;
                    float fAbs2 = Math.abs(((3.1415927f * f4) * fD4) / f9);
                    float fD5 = dy5.d(jF);
                    if (fAbs > f7 || fAbs2 > f7 || fD5 > f7) {
                        i3 = r1;
                        i5 = 0;
                    } else {
                        i5 = i7;
                    }
                } else {
                    i5 = i7;
                    f5 = f10;
                    f4 = f11;
                }
                if (i3 != 0) {
                    long jC4 = yr8.c(jn6Var, false);
                    float f22 = i5 != 0 ? f18 : f12;
                    if (f22 == f18 && f8 == f6) {
                        i4 = i5;
                        if (!dy5.c(jE, 0L)) {
                        }
                        size = r6.size();
                        i6 = 0;
                        while (i6 < size) {
                            rn6 rn6Var3 = (rn6) r6.get(i6);
                            int i13 = size;
                            if (!dy5.c(s22.Y(rn6Var3, false), 0L)) {
                                rn6Var3.a();
                            }
                            i6++;
                            size = i13;
                        }
                    } else {
                        i4 = i5;
                    }
                    this.o0.j(new dy5(jC4), new dy5(jE), new Float(f8), new Float(f22));
                    size = r6.size();
                    i6 = 0;
                    while (i6 < size) {
                    }
                } else {
                    i4 = i5;
                }
                j2 = 0;
                z4 = false;
            }
            int i14 = i4;
            if (!z2) {
                int size5 = r6.size();
                for (?? r8 = z4; r8 < size5; r8++) {
                    if (((rn6) r6.get(r8)).d) {
                        i = i14;
                        jm1Var3 = jm1Var;
                        f16 = f6;
                        f17 = f18;
                        bu8Var2 = bu8Var3;
                        f3 = f7;
                        z5 = true;
                        this.n0 = bu8Var2;
                        this.Z = f4;
                        this.h0 = f5;
                        this.j0 = jF;
                        this.k0 = i3;
                        this.i0 = f3;
                        this.l0 = i;
                        f6 = f16;
                        this.m0 = (byte) 2;
                        objD = bu8Var2.d(kn6.Y, this);
                    }
                }
            }
            return dj9.a;
        }
        i = this.l0;
        fG = this.i0;
        i2 = this.k0;
        j = this.j0;
        f = this.h0;
        f2 = this.Z;
        bu8Var = (bu8) this.n0;
        x32.R(obj);
        int i15 = i2;
        f3 = fG;
        bu8Var2 = bu8Var;
        f4 = f2;
        f5 = f;
        jF = j;
        i3 = i15;
        this.n0 = bu8Var2;
        this.Z = f4;
        this.h0 = f5;
        this.j0 = jF;
        this.k0 = i3;
        this.i0 = f3;
        this.l0 = i;
        f6 = f16;
        this.m0 = (byte) 2;
        objD = bu8Var2.d(kn6.Y, this);
    }
}

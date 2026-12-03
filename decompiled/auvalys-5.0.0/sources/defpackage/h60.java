package defpackage;

import android.text.Layout;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class h60 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ h60(rb8 rb8Var, ad7 ad7Var, zc7 zc7Var, long j) {
        this.X = (byte) 2;
        this.Z = rb8Var;
        this.h0 = ad7Var;
        this.i0 = zc7Var;
        this.Y = j;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        long j;
        boolean z;
        float fA;
        float fA2;
        byte b = this.X;
        long j2 = this.Y;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.i0;
        Object obj3 = this.h0;
        Object obj4 = this.Z;
        switch (b) {
            case 0:
                td6 td6Var = (td6) obj;
                td6Var.getClass();
                td6.G(td6Var, (ud6) obj4, 0, 0, new j60(obj3, this.Y, obj2, (byte) 0), 4);
                return dj9Var;
            case 1:
                qc7 qc7Var = (qc7) obj4;
                ad7 ad7Var = (ad7) obj3;
                long j3 = this.Y;
                s81 s81Var = (s81) obj2;
                r74 r74Var = (r74) obj;
                r74Var.d();
                float f = qc7Var.a;
                float f2 = qc7Var.b;
                lt0 lt0Var = r74Var.X;
                ((n85) lt0Var.Y.Y).J(f, f2);
                try {
                    n92.v0(r74Var, (lj3) ad7Var.X, 0L, j3, 0L, 0L, 0.0f, s81Var, 0, 890);
                    return dj9Var;
                } finally {
                    ((n85) lt0Var.Y.Y).J(-f, -f2);
                }
            case 2:
                ad7 ad7Var2 = (ad7) obj3;
                zc7 zc7Var = (zc7) obj2;
                ty0 ty0Var = (ty0) obj;
                ty0Var.getClass();
                sj8 sj8Var = ((rb8) obj4).b;
                if (sj8Var.getValue() == null) {
                    sj8Var.n(null, ty0Var);
                    ad7Var2.X = ty0Var;
                    zc7Var.X = (System.nanoTime() - j2) / 1000000;
                }
                return dj9Var;
            case 3:
                t80 t80Var = (t80) obj4;
                c51 c51Var = (c51) obj3;
                m51 m51Var = (m51) obj2;
                q7 q7Var = (q7) obj;
                q7Var.getClass();
                long j4 = q7Var.h;
                long j5 = t80Var.b;
                Long lValueOf = Long.valueOf(j5);
                if (j5 <= 0) {
                    lValueOf = null;
                }
                long j6 = this.Y;
                long jMax = Math.max(j4, lValueOf != null ? lValueOf.longValue() : j6);
                String str = t80Var.a;
                if (rp8.e0(str) && (str = q7Var.i) == null) {
                    str = "";
                }
                return q7.a(q7Var, null, null, null, 0L, false, j6, jMax, rp8.e0(str) ? null : str, c51Var.a, m51Var, 0L, 0L, 0L, 0L, null, null, 127039);
            case 4:
                float[] fArr = (float[]) obj4;
                yc7 yc7Var = (yc7) obj3;
                xc7 xc7Var = (xc7) obj2;
                o76 o76Var = (o76) obj;
                int i = o76Var.b;
                nj njVar = o76Var.a;
                int iE = o76Var.c;
                int iF = i > q79.f(j2) ? o76Var.b : q79.f(j2);
                if (iE >= q79.e(j2)) {
                    iE = q79.e(j2);
                }
                long jA = or8.a(o76Var.d(iF), o76Var.d(iE));
                int i2 = yc7Var.X;
                a79 a79Var = njVar.d;
                int iF2 = q79.f(jA);
                int iE2 = q79.e(jA);
                Layout layout = a79Var.f;
                int length = layout.getText().length();
                if (iF2 < 0) {
                    hq3.a("startOffset must be > 0");
                }
                if (iF2 >= length) {
                    hq3.a("startOffset must be less than text length");
                }
                if (iE2 <= iF2) {
                    hq3.a("endOffset must be greater than startOffset");
                }
                if (iE2 > length) {
                    hq3.a("endOffset must be smaller or equal to text length");
                }
                if (fArr.length - i2 < (iE2 - iF2) * 4) {
                    hq3.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int iF3 = a79Var.f(iF2);
                int iF4 = a79Var.f(iE2 - 1);
                xe3 xe3Var = new xe3(a79Var);
                if (iF3 <= iF4) {
                    while (true) {
                        int lineStart = layout.getLineStart(iF3);
                        int iE3 = a79Var.e(iF3);
                        int iMax = Math.max(iF2, lineStart);
                        int iMin = Math.min(iE2, iE3);
                        float fH = a79Var.h(iF3);
                        float fD = a79Var.d(iF3);
                        j = jA;
                        int i3 = i2;
                        boolean z2 = false;
                        boolean z3 = layout.getParagraphDirection(iF3) == 1;
                        while (iMax < iMin) {
                            boolean zIsRtlCharAt = layout.isRtlCharAt(iMax);
                            if (!z3 || zIsRtlCharAt) {
                                if (z3 && zIsRtlCharAt) {
                                    z2 = false;
                                    float fA3 = xe3Var.a(iMax, false, false, false);
                                    z = z3;
                                    fA = xe3Var.a(iMax + 1, true, true, false);
                                    fA2 = fA3;
                                } else {
                                    z = z3;
                                    z2 = false;
                                    if (z || !zIsRtlCharAt) {
                                        fA = xe3Var.a(iMax, false, false, false);
                                        fA2 = xe3Var.a(iMax + 1, true, true, false);
                                    } else {
                                        fA2 = xe3Var.a(iMax, false, false, true);
                                        fA = xe3Var.a(iMax + 1, true, true, true);
                                    }
                                }
                                fArr[i3] = fA;
                                fArr[i3 + 1] = fH;
                                fArr[i3 + 2] = fA2;
                                fArr[i3 + 3] = fD;
                                i3 += 4;
                                iMax++;
                                z3 = z;
                            } else {
                                fA = xe3Var.a(iMax, z2, z2, true);
                                z = z3;
                                fA2 = xe3Var.a(iMax + 1, true, true, true);
                            }
                            z2 = false;
                            fArr[i3] = fA;
                            fArr[i3 + 1] = fH;
                            fArr[i3 + 2] = fA2;
                            fArr[i3 + 3] = fD;
                            i3 += 4;
                            iMax++;
                            z3 = z;
                        }
                        if (iF3 != iF4) {
                            iF3++;
                            jA = j;
                            i2 = i3;
                        }
                    }
                } else {
                    j = jA;
                }
                int iD = (q79.d(j) * 4) + yc7Var.X;
                for (int i4 = yc7Var.X; i4 < iD; i4 += 4) {
                    int i5 = i4 + 1;
                    float f3 = fArr[i5];
                    float f4 = xc7Var.X;
                    fArr[i5] = f3 + f4;
                    int i6 = i4 + 3;
                    fArr[i6] = fArr[i6] + f4;
                }
                yc7Var.X = iD;
                xc7Var.X += njVar.f;
                return dj9Var;
            default:
                long j7 = this.Y;
                sj sjVar = (sj) obj2;
                n92 n92Var = (n92) obj;
                float fA4 = ((es2) obj4).a();
                float fMax = (Math.max(Math.min(1.0f, fA4) - 0.4f, 0.0f) * 5.0f) / 3.0f;
                float fA5 = v62.A(Math.abs(fA4) - 1.0f, 0.0f, 2.0f);
                float fPow = (((0.4f * fMax) - 0.25f) + (fA5 - (((float) Math.pow(fA5, 2.0d)) / 4.0f))) * 0.5f;
                float f5 = fPow * 360.0f;
                float f6 = ((0.8f * fMax) + fPow) * 360.0f;
                ut utVar = new ut(fPow, f5, f6, Math.min(1.0f, fMax));
                float fFloatValue = ((Number) ((pj8) obj3).getValue()).floatValue();
                long jP0 = n92Var.P0();
                eq eqVarH0 = n92Var.H0();
                long jF = eqVarH0.F();
                eqVarH0.z().i();
                try {
                    ((n85) eqVarH0.Y).H(jP0, fPow);
                    float fD0 = (n92Var.D0(2.5f) / 2.0f) + n92Var.D0(5.5f);
                    long jV = w02.V(n92Var.b());
                    int i7 = (int) (jV >> 32);
                    int i8 = (int) (jV & 4294967295L);
                    qc7 qc7Var2 = new qc7(Float.intBitsToFloat(i7) - fD0, Float.intBitsToFloat(i8) - fD0, Float.intBitsToFloat(i7) + fD0, Float.intBitsToFloat(i8) + fD0);
                    n92.Y(n92Var, j7, f5, f6 - f5, qc7Var2.e(), qc7Var2.d(), fFloatValue, new bq8(n92Var.D0(2.5f), 0.0f, 0, 0, null, 26), 768);
                    k02.r(n92Var, sjVar, qc7Var2, j7, fFloatValue, utVar);
                    return dj9Var;
                } finally {
                    wl1.t(eqVarH0, jF);
                }
        }
    }

    public /* synthetic */ h60(long j, Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = j;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
    }

    public /* synthetic */ h60(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = j;
        this.i0 = obj3;
    }
}

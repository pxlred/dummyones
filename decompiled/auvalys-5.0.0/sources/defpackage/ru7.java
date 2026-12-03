package defpackage;

import java.util.ArrayList;
import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ru7 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ pv7 Y;

    public /* synthetic */ ru7(pv7 pv7Var, byte b) {
        this.X = b;
        this.Y = pv7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // defpackage.f13
    public final Object a() {
        x64 x64Var;
        qc7 qc7Var;
        int i;
        ArrayList arrayList;
        int i2;
        x64 x64VarC;
        int[] iArr;
        int[] iArr2;
        ArrayList arrayList2;
        ?? r5;
        qc7 qc7VarB;
        long j;
        int iNextIndex;
        im1 im1Var;
        byte b = this.X;
        int i3 = 2;
        char c = 2;
        dj9 dj9Var = dj9.a;
        int i4 = 0;
        pv7 pv7Var = this.Y;
        switch (b) {
            case 0:
                dy5 dy5Var = (dy5) pv7Var.r0.getValue();
                return new dy5(dy5Var != null ? dy5Var.a : 9205357640488583168L);
            case 1:
                dy5 dy5Var2 = (dy5) pv7Var.s0.getValue();
                return new dy5(dy5Var2 != null ? dy5Var2.a : 9205357640488583168L);
            case 2:
                return pv7Var.p0;
            case 3:
                qc7 qc7Var2 = yd5.E;
                hw7 hw7Var = pv7Var.X;
                pv7Var.q0.getValue();
                if (pv7Var.h() != null && (x64Var = pv7Var.p0) != null && x64Var.N()) {
                    ArrayList arrayListE = hw7Var.e(pv7Var.m());
                    ArrayList arrayList3 = new ArrayList(arrayListE.size());
                    int size = arrayListE.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        zo5 zo5Var = (zo5) arrayListE.get(i5);
                        nu7 nu7Var = (nu7) hw7Var.a().e(zo5Var.a);
                        g76 g76Var = nu7Var != null ? new g76(zo5Var, nu7Var) : null;
                        if (g76Var != null) {
                            arrayList3.add(g76Var);
                        }
                    }
                    int size2 = arrayList3.size();
                    ArrayList arrayListZ = arrayList3;
                    if (size2 != 0) {
                        arrayListZ = arrayList3;
                        if (size2 != 1) {
                            arrayListZ = r55.Z(i81.J0(arrayList3), i81.R0(arrayList3));
                        }
                    }
                    if (!arrayListZ.isEmpty()) {
                        if (arrayListZ.isEmpty()) {
                            qc7Var = qc7Var2;
                        } else {
                            int size3 = arrayListZ.size();
                            int i6 = 0;
                            float fMin = Float.POSITIVE_INFINITY;
                            float fMin2 = Float.POSITIVE_INFINITY;
                            float fMax = Float.NEGATIVE_INFINITY;
                            float fMax2 = Float.NEGATIVE_INFINITY;
                            ArrayList arrayList4 = arrayListZ;
                            while (i6 < size3) {
                                g76 g76Var2 = (g76) arrayList4.get(i6);
                                zo5 zo5Var2 = (zo5) g76Var2.X;
                                nu7 nu7Var2 = (nu7) g76Var2.Y;
                                int i7 = nu7Var2.a.b;
                                int i8 = nu7Var2.b.b;
                                if (i7 == i8 || (x64VarC = zo5Var2.c()) == null) {
                                    i = size3;
                                    arrayList = arrayList4;
                                    i2 = i4;
                                } else {
                                    int iMin = Math.min(i7, i8);
                                    int iMax = Math.max(i7, i8) - 1;
                                    if (iMin == iMax) {
                                        iArr = new int[1];
                                        iArr[i4] = iMin;
                                    } else {
                                        int[] iArr3 = new int[i3];
                                        iArr3[i4] = iMin;
                                        iArr3[1] = iMax;
                                        iArr = iArr3;
                                    }
                                    int length = iArr.length;
                                    int i9 = i4;
                                    float fMin3 = Float.POSITIVE_INFINITY;
                                    float fMin4 = Float.POSITIVE_INFINITY;
                                    float fMax3 = Float.NEGATIVE_INFINITY;
                                    float fMax4 = Float.NEGATIVE_INFINITY;
                                    ArrayList arrayList5 = arrayList4;
                                    while (i9 < length) {
                                        int i10 = iArr[i9];
                                        int i11 = size3;
                                        c79 c79Var = (c79) zo5Var2.c.a();
                                        qc7 qc7Var3 = qc7.e;
                                        if (c79Var == null) {
                                            iArr2 = iArr;
                                            arrayList2 = arrayList5;
                                        } else {
                                            iArr2 = iArr;
                                            int length2 = c79Var.a.a.Y.length();
                                            arrayList2 = arrayList5;
                                            arrayList2 = arrayList2;
                                            if (length2 >= 1) {
                                                r5 = false;
                                                qc7VarB = c79Var.b(v62.B(i10, 0, length2 - 1));
                                            }
                                            fMin3 = Math.min(fMin3, qc7VarB.a);
                                            fMin4 = Math.min(fMin4, qc7VarB.b);
                                            fMax3 = Math.max(fMax3, qc7VarB.c);
                                            fMax4 = Math.max(fMax4, qc7VarB.d);
                                            i9++;
                                            i4 = r5;
                                            size3 = i11;
                                            iArr = iArr2;
                                            arrayList5 = arrayList2;
                                        }
                                        qc7VarB = qc7Var3;
                                        r5 = false;
                                        fMin3 = Math.min(fMin3, qc7VarB.a);
                                        fMin4 = Math.min(fMin4, qc7VarB.b);
                                        fMax3 = Math.max(fMax3, qc7VarB.c);
                                        fMax4 = Math.max(fMax4, qc7VarB.d);
                                        i9++;
                                        i4 = r5;
                                        size3 = i11;
                                        iArr = iArr2;
                                        arrayList5 = arrayList2;
                                    }
                                    i = size3;
                                    arrayList = arrayList5;
                                    i2 = i4;
                                    long jFloatToRawIntBits = Float.floatToRawIntBits(fMax3);
                                    long jG0 = x64Var.g0(x64VarC, (Float.floatToRawIntBits(fMin4) & 4294967295L) | (Float.floatToRawIntBits(fMin3) << 32));
                                    long jG02 = x64Var.g0(x64VarC, (Float.floatToRawIntBits(fMax4) & 4294967295L) | (jFloatToRawIntBits << 32));
                                    fMin = Math.min(fMin, Float.intBitsToFloat((int) (jG0 >> 32)));
                                    fMin2 = Math.min(fMin2, Float.intBitsToFloat((int) (jG0 & 4294967295L)));
                                    fMax = Math.max(fMax, Float.intBitsToFloat((int) (jG02 >> 32)));
                                    fMax2 = Math.max(fMax2, Float.intBitsToFloat((int) (jG02 & 4294967295L)));
                                }
                                i6++;
                                i4 = i2;
                                size3 = i;
                                arrayList4 = arrayList;
                                i3 = 2;
                            }
                            qc7Var = new qc7(fMin, fMin2, fMax, fMax2);
                        }
                        if (!qc7Var.equals(qc7Var2)) {
                            qc7 qc7VarF = yd5.R(x64Var).f(qc7Var);
                            if (qc7VarF.c - qc7VarF.a >= 0.0f && qc7VarF.d - qc7VarF.b >= 0.0f) {
                                qc7 qc7VarJ = qc7VarF.j(x64Var.m0(0L));
                                float f = qc7VarJ.d;
                                vw7 vw7Var = iv7.a;
                                return qc7.b(qc7VarJ, 0.0f, 0.0f, f + 100.0f, 7);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return new gw7(null, pv7Var.X, new ru7(pv7Var, c));
            case 5:
                pv7 pv7Var2 = this.Y;
                pv7Var2.p(true);
                pv7Var2.t0.setValue(null);
                pv7Var2.u0.setValue(null);
                pv7Var2.v0 = null;
                if (pv7Var2.w0 && pv7Var2.k()) {
                    ad7 ad7Var = new ad7();
                    ad7 ad7Var2 = new ad7();
                    zc7 zc7Var = new zc7();
                    hw7 hw7Var2 = pv7Var2.X;
                    ArrayList arrayListE2 = hw7Var2.e(pv7Var2.m());
                    ListIterator listIterator = arrayListE2.listIterator(arrayListE2.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            j = 0;
                            nu7 nu7Var3 = (nu7) hw7Var2.a().e(((zo5) listIterator.previous()).a);
                            if (nu7Var3 != null && nu7Var3.a.b != nu7Var3.b.b) {
                                iNextIndex = listIterator.nextIndex();
                            }
                        } else {
                            j = 0;
                            iNextIndex = -1;
                        }
                    }
                    if (iNextIndex != -1) {
                        int size4 = arrayListE2.size();
                        int i12 = 0;
                        while (true) {
                            if (i12 < size4) {
                                zo5 zo5Var3 = (zo5) arrayListE2.get(i12);
                                nu7 nu7Var4 = (nu7) hw7Var2.a().e(zo5Var3.a);
                                if (nu7Var4 != null) {
                                    cp cpVarE = zo5Var3.e();
                                    long jA = or8.a(nu7Var4.a.b, nu7Var4.b.b);
                                    boolean z = i12 >= iNextIndex;
                                    long j2 = zo5Var3.a;
                                    if (z) {
                                        ad7Var.X = cpVarE;
                                        ad7Var2.X = new q79(jA);
                                        zc7Var.X = j2;
                                    }
                                } else {
                                    i12++;
                                }
                            }
                        }
                    }
                    Object obj = ad7Var.X;
                    if (obj != null && ad7Var2.X != null && zc7Var.X != j && ((CharSequence) obj).length() > 0 && (im1Var = pv7Var2.x0) != null) {
                        rr5.Y(im1Var, null, null, new ji6(pv7Var2, ad7Var, ad7Var2, zc7Var, null, (byte) 9), 3);
                    }
                }
                pv7Var2.w0 = false;
                return dj9Var;
            case 6:
                pv7Var.l();
                return dj9Var;
            case 7:
                pv7Var.c();
                if (pv7Var.j()) {
                    pv7Var.l();
                }
                return dj9Var;
            case 8:
                return Boolean.valueOf((pv7Var.B0 && pv7Var.j()) ? false : true);
            default:
                hw7 hw7Var3 = pv7Var.X;
                ArrayList arrayListE3 = hw7Var3.e(pv7Var.m());
                if (!arrayListE3.isEmpty()) {
                    eq5 eq5Var = xx4.a;
                    eq5 eq5Var2 = new eq5();
                    int size5 = arrayListE3.size();
                    nu7 nu7Var5 = null;
                    nu7 nu7Var6 = null;
                    for (int i13 = 0; i13 < size5; i13++) {
                        zo5 zo5Var4 = (zo5) arrayListE3.get(i13);
                        nu7 nu7VarD = zo5Var4.d();
                        if (nu7VarD != null) {
                            if (nu7Var5 == null) {
                                nu7Var5 = nu7VarD;
                            }
                            long j3 = zo5Var4.a;
                            int iC = eq5Var2.c(j3);
                            Object[] objArr = eq5Var2.c;
                            Object obj2 = objArr[iC];
                            eq5Var2.b[iC] = j3;
                            objArr[iC] = nu7VarD;
                            nu7Var6 = nu7VarD;
                        }
                    }
                    if (eq5Var2.e != 0) {
                        if (nu7Var5 != nu7Var6) {
                            nu7Var5.getClass();
                            fu7 fu7Var = nu7Var5.a;
                            nu7Var6.getClass();
                            nu7Var5 = new nu7(fu7Var, nu7Var6.b, false);
                        }
                        hw7Var3.k.setValue(eq5Var2);
                        pv7Var.h0.b(nu7Var5);
                        pv7Var.v0 = null;
                        kv2.a(pv7Var.l0);
                        pv7Var.p(true);
                    }
                }
                return dj9Var;
        }
    }
}

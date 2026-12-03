package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tt2 implements jo5, zk7 {
    public final xs a;
    public final at b;
    public final float c;
    public final up1 d;
    public final float e;
    public final rt2 f;

    public tt2(xs xsVar, at atVar, float f, up1 up1Var, float f2, rt2 rt2Var) {
        this.a = xsVar;
        this.b = atVar;
        this.c = f;
        this.d = up1Var;
        this.e = f2;
        this.f = rt2Var;
    }

    public static int k(List list, int i, int i2, int i3, rt2 rt2Var) {
        boolean z;
        boolean z2;
        long jA = gs3.a(0, 0);
        if (!list.isEmpty()) {
            int i4 = Integer.MAX_VALUE;
            nt2 nt2Var = new nt2(rt2Var, ri1.a(0, i, 0, Integer.MAX_VALUE), i2, i3);
            x75 x75Var = (x75) i81.M0(0, list);
            int iS0 = x75Var != null ? x75Var.s0(i) : 0;
            int iE = x75Var != null ? x75Var.E(iS0) : 0;
            boolean z3 = true;
            if (list.size() > 1) {
                z = true;
            } else {
                z = true;
                z3 = false;
            }
            int i5 = 0;
            if (nt2Var.f(z3, 0, gs3.a(i, Integer.MAX_VALUE), x75Var == null ? null : new gs3(gs3.a(iE, iS0)), 0, 0, 0, false, false).Y) {
                rt2Var.getClass();
                jA = jA;
            } else {
                int size = list.size();
                int i6 = i;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (i9 >= size) {
                        break;
                    }
                    int i12 = i6 - iE;
                    int i13 = i9 + 1;
                    int iMax = Math.max(i8, iS0);
                    x75 x75Var2 = (x75) i81.M0(i13, list);
                    iS0 = x75Var2 != null ? x75Var2.s0(i) : 0;
                    int iE2 = x75Var2 != null ? x75Var2.E(iS0) + i2 : 0;
                    if (i9 + 2 < list.size()) {
                        i9 = i13;
                        z2 = z;
                    } else {
                        i9 = i13;
                        z2 = false;
                    }
                    int i14 = i9 - i11;
                    int i15 = i7;
                    int i16 = iE2;
                    mt2 mt2VarF = nt2Var.f(z2, i14, gs3.a(i12, i4), x75Var2 == null ? null : new gs3(gs3.a(iE2, iS0)), i15, i5, iMax, false, false);
                    if (mt2VarF.X) {
                        int i17 = iMax + i3 + i5;
                        nt2Var.e(mt2VarF, x75Var2 != null, i15, i17, i12, i14);
                        int i18 = i16 - i2;
                        i7 = i15 + 1;
                        if (mt2VarF.Y) {
                            i10 = i9;
                            i5 = i17;
                            break;
                        }
                        i6 = i;
                        i11 = i9;
                        iE = i18;
                        i5 = i17;
                        i8 = 0;
                    } else {
                        iE = i16;
                        i6 = i12;
                        i7 = i15;
                        i8 = iMax;
                    }
                    i10 = i9;
                    i4 = Integer.MAX_VALUE;
                    z = true;
                }
                jA = gs3.a(i5 - i3, i10);
            }
        }
        return (int) (jA >> 32);
    }

    @Override // defpackage.jo5
    public final int a(kt3 kt3Var, List list, int i) {
        List list2 = (List) i81.M0(1, list);
        x75 x75Var = list2 != null ? (x75) i81.L0(list2) : null;
        List list3 = (List) i81.M0(2, list);
        this.f.a(x75Var, list3 != null ? (x75) i81.L0(list3) : null, ri1.b(0, 0, 0, i, 7));
        List list4 = (List) i81.L0(list);
        if (list4 == null) {
            list4 = ge2.X;
        }
        int iM0 = kt3Var.M0(this.c);
        int size = list4.size();
        int i2 = 0;
        int iMax = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < size) {
            int iP = ((x75) list4.get(i2)).P(i) + iM0;
            int i5 = i2 + 1;
            if (i5 - i3 == Integer.MAX_VALUE || i5 == list4.size()) {
                iMax = Math.max(iMax, (i4 + iP) - iM0);
                i3 = i2;
                i4 = 0;
            } else {
                i4 += iP;
            }
            i2 = i5;
        }
        return iMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jo5
    public final c85 b(e85 e85Var, List list, long j) {
        x75 x75Var;
        int i;
        ud6 ud6VarS;
        gs3 gs3Var;
        mt2 mt2Var;
        int i2;
        char c;
        ud6[] ud6VarArr;
        x75 x75Var2;
        x75 x75Var3;
        ArrayList arrayList;
        ud6 ud6Var;
        gs3 gs3Var2;
        Integer num;
        int i3;
        gs3 gs3Var3;
        mt2 mt2Var2;
        Integer numValueOf;
        long jA;
        ud6 ud6Var2;
        long jA2;
        boolean zIsEmpty = ((ArrayList) list).isEmpty();
        he2 he2Var = he2.X;
        if (!zIsEmpty) {
            int iG = qi1.g(j);
            rt2 rt2Var = this.f;
            if (iG != 0) {
                List list2 = (List) i81.J0(list);
                if (list2.isEmpty()) {
                    return e85Var.c0(0, 0, he2Var, new ah2((byte) 14));
                }
                List list3 = (List) i81.M0(1, list);
                x75 x75Var4 = list3 != null ? (x75) i81.L0(list3) : null;
                List list4 = (List) i81.M0(2, list);
                x75 x75Var5 = list4 != null ? (x75) i81.L0(list4) : null;
                list2.size();
                rt2Var.getClass();
                d84 d84Var = d84.X;
                long jA0 = i52.a0(i52.q(10, i52.p(j, d84Var)));
                if (x75Var4 != null) {
                    if (v62.T(v62.R(x75Var4)) == 0.0f) {
                        v62.R(x75Var4);
                        ud6 ud6VarS2 = x75Var4.S(jA0);
                        ud6VarS2.A0();
                        ud6VarS2.x0();
                        ud6VarS2.A0();
                        ud6VarS2.x0();
                    } else {
                        x75Var4.s0(x75Var4.E(Integer.MAX_VALUE));
                    }
                }
                if (x75Var5 != null) {
                    if (v62.T(v62.R(x75Var5)) == 0.0f) {
                        v62.R(x75Var5);
                        ud6 ud6VarS3 = x75Var5.S(jA0);
                        ud6VarS3.A0();
                        ud6VarS3.x0();
                        ud6VarS3.A0();
                        ud6VarS3.x0();
                    } else {
                        x75Var5.s0(x75Var5.E(Integer.MAX_VALUE));
                    }
                }
                Iterator it = list2.iterator();
                long jP = i52.p(j, d84Var);
                dr5 dr5Var = new dr5(new c85[16]);
                int iH = qi1.h(jP);
                int iJ = qi1.j(jP);
                int iG2 = qi1.g(jP);
                yp5 yp5Var = ls3.a;
                yp5 yp5Var2 = new yp5();
                ArrayList arrayList2 = new ArrayList();
                int iCeil = (int) Math.ceil(e85Var.D0(this.c));
                int iCeil2 = (int) Math.ceil(e85Var.D0(this.e));
                long jA3 = ri1.a(0, iH, 0, iG2);
                long jA02 = i52.a0(i52.q(14, jA3));
                if (it.hasNext()) {
                    try {
                        x75Var = (x75) it.next();
                    } catch (IndexOutOfBoundsException unused) {
                    }
                } else {
                    x75Var = null;
                }
                if (x75Var != null) {
                    if (v62.T(v62.R(x75Var)) == 0.0f) {
                        v62.R(x75Var);
                        ud6VarS = x75Var.S(jA02);
                        jA2 = gs3.a(ud6VarS.A0(), ud6VarS.x0());
                    } else {
                        int iE = x75Var.E(Integer.MAX_VALUE);
                        jA2 = gs3.a(iE, x75Var.s0(iE));
                        ud6VarS = null;
                    }
                    i = iH;
                    gs3Var = new gs3(jA2);
                } else {
                    i = iH;
                    ud6VarS = null;
                    gs3Var = null;
                }
                Integer numValueOf2 = gs3Var != null ? Integer.valueOf((int) (gs3Var.a >> 32)) : null;
                Integer numValueOf3 = gs3Var != null ? Integer.valueOf((int) (gs3Var.a & 4294967295L)) : null;
                int[] iArr = new int[16];
                int[] iArr2 = new int[16];
                ud6 ud6Var3 = ud6VarS;
                zp5 zp5Var = new zp5();
                rt2 rt2Var2 = this.f;
                nt2 nt2Var = new nt2(rt2Var2, jP, iCeil, iCeil2);
                int i4 = i;
                gs3 gs3Var4 = gs3Var;
                mt2 mt2VarF = nt2Var.f(it.hasNext(), 0, gs3.a(i4, iG2), gs3Var4, 0, 0, 0, false, false);
                if (mt2VarF.Y) {
                    mt2Var = mt2VarF;
                    nt2Var.e(mt2Var, gs3Var4 != null, -1, 0, i4, 0);
                } else {
                    mt2Var = mt2VarF;
                }
                x75 x75Var6 = x75Var;
                int iMax = iJ;
                x75 x75Var7 = x75Var6;
                int[] iArrCopyOf = iArr2;
                Integer num2 = numValueOf2;
                int i5 = i4;
                mt2 mt2Var3 = mt2Var;
                ud6 ud6Var4 = ud6Var3;
                int[] iArrCopyOf2 = iArr;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                while (!mt2Var3.Y && x75Var7 != null) {
                    num2.getClass();
                    int iIntValue = num2.intValue();
                    numValueOf3.getClass();
                    int iIntValue2 = numValueOf3.intValue();
                    zp5 zp5Var2 = zp5Var;
                    int i14 = i9 + iIntValue;
                    int iMax2 = Math.max(i6, iIntValue2);
                    int i15 = i5 - iIntValue;
                    int i16 = i7 + 1;
                    rt2Var2.getClass();
                    ArrayList arrayList3 = arrayList2;
                    arrayList3.add(x75Var7);
                    yp5Var2.i(i7, ud6Var4);
                    x75Var7.Z();
                    int i17 = i16 - i10;
                    if (it.hasNext()) {
                        try {
                            x75Var2 = (x75) it.next();
                        } catch (IndexOutOfBoundsException unused2) {
                        }
                    } else {
                        x75Var2 = null;
                    }
                    if (x75Var2 != null) {
                        if (v62.T(v62.R(x75Var2)) == 0.0f) {
                            v62.R(x75Var2);
                            ud6 ud6VarS4 = x75Var2.S(jA02);
                            jA = gs3.a(ud6VarS4.A0(), ud6VarS4.x0());
                            ud6Var2 = ud6VarS4;
                        } else {
                            int iE2 = x75Var2.E(Integer.MAX_VALUE);
                            jA = gs3.a(iE2, x75Var2.s0(iE2));
                            ud6Var2 = null;
                        }
                        x75Var3 = x75Var2;
                        long j2 = jA;
                        arrayList = arrayList3;
                        gs3Var2 = new gs3(j2);
                        ud6Var = ud6Var2;
                    } else {
                        x75Var3 = x75Var2;
                        arrayList = arrayList3;
                        ud6Var = null;
                        gs3Var2 = null;
                    }
                    ud6 ud6Var5 = ud6Var;
                    Integer numValueOf4 = gs3Var2 != null ? Integer.valueOf(((int) (gs3Var2.a >> 32)) + iCeil) : null;
                    Integer numValueOf5 = gs3Var2 != null ? Integer.valueOf((int) (gs3Var2.a & 4294967295L)) : null;
                    boolean zHasNext = it.hasNext();
                    int i18 = i11;
                    long jA4 = gs3.a(i15, iG2);
                    if (gs3Var2 == null) {
                        num = numValueOf5;
                        i3 = i15;
                        gs3Var3 = null;
                    } else {
                        numValueOf4.getClass();
                        int iIntValue3 = numValueOf4.intValue();
                        numValueOf5.getClass();
                        num = numValueOf5;
                        i3 = i15;
                        gs3Var3 = new gs3(gs3.a(iIntValue3, num.intValue()));
                    }
                    mt2 mt2VarF2 = nt2Var.f(zHasNext, i17, jA4, gs3Var3, i18, i12, iMax2, false, false);
                    if (mt2VarF2.X) {
                        int iMin = Math.min(Math.max(iMax, i14), i4);
                        int i19 = i12 + iMax2;
                        mt2Var2 = mt2VarF2;
                        nt2Var.e(mt2Var2, gs3Var2 != null, i18, i19, i3, i17);
                        int i20 = i13 + 1;
                        if (iArrCopyOf.length < i20) {
                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i20, (iArrCopyOf.length * 3) / 2));
                        }
                        iArrCopyOf[i13] = iMax2;
                        i13++;
                        iG2 = (iG2 - i19) - iCeil2;
                        int i21 = i8 + 1;
                        if (iArrCopyOf2.length < i21) {
                            iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, Math.max(i21, (iArrCopyOf2.length * 3) / 2));
                        }
                        iArrCopyOf2[i8] = i16;
                        i8++;
                        numValueOf = numValueOf4 != null ? Integer.valueOf(numValueOf4.intValue() - iCeil) : null;
                        i11 = i18 + 1;
                        i12 = i19 + iCeil2;
                        iMax = iMin;
                        i3 = i4;
                        i10 = i16;
                        i6 = 0;
                        i9 = 0;
                    } else {
                        mt2Var2 = mt2VarF2;
                        numValueOf = numValueOf4;
                        i11 = i18;
                        i6 = iMax2;
                        i9 = i14;
                    }
                    Integer num3 = numValueOf;
                    x75Var7 = x75Var3;
                    arrayList2 = arrayList;
                    num2 = num3;
                    zp5Var = zp5Var2;
                    ud6Var4 = ud6Var5;
                    i7 = i16;
                    mt2Var3 = mt2Var2;
                    numValueOf3 = num;
                    i5 = i3;
                }
                ArrayList arrayList4 = arrayList2;
                zp5 zp5Var3 = zp5Var;
                int size = arrayList4.size();
                ud6[] ud6VarArr2 = new ud6[size];
                for (int i22 = 0; i22 < size; i22++) {
                    ud6VarArr2[i22] = yp5Var2.b(i22);
                }
                int[] iArr3 = new int[i8];
                int[] iArr4 = new int[i8];
                e85 e85Var2 = e85Var;
                pt2 pt2Var = new pt2(e85Var2);
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                ud6[] ud6VarArr3 = ud6VarArr2;
                while (i24 < i8) {
                    int i26 = iArrCopyOf2[i24];
                    if (i24 < 0 || i24 >= i13) {
                        ju1.m("Index must be between 0 and size");
                        return null;
                    }
                    int iG3 = iArrCopyOf[i24];
                    zp5 zp5Var4 = zp5Var3;
                    if (zp5Var4.c(i24)) {
                        ud6VarArr = ud6VarArr3;
                        c = 65535;
                    } else {
                        if (qi1.g(jA3) == Integer.MAX_VALUE) {
                            iG3 = Integer.MAX_VALUE;
                            c = 65535;
                        } else {
                            iG3 = qi1.g(jA3) - i25;
                            c = 65535;
                        }
                        ud6VarArr = ud6VarArr3;
                    }
                    int i27 = i8;
                    e85 e85Var3 = e85Var2;
                    int i28 = iMax;
                    ArrayList arrayList5 = arrayList4;
                    c85 c85VarO = f72.O(this, i28, qi1.i(jA3), qi1.h(jA3), iG3, iCeil, pt2Var, arrayList5, ud6VarArr, i23, i26, iArr3, i24);
                    int iB = c85VarO.b();
                    int iA = c85VarO.a();
                    iArr4[i24] = iA;
                    i25 += iA;
                    iMax = Math.max(i28, iB);
                    dr5Var.b(c85VarO);
                    i24++;
                    ud6VarArr3 = ud6VarArr;
                    i23 = i26;
                    e85Var2 = e85Var3;
                    iArrCopyOf2 = iArrCopyOf2;
                    zp5Var3 = zp5Var4;
                    i13 = i13;
                    iArrCopyOf = iArrCopyOf;
                    i8 = i27;
                    arrayList4 = arrayList5;
                }
                e85 e85Var4 = e85Var2;
                int i29 = iMax;
                if (dr5Var.Z == 0) {
                    i29 = 0;
                    i2 = 0;
                } else {
                    i2 = i25;
                }
                at atVar = this.b;
                int iM0 = ((dr5Var.Z - 1) * e85Var4.M0(atVar.a())) + i2;
                int i30 = qi1.i(jP);
                int iG4 = qi1.g(jP);
                if (iM0 < i30) {
                    iM0 = i30;
                }
                if (iM0 <= iG4) {
                    iG4 = iM0;
                }
                atVar.i(e85Var4, iG4, iArr4, iArr3);
                int iJ2 = qi1.j(jP);
                int iH2 = qi1.h(jP);
                if (i29 < iJ2) {
                    i29 = iJ2;
                }
                if (i29 <= iH2) {
                    iH2 = i29;
                }
                return e85Var4.c0(iH2, iG4, he2Var, new x41(dr5Var, (byte) 17));
            }
            rt2Var.getClass();
        }
        return e85Var.c0(0, 0, he2Var, new ah2((byte) 13));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jo5
    public final int c(kt3 kt3Var, List list, int i) {
        int i2;
        int[] iArr;
        rt2 rt2Var;
        int[] iArr2;
        gs3 gs3Var;
        List list2;
        long jA;
        int i3;
        int i4;
        int i5;
        int i6 = i;
        int i7 = 1;
        List list3 = (List) i81.M0(1, list);
        x75 x75Var = list3 != null ? (x75) i81.L0(list3) : null;
        char c = 2;
        List list4 = (List) i81.M0(2, list);
        this.f.a(x75Var, list4 != null ? (x75) i81.L0(list4) : null, ri1.b(0, 0, 0, i6, 7));
        List list5 = (List) i81.L0(list);
        if (list5 == null) {
            list5 = ge2.X;
        }
        int iM0 = kt3Var.M0(this.c);
        int iM02 = kt3Var.M0(this.e);
        long jA2 = gs3.a(0, 0);
        if (list5.isEmpty()) {
            return 0;
        }
        int size = list5.size();
        int[] iArr3 = new int[size];
        int size2 = list5.size();
        int[] iArr4 = new int[size2];
        int size3 = list5.size();
        int i8 = 0;
        while (i8 < size3) {
            x75 x75Var2 = (x75) list5.get(i8);
            char c2 = c;
            int iE = x75Var2.E(i6);
            iArr3[i8] = iE;
            iArr4[i8] = x75Var2.s0(iE);
            i8++;
            c = c2;
        }
        int size4 = list5.size();
        rt2 rt2Var2 = this.f;
        if (Integer.MAX_VALUE < size4) {
            rt2Var2.getClass();
        }
        if (Integer.MAX_VALUE >= list5.size()) {
            rt2Var2.getClass();
        }
        int iMin = Math.min(Integer.MAX_VALUE, list5.size());
        int size5 = ((list5.size() - 1) * iM0) + rt.b1(iArr3);
        if (size2 == 0) {
            ju1.p();
            return 0;
        }
        int i9 = iArr4[0];
        int i10 = size2 - 1;
        if (1 <= i10) {
            int i11 = 1;
            i2 = 0;
            while (true) {
                int i12 = iArr4[i11];
                if (i9 < i12) {
                    i9 = i12;
                }
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        } else {
            i2 = 0;
        }
        if (size == 0) {
            ju1.p();
            return 0;
        }
        int i13 = iArr3[i2];
        int i14 = size - 1;
        if (1 <= i14) {
            int i15 = 1;
            while (true) {
                int i16 = iArr3[i15];
                if (i13 < i16) {
                    i13 = i16;
                }
                if (i15 == i14) {
                    break;
                }
                i15++;
            }
        }
        int i17 = size5;
        while (i13 <= i17 && i9 != i6) {
            int i18 = (i13 + i17) / 2;
            if (list5.isEmpty()) {
                list2 = list5;
                iArr2 = iArr3;
                jA = jA2;
                iArr = iArr4;
                rt2Var = rt2Var2;
            } else {
                int i19 = i2;
                iArr = iArr4;
                rt2Var = rt2Var2;
                nt2 nt2Var = new nt2(rt2Var, ri1.a(i19, i18, i19, Integer.MAX_VALUE), iM0, iM02);
                x75 x75Var3 = (x75) i81.M0(i19, list5);
                int i20 = x75Var3 != null ? iArr[i19] : i19;
                int i21 = x75Var3 != null ? iArr3[i19] : 0;
                boolean z = list5.size() > i7 ? i7 : 0;
                long jA3 = gs3.a(i18, Integer.MAX_VALUE);
                if (x75Var3 == null) {
                    iArr2 = iArr3;
                    gs3Var = null;
                } else {
                    iArr2 = iArr3;
                    gs3Var = new gs3(gs3.a(i21, i20));
                }
                int i22 = 0;
                if (nt2Var.f(z, 0, jA3, gs3Var, 0, 0, 0, false, false).Y) {
                    rt2Var.getClass();
                    list2 = list5;
                    jA = jA2;
                } else {
                    int size6 = list5.size();
                    int i23 = i18;
                    int i24 = i21;
                    int i25 = 0;
                    int i26 = 0;
                    int i27 = 0;
                    int i28 = 0;
                    int i29 = i20;
                    int i30 = 0;
                    while (true) {
                        if (i28 >= size6) {
                            list2 = list5;
                            break;
                        }
                        int i31 = i23 - i24;
                        int i32 = size6;
                        int i33 = i28 + 1;
                        int iMax = Math.max(i26, i29);
                        x75 x75Var4 = (x75) i81.M0(i33, list5);
                        i29 = x75Var4 != null ? iArr[i33] : 0;
                        if (x75Var4 != null) {
                            i3 = i33;
                            i4 = iArr2[i33] + iM0;
                        } else {
                            i3 = i33;
                            i4 = 0;
                        }
                        list2 = list5;
                        int i34 = i3 - i27;
                        int i35 = i25;
                        mt2 mt2VarF = nt2Var.f(i28 + 2 < list2.size(), i34, gs3.a(i31, Integer.MAX_VALUE), x75Var4 == null ? null : new gs3(gs3.a(i4, i29)), i35, i22, iMax, false, false);
                        if (mt2VarF.X) {
                            int i36 = iMax + iM02 + i22;
                            nt2Var.e(mt2VarF, x75Var4 != null, i35, i36, i31, i34);
                            int i37 = i4 - iM0;
                            i25 = i35 + 1;
                            if (mt2VarF.Y) {
                                i22 = i36;
                                i30 = i3;
                                break;
                            }
                            i24 = i37;
                            i23 = i18;
                            i22 = i36;
                            i5 = i3;
                            i26 = 0;
                        } else {
                            i24 = i4;
                            i23 = i31;
                            i25 = i35;
                            i26 = iMax;
                            i5 = i27;
                        }
                        i27 = i5;
                        size6 = i32;
                        i28 = i3;
                        i30 = i28;
                        list5 = list2;
                    }
                    jA = gs3.a(i22 - iM02, i30);
                }
            }
            i9 = (int) (jA >> 32);
            int i38 = (int) (jA & 4294967295L);
            i6 = i;
            if (i9 > i6 || i38 < iMin) {
                i13 = i18 + 1;
                if (i13 > i17) {
                    return i13;
                }
            } else {
                if (i9 >= i6) {
                    return i18;
                }
                i17 = i18 - 1;
            }
            size5 = i18;
            iArr3 = iArr2;
            rt2Var2 = rt2Var;
            iArr4 = iArr;
            list5 = list2;
            i7 = 1;
            i2 = 0;
        }
        return size5;
    }

    @Override // defpackage.jo5
    public final int d(kt3 kt3Var, List list, int i) {
        List list2 = (List) i81.M0(1, list);
        x75 x75Var = list2 != null ? (x75) i81.L0(list2) : null;
        List list3 = (List) i81.M0(2, list);
        x75 x75Var2 = list3 != null ? (x75) i81.L0(list3) : null;
        long jB = ri1.b(0, i, 0, 0, 13);
        rt2 rt2Var = this.f;
        rt2Var.a(x75Var, x75Var2, jB);
        List list4 = (List) i81.L0(list);
        if (list4 == null) {
            list4 = ge2.X;
        }
        return k(list4, i, kt3Var.M0(this.c), kt3Var.M0(this.e), rt2Var);
    }

    @Override // defpackage.jo5
    public final int e(kt3 kt3Var, List list, int i) {
        List list2 = (List) i81.M0(1, list);
        x75 x75Var = list2 != null ? (x75) i81.L0(list2) : null;
        List list3 = (List) i81.M0(2, list);
        x75 x75Var2 = list3 != null ? (x75) i81.L0(list3) : null;
        long jB = ri1.b(0, i, 0, 0, 13);
        rt2 rt2Var = this.f;
        rt2Var.a(x75Var, x75Var2, jB);
        List list4 = (List) i81.L0(list);
        if (list4 == null) {
            list4 = ge2.X;
        }
        return k(list4, i, kt3Var.M0(this.c), kt3Var.M0(this.e), rt2Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tt2)) {
            return false;
        }
        tt2 tt2Var = (tt2) obj;
        return this.a.equals(tt2Var.a) && this.b.equals(tt2Var.b) && d72.b(this.c, tt2Var.c) && this.d.equals(tt2Var.d) && d72.b(this.e, tt2Var.e) && tt3.o0(this.f, tt2Var.f);
    }

    @Override // defpackage.zk7
    public final void f(int i, int[] iArr, int[] iArr2, e85 e85Var) {
        this.a.d(e85Var, i, iArr, e85Var.getLayoutDirection(), iArr2);
    }

    @Override // defpackage.zk7
    public final long g(int i, int i2, int i3, boolean z) {
        el7 el7Var = cl7.a;
        return !z ? ri1.a(i, i2, 0, i3) : s55.z(i, i2, 0, i3);
    }

    @Override // defpackage.zk7
    public final c85 h(final ud6[] ud6VarArr, e85 e85Var, final int[] iArr, int i, final int i2, final int[] iArr2, final int i3, final int i4, final int i5) {
        final y64 y64Var = y64.X;
        return e85Var.c0(i, i2, he2.X, new h13() { // from class: st2
            @Override // defpackage.h13
            public final Object b(Object obj) {
                eh9 eh9Var;
                td6 td6Var = (td6) obj;
                int[] iArr3 = iArr2;
                int i6 = iArr3 != null ? iArr3[i3] : 0;
                int i7 = i4;
                for (int i8 = i7; i8 < i5; i8++) {
                    ud6 ud6Var = ud6VarArr[i8];
                    ud6Var.getClass();
                    Object objZ = ud6Var.Z();
                    al7 al7Var = objZ instanceof al7 ? (al7) objZ : null;
                    if (al7Var == null || (eh9Var = al7Var.c) == null) {
                        eh9Var = this.d;
                    }
                    td6Var.x(ud6Var, iArr[i8 - i7], eh9Var.O(i2, ud6Var.x0(), y64Var) + i6, 0.0f);
                }
                return dj9.a;
            }
        });
    }

    public final int hashCode() {
        return this.f.hashCode() + fo0.d(Integer.MAX_VALUE, fo0.d(Integer.MAX_VALUE, yf9.b(this.e, (this.d.hashCode() + yf9.b(this.c, (this.b.hashCode() + ((this.a.hashCode() + (Boolean.hashCode(true) * 31)) * 31)) * 31, 31)) * 31, 31), 31), 31);
    }

    @Override // defpackage.zk7
    public final int i(ud6 ud6Var) {
        return ud6Var.x0();
    }

    @Override // defpackage.zk7
    public final int j(ud6 ud6Var) {
        return ud6Var.A0();
    }

    public final String toString() {
        return "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=" + this.a + ", verticalArrangement=" + this.b + ", mainAxisSpacing=" + d72.c(this.c) + ", crossAxisAlignment=" + this.d + ", crossAxisArrangementSpacing=" + d72.c(this.e) + ", maxItemsInMainAxis=2147483647, maxLines=2147483647, overflow=" + this.f + ")";
    }
}

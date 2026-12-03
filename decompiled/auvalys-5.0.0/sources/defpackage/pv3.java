package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pv3 implements b85 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ pv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.b85
    public final c85 b(e85 e85Var, List list, long j) {
        int i;
        Integer num;
        int iIntValue;
        int i2;
        List list2 = list;
        byte b = this.a;
        Object obj = this.b;
        he2 he2Var = he2.X;
        byte b2 = 1;
        switch (b) {
            case 0:
                ri8 ri8Var = (ri8) obj;
                list2.getClass();
                Integer numValueOf = Integer.valueOf(qi1.h(j));
                if (!qi1.d(j)) {
                    numValueOf = null;
                }
                long jA = qi1.a(numValueOf != null ? numValueOf.intValue() : 0, 0, 0, 0, 10, j);
                int iM0 = e85Var.M0(8.0f);
                int size = list2.size();
                int[] iArr = new int[size];
                ud6[] ud6VarArr = new ud6[size];
                int[] iArr2 = new int[size];
                int[] iArr3 = new int[size];
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                boolean z = false;
                int i6 = 0;
                boolean z2 = false;
                while (i5 < size) {
                    x75 x75Var = (x75) list2.get(i5);
                    int i7 = iM0;
                    if (tt3.o0(rr5.P(x75Var), t.E0)) {
                        if (z) {
                            z2 = true;
                        }
                        ud6VarArr[i5] = x75Var.S(ri1.h(0, 0, 0, 0));
                        iArr[i5] = i6;
                    } else {
                        int i8 = i6;
                        ud6 ud6VarS = x75Var.S(jA);
                        ud6VarArr[i5] = ud6VarS;
                        int i9 = ud6VarS.Y;
                        if (i9 > 0) {
                            if (!z) {
                                i2 = i8;
                            } else if (z2) {
                                iArr3[i3] = i8;
                                i2 = i8 + i7;
                                i3++;
                            } else {
                                iArr2[i4] = i8;
                                i2 = i8;
                                i4++;
                            }
                            z = true;
                            z2 = false;
                        } else {
                            i2 = i8;
                        }
                        iArr[i5] = i2;
                        i6 = i2 + i9;
                    }
                    i5++;
                    list2 = list;
                    iM0 = i7;
                }
                int i10 = i6;
                int[] iArrCopyOf = Arrays.copyOf(iArr2, i4);
                ri8Var.getClass();
                ri8Var.a = iArrCopyOf;
                ri8Var.b = Arrays.copyOf(iArr3, i3);
                if (qi1.d(j)) {
                    iIntValue = qi1.h(j);
                } else {
                    if (size == 0) {
                        num = null;
                        i = 0;
                    } else {
                        i = 0;
                        ud6 ud6Var = ud6VarArr[0];
                        Integer numValueOf2 = Integer.valueOf(ud6Var != null ? ud6Var.X : 0);
                        int i11 = size - 1;
                        if (1 <= i11) {
                            int i12 = 1;
                            while (true) {
                                ud6 ud6Var2 = ud6VarArr[i12];
                                Integer numValueOf3 = Integer.valueOf(ud6Var2 != null ? ud6Var2.X : 0);
                                if (numValueOf2.compareTo(numValueOf3) < 0) {
                                    numValueOf2 = numValueOf3;
                                }
                                if (i12 != i11) {
                                    i12++;
                                }
                            }
                        }
                        num = numValueOf2;
                    }
                    iIntValue = num != null ? num.intValue() : i;
                }
                return e85Var.c0(iIntValue, v62.B(i10, qi1.i(j), qi1.g(j)), he2Var, new yl2(size, (Object) ud6VarArr, (Object) iArr, (byte) 2));
            case 1:
                return e85Var.c0(qi1.h(j), qi1.g(j), he2Var, new ac4(list2, this, (byte) 3));
            default:
                v05 v05Var = (v05) obj;
                list2.getClass();
                int iH = qi1.h(j);
                int iG = qi1.c(j) ? qi1.g(j) : 2000;
                ArrayList arrayList = new ArrayList(j81.r0(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((x75) it.next()).S(ri1.b(iH, iH, 0, 0, 12)));
                }
                int[] iArr4 = new int[arrayList.size()];
                int[] iArr5 = new int[arrayList.size()];
                int size2 = arrayList.size();
                int i13 = 0;
                int i14 = 0;
                while (i13 < size2) {
                    int i15 = i13 + 1;
                    wk7 wk7Var = (wk7) i81.M0(i15, v05Var.j);
                    iArr4[i13] = i14;
                    iArr5[i13] = ((ud6) arrayList.get(i13)).Y;
                    i14 += ((ud6) arrayList.get(i13)).Y + ((wk7Var == null || wk7Var.b || wk7Var.h) ? 0 : v05Var.s);
                    i13 = i15;
                }
                b86 b86Var = v05Var.R;
                boolean z3 = (iG == v05Var.Q && Arrays.equals(iArr4, v05Var.O) && Arrays.equals(iArr5, v05Var.P)) ? false : true;
                v05Var.O = iArr4;
                v05Var.P = iArr5;
                v05Var.Q = iG;
                if (z3) {
                    b86Var.i(b86Var.h() + 1);
                }
                return e85Var.c0(iH, iG, he2Var, new v73(arrayList, iArr4, b2));
        }
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t47 implements w38 {
    public final int[] a;
    public final y57 b;
    public final int[] c;

    public t47(int[] iArr, y57 y57Var) {
        this.a = iArr;
        this.b = y57Var;
        int[] iArr2 = new int[iArr.length];
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            iArr2[this.a[i]] = i;
        }
        this.c = iArr2;
    }

    @Override // defpackage.w38
    public final w38 a(int i, int i2) {
        int i3 = i2 - i;
        if (i3 <= 0) {
            return this;
        }
        int[] iArr = this.a;
        int[] iArr2 = new int[iArr.length - i3];
        int i4 = 0;
        for (int i5 : iArr) {
            if (i > i5 || i5 >= i2) {
                int i6 = i4 + 1;
                if (i5 >= i2) {
                    i5 -= i3;
                }
                iArr2[i4] = i5;
                i4 = i6;
            }
        }
        return new t47(iArr2, this.b);
    }

    @Override // defpackage.w38
    public final w38 b(int i, int i2) {
        return o42.O(i, i2, this.b);
    }

    @Override // defpackage.w38
    public final int c() {
        int[] iArr = this.a;
        if (iArr.length == 0) {
            return -1;
        }
        return iArr[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    @Override // defpackage.w38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        Integer numValueOf;
        int iIntValue;
        if (i >= 0) {
            int[] iArr = this.c;
            numValueOf = i < iArr.length ? Integer.valueOf(iArr[i]) : null;
        }
        if (numValueOf == null || numValueOf.intValue() - 1 < 0) {
            return -1;
        }
        return this.a[iIntValue];
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    @Override // defpackage.w38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(int i) {
        Integer numValueOf;
        if (i >= 0) {
            int[] iArr = this.c;
            numValueOf = i < iArr.length ? Integer.valueOf(iArr[i]) : null;
        }
        if (numValueOf == null) {
            return -1;
        }
        int iIntValue = numValueOf.intValue() + 1;
        int[] iArr2 = this.a;
        if (iIntValue < iArr2.length) {
            return iArr2[iIntValue];
        }
        return -1;
    }

    @Override // defpackage.w38
    public final int f() {
        return this.a.length;
    }

    @Override // defpackage.w38
    public final w38 g(int i, int i2) {
        jr3 jr3Var = jr3.a;
        if (i2 == 0) {
            return this;
        }
        kr3 kr3Var = u02.s0;
        if (kr3Var == null) {
            kr3Var = jr3Var;
        }
        ArrayList arrayList = new ArrayList(this.a.length + i2);
        for (int i3 : this.a) {
            if (i3 >= i) {
                i3 += i2;
            }
            arrayList.add(Integer.valueOf(i3));
        }
        List listS1 = i81.s1(v62.n0(i, i + i2));
        if (kr3Var instanceof gr3) {
            int i4 = ((gr3) kr3Var).a;
            if (i4 >= i) {
                i4 += i2;
            }
            int iIndexOf = arrayList.indexOf(Integer.valueOf(i4));
            if (iIndexOf < 0) {
                arrayList.addAll(listS1);
            } else {
                arrayList.addAll(iIndexOf + 1, listS1);
            }
        } else if (kr3Var instanceof hr3) {
            int i5 = ((hr3) kr3Var).a;
            if (i5 >= i) {
                i5 += i2;
            }
            int iIndexOf2 = arrayList.indexOf(Integer.valueOf(i5));
            int iMin = iIndexOf2 >= 0 ? Math.min(arrayList.size(), iIndexOf2 + 2) : 0;
            Iterator it = listS1.iterator();
            while (it.hasNext()) {
                arrayList.add(this.b.e((arrayList.size() - iMin) + 1) + iMin, Integer.valueOf(((Number) it.next()).intValue()));
            }
        } else if (kr3Var instanceof ir3) {
            arrayList.addAll(v62.B(((ir3) kr3Var).a, 0, arrayList.size()), listS1);
        } else {
            if (!kr3Var.equals(jr3Var)) {
                k91.d();
                return null;
            }
            arrayList.addAll(listS1);
        }
        return new t47(i81.r1(arrayList), this.b);
    }

    @Override // defpackage.w38
    public final w38 h(int i, int i2, int i3) {
        int i4 = i2 - i;
        if (i4 <= 0 || i == i3) {
            return this;
        }
        int[] iArr = this.a;
        int length = iArr.length;
        ArrayList arrayList = new ArrayList(length);
        for (int i5 = 0; i5 < length; i5++) {
            arrayList.add(Integer.valueOf(i5));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.subList(i, i2));
        for (int i6 = 0; i6 < i4; i6++) {
            arrayList.remove(i);
        }
        arrayList.addAll(i3, arrayList2);
        int[] iArr2 = new int[iArr.length];
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            iArr2[((Number) arrayList.get(i7)).intValue()] = i7;
        }
        int length2 = iArr.length;
        int[] iArr3 = new int[length2];
        for (int i8 = 0; i8 < length2; i8++) {
            iArr3[i8] = iArr2[iArr[i8]];
        }
        return new t47(iArr3, this.b);
    }

    @Override // defpackage.w38
    public final int i() {
        int[] iArr = this.a;
        if (iArr.length == 0) {
            return -1;
        }
        return iArr[iArr.length - 1];
    }

    @Override // defpackage.w38
    public final w38 j() {
        return new t47(new int[0], this.b);
    }
}

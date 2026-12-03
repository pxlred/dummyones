package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ns8 {
    public final ArrayList a = new ArrayList();

    public static void b(ArrayList arrayList, int i, int[] iArr, int i2) {
        if (i2 >= iArr.length) {
            arrayList.add((int[]) iArr.clone());
            return;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= i2) {
                    iArr[i2] = i3;
                    b(arrayList, i, iArr, i2 + 1);
                    break;
                } else if (i3 == iArr[i4]) {
                    break;
                } else {
                    i4++;
                }
            }
        }
    }

    public final void a(rs8 rs8Var) {
        this.a.add(rs8Var);
    }

    public final List c(ArrayList arrayList) {
        bp8 bp8Var;
        bp8 bp8Var2;
        bp8 bp8Var3;
        if (arrayList.isEmpty()) {
            return new ArrayList();
        }
        int size = arrayList.size();
        ArrayList arrayList2 = this.a;
        if (size != arrayList2.size()) {
            return null;
        }
        int size2 = arrayList2.size();
        ArrayList arrayList3 = new ArrayList();
        b(arrayList3, size2, new int[size2], 0);
        rs8[] rs8VarArr = new rs8[arrayList.size()];
        int size3 = arrayList3.size();
        int i = 0;
        while (i < size3) {
            Object obj = arrayList3.get(i);
            i++;
            int[] iArr = (int[]) obj;
            boolean z = true;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                if (iArr[i2] < arrayList.size()) {
                    rs8 rs8Var = (rs8) arrayList2.get(i2);
                    rs8 rs8Var2 = (rs8) arrayList.get(iArr[i2]);
                    rs8Var.getClass();
                    rs8Var2.getClass();
                    z &= rs8Var2.b.X <= rs8Var.b.X && rs8Var2.a == rs8Var.a && ((bp8Var = rs8Var.c) == (bp8Var2 = bp8.DEFAULT) || (bp8Var3 = rs8Var2.c) == bp8Var2 || bp8Var3 == bp8Var);
                    if (!z) {
                        break;
                    }
                    rs8VarArr[iArr[i2]] = (rs8) arrayList2.get(i2);
                }
            }
            if (z) {
                return Arrays.asList(rs8VarArr);
            }
        }
        return null;
    }
}

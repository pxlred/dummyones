package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w73 implements b85 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ w42 c;

    public w73(boolean z, float f, w42 w42Var) {
        this.a = z;
        this.b = f;
        this.c = w42Var;
    }

    @Override // defpackage.b85
    public final c85 b(e85 e85Var, List list, long j) {
        int iM0;
        Integer num;
        int iIntValue;
        list.getClass();
        long jA = qi1.a(0, 0, 0, 0, 11, j);
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((x75) it.next()).S(jA));
        }
        byte b = 0;
        if (this.a) {
            iM0 = e85Var.M0(this.b);
            if (iM0 < 1) {
                iM0 = 1;
            }
        } else {
            iM0 = 0;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int[] iArr = new int[arrayList.size()];
        Iterator it2 = arrayList.iterator();
        int i = 0;
        boolean z = false;
        int i2 = 0;
        while (it2.hasNext()) {
            int i3 = i + 1;
            ud6 ud6Var = (ud6) it2.next();
            if (ud6Var.Y > 0) {
                if (z) {
                    arrayList2.add(Integer.valueOf((iM0 / 2) + i2));
                    i2 += iM0;
                }
                z = true;
            }
            iArr[i] = i2;
            i2 += ud6Var.Y;
            i = i3;
        }
        int[] iArrR1 = i81.r1(arrayList2);
        w42 w42Var = this.c;
        w42Var.getClass();
        w42Var.a = iArrR1;
        if (qi1.d(j)) {
            iIntValue = qi1.h(j);
        } else {
            Iterator it3 = arrayList.iterator();
            if (it3.hasNext()) {
                Integer numValueOf = Integer.valueOf(((ud6) it3.next()).X);
                while (it3.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((ud6) it3.next()).X);
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
                num = numValueOf;
            } else {
                num = null;
            }
            iIntValue = num != null ? num.intValue() : 0;
        }
        return e85Var.c0(iIntValue, v62.B(i2, qi1.i(j), qi1.g(j)), he2.X, new v73(arrayList, iArr, b));
    }
}

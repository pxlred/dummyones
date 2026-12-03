package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class s06 implements z13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ wp7 Y;
    public final /* synthetic */ Map Z;

    public /* synthetic */ s06(wp7 wp7Var, Map map, byte b) {
        this.X = b;
        this.Y = wp7Var;
        this.Z = map;
    }

    @Override // defpackage.z13
    public final Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i;
        int i2;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Map map = this.Z;
        switch (b) {
            case 0:
                List list = (List) obj;
                f13 f13Var = (f13) obj2;
                f13 f13Var2 = (f13) obj3;
                lf1 lf1Var = (lf1) obj4;
                int iIntValue = ((Integer) obj5).intValue();
                list.getClass();
                f13Var.getClass();
                f13Var2.getClass();
                if ((iIntValue & 6) == 0) {
                    b33 b33Var = (b33) lf1Var;
                    i = iIntValue | ((iIntValue & 8) == 0 ? b33Var.g(list) : b33Var.i(list) ? 4 : 2);
                } else {
                    i = iIntValue;
                }
                if ((iIntValue & 48) == 0) {
                    i |= ((b33) lf1Var).i(f13Var) ? 32 : 16;
                }
                if ((iIntValue & 384) == 0) {
                    i |= ((b33) lf1Var).i(f13Var2) ? 256 : 128;
                }
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(i & 1, (i & 1171) != 1170)) {
                    b33Var2.V();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        oc9 oc9Var = (oc9) map.get(((rk4) it.next()).b.a);
                        if (oc9Var != null) {
                            arrayList.add(oc9Var);
                        }
                    }
                    int i3 = i << 3;
                    t32.c(this.Y, arrayList, f13Var, f13Var2, b33Var2, (i3 & 7168) | (i3 & 896) | 8);
                    break;
                }
            default:
                List list2 = (List) obj;
                f13 f13Var3 = (f13) obj2;
                f13 f13Var4 = (f13) obj3;
                lf1 lf1Var2 = (lf1) obj4;
                int iIntValue2 = ((Integer) obj5).intValue();
                list2.getClass();
                f13Var3.getClass();
                f13Var4.getClass();
                if ((iIntValue2 & 6) == 0) {
                    b33 b33Var3 = (b33) lf1Var2;
                    i2 = iIntValue2 | ((iIntValue2 & 8) == 0 ? b33Var3.g(list2) : b33Var3.i(list2) ? 4 : 2);
                } else {
                    i2 = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i2 |= ((b33) lf1Var2).i(f13Var3) ? 32 : 16;
                }
                if ((iIntValue2 & 384) == 0) {
                    i2 |= ((b33) lf1Var2).i(f13Var4) ? 256 : 128;
                }
                b33 b33Var4 = (b33) lf1Var2;
                if (!b33Var4.S(i2 & 1, (i2 & 1171) != 1170)) {
                    b33Var4.V();
                    break;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        oc9 oc9Var2 = (oc9) map.get(((rk4) it2.next()).b.a);
                        if (oc9Var2 != null) {
                            arrayList2.add(oc9Var2);
                        }
                    }
                    int i4 = i2 << 3;
                    t32.c(this.Y, arrayList2, f13Var3, f13Var4, b33Var4, (i4 & 7168) | (i4 & 896) | 8);
                    break;
                }
        }
        return dj9Var;
    }
}

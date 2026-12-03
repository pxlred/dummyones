package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface jo5 {
    default int a(kt3 kt3Var, List list, int i) {
        ArrayList arrayList = (ArrayList) list;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list2 = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new lw1((x75) list2.get(i3), lt3.Y, pt3.X, (byte) 0));
            }
            arrayList2.add(arrayList3);
        }
        return b(new zt3(kt3Var, kt3Var.getLayoutDirection()), arrayList2, ri1.b(0, 0, 0, i, 7)).b();
    }

    c85 b(e85 e85Var, List list, long j);

    default int c(kt3 kt3Var, List list, int i) {
        ArrayList arrayList = (ArrayList) list;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list2 = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new lw1((x75) list2.get(i3), lt3.X, pt3.X, (byte) 0));
            }
            arrayList2.add(arrayList3);
        }
        return b(new zt3(kt3Var, kt3Var.getLayoutDirection()), arrayList2, ri1.b(0, 0, 0, i, 7)).b();
    }

    default int d(kt3 kt3Var, List list, int i) {
        ArrayList arrayList = (ArrayList) list;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list2 = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new lw1((x75) list2.get(i3), lt3.Y, pt3.Y, (byte) 0));
            }
            arrayList2.add(arrayList3);
        }
        return b(new zt3(kt3Var, kt3Var.getLayoutDirection()), arrayList2, ri1.b(0, i, 0, 0, 13)).a();
    }

    default int e(kt3 kt3Var, List list, int i) {
        ArrayList arrayList = (ArrayList) list;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list2 = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new lw1((x75) list2.get(i3), lt3.X, pt3.Y, (byte) 0));
            }
            arrayList2.add(arrayList3);
        }
        return b(new zt3(kt3Var, kt3Var.getLayoutDirection()), arrayList2, ri1.b(0, i, 0, 0, 13)).a();
    }
}

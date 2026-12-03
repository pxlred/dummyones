package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface b85 {
    default int a(kt3 kt3Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new lw1((x75) list.get(i2), lt3.Y, pt3.X, b));
        }
        return b(new zt3(kt3Var, kt3Var.getLayoutDirection()), arrayList, ri1.b(0, 0, 0, i, 7)).b();
    }

    c85 b(e85 e85Var, List list, long j);

    default int c(kt3 kt3Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new lw1((x75) list.get(i2), lt3.X, pt3.X, b));
        }
        return b(new zt3(kt3Var, kt3Var.getLayoutDirection()), arrayList, ri1.b(0, 0, 0, i, 7)).b();
    }

    default int d(kt3 kt3Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new lw1((x75) list.get(i2), lt3.Y, pt3.Y, b));
        }
        return b(new zt3(kt3Var, kt3Var.getLayoutDirection()), arrayList, ri1.b(0, i, 0, 0, 13)).a();
    }

    default int e(kt3 kt3Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new lw1((x75) list.get(i2), lt3.X, pt3.Y, b));
        }
        return b(new zt3(kt3Var, kt3Var.getLayoutDirection()), arrayList, ri1.b(0, i, 0, 0, 13)).a();
    }
}

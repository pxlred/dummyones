package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class dp {
    public static final cp a = new cp("");

    public static final List a(cp cpVar, int i, int i2, gk gkVar) {
        List list;
        if (i == i2 || (list = cpVar.X) == null) {
            return null;
        }
        int i3 = 0;
        if (i == 0 && i2 >= cpVar.Y.length()) {
            if (gkVar == null) {
                return list;
            }
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            while (i3 < size) {
                Object obj = list.get(i3);
                if (((Boolean) gkVar.b(((bp) obj).a)).booleanValue()) {
                    arrayList.add(obj);
                }
                i3++;
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list.size();
        while (i3 < size2) {
            bp bpVar = (bp) list.get(i3);
            if (gkVar != null ? ((Boolean) gkVar.b(bpVar.a)).booleanValue() : true) {
                int i4 = bpVar.b;
                int i5 = bpVar.c;
                if (b(i, i2, i4, i5)) {
                    arrayList2.add(new bp((yo) bpVar.a, v62.B(bpVar.b, i, i2) - i, v62.B(i5, i, i2) - i, bpVar.d));
                }
            }
            i3++;
        }
        return arrayList2;
    }

    public static final boolean b(int i, int i2, int i3, int i4) {
        return ((i < i4) & (i3 < i2)) | (((i == i2) | (i3 == i4)) & (i == i3));
    }
}

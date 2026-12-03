package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p09 {
    public final s09 a;
    public final LinkedHashMap b;

    public p09(s09 s09Var, LinkedHashMap linkedHashMap) {
        this.a = s09Var;
        this.b = linkedHashMap;
    }

    public final ArrayList a() {
        List<h19> listA = this.a.a();
        ArrayList arrayList = new ArrayList(j81.r0(listA, 10));
        for (h19 h19Var : listA) {
            String str = h19Var.a;
            arrayList.add(new e19(str, h19Var.b, (nz8) this.b.get(str)));
        }
        return arrayList;
    }
}

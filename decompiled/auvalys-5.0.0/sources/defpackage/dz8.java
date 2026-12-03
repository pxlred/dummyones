package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dz8 {
    public final String a;
    public final iz8 b;
    public final double c;
    public final List d;

    public dz8(String str, iz8 iz8Var, double d) {
        this.a = str;
        this.b = iz8Var;
        this.c = d;
        List list = iz8Var.c;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ez8.a(100, (String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            gd7 gd7Var = ku.d;
            if (y06.W((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        gd7 gd7Var2 = ku.d;
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            if (hashSet.add(y06.W((String) obj2))) {
                arrayList3.add(obj2);
            }
        }
        this.d = i81.m1(arrayList3, 3);
    }
}

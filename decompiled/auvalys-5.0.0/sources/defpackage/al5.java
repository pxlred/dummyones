package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class al5 {
    public final d64 a;
    public final float b;
    public final bm5 c;
    public final boolean d;
    public final float[] e;
    public final List f;

    public al5(List list, d64 d64Var, float f, bm5 bm5Var, boolean z, float[] fArr) {
        list.getClass();
        this.a = d64Var;
        this.b = f;
        this.c = bm5Var;
        this.d = z;
        this.e = fArr;
        gd7 gd7Var = ku.d;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(y06.W((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        this.f = i81.m1(arrayList2, 3);
    }
}

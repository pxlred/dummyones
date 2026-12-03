package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uy2 {
    public static final oy k = rw.v();
    public final long a;
    public final long b;
    public final long c;
    public final ry2 d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final py h;
    public final my i;
    public final CopyOnWriteArrayList j;

    public uy2(km0 km0Var, long j, long j2, LinkedHashSet linkedHashSet) {
        int i;
        Object next;
        km0Var.getClass();
        this.a = j;
        this.b = j2;
        oy oyVar = k;
        oyVar.getClass();
        this.c = oy.b.incrementAndGet(oyVar);
        this.d = new ry2(this);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = km0Var.i().keySet().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            int i2 = ((tn8) it.next()).a;
            Iterator it2 = linkedHashSet.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it2.next();
                    if (((ir0) next).a == i2) {
                        break;
                    }
                }
            }
            ir0 ir0Var = (ir0) next;
            if (ir0Var != null) {
                ArrayList arrayList4 = ir0Var.b;
                my myVarU = rw.u(arrayList4.size());
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    obj.getClass();
                    sy2 sy2Var = new sy2(this, i2, ((rn8) arrayList4.get(i)).a, myVarU);
                    arrayList.add(sy2Var);
                    arrayList3.add(sy2Var);
                    i++;
                }
            }
        }
        this.e = arrayList;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = rw.w(arrayList3.isEmpty() ? ty2.Z : ty2.X);
        ArrayList arrayList5 = new ArrayList(j81.r0(arrayList3, 10));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            arrayList5.add(new tn8(((sy2) obj2).c));
        }
        this.i = rw.u(i81.s1(i81.w1(arrayList5)).size());
        this.j = new CopyOnWriteArrayList();
    }

    public final String toString() {
        return u06.r(wl1.q("Frame-", fo0.p(this.c, "FrameId(value=", ")"), "(", this.a), "@", this.b, ")");
    }
}

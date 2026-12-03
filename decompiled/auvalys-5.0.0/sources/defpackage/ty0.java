package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ty0 {
    public static final p34 h = o32.e(new qg0(23));
    public final int a;
    public final long b;
    public final y44 c;
    public final List d;
    public final int e;
    public final double f;
    public final List g;

    public ty0(int i, long j, y44 y44Var, List list, int i2, double d, List list2) {
        this.a = i;
        this.b = j;
        this.c = y44Var;
        this.d = list;
        this.e = i2;
        this.f = d;
        this.g = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.List] */
    public static ty0 a(ty0 ty0Var, int i, long j, ArrayList arrayList, ArrayList arrayList2, int i2) {
        if ((i2 & 1) != 0) {
            i = ty0Var.a;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            j = ty0Var.b;
        }
        long j2 = j;
        y44 y44Var = ty0Var.c;
        ArrayList arrayList3 = arrayList;
        if ((i2 & 8) != 0) {
            arrayList3 = ty0Var.d;
        }
        return new ty0(i3, j2, y44Var, arrayList3, ty0Var.e, ty0Var.f, arrayList2);
    }

    public final y44 b(long j) {
        y44 y44Var = this.c;
        for (g76 g76Var : this.d) {
            long jLongValue = ((Number) g76Var.X).longValue();
            y44 y44Var2 = (y44) g76Var.Y;
            if (jLongValue > j) {
                break;
            }
            y44Var = y44Var2;
        }
        return y44Var;
    }

    public final String c() {
        int i;
        w44 w44VarSerializer = sy0.Companion.serializer();
        y44 y44Var = this.c;
        if (y44Var != null) {
            i = y44Var.a + (y44Var.b ? 12 : 0);
        } else {
            i = -1;
        }
        int i2 = i;
        List list = this.d;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((Number) ((g76) it.next()).X).longValue()));
        }
        ArrayList arrayList2 = new ArrayList(j81.r0(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            y44 y44Var2 = (y44) ((g76) it2.next()).Y;
            arrayList2.add(Integer.valueOf(y44Var2.a + (y44Var2.b ? 12 : 0)));
        }
        List list2 = this.g;
        ArrayList arrayList3 = new ArrayList(j81.r0(list2, 10));
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Long.valueOf(((z01) it3.next()).a));
        }
        ArrayList arrayList4 = new ArrayList(j81.r0(list2, 10));
        Iterator it4 = list2.iterator();
        while (it4.hasNext()) {
            arrayList4.add(Long.valueOf(((z01) it4.next()).b));
        }
        ArrayList arrayList5 = new ArrayList(j81.r0(list2, 10));
        Iterator it5 = list2.iterator();
        while (it5.hasNext()) {
            py0 py0Var = ((z01) it5.next()).c;
            arrayList5.add(py0Var != null ? py0Var.b() : "");
        }
        return h.c(w44VarSerializer, new sy0(this.a, this.b, i2, arrayList, arrayList2, this.e, this.f, arrayList3, arrayList4, arrayList5));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ty0)) {
            return false;
        }
        ty0 ty0Var = (ty0) obj;
        return this.a == ty0Var.a && this.b == ty0Var.b && tt3.o0(this.c, ty0Var.c) && this.d.equals(ty0Var.d) && this.e == ty0Var.e && Double.compare(this.f, ty0Var.f) == 0 && this.g.equals(ty0Var.g);
    }

    public final int hashCode() {
        int iC = wl1.c(this.b, Integer.hashCode(this.a) * 31, 31);
        y44 y44Var = this.c;
        return this.g.hashCode() + u06.a(this.f, fo0.d(this.e, fo0.f((iC + (y44Var == null ? 0 : y44Var.hashCode())) * 31, 31, this.d), 31), 31);
    }

    public final String toString() {
        return "ChordAnalysis(version=" + this.a + ", durationMs=" + this.b + ", key=" + this.c + ", keySpans=" + this.d + ", tuningCents=" + this.e + ", bpm=" + this.f + ", segments=" + this.g + ")";
    }
}

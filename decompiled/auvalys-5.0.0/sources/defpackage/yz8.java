package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yz8 {
    public static final xz8 f = new xz8();
    public final g93 a;
    public g93 b;
    public ArrayList c;
    public ArrayList d;
    public HashMap e;

    public yz8(g93 g93Var) {
        g93Var.getClass();
        this.a = g93Var;
    }

    public final g93 a() {
        return (g93) c().get(0);
    }

    public final List b() {
        ArrayList arrayList = this.d;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (double d = 0.0d; d <= 360.0d; d += 1.0d) {
            g93 g93Var = this.a;
            arrayList2.add(new g93(rr5.o0(d, g93Var.c, g93Var.d)));
        }
        ArrayList arrayListS0 = j81.s0(r55.Y(arrayList2));
        this.d = arrayListS0;
        return arrayListS0;
    }

    public final List c() {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(b());
        arrayList2.add(this.a);
        m81.u0(arrayList2, new iu(this, (byte) 25));
        this.c = arrayList2;
        return arrayList2;
    }

    public final double d(g93 g93Var) {
        g93Var.getClass();
        Object obj = ((HashMap) e()).get(f());
        obj.getClass();
        double dDoubleValue = ((Number) obj).doubleValue();
        Object obj2 = ((HashMap) e()).get(a());
        obj2.getClass();
        double dDoubleValue2 = dDoubleValue - ((Number) obj2).doubleValue();
        Object obj3 = ((HashMap) e()).get(g93Var);
        obj3.getClass();
        double dDoubleValue3 = ((Number) obj3).doubleValue();
        Object obj4 = ((HashMap) e()).get(a());
        obj4.getClass();
        double dDoubleValue4 = dDoubleValue3 - ((Number) obj4).doubleValue();
        if (dDoubleValue2 == 0.0d) {
            return 0.5d;
        }
        return dDoubleValue4 / dDoubleValue2;
    }

    public final Map e() {
        HashMap map = this.e;
        if (map != null) {
            return map;
        }
        ArrayList arrayList = new ArrayList(b());
        arrayList.add(this.a);
        HashMap map2 = new HashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g93 g93Var = (g93) obj;
            map2.put(g93Var, Double.valueOf(xz8.a(g93Var)));
        }
        this.e = map2;
        return map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yz8) && tt3.o0(this.a, ((yz8) obj).a);
    }

    public final g93 f() {
        return (g93) c().get(c().size() - 1);
    }

    public final int hashCode() {
        return this.a.a;
    }

    public final String toString() {
        return "TemperatureCache(input=" + this.a + ")";
    }
}

package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rs8 {
    public static final bp8 e = bp8.DEFAULT;
    public static final os8[] f = {os8.i0, os8.k0, os8.l0, os8.n0, os8.o0, os8.h0};
    public static final Map g;
    public static final LinkedHashMap h;
    public final qs8 a;
    public final os8 b;
    public final bp8 c;
    public final int d;

    static {
        Map mapI0 = q65.i0(new g76(qs8.Y, 35), new g76(qs8.Z, 256), new g76(qs8.h0, 4101), new g76(qs8.i0, 32), new g76(qs8.X, 34));
        g = mapI0;
        Set<Map.Entry> setEntrySet = mapI0.entrySet();
        int iG0 = r65.g0(j81.r0(setEntrySet, 10));
        if (iG0 < 16) {
            iG0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(Integer.valueOf(((Number) entry.getValue()).intValue()), (qs8) entry.getKey());
        }
        h = linkedHashMap;
    }

    public rs8(qs8 qs8Var, os8 os8Var, bp8 bp8Var) {
        qs8Var.getClass();
        os8Var.getClass();
        bp8Var.getClass();
        this.a = qs8Var;
        this.b = os8Var;
        this.c = bp8Var;
        Integer num = (Integer) g.get(qs8Var);
        this.d = num != null ? num.intValue() : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rs8)) {
            return false;
        }
        rs8 rs8Var = (rs8) obj;
        return this.a == rs8Var.a && this.b == rs8Var.b && this.c == rs8Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SurfaceConfig(configType=" + this.a + ", configSize=" + this.b + ", streamUseCase=" + this.c + ")";
    }
}

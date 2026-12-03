package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class a19 {
    public static final List a = r55.Z(new p81(-50526961637785600L), new p81(-129480379072512L), new p81(-61178364567748608L), new p81(-28029995955781632L), new p81(-7508242783535104L), new p81(-6551779336519680L), new p81(-55546378247471104L), new p81(-24636417741160448L), new p81(-46043423802654720L), new p81(-31627202864873472L));
    public static final sw8 b = new sw8(new zg8((byte) 23));

    public static long a(int i) {
        List list = a;
        return ((p81) list.get((list.size() + (i % list.size())) % list.size())).a;
    }

    public static Map b(s09 s09Var) {
        s09Var.getClass();
        List listA = s09Var.a();
        ArrayList arrayList = new ArrayList(j81.r0(listA, 10));
        int i = 0;
        for (Object obj : listA) {
            int i2 = i + 1;
            if (i < 0) {
                r55.l0();
                throw null;
            }
            arrayList.add(new g76(((h19) obj).a, new p81(a(i))));
            i = i2;
        }
        return q65.m0(arrayList);
    }

    public static long c(long j) {
        return (p81.e(j) * 0.0722f) + ((p81.g(j) * 0.7152f) + (p81.h(j) * 0.2126f)) > 0.62f ? -66121210500481024L : -4294967296L;
    }
}

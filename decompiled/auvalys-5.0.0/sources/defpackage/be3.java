package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class be3 {
    public static final e86 a;
    public static final e86 b;
    public static final e86 c;
    public static final e86 d;
    public static final e86 e;
    public static final e86 f;
    public static final e86 g;
    public static final e86 h;
    public static final c86 i;
    public static qj8 j;
    public static qj8 k;
    public static boolean l;
    public static int m;
    public static yi8 n;
    public static yi8 o;
    public static yi8 p;
    public static boolean q;

    static {
        ge2 ge2Var = ge2.X;
        a = n62.N(new cd3(ge2Var, ge2Var, ge2Var, ge2Var, ge2Var, ge2Var, ge2Var, ge2Var, ge2Var, null));
        Boolean bool = Boolean.FALSE;
        b = n62.N(bool);
        c = n62.N(bool);
        d = n62.N(null);
        e = n62.N(ge2Var);
        f = n62.N(null);
        g = n62.N(null);
        h = n62.N(bool);
        x57 x57Var = y57.X;
        i = new c86(y57.Y.g().nextLong());
        j = k75.k(ge2Var);
        k = k75.k(ge2Var);
        k75.k(g90.d);
    }

    public static cd3 a(cd3 cd3Var, Object obj) {
        Throwable thA = ug7.a(obj);
        e86 e86Var = d;
        if (thA != null) {
            e86Var.setValue(thA);
            return cd3Var;
        }
        de3 de3Var = (de3) obj;
        e86Var.setValue(null);
        boolean zIsEmpty = de3Var.b.isEmpty();
        e86 e86Var2 = e;
        if (!zIsEmpty || ((List) e86Var2.getValue()).isEmpty()) {
            e86Var2.setValue(de3Var.b);
        }
        ArrayList arrayList = de3Var.a;
        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            if (i2 < 0) {
                r55.l0();
                throw null;
            }
            arrayList2.add(new l5a(u06.k(i2, "yt:"), (m38) obj2, i2, false));
            i2 = i4;
        }
        return cd3.a(cd3Var, null, null, null, null, null, null, null, arrayList2, null, de3Var.c, 383);
    }

    public static ArrayList b(int i2, List list) {
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        int i3 = 0;
        for (Object obj : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                r55.l0();
                throw null;
            }
            int i5 = i3 + i2;
            arrayList.add(new l5a(u06.k(i5, "chip:"), (m38) obj, i5, i2 > 0));
            i3 = i4;
        }
        return arrayList;
    }

    public static ny0 c() {
        return (ny0) f.getValue();
    }

    public static cd3 d() {
        return (cd3) a.getValue();
    }

    public static boolean e() {
        return ((Boolean) b.getValue()).booleanValue();
    }

    public static void f(bq bqVar, jd3 jd3Var) {
        int i2 = m + 1;
        m = i2;
        yi8 yi8Var = n;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        if (c() == null) {
            yi8 yi8Var2 = p;
            if (yi8Var2 != null) {
                yi8Var2.j(null);
            }
            h.setValue(Boolean.FALSE);
        }
        q = false;
        if (jd3Var == jd3.Y) {
            j(true);
        }
        if (jd3Var == jd3.X) {
            g8 g8Var = g8.a;
            g8.c(bqVar);
        }
        n = rr5.Y(bqVar.b, null, null, new od3(bqVar, i2, jd3Var, null), 3);
    }

    public static void g(bq bqVar, ny0 ny0Var, boolean z) {
        yi8 yi8Var = o;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        if (z) {
            j(true);
        }
        o = rr5.Y(bqVar.b, null, null, new ld(ny0Var, bqVar, null), 3);
    }

    public static void h(bq bqVar, ny0 ny0Var) {
        bqVar.getClass();
        yi8 yi8Var = o;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        yi8 yi8Var2 = p;
        if (yi8Var2 != null) {
            yi8Var2.j(null);
        }
        h.setValue(Boolean.FALSE);
        q = false;
        j(false);
        e86 e86Var = g;
        e86 e86Var2 = f;
        if (ny0Var == null || ny0Var.equals(c())) {
            e86Var2.setValue(null);
            e86Var.setValue(null);
        } else {
            e86Var2.setValue(ny0Var);
            e86Var.setValue(new oy0(ny0Var, true, null, ge2.X, null, null));
            g(bqVar, ny0Var, false);
        }
    }

    public static void i(cd3 cd3Var) {
        a.setValue(cd3Var);
    }

    public static void j(boolean z) {
        c.setValue(Boolean.valueOf(z));
    }

    public static void k(bq bqVar) {
        bqVar.getClass();
        ck1 ck1Var = bqVar.b;
        if (l) {
            return;
        }
        l = true;
        id3 id3VarD = bqVar.a().D();
        kj8 kj8Var = new kj8(5000L, Long.MAX_VALUE);
        lj7 lj7Var = id3VarD.a;
        int i2 = 3;
        ek1 ek1Var = null;
        ss2 ss2Var = new ss2(new id(t32.r(lj7Var, new String[]{"song", "play_event"}, new sc3((byte) 10)), (byte) 4), new dd(i2, ek1Var, (byte) 5), (byte) 1);
        px1 px1Var = w32.a;
        js2 js2VarU = w02.U(ss2Var, px1Var);
        ge2 ge2Var = ge2.X;
        j = s22.p0(js2VarU, ck1Var, kj8Var, ge2Var);
        k = s22.p0(new ss2(t32.r(bqVar.a().v().a, new String[]{"speed_dial_pin"}, new r46((byte) 17)), new dd(i2, ek1Var, (byte) 6), (byte) 1), ck1Var, kj8Var, ge2Var);
        s22.p0(w02.U(new ss2(w22.p(t32.r(lj7Var, new String[]{"song"}, new sc3((byte) 11)), t32.r(lj7Var, new String[]{"song"}, new sc3((byte) 9)), t32.r(lj7Var, new String[]{"download"}, new sc3((byte) 8)), new vd3(4, ek1Var, (byte) 0)), new dd(i2, ek1Var, (byte) 7), (byte) 1), px1Var), ck1Var, kj8Var, g90.d);
        rr5.Y(ck1Var, null, null, new i6(bqVar, ek1Var, (byte) 13), 3);
        rr5.Y(ck1Var, null, null, new i6(bqVar, ek1Var, (byte) 14), 3);
        rr5.Y(ck1Var, null, null, new i6(bqVar, ek1Var, (byte) 15), 3);
        f(bqVar, jd3.X);
    }
}

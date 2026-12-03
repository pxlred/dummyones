package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gs4 {
    public static final gs4 a = new gs4();
    public static final sj8 b;
    public static final sj8 c;
    public static final sj8 d;
    public static final sj8 e;
    public static final eq f;
    public static final sj8 g;
    public static final sj8 h;
    public static final sj8 i;
    public static final sj8 j;
    public static final sj8 k;
    public static final sj8 l;
    public static final sj8 m;
    public static final sj8 n;
    public static volatile boolean o;
    public static final LinkedHashMap p;
    public static final ka4 q;
    public static final f28 r;
    public static final f28 s;
    public static volatile bq t;
    public static yi8 u;
    public static long v;

    static {
        sj8 sj8VarK = k75.k(null);
        b = sj8VarK;
        c = sj8VarK;
        sj8 sj8VarK2 = k75.k(null);
        d = sj8VarK2;
        e = sj8VarK2;
        f = new eq((byte) 16, false);
        sj8 sj8VarK3 = k75.k(null);
        g = sj8VarK3;
        h = sj8VarK3;
        sj8 sj8VarK4 = k75.k(Boolean.TRUE);
        i = sj8VarK4;
        j = sj8VarK4;
        sj8 sj8VarK5 = k75.k(bs4.X);
        k = sj8VarK5;
        l = sj8VarK5;
        sj8 sj8VarK6 = k75.k(ge2.X);
        m = sj8VarK6;
        n = sj8VarK6;
        p = new LinkedHashMap();
        q = new ka4((byte) 25);
        f28 f28VarT = eh9.t(8, 5, null);
        r = f28VarT;
        s = f28VarT;
    }

    public static boolean b(js4 js4Var) {
        if (js4Var != null) {
            return tt3.o0(js4Var.d, h()) || js4Var.a();
        }
        return false;
    }

    public static void c(gs4 gs4Var) {
        b.m(null);
        d.m(null);
        eq eqVar = f;
        synchronized (eqVar) {
            eqVar.Y = null;
            eqVar.Z = null;
            eqVar.h0 = null;
        }
        g.m(null);
        sj8 sj8Var = i;
        Boolean bool = Boolean.TRUE;
        sj8Var.getClass();
        sj8Var.n(null, bool);
        sj8 sj8Var2 = k;
        bs4 bs4Var = bs4.X;
        sj8Var2.getClass();
        sj8Var2.n(null, bs4Var);
        sj8 sj8Var3 = m;
        ge2 ge2Var = ge2.X;
        sj8Var3.getClass();
        sj8Var3.n(null, ge2Var);
        o = false;
        LinkedHashMap linkedHashMap = p;
        synchronized (linkedHashMap) {
            linkedHashMap.clear();
        }
        q.k0(null, null, ge2Var, false);
        sj8 sj8Var4 = zp4.a;
        sj8Var4.getClass();
        sj8Var4.n(null, ge2Var);
        yi8 yi8Var = u;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        u = null;
        ln4 ln4Var = ln4.a;
        ln4.c("room");
    }

    public static String h() {
        String str;
        fb8 fb8Var = fb8.a;
        hb8 hb8Var = (hb8) fb8.d.getValue();
        if (hb8Var == null || (str = hb8Var.a) == null) {
            return null;
        }
        return str;
    }

    public static boolean i(js4 js4Var) {
        return js4Var != null && tt3.o0(js4Var.d, h());
    }

    public static void l(List list) {
        String strH = h();
        if (strH == null) {
            return;
        }
        synchronized (p) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    au4 au4Var = (au4) it.next();
                    if (tt3.o0(au4Var.c.a, strH)) {
                        p.put(au4Var.a, au4Var.b.b);
                    }
                }
                while (true) {
                    LinkedHashMap linkedHashMap = p;
                    if (linkedHashMap.size() > 30) {
                        Set setKeySet = linkedHashMap.keySet();
                        setKeySet.getClass();
                        linkedHashMap.remove(i81.I0(setKeySet));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Object n(String str, Boolean bool, Boolean bool2, Boolean bool3, vt8 vt8Var, int i2) {
        return a.a(new cq4((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : bool, (i2 & 4) != 0 ? null : bool2, (i2 & 8) != 0 ? null : bool3, (byte) 1), new wr4((byte) 3), vt8Var);
    }

    public static void o(iq4 iq4Var) {
        String strS;
        sj8 sj8Var = g;
        eq eqVar = f;
        synchronized (eqVar) {
            strS = eqVar.S((js4) b.getValue(), iq4Var);
        }
        sj8Var.m(strS);
    }

    public static void p() {
        Object value;
        js4 js4Var = (js4) b.getValue();
        String str = js4Var != null ? js4Var.a : null;
        List listK0 = q.k0(str, h(), (List) m.getValue(), b(js4Var));
        if (listK0.isEmpty()) {
            return;
        }
        sj8 sj8Var = zp4.a;
        if (listK0.isEmpty()) {
            return;
        }
        sj8 sj8Var2 = zp4.a;
        do {
            value = sj8Var2.getValue();
        } while (!sj8Var2.l(value, i81.n1(30, i81.b1((List) value, listK0))));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(h13 h13Var, h13 h13Var2, fk1 fk1Var) throws Throwable {
        cs4 cs4Var;
        if (fk1Var instanceof cs4) {
            cs4Var = (cs4) fk1Var;
            int i2 = cs4Var.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cs4Var.j0 = i2 - Integer.MIN_VALUE;
            } else {
                cs4Var = new cs4(this, fk1Var);
            }
        }
        cs4 cs4Var2 = cs4Var;
        Object objD = cs4Var2.h0;
        int i3 = cs4Var2.j0;
        if (i3 == 0) {
            x32.R(objD);
            ln4 ln4Var = ln4.a;
            cs4Var2.j0 = 1;
            objD = ln4Var.d(h13Var, 6000L, h13Var2, cs4Var2);
            jm1 jm1Var = jm1.X;
            if (objD == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objD);
        }
        xo4 xo4Var = (xo4) objD;
        boolean z = xo4Var instanceof lo4;
        if (z && ((lo4) xo4Var).a.equals("room_ended")) {
            f();
        }
        if (!z) {
            return (xo4Var != null || ln4.d.getValue() == en4.Z) ? tr4.a : new ur4("offline");
        }
        lo4 lo4Var = (lo4) xo4Var;
        return new ur4(lo4Var.a, lo4Var.c);
    }

    public final Object d(au4 au4Var, boolean z, vt8 vt8Var) {
        String str = au4Var.a;
        sj8 sj8Var = m;
        Iterable iterable = (Iterable) sj8Var.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!tt3.o0(((au4) obj).a, str)) {
                arrayList.add(obj);
            }
        }
        sj8Var.n(null, arrayList);
        return zp8.N(str, "local:", false) ? tr4.a : a(new e60((Object) au4Var, z, (byte) 9), new wr4((byte) 0), vt8Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fk1 fk1Var) {
        ds4 ds4Var;
        if (fk1Var instanceof ds4) {
            ds4Var = (ds4) fk1Var;
            int i2 = ds4Var.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ds4Var.j0 = i2 - Integer.MIN_VALUE;
            } else {
                ds4Var = new ds4(this, fk1Var);
            }
        }
        Object objA = ds4Var.h0;
        int i3 = ds4Var.j0;
        byte b2 = 1;
        if (i3 == 0) {
            x32.R(objA);
            h13 wr4Var = new wr4(b2);
            h13 wr4Var2 = new wr4((byte) 2);
            ds4Var.j0 = 1;
            objA = a(wr4Var, wr4Var2, ds4Var);
            Object obj = jm1.X;
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objA);
        }
        vr4 vr4Var = (vr4) objA;
        if (vr4Var instanceof tr4) {
            c(this);
        }
        return vr4Var;
    }

    public final void f() {
        if (b.getValue() == null) {
            return;
        }
        c(this);
        r.i(yr4.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(bq bqVar, h13 h13Var, h13 h13Var2, fk1 fk1Var) {
        es4 es4Var;
        h13 h13Var3;
        xo4 xo4Var;
        boolean z;
        js4 js4Var;
        tr4 tr4Var = tr4.a;
        if (fk1Var instanceof es4) {
            es4Var = (es4) fk1Var;
            int i2 = es4Var.l0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                es4Var.l0 = i2 - Integer.MIN_VALUE;
            } else {
                es4Var = new es4(this, fk1Var);
            }
        }
        es4 es4Var2 = es4Var;
        Object objA = es4Var2.j0;
        jm1 jm1Var = jm1.X;
        int i3 = es4Var2.l0;
        if (i3 == 0) {
            x32.R(objA);
            t = bqVar;
            ln4 ln4Var = ln4.a;
            ln4.b(bqVar, "room");
            es4Var2.h0 = h13Var;
            es4Var2.i0 = h13Var2;
            es4Var2.l0 = 1;
            objA = ln4Var.a(12000L, es4Var2);
            if (objA != jm1Var) {
            }
            return jm1Var;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            h13Var3 = es4Var2.h0;
            x32.R(objA);
            xo4Var = (xo4) objA;
            if ((xo4Var instanceof to4) || (!((z = xo4Var instanceof lo4)) && (js4Var = (js4) b.getValue()) != null && ((Boolean) h13Var3.b(js4Var)).booleanValue())) {
                return tr4Var;
            }
            if (z) {
                if (b.getValue() == null) {
                    ln4 ln4Var2 = ln4.a;
                    ln4.c("room");
                }
                return new ur4("offline");
            }
            if (b.getValue() == null) {
                ln4 ln4Var3 = ln4.a;
                ln4.c("room");
            }
            lo4 lo4Var = (lo4) xo4Var;
            return new ur4(lo4Var.a, lo4Var.c);
        }
        h13Var2 = es4Var2.i0;
        h13Var = es4Var2.h0;
        x32.R(objA);
        if (!((Boolean) objA).booleanValue()) {
            if (b.getValue() == null) {
                ln4 ln4Var4 = ln4.a;
                ln4.c("room");
            }
            return new ur4("offline");
        }
        ln4 ln4Var5 = ln4.a;
        mi0 mi0Var = new mi0(h13Var, (byte) 8);
        es4Var2.h0 = h13Var;
        es4Var2.i0 = null;
        es4Var2.l0 = 2;
        objA = ln4.e(h13Var2, 0L, mi0Var, es4Var2, 2);
        if (objA != jm1Var) {
            h13Var3 = h13Var;
            xo4Var = (xo4) objA;
            if (xo4Var instanceof to4) {
                if (z) {
                }
            }
            return tr4Var;
        }
        return jm1Var;
    }

    public final Object j(bq bqVar, String str, vt8 vt8Var) {
        js4 js4Var = (js4) b.getValue();
        if (js4Var == null || !tt3.o0(js4Var.b, str)) {
            return g(bqVar, new gd3(js4Var != null ? js4Var.a : null, str, (byte) 2), new k52(str, (byte) 22), vt8Var);
        }
        return tr4.a;
    }

    public final void k() {
        if (b.getValue() == null) {
            return;
        }
        ln4 ln4Var = ln4.a;
        gd7 gd7Var = fq4.a;
        ln4.g(fq4.b(4, null, "room.leave", null));
        c(this);
    }

    public final void m(xo4 xo4Var) {
        String str;
        Object next;
        List listA1;
        bq bqVar;
        ek1 ek1Var = null;
        if (xo4Var instanceof to4) {
            js4 js4Var = ((to4) xo4Var).a;
            sj8 sj8Var = b;
            js4 js4Var2 = (js4) sj8Var.getValue();
            sj8Var.n(null, js4Var);
            o((js4Var2 == null || !tt3.o0(js4Var2.a, js4Var.a)) ? js4Var.j : null);
            List listJ0 = v62.j0(js4Var.k);
            if (js4Var2 != null && tt3.o0(js4Var2.a, js4Var.a)) {
                iq4 iq4Var = js4Var.j;
                if (iq4Var != null) {
                    sj8 sj8Var2 = d;
                    sj8Var2.getClass();
                    sj8Var2.n(null, iq4Var);
                }
                if (listJ0 != null) {
                    o = true;
                    sj8 sj8Var3 = m;
                    List listM1 = i81.m1(listJ0, 30);
                    sj8Var3.getClass();
                    sj8Var3.n(null, listM1);
                    l(listJ0);
                    p();
                    return;
                }
                if (o) {
                    sj8 sj8Var4 = m;
                    ge2 ge2Var = ge2.X;
                    sj8Var4.getClass();
                    sj8Var4.n(null, ge2Var);
                    p();
                    return;
                }
                return;
            }
            d.m(js4Var.j);
            sj8 sj8Var5 = i;
            Boolean bool = Boolean.TRUE;
            sj8Var5.getClass();
            sj8Var5.n(null, bool);
            sj8 sj8Var6 = k;
            bs4 bs4Var = bs4.X;
            sj8Var6.getClass();
            sj8Var6.n(null, bs4Var);
            o = listJ0 != null;
            sj8 sj8Var7 = m;
            List listM12 = i81.m1(listJ0 == null ? ge2.X : listJ0, 30);
            sj8Var7.getClass();
            sj8Var7.n(null, listM12);
            LinkedHashMap linkedHashMap = p;
            synchronized (linkedHashMap) {
                linkedHashMap.clear();
            }
            if (listJ0 == null) {
                listJ0 = ge2.X;
            }
            l(listJ0);
            sj8 sj8Var8 = zp4.a;
            ge2 ge2Var2 = ge2.X;
            sj8Var8.getClass();
            sj8Var8.n(null, ge2Var2);
            p();
            yi8 yi8Var = u;
            if ((yi8Var == null || !yi8Var.d()) && (bqVar = t) != null) {
                u = rr5.Y(bqVar.b, null, null, new m40(2, ek1Var, (byte) 5), 3);
                return;
            }
            return;
        }
        if (xo4Var instanceof so4) {
            js4 js4Var3 = (js4) b.getValue();
            if (js4Var3 == null) {
                return;
            }
            List list = js4Var3.i;
            so4 so4Var = (so4) xo4Var;
            np4 np4Var = so4Var.b;
            if (np4Var != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!tt3.o0(((np4) obj).a, np4Var.a)) {
                        arrayList.add(obj);
                    }
                }
                list = arrayList;
                listA1 = arrayList;
            } else {
                listA1 = list;
            }
            np4 np4Var2 = so4Var.a;
            if (np4Var2 != null) {
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (tt3.o0(((np4) it.next()).a, np4Var2.a)) {
                            break;
                        }
                    }
                    listA1 = i81.a1(np4Var2, listA1);
                } else {
                    listA1 = i81.a1(np4Var2, listA1);
                }
            }
            List list2 = listA1;
            sj8 sj8Var9 = b;
            String str2 = js4Var3.a;
            String str3 = js4Var3.b;
            String str4 = js4Var3.c;
            String str5 = js4Var3.d;
            boolean z = js4Var3.e;
            String str6 = js4Var3.f;
            boolean z2 = js4Var3.g;
            long j2 = js4Var3.h;
            iq4 iq4Var2 = js4Var3.j;
            w24 w24Var = js4Var3.k;
            str2.getClass();
            str3.getClass();
            str4.getClass();
            str5.getClass();
            str6.getClass();
            list2.getClass();
            js4 js4Var4 = new js4(str2, str3, str4, str5, z, str6, z2, j2, list2, iq4Var2, w24Var);
            sj8Var9.getClass();
            sj8Var9.n(null, js4Var4);
            o(null);
            return;
        }
        if (xo4Var instanceof oo4) {
            if (b.getValue() != null) {
                oo4 oo4Var = (oo4) xo4Var;
                d.m(oo4Var.a);
                o(oo4Var.a);
                return;
            }
            return;
        }
        if (xo4Var instanceof uo4) {
            uo4 uo4Var = (uo4) xo4Var;
            js4 js4Var5 = (js4) b.getValue();
            if (js4Var5 == null || o || !i(js4Var5)) {
                return;
            }
            Iterator it2 = js4Var5.i.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (tt3.o0(((np4) next).a, uo4Var.b)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            np4 np4Var3 = (np4) next;
            String str7 = uo4Var.b;
            if (str7 == null) {
                str7 = "";
            }
            String str8 = np4Var3 != null ? np4Var3.b : null;
            String str9 = np4Var3 != null ? np4Var3.c : null;
            du4 du4Var = new du4(str7, str8, str9 != null ? str9 : "", np4Var3 != null ? np4Var3.e : null);
            long j3 = v + 1;
            v = j3;
            String strI = um2.i("local:", j3);
            mt4 mt4Var = uo4Var.a;
            ln4 ln4Var = ln4.a;
            au4 au4Var = new au4(strI, mt4Var, du4Var, ln4.h());
            sj8 sj8Var10 = m;
            sj8Var10.n(null, i81.n1(30, i81.a1(au4Var, (Collection) sj8Var10.getValue())));
            p();
            return;
        }
        if (xo4Var instanceof fu4) {
            if (b.getValue() != null) {
                List list3 = ((fu4) xo4Var).a;
                o = true;
                sj8 sj8Var11 = m;
                List listM13 = i81.m1(list3, 30);
                sj8Var11.getClass();
                sj8Var11.n(null, listM13);
                l(list3);
                p();
                return;
            }
            return;
        }
        if (xo4Var instanceof eu4) {
            eu4 eu4Var = (eu4) xo4Var;
            if (b.getValue() == null) {
                return;
            }
            LinkedHashMap linkedHashMap2 = p;
            synchronized (linkedHashMap2) {
                str = (String) linkedHashMap2.remove(eu4Var.a);
            }
            if (str == null) {
                return;
            }
            r.i(new xr4(str, eu4Var.b));
            return;
        }
        if (xo4Var.equals(mo4.a)) {
            if (b.getValue() == null) {
                return;
            }
            c(this);
            r.i(zr4.a);
            return;
        }
        if (xo4Var.equals(ko4.a)) {
            f();
            return;
        }
        if (xo4Var instanceof lo4) {
            lo4 lo4Var = (lo4) xo4Var;
            if (lo4Var.a.equals("room_ended") && lo4Var.b == null) {
                f();
            }
        }
    }
}

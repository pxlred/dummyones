package defpackage;

import ai.onnxruntime.R;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lq4 {
    public static bq a;
    public static boolean b;
    public static el2 c;
    public static long e;
    public static long f;
    public static long g;
    public static long h;
    public static iq4 i;
    public static yi8 j;
    public static boolean k;
    public static String m;
    public static boolean n;
    public static cg6 o;
    public static cg6 p;
    public static long s;
    public static boolean t;
    public static long u;
    public static yi8 v;
    public static final HashSet d = new HashSet();
    public static boolean l = true;
    public static long q = 300;
    public static long r = 800;
    public static final kw3 w = new kw3(1);

    public static boolean a(List list, boolean z) {
        bq bqVar;
        js4 js4Var;
        String str;
        sj8 sj8Var = yf6.a;
        cj4 cj4Var = yf6.z;
        if (cj4Var == null || (bqVar = a) == null || (js4Var = (js4) gs4.c.getValue()) == null || (str = js4Var.a) == null) {
            return false;
        }
        if (list.isEmpty()) {
            return true;
        }
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(g(n72.f0(i52.c0((mt4) it.next()), "queue_origin", "added"), str, true));
        }
        h = SystemClock.elapsedRealtime() + 3000;
        if (cj4Var.z().O0() == 0) {
            cj4Var.O(new r27(arrayList, 0, 0L, bqVar.a.getString(R.string.live_title), Boolean.FALSE, null, false, 228));
        } else {
            cj4Var.u(new ir2(arrayList, str, z, ((Boolean) bqVar.e.T0(dg6.z)).booleanValue()));
        }
        l();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(js4 js4Var, iq4 iq4Var, boolean z) {
        boolean z2;
        Object tg7Var;
        if (iq4Var == null || iq4Var == i) {
            return;
        }
        String str = iq4Var.f;
        if (str != null) {
            gs4 gs4Var = gs4.a;
            z2 = str.equals(gs4.h());
        }
        gs4 gs4Var2 = gs4.a;
        if (gs4.i(js4Var)) {
            if (!js4Var.a() || z2) {
                return;
            }
        } else if (!z || z2) {
            return;
        }
        try {
            tg7Var = Boolean.valueOf(c(iq4Var));
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Throwable thA = ug7.a(tg7Var);
        if (thA != null) {
            Log.w("AuvalysLive", "follow failed: ".concat(thA.getClass().getSimpleName()));
        }
        Boolean bool = Boolean.FALSE;
        if (tg7Var instanceof tg7) {
            tg7Var = bool;
        }
        if (((Boolean) tg7Var).booleanValue()) {
            i = iq4Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f6  */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r10v28, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r11v16, types: [fc5] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(iq4 iq4Var) throws Throwable {
        Throwable th;
        Object obj;
        Object do4Var;
        Long lValueOf;
        mt4 mt4Var;
        Integer num;
        bq bqVar;
        ?? ValueOf;
        el2 el2VarE = e();
        if (el2VarE == null) {
            return false;
        }
        fc5 fc5VarA = el2VarE.a();
        String str = fc5VarA != null ? fc5VarA.a : null;
        long jK0 = el2VarE.K0();
        if (jK0 < 0) {
            jK0 = 0;
        }
        boolean zS = el2VarE.s();
        el2VarE.i();
        ln4 ln4Var = ln4.a;
        long jH = ln4.h();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - e;
        HashSet hashSet = d;
        Object obj2 = fo4.a;
        iq4Var.getClass();
        int i2 = 0;
        boolean z = iq4Var.c;
        hashSet.getClass();
        mt4 mt4Var2 = iq4Var.a;
        if (mt4Var2 == null) {
            if (zS) {
                do4Var = new do4(null, Boolean.FALSE);
                th = null;
                obj = obj2;
            }
            th = null;
            do4Var = obj2;
            obj = do4Var;
        } else {
            String str2 = mt4Var2.a;
            if (hashSet.contains(str2)) {
                if (zS) {
                    do4Var = new do4(null, Boolean.FALSE);
                    th = null;
                    obj = obj2;
                }
                th = null;
                do4Var = obj2;
                obj = do4Var;
            } else {
                long j2 = jK0;
                long j3 = iq4Var.b;
                if (j3 < 0) {
                    j3 = 0;
                }
                th = null;
                if (iq4Var.c) {
                    obj = obj2;
                    long j4 = jH - iq4Var.e;
                    if (j4 < 0) {
                        j4 = 0;
                    }
                    j3 += j4;
                } else {
                    obj = obj2;
                }
                mt4 mt4Var3 = iq4Var.a;
                if (mt4Var3 != null && (num = mt4Var3.e) != null) {
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                    if (num != null) {
                        long jIntValue = num.intValue() * 1000;
                        if (j3 > jIntValue) {
                            j3 = jIntValue;
                        }
                    }
                }
                if (tt3.o0(str, str2)) {
                    Long lValueOf2 = (Math.abs(j2 - j3) <= (z ? 700L : 40L) || jElapsedRealtime < 4000) ? null : Long.valueOf(j3);
                    Boolean boolValueOf = zS != z ? Boolean.valueOf(z) : null;
                    if (lValueOf2 != null || boolValueOf != null) {
                        do4Var = new do4(lValueOf2, boolValueOf);
                    }
                } else {
                    Integer num2 = mt4Var2.e;
                    if (num2 == null) {
                        lValueOf = null;
                        if (z && lValueOf != null && j3 >= lValueOf.longValue() - 3000 && str != null) {
                            mt4Var = (mt4) i81.L0(iq4Var.d);
                            if (!str.equals(mt4Var == null ? mt4Var.a : null)) {
                                do4Var = obj;
                            }
                        }
                        do4Var = new eo4(mt4Var2, j3, z);
                    } else {
                        if (num2.intValue() <= 0) {
                            num2 = null;
                        }
                        if (num2 != null) {
                            lValueOf = Long.valueOf(num2.intValue() * 1000);
                        }
                        if (z) {
                            mt4Var = (mt4) i81.L0(iq4Var.d);
                            if (!str.equals(mt4Var == null ? mt4Var.a : null)) {
                            }
                        }
                        do4Var = new eo4(mt4Var2, j3, z);
                    }
                }
            }
        }
        if (!(do4Var instanceof eo4)) {
            if (!(do4Var instanceof do4)) {
                if (do4Var.equals(obj)) {
                    o(el2VarE, iq4Var);
                    return true;
                }
                k91.d();
                return false;
            }
            g = SystemClock.elapsedRealtime() + 1500;
            do4 do4Var2 = (do4) do4Var;
            Boolean bool = do4Var2.b;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : el2VarE.s();
            Long l2 = do4Var2.a;
            if (l2 != null) {
                j(el2VarE, l2.longValue(), zBooleanValue && iq4Var.c);
            }
            Boolean bool2 = do4Var2.b;
            if (bool2 != null) {
                boolean zBooleanValue2 = bool2.booleanValue();
                if (zBooleanValue2 && el2VarE.i() == 1) {
                    el2VarE.c();
                }
                if (!zBooleanValue2) {
                    m(el2VarE);
                }
                el2VarE.V(zBooleanValue2);
            }
            o(el2VarE, iq4Var);
            return true;
        }
        eo4 eo4Var = (eo4) do4Var;
        sj8 sj8Var = yf6.a;
        cj4 cj4Var = yf6.z;
        if (cj4Var == null || (bqVar = a) == null) {
            return true;
        }
        n();
        List listY = r55.Y(eo4Var.a);
        List list = iq4Var.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list) {
            if (!tt3.o0(((mt4) obj3).a, eo4Var.a.a)) {
                arrayList.add(obj3);
            }
        }
        ArrayList arrayListB1 = i81.b1(listY, arrayList);
        el2 el2VarZ = cj4Var.z();
        js4 js4Var = (js4) gs4.c.getValue();
        ?? r6 = js4Var != null ? js4Var.a : th;
        List listR = r(el2VarZ);
        ArrayList arrayList2 = new ArrayList(j81.r0(listR, 10));
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            arrayList2.add(el2VarZ.M0(((Number) it.next()).intValue()).a);
        }
        HashSet hashSet2 = new HashSet();
        Iterator it2 = listR.iterator();
        while (it2.hasNext()) {
            fc5 fc5VarM0 = el2VarZ.M0(((Number) it2.next()).intValue());
            fc5VarM0.getClass();
            boolean zF = f(fc5VarM0, r6);
            ?? r11 = fc5VarM0;
            if (!zF) {
                r11 = th;
            }
            Object obj4 = r11 != 0 ? r11.a : th;
            if (obj4 != null) {
                hashSet2.add(obj4);
            }
        }
        ArrayList arrayList3 = new ArrayList(j81.r0(arrayListB1, 10));
        int size = arrayListB1.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj5 = arrayListB1.get(i3);
            i3++;
            arrayList3.add(((mt4) obj5).a);
        }
        boolean[] zArrL = f72.L(arrayList2, hashSet2, arrayList3);
        long j5 = eo4Var.c ? r : 0L;
        Integer num3 = eo4Var.a.e;
        if (num3 != null) {
            int iIntValue = num3.intValue();
            ?? r10 = num3;
            if (iIntValue <= 0) {
                r10 = th;
            }
            ValueOf = r10 != 0 ? Long.valueOf((r10.intValue() * 1000) - 1000) : th;
        }
        long j6 = eo4Var.b + j5;
        if (ValueOf != 0 && ValueOf.longValue() > 0) {
            long jMax = Math.max(eo4Var.b, ValueOf.longValue());
            if (j6 > jMax) {
                j6 = jMax;
            }
        }
        long j7 = j6;
        g = SystemClock.elapsedRealtime() + 2500;
        e = SystemClock.elapsedRealtime();
        s = eo4Var.c ? SystemClock.elapsedRealtime() : 0L;
        t = true;
        ArrayList arrayList4 = new ArrayList(j81.r0(arrayListB1, 10));
        int size2 = arrayListB1.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj6 = arrayListB1.get(i4);
            i4++;
            int i5 = i2 + 1;
            if (i2 < 0) {
                r55.l0();
                throw th;
            }
            arrayList4.add(g(i52.c0((mt4) obj6), r6, zArrL[i2]));
            i2 = i5;
        }
        cj4Var.O(new r27(arrayList4, 0, j7, bqVar.a.getString(R.string.live_title), Boolean.FALSE, null, eo4Var.c, 96));
        return true;
    }

    public static Integer d() {
        js4 js4Var;
        String str;
        int i2;
        el2 el2VarE = e();
        if (el2VarE == null || (js4Var = (js4) gs4.c.getValue()) == null || (str = js4Var.a) == null) {
            return null;
        }
        if (el2VarE.O0() == 0) {
            return Integer.valueOf(((kp4) ln4.m.getValue()).a);
        }
        List listH = h(el2VarE);
        int iIndexOf = listH.indexOf(Integer.valueOf(el2VarE.m0()));
        if (iIndexOf >= 0) {
            i2 = 0;
            while (true) {
                int i3 = iIndexOf + 1 + i2;
                if (i3 >= listH.size()) {
                    break;
                }
                fc5 fc5VarM0 = el2VarE.M0(((Integer) listH.get(i3)).intValue());
                fc5VarM0.getClass();
                if (!f(fc5VarM0, str)) {
                    break;
                }
                i2++;
            }
        } else {
            i2 = 0;
        }
        int i4 = ((kp4) ln4.m.getValue()).a - i2;
        return Integer.valueOf(i4 >= 0 ? i4 : 0);
    }

    public static el2 e() {
        sj8 sj8Var = yf6.a;
        cj4 cj4Var = yf6.z;
        if (cj4Var != null) {
            return cj4Var.z();
        }
        return null;
    }

    public static boolean f(fc5 fc5Var, String str) {
        if (str == null) {
            return false;
        }
        Bundle bundle = fc5Var.d.J;
        return tt3.o0(bundle != null ? bundle.getString("live_room") : null, str);
    }

    public static fc5 g(fc5 fc5Var, String str, boolean z) {
        if (str == null || z == f(fc5Var, str)) {
            return fc5Var;
        }
        if (!z) {
            str = "";
        }
        return n72.f0(fc5Var, "live_room", str);
    }

    public static List h(el2 el2Var) {
        la9 la9VarV0 = el2Var.v0();
        la9VarV0.getClass();
        if (la9VarV0.p()) {
            return ge2.X;
        }
        ArrayList arrayList = new ArrayList(la9VarV0.o());
        el2Var.B1();
        int iA = la9VarV0.a(el2Var.I);
        while (iA != -1 && arrayList.size() < la9VarV0.o()) {
            arrayList.add(Integer.valueOf(iA));
            el2Var.B1();
            iA = la9VarV0.e(iA, 0, el2Var.I);
        }
        return arrayList;
    }

    public static boolean i(el2 el2Var) {
        return el2Var.h0() || (el2Var.s() && (el2Var.i() == 2) && el2Var.K0() >= 1500);
    }

    public static void j(el2 el2Var, long j2, boolean z) {
        m(el2Var);
        long j3 = (!z || ((j2 > el2Var.K0() ? 1 : (j2 == el2Var.K0() ? 0 : -1)) >= 0 && ((300 + j2) > el2Var.b0() ? 1 : ((300 + j2) == el2Var.b0() ? 0 : -1)) <= 0)) ? 0L : q;
        long duration = el2Var.getDuration();
        Long lValueOf = Long.valueOf(duration);
        if (duration == -9223372036854775807L || duration <= 0) {
            lValueOf = null;
        }
        long j4 = j2 + j3;
        if (lValueOf != null) {
            long jMax = Math.max(j2, lValueOf.longValue() - 1000);
            if (j4 > jMax) {
                j4 = jMax;
            }
        }
        e = SystemClock.elapsedRealtime();
        s = j3 > 0 ? SystemClock.elapsedRealtime() : 0L;
        t = false;
        el2Var.m1(j4);
    }

    public static void k() {
        el2 el2VarE;
        fc5 fc5VarA;
        Iterable iterable;
        gs4 gs4Var = gs4.a;
        js4 js4Var = (js4) gs4.c.getValue();
        if (js4Var == null || !gs4.b(js4Var) || (el2VarE = e()) == null || (fc5VarA = el2VarE.a()) == null) {
            return;
        }
        kp4 kp4Var = (kp4) ln4.m.getValue();
        int i2 = kp4Var.a * 2;
        la9 la9VarV0 = el2VarE.v0();
        la9VarV0.getClass();
        if (la9VarV0.p()) {
            iterable = ge2.X;
        } else {
            ArrayList arrayList = new ArrayList(i2);
            int iM0 = el2VarE.m0();
            while (arrayList.size() < i2) {
                el2VarE.B1();
                iM0 = la9VarV0.e(iM0, 0, el2VarE.I);
                if (iM0 == -1 || iM0 >= el2VarE.O0()) {
                    break;
                } else {
                    arrayList.add(el2VarE.M0(iM0));
                }
            }
            iterable = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            mt4 mt4VarQ = q((fc5) it.next());
            if (mt4VarQ != null) {
                arrayList2.add(mt4VarQ);
            }
        }
        final boolean zI = i(el2VarE);
        long jK0 = el2VarE.K0();
        ln4 ln4Var = ln4.a;
        long j2 = ln4.o;
        Long lValueOf = Long.valueOf(j2);
        if (!ln4.n || j2 < 0) {
            lValueOf = null;
        }
        if (jK0 < 0) {
            jK0 = 0;
        }
        if (zI && lValueOf != null) {
            jK0 += v62.C(lValueOf.longValue() / 2, 0L, 500L);
        }
        final long j3 = jK0;
        gd7 gd7Var = fq4.a;
        final mt4 mt4VarQ2 = q(fc5VarA);
        int i3 = kp4Var.a;
        int i4 = kp4Var.b - 392;
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList2.get(i5);
            i5++;
            gd7 gd7Var2 = fq4.a;
            String str = ((mt4) obj).a;
            str.getClass();
            if (fq4.a.d(str)) {
                arrayList3.add(obj);
            }
        }
        if (i3 < 0) {
            i3 = 0;
        }
        final List listM1 = i81.m1(arrayList3, i3);
        final int size2 = listM1.size();
        String strB = fq4.b(2, new h13() { // from class: eq4
            @Override // defpackage.h13
            public final Object b(Object obj2) {
                y34 y34Var = (y34) obj2;
                gd7 gd7Var3 = fq4.a;
                y34Var.getClass();
                mt4 mt4Var = mt4VarQ2;
                y34Var.b(mt4Var != null ? fq4.d(mt4Var) : u34.INSTANCE, "song");
                long j4 = j3;
                if (j4 < 0) {
                    j4 = 0;
                }
                s22.a0(y34Var, "pos", Long.valueOf(j4));
                s22.Z(y34Var, "playing", Boolean.valueOf(zI && mt4Var != null));
                ArrayList arrayList4 = new ArrayList();
                for (int i6 = 0; i6 < size2; i6++) {
                    arrayList4.add(fq4.d((mt4) listM1.get(i6)));
                }
                y34Var.b(new w24(arrayList4), "queue");
                return dj9.a;
            }
        }, "play.state", null);
        Charset charset = cx0.a;
        byte[] bytes = strB.getBytes(charset);
        bytes.getClass();
        if (bytes.length > i4 && !listM1.isEmpty()) {
            final int i6 = 0;
            byte[] bytes2 = fq4.b(2, new h13() { // from class: eq4
                @Override // defpackage.h13
                public final Object b(Object obj2) {
                    y34 y34Var = (y34) obj2;
                    gd7 gd7Var3 = fq4.a;
                    y34Var.getClass();
                    mt4 mt4Var = mt4VarQ2;
                    y34Var.b(mt4Var != null ? fq4.d(mt4Var) : u34.INSTANCE, "song");
                    long j4 = j3;
                    if (j4 < 0) {
                        j4 = 0;
                    }
                    s22.a0(y34Var, "pos", Long.valueOf(j4));
                    s22.Z(y34Var, "playing", Boolean.valueOf(zI && mt4Var != null));
                    ArrayList arrayList4 = new ArrayList();
                    for (int i62 = 0; i62 < i6; i62++) {
                        arrayList4.add(fq4.d((mt4) listM1.get(i62)));
                    }
                    y34Var.b(new w24(arrayList4), "queue");
                    return dj9.a;
                }
            }, "play.state", null).getBytes(charset);
            bytes2.getClass();
            int length = bytes2.length;
            final int i7 = 0;
            while (i7 < listM1.size()) {
                byte[] bytes3 = fq4.d((mt4) listM1.get(i7)).toString().getBytes(cx0.a);
                bytes3.getClass();
                length += bytes3.length + (i7 > 0 ? 1 : 0);
                if (length > i4) {
                    break;
                } else {
                    i7++;
                }
            }
            strB = fq4.b(2, new h13() { // from class: eq4
                @Override // defpackage.h13
                public final Object b(Object obj2) {
                    y34 y34Var = (y34) obj2;
                    gd7 gd7Var3 = fq4.a;
                    y34Var.getClass();
                    mt4 mt4Var = mt4VarQ2;
                    y34Var.b(mt4Var != null ? fq4.d(mt4Var) : u34.INSTANCE, "song");
                    long j4 = j3;
                    if (j4 < 0) {
                        j4 = 0;
                    }
                    s22.a0(y34Var, "pos", Long.valueOf(j4));
                    s22.Z(y34Var, "playing", Boolean.valueOf(zI && mt4Var != null));
                    ArrayList arrayList4 = new ArrayList();
                    for (int i62 = 0; i62 < i7; i62++) {
                        arrayList4.add(fq4.d((mt4) listM1.get(i62)));
                    }
                    y34Var.b(new w24(arrayList4), "queue");
                    return dj9.a;
                }
            }, "play.state", null);
        }
        if (ln4.g(strB)) {
            f = SystemClock.elapsedRealtime();
        }
    }

    public static void l() {
        bq bqVar = a;
        if (bqVar == null) {
            return;
        }
        yi8 yi8Var = j;
        ek1 ek1Var = null;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        ck1 ck1Var = bqVar.b;
        px1 px1Var = w32.a;
        j = rr5.Y(ck1Var, q55.a, null, new vl(2, ek1Var, (byte) 6), 2);
    }

    public static void m(el2 el2Var) {
        if (n) {
            n = false;
            cg6 cg6Var = o;
            cg6 cg6Var2 = p;
            o = null;
            p = null;
            if (el2Var == null || cg6Var == null || !tt3.o0(el2Var.d(), cg6Var2)) {
                return;
            }
            try {
                el2Var.b(cg6Var);
            } catch (Throwable unused) {
            }
        }
    }

    public static /* synthetic */ void n() {
        m(e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0236  */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v19, types: [ge2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void o(el2 el2Var, iq4 iq4Var) throws Throwable {
        Throwable th;
        Object objG;
        fc5 fc5VarC0;
        ?? arrayList;
        mt4 mt4Var = iq4Var.a;
        if (mt4Var == null) {
            return;
        }
        sj8 sj8Var = yf6.a;
        cj4 cj4Var = yf6.z;
        if (cj4Var == null || el2Var.m0() == -1) {
            return;
        }
        fc5 fc5VarA = el2Var.a();
        if (tt3.o0(fc5VarA != null ? fc5VarA.a : null, mt4Var.a)) {
            js4 js4Var = (js4) gs4.c.getValue();
            String str = js4Var != null ? js4Var.a : null;
            List listR = r(el2Var);
            ArrayList arrayList2 = new ArrayList(j81.r0(listR, 10));
            Iterator it = listR.iterator();
            while (it.hasNext()) {
                arrayList2.add(el2Var.M0(((Number) it.next()).intValue()));
            }
            ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                arrayList3.add(((fc5) obj).a);
            }
            List list = iq4Var.d;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : list) {
                if (!tt3.o0(((mt4) obj2).a, mt4Var.a)) {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = new ArrayList(j81.r0(arrayList4, 10));
            int size2 = arrayList4.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList4.get(i4);
                i4++;
                arrayList5.add(((mt4) obj3).a);
            }
            gs4 gs4Var = gs4.a;
            if (gs4.i((js4) gs4.b.getValue())) {
                int i5 = ((kp4) ln4.m.getValue()).a;
                List listM1 = i81.m1(arrayList3, i5);
                List listF0 = i81.F0(arrayList3, i5);
                HashSet hashSetQ1 = i81.q1(listM1);
                HashSet hashSetQ12 = i81.q1(arrayList5);
                if (arrayList5.isEmpty()) {
                    th = null;
                    arrayList = ge2.X;
                    arrayList5 = i81.b1(i81.b1(arrayList5, arrayList), listF0);
                } else {
                    int size3 = arrayList5.size();
                    int i6 = 0;
                    while (i6 < size3) {
                        Object obj4 = arrayList5.get(i6);
                        i6++;
                        th = null;
                        if (!hashSetQ1.contains((String) obj4)) {
                            if (arrayList5.size() >= i5) {
                                arrayList = new ArrayList();
                                for (Object obj5 : listM1) {
                                    if (!hashSetQ12.contains((String) obj5)) {
                                        arrayList.add(obj5);
                                    }
                                }
                            } else {
                                arrayList = ge2.X;
                            }
                            arrayList5 = i81.b1(i81.b1(arrayList5, arrayList), listF0);
                        }
                    }
                    th = null;
                    arrayList = ge2.X;
                    arrayList5 = i81.b1(i81.b1(arrayList5, arrayList), listF0);
                }
            } else {
                th = null;
            }
            if (arrayList5.equals(arrayList3)) {
                return;
            }
            int iMin = Math.min(arrayList3.size(), arrayList5.size());
            int i7 = 0;
            while (i7 < iMin && tt3.o0(arrayList3.get(i7), arrayList5.get(i7))) {
                i7++;
            }
            ArrayList arrayList6 = new ArrayList();
            int size4 = arrayList2.size();
            int i8 = 0;
            while (i8 < size4) {
                Object obj6 = arrayList2.get(i8);
                i8++;
                fc5 fc5Var = (fc5) obj6;
                fc5Var.getClass();
                if (f(fc5Var, str)) {
                    arrayList6.add(obj6);
                }
            }
            HashSet hashSet = new HashSet();
            int size5 = arrayList6.size();
            int i9 = 0;
            while (i9 < size5) {
                Object obj7 = arrayList6.get(i9);
                i9++;
                hashSet.add(((fc5) obj7).a);
            }
            boolean[] zArrL = f72.L(arrayList3, hashSet, arrayList5);
            HashMap map = new HashMap();
            int size6 = arrayList2.size();
            int i10 = 0;
            while (i10 < size6) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                obj8.getClass();
                fc5 fc5Var2 = (fc5) obj8;
                String str2 = fc5Var2.a;
                Object etVar = map.get(str2);
                if (etVar == null) {
                    etVar = new et();
                    map.put(str2, etVar);
                }
                ((et) etVar).addLast(fc5Var2);
            }
            int iG0 = r65.g0(j81.r0(arrayList4, 10));
            if (iG0 < 16) {
                iG0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
            int size7 = arrayList4.size();
            int i11 = 0;
            while (i11 < size7) {
                Object obj9 = arrayList4.get(i11);
                i11++;
                linkedHashMap.put(((mt4) obj9).a, obj9);
            }
            ArrayList arrayList7 = new ArrayList();
            int size8 = arrayList5.size();
            int i12 = 0;
            while (i12 < size8) {
                Object obj10 = arrayList5.get(i12);
                i12++;
                int i13 = i2 + 1;
                if (i2 < 0) {
                    r55.l0();
                    throw th;
                }
                String str3 = (String) obj10;
                et etVar2 = (et) map.get(str3);
                if (etVar2 == null) {
                    mt4 mt4Var2 = (mt4) linkedHashMap.get(str3);
                    if (mt4Var2 != null) {
                        fc5VarC0 = i52.c0(mt4Var2);
                        objG = g(fc5VarC0, str, zArrL[i2]);
                    } else {
                        objG = th;
                    }
                } else {
                    fc5VarC0 = (fc5) (etVar2.isEmpty() ? th : etVar2.removeFirst());
                    if (fc5VarC0 != null) {
                        objG = g(fc5VarC0, str, zArrL[i2]);
                    }
                }
                if (objG != null) {
                    arrayList7.add(objG);
                }
                i2 = i13;
            }
            g = SystemClock.elapsedRealtime() + 1500;
            cj4Var.u(new kq4(i7, arrayList7));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void p() {
        long jLongValue;
        boolean z;
        boolean z2;
        mt4 mt4Var;
        long j2;
        HashSet hashSet;
        long j3;
        Long lValueOf;
        boolean z3;
        Object on4Var;
        Integer num;
        el2 el2Var;
        gs4 gs4Var = gs4.a;
        js4 js4Var = (js4) gs4.c.getValue();
        if (js4Var == null) {
            return;
        }
        el2 el2VarE = e();
        if (el2VarE != null && (el2Var = c) != el2VarE) {
            kw3 kw3Var = w;
            if (el2Var != null) {
                el2Var.p0(kw3Var);
            }
            el2VarE.x(kw3Var);
            c = el2VarE;
        }
        el2 el2VarE2 = e();
        if (el2VarE2 == null) {
            return;
        }
        boolean zI = gs4.i(js4Var);
        bs4 bs4Var = bs4.X;
        if (zI) {
            boolean zI2 = i(el2VarE2);
            long j4 = f;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (zI2 && jElapsedRealtime - j4 >= 10000) {
                k();
            }
            sj8 sj8Var = gs4.k;
            sj8Var.getClass();
            sj8Var.n(null, bs4Var);
            return;
        }
        sj8 sj8Var2 = gs4.e;
        iq4 iq4Var = (iq4) sj8Var2.getValue();
        sj8 sj8Var3 = gs4.j;
        b(js4Var, iq4Var, ((Boolean) sj8Var3.getValue()).booleanValue());
        iq4 iq4Var2 = (iq4) sj8Var2.getValue();
        boolean zBooleanValue = ((Boolean) sj8Var3.getValue()).booleanValue();
        mt4 mt4Var2 = iq4Var2 != null ? iq4Var2.a : null;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        if (el2VarE2.s() && el2VarE2.i() == 2) {
            long j5 = u;
            Long lValueOf2 = Long.valueOf(j5);
            if (j5 <= 0) {
                lValueOf2 = null;
            }
            jLongValue = lValueOf2 != null ? lValueOf2.longValue() : jElapsedRealtime2;
        } else {
            jLongValue = 0;
        }
        u = jLongValue;
        HashSet hashSet2 = d;
        if (mt4Var2 != null) {
            String str = mt4Var2.a;
            fc5 fc5VarA = el2VarE2.a();
            z = tt3.o0(fc5VarA != null ? fc5VarA.a : null, str) && !hashSet2.contains(str);
        }
        if (zBooleanValue && z && iq4Var2 != null && (z3 = iq4Var2.c) && el2VarE2.s()) {
            j2 = 0;
            if (el2VarE2.i() == 3) {
                ln4 ln4Var = ln4.a;
                long jH = ln4.h();
                j3 = 700;
                long j6 = iq4Var2.b;
                if (j6 < 0) {
                    j6 = 0;
                }
                if (z3) {
                    mt4Var = mt4Var2;
                    long j7 = jH - iq4Var2.e;
                    if (j7 < 0) {
                        j7 = 0;
                    }
                    j6 += j7;
                } else {
                    mt4Var = mt4Var2;
                }
                mt4 mt4Var3 = iq4Var2.a;
                if (mt4Var3 != null && (num = mt4Var3.e) != null) {
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                    if (num != null) {
                        long jIntValue = num.intValue() * 1000;
                        if (j6 > jIntValue) {
                            j6 = jIntValue;
                        }
                    }
                }
                long jK0 = el2VarE2.K0() - j6;
                lValueOf = Long.valueOf(jK0);
                boolean z4 = n;
                boolean z5 = jElapsedRealtime2 - e >= 4000;
                hashSet = hashSet2;
                long jAbs = Math.abs(jK0);
                pn4 pn4Var = pn4.a;
                z2 = zBooleanValue;
                nn4 nn4Var = nn4.a;
                if (jAbs > 700 && z5) {
                    on4Var = pn4Var;
                } else if ((z4 || jAbs >= 40) && jAbs > 20) {
                    float fA = v62.A(Math.round(v62.A((jAbs * 0.03f) / 100.0f, 0.005f, 0.03f) / 0.005f) * 0.005f, 0.005f, 0.03f);
                    on4Var = new on4(jK0 > 0 ? 1.0f - fA : 1.0f + fA);
                } else {
                    on4Var = nn4Var;
                }
                if (on4Var.equals(nn4Var)) {
                    m(el2VarE2);
                } else if (on4Var instanceof on4) {
                    float f2 = ((on4) on4Var).a;
                    cg6 cg6VarD = el2VarE2.d();
                    cg6VarD.getClass();
                    if (!n || !tt3.o0(p, cg6VarD)) {
                        o = cg6VarD;
                    }
                    n = true;
                    cg6 cg6Var = o;
                    if (cg6Var == null) {
                        cg6Var = cg6VarD;
                    }
                    cg6 cg6Var2 = new cg6(v62.A(cg6Var.a * f2, 0.25f, 4.0f), cg6Var.b);
                    if (Math.abs(cg6VarD.a - cg6Var2.a) >= 0.001f) {
                        el2VarE2.b(cg6Var2);
                    }
                    p = el2VarE2.d();
                } else if (!on4Var.equals(pn4Var)) {
                    k91.d();
                    return;
                } else {
                    g = 1500 + jElapsedRealtime2;
                    j(el2VarE2, j6, true);
                }
                sj8 sj8Var4 = gs4.k;
                if (mt4Var == null) {
                    if (hashSet.contains(mt4Var.a)) {
                        bs4Var = bs4.Z;
                    } else if (z2 && iq4Var2 != null && iq4Var2.c) {
                        long j8 = u;
                        if ((j8 > j2 ? jElapsedRealtime2 - j8 : j2) >= j3 || (lValueOf != null && lValueOf.longValue() < -700)) {
                            bs4Var = bs4.Y;
                        }
                    }
                }
                sj8Var4.getClass();
                sj8Var4.n(null, bs4Var);
            }
            z2 = zBooleanValue;
            mt4Var = mt4Var2;
        } else {
            z2 = zBooleanValue;
            mt4Var = mt4Var2;
            j2 = 0;
        }
        hashSet = hashSet2;
        j3 = 700;
        m(el2VarE2);
        lValueOf = null;
        sj8 sj8Var42 = gs4.k;
        if (mt4Var == null) {
        }
        sj8Var42.getClass();
        sj8Var42.n(null, bs4Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mt4 q(fc5 fc5Var) {
        Collection collectionS0;
        String string;
        String string2;
        wc5 wc5Var = fc5Var.d;
        wc5Var.getClass();
        Bundle bundle = wc5Var.J;
        if (bundle == null || (string2 = bundle.getString("artist_names")) == null) {
            CharSequence charSequence = wc5Var.b;
            collectionS0 = (charSequence == null || (string = charSequence.toString()) == null) ? null : rp8.s0(string, new String[]{", "}, 6);
            if (collectionS0 == null) {
                collectionS0 = ge2.X;
            }
        } else {
            List listR0 = rp8.r0(string2, new char[]{31});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listR0) {
                if (!rp8.e0((String) obj)) {
                    arrayList.add(obj);
                }
            }
            boolean zIsEmpty = arrayList.isEmpty();
            collectionS0 = arrayList;
            if (zIsEmpty) {
                collectionS0 = null;
            }
            if (collectionS0 == null) {
            }
        }
        gd7 gd7Var = fq4.a;
        String str = fc5Var.a;
        str.getClass();
        CharSequence charSequence2 = wc5Var.a;
        String string3 = charSequence2 != null ? charSequence2.toString() : null;
        if (string3 == null) {
            string3 = "";
        }
        ArrayList arrayList2 = new ArrayList(j81.r0(collectionS0, 10));
        Iterator it = collectionS0.iterator();
        while (it.hasNext()) {
            arrayList2.add(rp8.n0((String) it.next(), " - Topic"));
        }
        Uri uri = wc5Var.n;
        return fq4.c(str, string3, arrayList2, uri != null ? uri.toString() : null, n72.A(fc5Var));
    }

    public static List r(el2 el2Var) {
        List listH = h(el2Var);
        int iIndexOf = listH.indexOf(Integer.valueOf(el2Var.m0()));
        return iIndexOf < 0 ? ge2.X : i81.s1(listH.subList(iIndexOf + 1, listH.size()));
    }

    public static void s() {
        h = SystemClock.elapsedRealtime() + 3000;
        l();
    }
}

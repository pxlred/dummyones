package defpackage;

import android.util.Log;
import com.auvalys.music.core.db.AuvalysDatabase;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class il6 {
    public static final il6 a = new il6();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    public static void b(bq bqVar, h13 h13Var) {
        rr5.Y(bqVar.b, null, null, new wk6(h13Var, null, (byte) 0), 3);
    }

    public static /* synthetic */ Object d(bq bqVar, String str, boolean z, List list, String str2, vt8 vt8Var, int i) {
        if ((i & 8) != 0) {
            list = ge2.X;
        }
        List list2 = list;
        if ((i & 16) != 0) {
            str2 = null;
        }
        return a.c(bqVar, str, z, list2, str2, null, vt8Var);
    }

    public static File e(String str) {
        if (str == null || !zp8.N(str, "file://", false)) {
            return null;
        }
        return new File(rp8.m0(str, "file://"));
    }

    public static boolean i(String str) {
        str.getClass();
        Long l = (Long) b.get(str);
        return (l != null ? l.longValue() : 0L) > System.currentTimeMillis();
    }

    public static void j(String str) {
        b.put(str, Long.valueOf(System.currentTimeMillis() + 3000));
    }

    public static String m() {
        return "local:" + UUID.randomUUID();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01cd A[LOOP:1: B:70:0x01cb->B:71:0x01cd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(bq bqVar, String str, List list, boolean z, fk1 fk1Var) {
        tk6 tk6Var;
        List list2;
        String str2;
        boolean z2;
        tj6 tj6Var;
        bq bqVar2;
        ad7 ad7Var;
        boolean z3;
        fk6 fk6Var;
        tj6 tj6Var2;
        tj6 tj6Var3;
        fk6 fk6Var2;
        ad7 ad7Var2;
        String str3;
        bq bqVar3;
        ad7 ad7Var3;
        int size;
        int i;
        String str4;
        ArrayList arrayList;
        int size2;
        if (fk1Var instanceof tk6) {
            tk6Var = (tk6) fk1Var;
            int i2 = tk6Var.q0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tk6Var.q0 = i2 - Integer.MIN_VALUE;
            } else {
                tk6Var = new tk6(this, fk1Var);
            }
        }
        Object obj = tk6Var.o0;
        int i3 = tk6Var.q0;
        int i4 = 0;
        Object obj2 = jm1.X;
        if (i3 == 0) {
            x32.R(obj);
            tj6 tj6VarW = bqVar.a().w();
            tk6Var.h0 = bqVar;
            tk6Var.i0 = str;
            list2 = list;
            tk6Var.j0 = list2;
            tk6Var.k0 = tj6VarW;
            tk6Var.n0 = z;
            tk6Var.q0 = 1;
            Object objF = tj6VarW.f(str, tk6Var);
            if (objF != obj2) {
                str2 = str;
                z2 = z;
                tj6Var = tj6VarW;
                obj = objF;
                bqVar2 = bqVar;
            }
            return obj2;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ad7Var3 = tk6Var.m0;
                fk6Var = tk6Var.l0;
                str3 = tk6Var.i0;
                bqVar3 = tk6Var.h0;
                x32.R(obj);
                str4 = fk6Var.e;
                Iterable iterable = (Iterable) ad7Var3.X;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : iterable) {
                    if (!n72.I((xb8) obj3)) {
                        arrayList2.add(obj3);
                    }
                }
                arrayList = new ArrayList(j81.r0(arrayList2, 10));
                size2 = arrayList2.size();
                while (i4 < size2) {
                    Object obj4 = arrayList2.get(i4);
                    i4++;
                    arrayList.add(((xb8) obj4).a);
                }
                if (str4 != null && fk6Var.f && !arrayList.isEmpty()) {
                    j(str3);
                    bq bqVar4 = bqVar3;
                    b(bqVar4, new vk6(arrayList, str3, bqVar4, str4, null));
                }
                return new Integer(((List) ad7Var3.X).size());
            }
            z3 = tk6Var.n0;
            ad7Var2 = tk6Var.m0;
            fk6Var2 = tk6Var.l0;
            tj6Var3 = tk6Var.k0;
            list2 = tk6Var.j0;
            str2 = tk6Var.i0;
            bqVar2 = tk6Var.h0;
            x32.R(obj);
            Set set = (Set) obj;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj5 : list2) {
                if (!set.contains(((xb8) obj5).a)) {
                    arrayList3.add(obj5);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList4 = new ArrayList();
            size = arrayList3.size();
            i = 0;
            while (i < size) {
                Object obj6 = arrayList3.get(i);
                i++;
                if (hashSet.add(((xb8) obj6).a)) {
                    arrayList4.add(obj6);
                }
            }
            ad7Var2.X = arrayList4;
            ad7Var = ad7Var2;
            fk6Var = fk6Var2;
            tj6Var2 = tj6Var3;
            String str5 = str2;
            if (((List) ad7Var.X).isEmpty()) {
                return new Integer(0);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z4 = bqVar2.e.T0(ce4.y) == na.X;
            AuvalysDatabase auvalysDatabaseA = bqVar2.a();
            uk6 uk6Var = new uk6(tj6Var2, str5, ad7Var, z4, jCurrentTimeMillis, bqVar2, null);
            str3 = str5;
            tk6Var.h0 = bqVar2;
            tk6Var.i0 = str3;
            tk6Var.j0 = null;
            tk6Var.k0 = null;
            tk6Var.l0 = fk6Var;
            tk6Var.m0 = ad7Var;
            tk6Var.n0 = z3;
            tk6Var.q0 = 3;
            if (mj7.T0(auvalysDatabaseA, uk6Var, tk6Var) != obj2) {
                bqVar3 = bqVar2;
                ad7Var3 = ad7Var;
                str4 = fk6Var.e;
                Iterable iterable2 = (Iterable) ad7Var3.X;
                ArrayList arrayList22 = new ArrayList();
                while (r5.hasNext()) {
                }
                arrayList = new ArrayList(j81.r0(arrayList22, 10));
                size2 = arrayList22.size();
                while (i4 < size2) {
                }
                if (str4 != null) {
                    j(str3);
                    bq bqVar42 = bqVar3;
                    b(bqVar42, new vk6(arrayList, str3, bqVar42, str4, null));
                }
                return new Integer(((List) ad7Var3.X).size());
            }
            return obj2;
        }
        z2 = tk6Var.n0;
        tj6Var = tk6Var.k0;
        list2 = tk6Var.j0;
        str2 = tk6Var.i0;
        bqVar2 = tk6Var.h0;
        x32.R(obj);
        fk6 fk6Var3 = (fk6) obj;
        if (fk6Var3 == null) {
            return new Integer(0);
        }
        ad7Var = new ad7();
        ad7Var.X = list2;
        if (z2) {
            ArrayList arrayList5 = new ArrayList(j81.r0(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList5.add(((xb8) it.next()).a);
            }
            tk6Var.h0 = bqVar2;
            tk6Var.i0 = str2;
            tk6Var.j0 = list2;
            tk6Var.k0 = tj6Var;
            tk6Var.l0 = fk6Var3;
            tk6Var.m0 = ad7Var;
            tk6Var.n0 = z2;
            tk6Var.q0 = 2;
            Object objG = g(bqVar2, str2, arrayList5, tk6Var);
            if (objG != obj2) {
                tj6Var3 = tj6Var;
                fk6Var2 = fk6Var3;
                obj = objG;
                z3 = z2;
                ad7Var2 = ad7Var;
                Set set2 = (Set) obj;
                ArrayList arrayList32 = new ArrayList();
                while (r7.hasNext()) {
                }
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList42 = new ArrayList();
                size = arrayList32.size();
                i = 0;
                while (i < size) {
                }
                ad7Var2.X = arrayList42;
                ad7Var = ad7Var2;
                fk6Var = fk6Var2;
                tj6Var2 = tj6Var3;
                String str52 = str2;
                if (((List) ad7Var.X).isEmpty()) {
                }
            }
            return obj2;
        }
        z3 = z2;
        fk6Var = fk6Var3;
        tj6Var2 = tj6Var;
        String str522 = str2;
        if (((List) ad7Var.X).isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(bq bqVar, String str, boolean z, List list, String str2, String str3, fk1 fk1Var) {
        xk6 xk6Var;
        String str4;
        List list2;
        String str5;
        String str6;
        long j;
        bq bqVar2;
        String str7;
        int i;
        bq bqVar3;
        List list3;
        String str8;
        long j2;
        String str9;
        bq bqVar4;
        String str10;
        String str11;
        AuvalysDatabase auvalysDatabaseA;
        lw4 lw4Var;
        List list4;
        bq bqVar5;
        long j3;
        String str12;
        boolean z2;
        int i2;
        Iterator it;
        int i3;
        String str13;
        boolean z3 = z;
        if (fk1Var instanceof xk6) {
            xk6Var = (xk6) fk1Var;
            int i4 = xk6Var.t0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                xk6Var.t0 = i4 - Integer.MIN_VALUE;
            } else {
                xk6Var = new xk6(this, fk1Var);
            }
        }
        Object objE = xk6Var.r0;
        Object obj = jm1.X;
        int i5 = xk6Var.t0;
        ek1 ek1Var = null;
        if (i5 == 0) {
            x32.R(objE);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!z3) {
                str4 = str;
                list2 = list;
                str5 = str2;
                str6 = str3;
                j = jCurrentTimeMillis;
                bqVar2 = bqVar;
                str7 = null;
                i = 0;
                String strM = m();
                fk6 fk6Var = new fk6(strM, rp8.D0(str4).toString(), null, str6, str7, true, false, j, j, str5, null, 1092);
                str11 = str7;
                tj6 tj6VarW = bqVar2.a().w();
                auvalysDatabaseA = bqVar2.a();
                long j4 = j;
                lw4Var = new lw4(tj6VarW, fk6Var, list2, bqVar2, j4, strM, null);
                list4 = list2;
                bqVar5 = bqVar2;
                j3 = j4;
                str12 = strM;
                xk6Var.h0 = bqVar5;
                xk6Var.i0 = null;
                xk6Var.j0 = list4;
                xk6Var.k0 = null;
                xk6Var.l0 = null;
                xk6Var.m0 = str11;
                xk6Var.n0 = str12;
                xk6Var.o0 = z3;
                xk6Var.p0 = j3;
                xk6Var.q0 = i;
                xk6Var.t0 = 2;
                if (mj7.T0(auvalysDatabaseA, lw4Var, xk6Var) != obj) {
                }
                return obj;
            }
            v2a v2aVar = sd0.s;
            v2a v2aVar2 = (v2aVar == null || !v2aVar.d()) ? null : v2aVar;
            if (v2aVar2 == null) {
                str4 = str;
                list3 = list;
                str8 = str2;
                j2 = jCurrentTimeMillis;
                bqVar4 = bqVar;
                str10 = null;
                str9 = str3;
                i = str10 != null ? 1 : 0;
                str7 = str10;
                str6 = str9;
                bqVar2 = bqVar4;
                j = j2;
                str5 = str8;
                list2 = list3;
                String strM2 = m();
                fk6 fk6Var2 = new fk6(strM2, rp8.D0(str4).toString(), null, str6, str7, true, false, j, j, str5, null, 1092);
                str11 = str7;
                tj6 tj6VarW2 = bqVar2.a().w();
                auvalysDatabaseA = bqVar2.a();
                long j42 = j;
                lw4Var = new lw4(tj6VarW2, fk6Var2, list2, bqVar2, j42, strM2, null);
                list4 = list2;
                bqVar5 = bqVar2;
                j3 = j42;
                str12 = strM2;
                xk6Var.h0 = bqVar5;
                xk6Var.i0 = null;
                xk6Var.j0 = list4;
                xk6Var.k0 = null;
                xk6Var.l0 = null;
                xk6Var.m0 = str11;
                xk6Var.n0 = str12;
                xk6Var.o0 = z3;
                xk6Var.p0 = j3;
                xk6Var.q0 = i;
                xk6Var.t0 = 2;
                if (mj7.T0(auvalysDatabaseA, lw4Var, xk6Var) != obj) {
                    z2 = z3;
                    i2 = i;
                    if (str11 != null) {
                        it = list4.iterator();
                        while (it.hasNext()) {
                        }
                    }
                    return new sk6(str12, i2 != 0);
                }
                return obj;
            }
            try {
                String string = rp8.D0(str).toString();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (!n72.I((xb8) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj3 = arrayList.get(i6);
                    i6++;
                    arrayList2.add(((xb8) obj3).a);
                }
                bqVar3 = bqVar;
                try {
                    xk6Var.h0 = bqVar3;
                    xk6Var.i0 = str;
                    xk6Var.j0 = list;
                    xk6Var.k0 = str2;
                    xk6Var.l0 = str3;
                    xk6Var.m0 = null;
                    xk6Var.o0 = z3;
                    xk6Var.p0 = jCurrentTimeMillis;
                    xk6Var.q0 = 0;
                    xk6Var.t0 = 1;
                    objE = v2aVar2.e(xk6Var, new cm2(v2aVar2, string, arrayList2, ek1Var, (byte) 7), null, "create playlist");
                    if (objE != obj) {
                        str4 = str;
                        list3 = list;
                        str8 = str2;
                        j2 = jCurrentTimeMillis;
                        bqVar4 = bqVar3;
                        str9 = str3;
                    }
                } catch (Exception e) {
                    e = e;
                    str4 = str;
                    list3 = list;
                    str8 = str2;
                    j2 = jCurrentTimeMillis;
                    str9 = str3;
                    Log.w("AuvalysPlaylists", "creating playlist on YouTube failed", e);
                    bqVar4 = bqVar3;
                    str10 = null;
                    if (str10 != null) {
                    }
                    str7 = str10;
                    str6 = str9;
                    bqVar2 = bqVar4;
                    j = j2;
                    str5 = str8;
                    list2 = list3;
                    String strM22 = m();
                    fk6 fk6Var22 = new fk6(strM22, rp8.D0(str4).toString(), null, str6, str7, true, false, j, j, str5, null, 1092);
                    str11 = str7;
                    tj6 tj6VarW22 = bqVar2.a().w();
                    auvalysDatabaseA = bqVar2.a();
                    long j422 = j;
                    lw4Var = new lw4(tj6VarW22, fk6Var22, list2, bqVar2, j422, strM22, null);
                    list4 = list2;
                    bqVar5 = bqVar2;
                    j3 = j422;
                    str12 = strM22;
                    xk6Var.h0 = bqVar5;
                    xk6Var.i0 = null;
                    xk6Var.j0 = list4;
                    xk6Var.k0 = null;
                    xk6Var.l0 = null;
                    xk6Var.m0 = str11;
                    xk6Var.n0 = str12;
                    xk6Var.o0 = z3;
                    xk6Var.p0 = j3;
                    xk6Var.q0 = i;
                    xk6Var.t0 = 2;
                    if (mj7.T0(auvalysDatabaseA, lw4Var, xk6Var) != obj) {
                    }
                    return obj;
                }
            } catch (Exception e2) {
                e = e2;
                bqVar3 = bqVar;
            }
            return obj;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = xk6Var.q0;
                str13 = xk6Var.n0;
                x32.R(objE);
                str12 = str13;
                i2 = i3;
                return new sk6(str12, i2 != 0);
            }
            i2 = xk6Var.q0;
            j3 = xk6Var.p0;
            boolean z4 = xk6Var.o0;
            String str14 = xk6Var.n0;
            str11 = xk6Var.m0;
            list4 = xk6Var.j0;
            bqVar5 = xk6Var.h0;
            x32.R(objE);
            z2 = z4;
            str12 = str14;
            if (str11 != null && (list4 == null || !list4.isEmpty())) {
                it = list4.iterator();
                while (it.hasNext()) {
                    if (!n72.I((xb8) it.next())) {
                        xk6Var.h0 = null;
                        xk6Var.i0 = null;
                        xk6Var.j0 = null;
                        xk6Var.k0 = null;
                        xk6Var.l0 = null;
                        xk6Var.m0 = null;
                        xk6Var.n0 = str12;
                        xk6Var.o0 = z2;
                        xk6Var.p0 = j3;
                        xk6Var.q0 = i2;
                        xk6Var.t0 = 3;
                        if (n(bqVar5, str12, str11, xk6Var) != obj) {
                            i3 = i2;
                            str13 = str12;
                            str12 = str13;
                            i2 = i3;
                        }
                        return obj;
                    }
                }
            }
            return new sk6(str12, i2 != 0);
        }
        j2 = xk6Var.p0;
        z3 = xk6Var.o0;
        str9 = xk6Var.l0;
        str8 = xk6Var.k0;
        list3 = xk6Var.j0;
        str4 = xk6Var.i0;
        bqVar4 = xk6Var.h0;
        try {
            x32.R(objE);
        } catch (Exception e3) {
            e = e3;
            bqVar3 = bqVar4;
            Log.w("AuvalysPlaylists", "creating playlist on YouTube failed", e);
            bqVar4 = bqVar3;
            str10 = null;
            if (str10 != null) {
            }
            str7 = str10;
            str6 = str9;
            bqVar2 = bqVar4;
            j = j2;
            str5 = str8;
            list2 = list3;
            String strM222 = m();
            fk6 fk6Var222 = new fk6(strM222, rp8.D0(str4).toString(), null, str6, str7, true, false, j, j, str5, null, 1092);
            str11 = str7;
            tj6 tj6VarW222 = bqVar2.a().w();
            auvalysDatabaseA = bqVar2.a();
            long j4222 = j;
            lw4Var = new lw4(tj6VarW222, fk6Var222, list2, bqVar2, j4222, strM222, null);
            list4 = list2;
            bqVar5 = bqVar2;
            j3 = j4222;
            str12 = strM222;
            xk6Var.h0 = bqVar5;
            xk6Var.i0 = null;
            xk6Var.j0 = list4;
            xk6Var.k0 = null;
            xk6Var.l0 = null;
            xk6Var.m0 = str11;
            xk6Var.n0 = str12;
            xk6Var.o0 = z3;
            xk6Var.p0 = j3;
            xk6Var.q0 = i;
            xk6Var.t0 = 2;
            if (mj7.T0(auvalysDatabaseA, lw4Var, xk6Var) != obj) {
            }
            return obj;
        }
        str10 = (String) objE;
        if (str10 != null) {
        }
        str7 = str10;
        str6 = str9;
        bqVar2 = bqVar4;
        j = j2;
        str5 = str8;
        list2 = list3;
        String strM2222 = m();
        fk6 fk6Var2222 = new fk6(strM2222, rp8.D0(str4).toString(), null, str6, str7, true, false, j, j, str5, null, 1092);
        str11 = str7;
        tj6 tj6VarW2222 = bqVar2.a().w();
        auvalysDatabaseA = bqVar2.a();
        long j42222 = j;
        lw4Var = new lw4(tj6VarW2222, fk6Var2222, list2, bqVar2, j42222, strM2222, null);
        list4 = list2;
        bqVar5 = bqVar2;
        j3 = j42222;
        str12 = strM2222;
        xk6Var.h0 = bqVar5;
        xk6Var.i0 = null;
        xk6Var.j0 = list4;
        xk6Var.k0 = null;
        xk6Var.l0 = null;
        xk6Var.m0 = str11;
        xk6Var.n0 = str12;
        xk6Var.o0 = z3;
        xk6Var.p0 = j3;
        xk6Var.q0 = i;
        xk6Var.t0 = 2;
        if (mj7.T0(auvalysDatabaseA, lw4Var, xk6Var) != obj) {
        }
        return obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(bq bqVar, String str, fk1 fk1Var) {
        yk6 yk6Var;
        String str2;
        tj6 tj6Var;
        bq bqVar2;
        bq bqVar3;
        fk6 fk6Var;
        File fileE;
        String str3;
        if (fk1Var instanceof yk6) {
            yk6Var = (yk6) fk1Var;
            int i = yk6Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                yk6Var.n0 = i - Integer.MIN_VALUE;
            } else {
                yk6Var = new yk6(this, fk1Var);
            }
        }
        Object obj = yk6Var.l0;
        int i2 = yk6Var.n0;
        ek1 ek1Var = null;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            tj6 tj6VarW = bqVar.a().w();
            yk6Var.h0 = bqVar;
            yk6Var.i0 = str;
            yk6Var.j0 = tj6VarW;
            yk6Var.n0 = 1;
            Object objF = tj6VarW.f(str, yk6Var);
            if (objF != jm1Var) {
                str2 = str;
                tj6Var = tj6VarW;
                bqVar2 = bqVar;
                obj = objF;
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fk6Var = yk6Var.k0;
            bqVar3 = yk6Var.h0;
            x32.R(obj);
            fileE = e(fk6Var.d);
            if (fileE != null) {
                fileE.delete();
            }
            str3 = fk6Var.e;
            if (str3 != null) {
                b(bqVar3, new kd(fk6Var, str3, ek1Var, (byte) 5));
                return dj9Var;
            }
            return dj9Var;
        }
        tj6 tj6Var2 = yk6Var.j0;
        String str4 = yk6Var.i0;
        bq bqVar4 = yk6Var.h0;
        x32.R(obj);
        tj6Var = tj6Var2;
        str2 = str4;
        bqVar2 = bqVar4;
        fk6 fk6Var2 = (fk6) obj;
        if (fk6Var2 != null) {
            AuvalysDatabase auvalysDatabaseA = bqVar2.a();
            f10 f10Var = new f10((byte) 6, null, tj6Var, bqVar2, fk6Var2, str2);
            yk6Var.h0 = bqVar2;
            yk6Var.i0 = null;
            yk6Var.j0 = null;
            yk6Var.k0 = fk6Var2;
            yk6Var.n0 = 2;
            if (mj7.T0(auvalysDatabaseA, f10Var, yk6Var) != jm1Var) {
                bqVar3 = bqVar2;
                fk6Var = fk6Var2;
                fileE = e(fk6Var.d);
                if (fileE != null) {
                }
                str3 = fk6Var.e;
                if (str3 != null) {
                }
            }
            return jm1Var;
        }
        return dj9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(bq bqVar, String str, ArrayList arrayList, fk1 fk1Var) {
        zk6 zk6Var;
        if (fk1Var instanceof zk6) {
            zk6Var = (zk6) fk1Var;
            int i = zk6Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                zk6Var.j0 = i - Integer.MIN_VALUE;
            } else {
                zk6Var = new zk6(this, fk1Var);
            }
        }
        Object objP = zk6Var.h0;
        int i2 = zk6Var.j0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(objP);
            List listE0 = i81.E0(arrayList);
            y62 y62Var = new y62(bqVar, str, ek1Var, (byte) 2);
            zk6Var.j0 = 1;
            objP = n72.p(listE0, 500, y62Var, zk6Var);
            Object obj = jm1.X;
            if (objP == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objP);
        }
        return i81.x1((Iterable) objP);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b5, code lost:
    
        if (r10 == r13) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00b5 -> B:43:0x00b8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, String str2, fk1 fk1Var) {
        al6 al6Var;
        int i;
        v2a v2aVar;
        String str3;
        int i2;
        int i3;
        String str4;
        String str5;
        v2a v2aVar2;
        Object obj;
        int i4;
        int i5;
        String str6;
        String str7;
        g76 g76Var;
        Object objPrevious;
        if (fk1Var instanceof al6) {
            al6Var = (al6) fk1Var;
            int i6 = al6Var.p0;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                al6Var.p0 = i6 - Integer.MIN_VALUE;
            } else {
                al6Var = new al6(this, fk1Var);
            }
        }
        Object objE = al6Var.n0;
        jm1 jm1Var = jm1.X;
        int i7 = al6Var.p0;
        byte b2 = 1;
        ek1 ek1Var = null;
        if (i7 == 0) {
            x32.R(objE);
            v2a v2aVar3 = sd0.s;
            if (v2aVar3 == null || !v2aVar3.d()) {
                v2aVar3 = null;
            }
            if (v2aVar3 == null) {
                v2aVar3 = null;
            }
            if (v2aVar3 != null) {
                i = 3;
                v2aVar = v2aVar3;
                str3 = str;
                i2 = 0;
                if (i2 < i) {
                }
            }
            return null;
        }
        if (i7 != 1) {
            if (i7 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = al6Var.l0;
            i3 = al6Var.k0;
            v2aVar2 = al6Var.j0;
            str5 = al6Var.i0;
            str4 = al6Var.h0;
            try {
                x32.R(objE);
            } catch (Throwable th) {
                Object tg7Var = new tg7(th);
                v2a v2aVar4 = v2aVar2;
                i = i3;
                str2 = str5;
                v2aVar = v2aVar4;
                obj = tg7Var;
            }
            obj = (List) objE;
            v2a v2aVar5 = v2aVar2;
            i = i3;
            str2 = str5;
            v2aVar = v2aVar5;
            if (obj instanceof tg7) {
                obj = null;
            }
            List list = (List) obj;
            if (list != null) {
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    if (tt3.o0(((g76) objPrevious).X, str2)) {
                        break;
                    }
                }
                g76Var = (g76) objPrevious;
            } else {
                g76Var = null;
            }
            if (g76Var != null) {
                return g76Var.Y;
            }
            i2++;
            str3 = str4;
            if (i2 < i) {
                if (i2 > 0) {
                    al6Var.h0 = str3;
                    al6Var.i0 = str2;
                    al6Var.j0 = v2aVar;
                    al6Var.k0 = i;
                    al6Var.l0 = i2;
                    al6Var.m0 = i2;
                    al6Var.p0 = 1;
                    if (s38.z0(2000L, al6Var) != jm1Var) {
                        str6 = str3;
                        str7 = str2;
                        i5 = i2;
                        i4 = i2;
                        i2 = i5;
                        i3 = i;
                        v2aVar2 = v2aVar;
                        str5 = str7;
                        str4 = str6;
                        al6Var.h0 = str4;
                        al6Var.i0 = str5;
                        al6Var.j0 = v2aVar2;
                        al6Var.k0 = i3;
                        al6Var.l0 = i2;
                        al6Var.m0 = i4;
                        al6Var.p0 = 2;
                        v2aVar2.getClass();
                        objE = v2aVar2.e(al6Var, new m2a(v2aVar2, str4, ek1Var, b2), ge2.X, "playlist entries");
                    }
                    return jm1Var;
                }
                v2a v2aVar6 = v2aVar;
                str5 = str2;
                i3 = i;
                v2aVar2 = v2aVar6;
                str4 = str3;
                i4 = i2;
                al6Var.h0 = str4;
                al6Var.i0 = str5;
                al6Var.j0 = v2aVar2;
                al6Var.k0 = i3;
                al6Var.l0 = i2;
                al6Var.m0 = i4;
                al6Var.p0 = 2;
                v2aVar2.getClass();
                objE = v2aVar2.e(al6Var, new m2a(v2aVar2, str4, ek1Var, b2), ge2.X, "playlist entries");
            }
            return null;
        }
        i2 = al6Var.m0;
        i5 = al6Var.l0;
        i = al6Var.k0;
        v2aVar = al6Var.j0;
        str7 = al6Var.i0;
        str6 = al6Var.h0;
        x32.R(objE);
        i4 = i2;
        i2 = i5;
        i3 = i;
        v2aVar2 = v2aVar;
        str5 = str7;
        str4 = str6;
        al6Var.h0 = str4;
        al6Var.i0 = str5;
        al6Var.j0 = v2aVar2;
        al6Var.k0 = i3;
        al6Var.l0 = i2;
        al6Var.m0 = i4;
        al6Var.p0 = 2;
        v2aVar2.getClass();
        objE = v2aVar2.e(al6Var, new m2a(v2aVar2, str4, ek1Var, b2), ge2.X, "playlist entries");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(bq bqVar, ArrayList arrayList, long j, fk1 fk1Var) {
        bl6 bl6Var;
        long j2;
        Iterator it;
        if (fk1Var instanceof bl6) {
            bl6Var = (bl6) fk1Var;
            int i = bl6Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                bl6Var.m0 = i - Integer.MIN_VALUE;
            } else {
                bl6Var = new bl6(this, fk1Var);
            }
        }
        Object obj = bl6Var.k0;
        int i2 = bl6Var.m0;
        if (i2 == 0) {
            x32.R(obj);
            j2 = j;
            it = i81.C0(i81.E0(arrayList), 500).iterator();
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j3 = bl6Var.j0;
            it = bl6Var.i0;
            bq bqVar2 = bl6Var.h0;
            x32.R(obj);
            bqVar = bqVar2;
            j2 = j3;
        }
        while (it.hasNext()) {
            List list = (List) it.next();
            vb8 vb8VarA = bqVar.a().A();
            bl6Var.h0 = bqVar;
            bl6Var.i0 = it;
            bl6Var.j0 = j2;
            bl6Var.m0 = 1;
            Object objA = vb8VarA.a(list, j2, bl6Var);
            jm1 jm1Var = jm1.X;
            if (objA == jm1Var) {
                return jm1Var;
            }
        }
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(bq bqVar, String str, int i, int i2, fk1 fk1Var) {
        cl6 cl6Var;
        bq bqVar2;
        String str2;
        int i3;
        tj6 tj6Var;
        fk6 fk6Var;
        ad7 ad7Var;
        ad7 ad7Var2;
        bq bqVar3;
        String str3;
        jm6 jm6Var;
        String str4;
        String str5;
        int i4 = i;
        if (fk1Var instanceof cl6) {
            cl6Var = (cl6) fk1Var;
            int i5 = cl6Var.r0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                cl6Var.r0 = i5 - Integer.MIN_VALUE;
            } else {
                cl6Var = new cl6(this, fk1Var);
            }
        }
        Object obj = cl6Var.p0;
        int i6 = cl6Var.r0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i6 == 0) {
            x32.R(obj);
            if (i4 != i2) {
                tj6 tj6VarW = bqVar.a().w();
                bqVar2 = bqVar;
                cl6Var.h0 = bqVar2;
                cl6Var.i0 = str;
                cl6Var.j0 = tj6VarW;
                cl6Var.n0 = i4;
                cl6Var.o0 = i2;
                cl6Var.r0 = 1;
                Object objF = tj6VarW.f(str, cl6Var);
                if (objF != jm1Var) {
                    str2 = str;
                    i3 = i2;
                    tj6Var = tj6VarW;
                    obj = objF;
                }
                return jm1Var;
            }
            return dj9Var;
        }
        if (i6 != 1) {
            if (i6 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ad7Var = cl6Var.m0;
            ad7Var2 = cl6Var.l0;
            fk6Var = cl6Var.k0;
            str3 = cl6Var.i0;
            bqVar3 = cl6Var.h0;
            x32.R(obj);
            jm6Var = (jm6) ad7Var2.X;
            if (jm6Var != null && (str4 = fk6Var.e) != null && fk6Var.f && !zp8.N(jm6Var.c, "local:", false) && (str5 = jm6Var.d) != null) {
                jm6 jm6Var2 = (jm6) ad7Var.X;
                String str6 = jm6Var2 == null ? jm6Var2.d : null;
                j(str3);
                b(bqVar3, new cm2(str4, str5, str6, null));
            }
            return dj9Var;
        }
        int i7 = cl6Var.o0;
        i4 = cl6Var.n0;
        tj6 tj6Var2 = cl6Var.j0;
        String str7 = cl6Var.i0;
        bq bqVar4 = cl6Var.h0;
        x32.R(obj);
        i3 = i7;
        tj6Var = tj6Var2;
        str2 = str7;
        bqVar2 = bqVar4;
        int i8 = i4;
        fk6Var = (fk6) obj;
        if (fk6Var != null) {
            ad7 ad7Var3 = new ad7();
            ad7 ad7Var4 = new ad7();
            AuvalysDatabase auvalysDatabaseA = bqVar2.a();
            dl6 dl6Var = new dl6(tj6Var, str2, i8, i3, ad7Var3, ad7Var4, null);
            cl6Var.h0 = bqVar2;
            cl6Var.i0 = str2;
            cl6Var.j0 = null;
            cl6Var.k0 = fk6Var;
            cl6Var.l0 = ad7Var3;
            cl6Var.m0 = ad7Var4;
            cl6Var.n0 = i8;
            cl6Var.o0 = i3;
            cl6Var.r0 = 2;
            if (mj7.T0(auvalysDatabaseA, dl6Var, cl6Var) != jm1Var) {
                ad7Var = ad7Var4;
                ad7Var2 = ad7Var3;
                bqVar3 = bqVar2;
                str3 = str2;
                jm6Var = (jm6) ad7Var2.X;
                if (jm6Var != null) {
                    jm6 jm6Var22 = (jm6) ad7Var.X;
                    if (jm6Var22 == null) {
                    }
                    j(str3);
                    b(bqVar3, new cm2(str4, str5, str6, null));
                }
            }
            return jm1Var;
        }
        return dj9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00be, code lost:
    
        if (defpackage.mj7.T0(r11, r4, r1) != r13) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(bq bqVar, String str, String str2, fk1 fk1Var) {
        el6 el6Var;
        Object tg7Var;
        bq bqVar2;
        v2a v2aVar;
        String str3;
        bq bqVar3;
        dj9 dj9Var = dj9.a;
        if (fk1Var instanceof el6) {
            el6Var = (el6) fk1Var;
            int i = el6Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                el6Var.n0 = i - Integer.MIN_VALUE;
            } else {
                el6Var = new el6(this, fk1Var);
            }
        }
        Object objE = el6Var.l0;
        jm1 jm1Var = jm1.X;
        int i2 = el6Var.n0;
        byte b2 = 1;
        ek1 ek1Var = null;
        try {
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (i2 == 0) {
            x32.R(objE);
            v2a v2aVar2 = sd0.s;
            if (v2aVar2 == null || !v2aVar2.d()) {
                v2aVar2 = null;
            }
            if (v2aVar2 == null) {
                v2aVar2 = null;
            }
            if (v2aVar2 != null) {
                el6Var.h0 = bqVar;
                el6Var.i0 = str;
                el6Var.j0 = str2;
                el6Var.k0 = v2aVar2;
                el6Var.n0 = 1;
                if (s38.z0(800L, el6Var) == jm1Var) {
                    return jm1Var;
                }
                bqVar2 = bqVar;
                v2aVar = v2aVar2;
            }
            return dj9Var;
        }
        if (i2 == 1) {
            v2aVar = el6Var.k0;
            str2 = el6Var.j0;
            str = el6Var.i0;
            bqVar2 = el6Var.h0;
            x32.R(objE);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str2 = el6Var.j0;
                x32.R(objE);
                tg7Var = dj9Var;
                Throwable thA = ug7.a(tg7Var);
                if (thA != null) {
                    wl1.A("reading entry ids of ", str2, " failed", "AuvalysPlaylists", thA);
                }
                return dj9Var;
            }
            str2 = el6Var.j0;
            str3 = el6Var.i0;
            bqVar3 = el6Var.h0;
            x32.R(objE);
            tj6 tj6VarW = bqVar3.a().w();
            AuvalysDatabase auvalysDatabaseA = bqVar3.a();
            fl6 fl6Var = new fl6(tj6VarW, str3, (List) objE, (ek1) null);
            el6Var.h0 = null;
            el6Var.i0 = null;
            el6Var.j0 = str2;
            el6Var.k0 = null;
            el6Var.n0 = 3;
        }
        el6Var.h0 = bqVar2;
        el6Var.i0 = str;
        el6Var.j0 = str2;
        el6Var.k0 = null;
        el6Var.n0 = 2;
        v2aVar.getClass();
        objE = v2aVar.e(el6Var, new m2a(v2aVar, str2, ek1Var, b2), ge2.X, "playlist entries");
        if (objE == jm1Var) {
            return jm1Var;
        }
        str3 = str;
        bqVar3 = bqVar2;
        tj6 tj6VarW2 = bqVar3.a().w();
        AuvalysDatabase auvalysDatabaseA2 = bqVar3.a();
        fl6 fl6Var2 = new fl6(tj6VarW2, str3, (List) objE, (ek1) null);
        el6Var.h0 = null;
        el6Var.i0 = null;
        el6Var.j0 = str2;
        el6Var.k0 = null;
        el6Var.n0 = 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(bq bqVar, String str, Collection collection, fk1 fk1Var) {
        gl6 gl6Var;
        bq bqVar2;
        String str2;
        tj6 tj6Var;
        Collection collection2;
        bq bqVar3;
        String str3;
        ad7 ad7Var;
        fk6 fk6Var;
        String str4;
        Object obj;
        if (fk1Var instanceof gl6) {
            gl6Var = (gl6) fk1Var;
            int i = gl6Var.p0;
            if ((i & Integer.MIN_VALUE) != 0) {
                gl6Var.p0 = i - Integer.MIN_VALUE;
            } else {
                gl6Var = new gl6(this, fk1Var);
            }
        }
        Object obj2 = gl6Var.n0;
        int i2 = gl6Var.p0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj2);
            if (!collection.isEmpty()) {
                tj6 tj6VarW = bqVar.a().w();
                bqVar2 = bqVar;
                gl6Var.h0 = bqVar2;
                gl6Var.i0 = str;
                gl6Var.j0 = collection;
                gl6Var.k0 = tj6VarW;
                gl6Var.p0 = 1;
                Object objF = tj6VarW.f(str, gl6Var);
                if (objF != jm1Var) {
                    str2 = str;
                    tj6Var = tj6VarW;
                    obj2 = objF;
                    collection2 = collection;
                }
                return jm1Var;
            }
            return dj9Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ad7Var = gl6Var.m0;
            fk6Var = gl6Var.l0;
            Collection collection3 = gl6Var.j0;
            str3 = gl6Var.i0;
            bqVar3 = gl6Var.h0;
            x32.R(obj2);
            str4 = fk6Var.e;
            if (str4 != null && fk6Var.f) {
                obj = ad7Var.X;
                if (obj != null) {
                    tt3.N0("removed");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : (List) obj) {
                    if (!zp8.N(((jm6) obj3).c, "local:", false)) {
                        arrayList.add(obj3);
                    }
                }
                if (!arrayList.isEmpty()) {
                    j(str3);
                    b(bqVar3, new fl6(arrayList, str3, str4, (ek1) null));
                    return dj9Var;
                }
            }
            return dj9Var;
        }
        tj6 tj6Var2 = gl6Var.k0;
        Collection collection4 = gl6Var.j0;
        String str5 = gl6Var.i0;
        bq bqVar4 = gl6Var.h0;
        x32.R(obj2);
        tj6Var = tj6Var2;
        collection2 = collection4;
        str2 = str5;
        bqVar2 = bqVar4;
        fk6 fk6Var2 = (fk6) obj2;
        if (fk6Var2 != null) {
            HashSet hashSet = new HashSet(collection2);
            ad7 ad7Var2 = new ad7();
            AuvalysDatabase auvalysDatabaseA = bqVar2.a();
            d9 d9Var = new d9(tj6Var, str2, ad7Var2, hashSet, null, (byte) 4);
            gl6Var.h0 = bqVar2;
            gl6Var.i0 = str2;
            gl6Var.j0 = null;
            gl6Var.k0 = null;
            gl6Var.l0 = fk6Var2;
            gl6Var.m0 = ad7Var2;
            gl6Var.p0 = 2;
            if (mj7.T0(auvalysDatabaseA, d9Var, gl6Var) != jm1Var) {
                bqVar3 = bqVar2;
                str3 = str2;
                ad7Var = ad7Var2;
                fk6Var = fk6Var2;
                str4 = fk6Var.e;
                if (str4 != null) {
                    obj = ad7Var.X;
                    if (obj != null) {
                    }
                }
            }
            return jm1Var;
        }
        return dj9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(bq bqVar, String str, String str2, fk1 fk1Var) {
        hl6 hl6Var;
        tj6 tj6VarW;
        bq bqVar2;
        Object objF;
        String str3;
        String str4;
        bq bqVar3;
        String str5;
        fk6 fk6Var;
        String str6;
        if (fk1Var instanceof hl6) {
            hl6Var = (hl6) fk1Var;
            int i = hl6Var.o0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hl6Var.o0 = i - Integer.MIN_VALUE;
            } else {
                hl6Var = new hl6(this, fk1Var);
            }
        }
        Object obj = hl6Var.m0;
        int i2 = hl6Var.o0;
        ek1 ek1Var = null;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            tj6VarW = bqVar.a().w();
            bqVar2 = bqVar;
            hl6Var.h0 = bqVar2;
            hl6Var.i0 = str;
            hl6Var.j0 = str2;
            hl6Var.k0 = tj6VarW;
            hl6Var.o0 = 1;
            objF = tj6VarW.f(str, hl6Var);
            if (objF != jm1Var) {
                str3 = str;
                str4 = str2;
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fk6Var = hl6Var.l0;
            str5 = hl6Var.j0;
            bqVar3 = hl6Var.h0;
            x32.R(obj);
            str6 = fk6Var.e;
            if (str6 != null && fk6Var.f) {
                b(bqVar3, new ll(str6, str5, ek1Var, (byte) 11));
                return dj9Var;
            }
            return dj9Var;
        }
        tj6 tj6Var = hl6Var.k0;
        String str7 = hl6Var.j0;
        String str8 = hl6Var.i0;
        bq bqVar4 = hl6Var.h0;
        x32.R(obj);
        tj6VarW = tj6Var;
        str4 = str7;
        bqVar2 = bqVar4;
        objF = obj;
        str3 = str8;
        fk6 fk6Var2 = (fk6) objF;
        if (fk6Var2 != null) {
            String string = rp8.D0(str4).toString();
            long jCurrentTimeMillis = System.currentTimeMillis();
            hl6Var.h0 = bqVar2;
            hl6Var.i0 = null;
            hl6Var.j0 = str4;
            hl6Var.k0 = null;
            hl6Var.l0 = fk6Var2;
            hl6Var.o0 = 2;
            Object objV = sd0.V(hl6Var, new rj6(string, jCurrentTimeMillis, str3, (byte) 0), tj6VarW.a, false, true);
            if (objV != jm1Var) {
                objV = dj9Var;
            }
            if (objV != jm1Var) {
                bqVar3 = bqVar2;
                str5 = str4;
                fk6Var = fk6Var2;
                str6 = fk6Var.e;
                if (str6 != null) {
                    b(bqVar3, new ll(str6, str5, ek1Var, (byte) 11));
                    return dj9Var;
                }
            }
            return jm1Var;
        }
        return dj9Var;
    }
}

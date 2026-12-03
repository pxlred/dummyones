package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dy6 {
    public static final dy6 a = new dy6();
    public static final gd7 b = new gd7("^[A-Za-z0-9_-]{1,64}$");
    public static final gy6 c = new gy6(0, 0, 0L, 0L, 0L, 0L, (ArrayList) null, (List) null, 511);

    public static String a(gy6 gy6Var, boolean z, Long l) {
        h34 h34VarB;
        h34 h34VarA;
        y34 y34Var = new y34();
        s22.Z(y34Var, "public", Boolean.valueOf(z));
        s22.a0(y34Var, "streak", Integer.valueOf(gy6Var.a));
        s22.a0(y34Var, "best", Integer.valueOf(gy6Var.b));
        s22.a0(y34Var, "minutesWeek", Long.valueOf(gy6Var.c));
        s22.a0(y34Var, "minutesMonth", Long.valueOf(gy6Var.d));
        s22.a0(y34Var, "minutesTotal", Long.valueOf(gy6Var.e));
        s22.a0(y34Var, "plays", Long.valueOf(gy6Var.f));
        List<sx6> list = gy6Var.g;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        for (sx6 sx6Var : list) {
            y34 y34Var2 = new y34();
            s22.b0(y34Var2, "id", sx6Var.a);
            s22.b0(y34Var2, "title", sx6Var.b);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = sx6Var.c.iterator();
            while (it.hasNext()) {
                c44 c44VarB = i34.b((String) it.next());
                c44VarB.getClass();
                arrayList2.add(c44VarB);
            }
            y34Var2.b(new w24(arrayList2), "artists");
            String str = sx6Var.d;
            if (str == null || (h34VarB = i34.b(str)) == null) {
                h34VarB = u34.INSTANCE;
            }
            y34Var2.b(h34VarB, "thumb");
            Integer num = sx6Var.e;
            if (num == null || (h34VarA = i34.a(Integer.valueOf(num.intValue()))) == null) {
                h34VarA = u34.INSTANCE;
            }
            y34Var2.b(h34VarA, "dur");
            arrayList.add(y34Var2.a());
        }
        y34Var.b(new w24(arrayList), "topSongs");
        List<vw6> list2 = gy6Var.h;
        ArrayList arrayList3 = new ArrayList(j81.r0(list2, 10));
        for (vw6 vw6Var : list2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            c44 c44VarB2 = i34.b(vw6Var.a);
            c44VarB2.getClass();
            String str2 = vw6Var.b;
            if (str2 != null) {
                c44 c44VarB3 = i34.b(str2);
                c44VarB3.getClass();
            }
            arrayList3.add(new x34(linkedHashMap));
        }
        y34Var.b(new w24(arrayList3), "topArtists");
        if (l != null) {
            s22.a0(y34Var, "at", l);
        }
        return y34Var.a().toString();
    }

    public static long b(long j) {
        if (j < 0) {
            j = 0;
        }
        long j2 = j / 60000;
        if (j2 > 52560000) {
            return 52560000L;
        }
        return j2;
    }

    public static gy6 c(gy6 gy6Var, boolean z) {
        gy6 gy6VarA;
        gy6 gy6Var2;
        List listG0;
        int i;
        int i2;
        int i3;
        long j;
        long j2;
        long j3;
        long j4;
        List listG02;
        if (!z) {
            return c;
        }
        byte[] bytes = a(gy6Var, true, Long.MAX_VALUE).getBytes(cx0.a);
        bytes.getClass();
        if (bytes.length > 8000) {
            List list = gy6Var.h;
            ArrayList arrayList = new ArrayList(j81.r0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(vw6.a((vw6) it.next(), null));
            }
            gy6VarA = gy6.a(gy6Var, 0, 0, 0L, 0L, 0L, 0L, null, arrayList, 383);
        } else {
            gy6VarA = gy6Var;
        }
        byte[] bytes2 = a(gy6VarA, true, Long.MAX_VALUE).getBytes(cx0.a);
        bytes2.getClass();
        if (bytes2.length > 8000) {
            List list2 = gy6VarA.g;
            ArrayList arrayList2 = new ArrayList(j81.r0(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(sx6.a((sx6) it2.next(), null, null, 23));
            }
            gy6VarA = gy6.a(gy6VarA, 0, 0, 0L, 0L, 0L, 0L, arrayList2, null, 447);
        }
        while (true) {
            List list3 = gy6VarA.h;
            List list4 = gy6VarA.g;
            byte[] bytes3 = a(gy6VarA, true, Long.MAX_VALUE).getBytes(cx0.a);
            bytes3.getClass();
            if (bytes3.length <= 8000 || (list4.isEmpty() && list3.isEmpty())) {
                break;
            }
            if (list4.size() >= list3.size()) {
                listG02 = i81.G0(1, list4);
                listG0 = null;
                i = 447;
                i2 = 0;
                i3 = 0;
                j = 0;
                j2 = 0;
                j3 = 0;
                j4 = 0;
                gy6Var2 = gy6VarA;
            } else {
                gy6Var2 = gy6VarA;
                listG0 = i81.G0(1, list3);
                i = 383;
                i2 = 0;
                i3 = 0;
                j = 0;
                j2 = 0;
                j3 = 0;
                j4 = 0;
                listG02 = null;
            }
            gy6VarA = gy6.a(gy6Var2, i2, i3, j, j2, j3, j4, listG02, listG0, i);
        }
        return gy6VarA;
    }
}

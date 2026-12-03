package defpackage;

import android.content.ContextWrapper;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class kh2 {
    public static final p34 a = o32.e(new ah2(5));
    public static final ck1 b;
    public static final sj8 c;
    public static File d;
    public static aj0 e;
    public static yi8 f;
    public static volatile boolean g;
    public static final y67 h;
    public static final sj8 i;
    public static final y67 j;
    public static final y67 k;

    static {
        tr8 tr8VarA = ur8.a();
        px1 px1Var = w32.a;
        b = r55.h(bi1.I(tr8VarA, mw1.Z));
        ArrayList arrayList = new ArrayList(10);
        byte b2 = 0;
        for (int i2 = 0; i2 < 10; i2++) {
            arrayList.add(Double.valueOf(0.0d));
        }
        ng2 ng2Var = ng2.INSTANCE;
        ge2 ge2Var = ge2.X;
        sj8 sj8VarK = k75.k(new yg2(arrayList, ng2Var, ge2Var, ge2Var));
        c = sj8VarK;
        h = s22.k(sj8VarK);
        sj8 sj8VarK2 = k75.k(Boolean.FALSE);
        i = sj8VarK2;
        j = s22.k(sj8VarK2);
        k = s22.p0(new lt2(sj8VarK, sj8VarK2, new pr(3, null, (byte) 2), b2), b, w28.a, null);
    }

    public static void a(String str) {
        sj8 sj8Var;
        Object value;
        str.getClass();
        do {
            sj8Var = c;
            value = sj8Var.getValue();
        } while (!sj8Var.l(value, yg2.a((yg2) value, null, new mg2(str), null, null, 13)));
        d();
        f(0L);
    }

    public static void b(String str, double d2, ArrayList arrayList, String str2, LinkedHashMap linkedHashMap) {
        String str3;
        Object next;
        String string;
        Object value;
        yg2 yg2Var;
        List listY;
        ArrayList arrayList2;
        sj8 sj8Var = c;
        Iterator it = ((yg2) sj8Var.getValue()).d.iterator();
        while (true) {
            if (!it.hasNext()) {
                str3 = str2;
                next = null;
                break;
            }
            next = it.next();
            gh2 gh2Var = (gh2) next;
            if (tt3.o0(gh2Var.b, str)) {
                str3 = str2;
                if (tt3.o0(gh2Var.e, str3)) {
                    break;
                }
            }
        }
        gh2 gh2Var2 = (gh2) next;
        if (gh2Var2 == null || (string = gh2Var2.a) == null) {
            string = UUID.randomUUID().toString();
            string.getClass();
        }
        gh2 gh2Var3 = new gh2(string, str, d2, arrayList, str3, System.currentTimeMillis(), linkedHashMap);
        do {
            value = sj8Var.getValue();
            yg2Var = (yg2) value;
            listY = r55.Y(gh2Var3);
            List list = yg2Var.d;
            arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (!tt3.o0(((gh2) obj).a, gh2Var3.a)) {
                    arrayList2.add(obj);
                }
            }
        } while (!sj8Var.l(value, yg2.a(yg2Var, null, null, null, i81.b1(listY, arrayList2), 7)));
        f(0L);
    }

    public static void c(List list) {
        list.getClass();
        while (true) {
            sj8 sj8Var = c;
            Object value = sj8Var.getValue();
            List list2 = list;
            if (sj8Var.l(value, yg2.a((yg2) value, list2, ng2.INSTANCE, null, null, 12))) {
                d();
                f(0L);
                return;
            }
            list = list2;
        }
    }

    public static void d() {
        sj8 sj8Var = i;
        if (((Boolean) sj8Var.getValue()).booleanValue()) {
            return;
        }
        Boolean bool = Boolean.TRUE;
        sj8Var.n(null, bool);
        aj0 aj0Var = e;
        if (aj0Var != null) {
            aj0Var.c1(xd8.h, bool);
        }
    }

    public static void e(ContextWrapper contextWrapper, bq bqVar) {
        if (d != null) {
            return;
        }
        File file = new File(contextWrapper.getFilesDir(), "eq/eq.json");
        d = file;
        e = bqVar.e;
        rr5.Y(b, null, null, new m0((Object) bqVar, (Object) file, (ek1) null, (byte) 26), 3);
    }

    public static void f(long j2) {
        File file = d;
        if (file == null) {
            return;
        }
        yi8 yi8Var = f;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        f = rr5.Y(b, null, null, new jh2(j2, file, null), 3);
    }

    public static void g(boolean z) {
        sj8 sj8Var;
        Object value;
        if (z) {
            do {
                sj8Var = c;
                value = sj8Var.getValue();
            } while (!sj8Var.l(value, yg2.a((yg2) value, null, ng2.INSTANCE, null, null, 13)));
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        sj8 sj8Var2 = i;
        sj8Var2.getClass();
        sj8Var2.n(null, boolValueOf);
        aj0 aj0Var = e;
        if (aj0Var != null) {
            aj0Var.c1(xd8.h, Boolean.valueOf(z));
        }
        f(0L);
    }

    public static void h(ArrayList arrayList) {
        sj8 sj8Var;
        Object value;
        yg2 yg2Var;
        ArrayList arrayList2;
        do {
            sj8Var = c;
            value = sj8Var.getValue();
            yg2Var = (yg2) value;
            arrayList2 = new ArrayList(j81.r0(arrayList, 10));
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                arrayList2.add(Double.valueOf(v62.z(((Number) obj).doubleValue(), -12.0d, 12.0d)));
            }
        } while (!sj8Var.l(value, yg2.a(yg2Var, arrayList2, ng2.INSTANCE, null, null, 12)));
        d();
        f(250L);
    }
}
